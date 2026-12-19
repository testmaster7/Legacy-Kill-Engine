"""Generate a standalone Loom project for Minecraft 1.21.5 through 1.21.10."""
import shutil
import sys
from pathlib import Path

versions = {
    '1.21.5': ('0.128.2', '14.0.2'),
    '1.21.6': ('0.128.2', '15.0.0'),
    '1.21.7': ('0.129.0', '15.0.0'),
    '1.21.8': ('0.136.1', '15.0.2'),
    '1.21.9': ('0.134.1', '16.0.1'),
    '1.21.10': ('0.138.4', '16.0.1'),
}

# The Fabric world rendering event is unavailable on 1.21.9.
renderer = """package dev.testmaster7.kill.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.testmaster7.kill.Engine;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.LevelRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelRenderer.class)
abstract class RenderScenes {
  @Inject(method = "submitEntities", at = @At("TAIL"))
  private void legacykill$submit(
      PoseStack poses, LevelRenderState state, SubmitNodeCollector collector, CallbackInfo ci) {
    Engine.draw(poses, collector);
  }
}
"""

def generate(source, target, version):
    api, menu = versions[version]
    n = int(version.split('.')[-1])
    target.mkdir(parents=True)
    for name in ['src', 'checks', 'gradle', 'build.gradle', 'settings.gradle', 'gradlew', 'gradlew.bat', 'gradle.properties', 'LICENSE']:
        p = source / name
        if p.is_dir():
            shutil.copytree(p, target/name)
        elif p.is_file():
            shutil.copy2(p, target/name)

    def edit(path, *pairs):
        text = path.read_text(encoding='utf8')
        for old, new in pairs:
            if old not in text:
                raise ValueError(f'{old!r} missing from {path}')
            text = text.replace(old, new)
        path.write_text(text, encoding='utf8')

    res = target / 'src/main/resources'
    java = target / 'src/main/java/dev/testmaster7/kill'
    engine, art, ui = [java / f'{x}.java' for x in ['Engine','Art','Menu']]
    edit(target / 'build.gradle', ('0.141.3+1.21.11',api+'+'+version),('modmenu:17.0.0','modmenu:'+menu),('1.21.11',version))
    edit(res/'fabric.mod.json', ('1.21.11',version))
    edit(engine,('Identifier','ResourceLocation'),('cam.yRot()', 'cam.getYRot()'),
         ('cam.position()', 'cam.getPosition()'),('getMainCamera().position()', 'getMainCamera().getPosition()'))
    edit(art, ('renderer.rendertype.RenderTypes', 'renderer.RenderType'),('RenderTypes.', 'RenderType.'))
    if n <= 8:
        for p in [engine,art]:
            edit(p,('rendering.v1.world.', 'rendering.v1.'),('c.matrices()', 'c.matrixStack()'))
        edit(engine,('net.minecraft.client.KeyMapping.Category.MISC','"key.categories.misc"'),
             ('c.worldState()', 'c.consumers()'),('getSkin().body().texturePath()', 'getSkin().texture()'))
        edit(ui,('import net.minecraft.client.input.MouseButtonEvent;\n',''),
             (', boolean twice',''), ('MouseButtonEvent e','double mouseX, double mouseY, int button'),
             ('e.x()', 'mouseX'), ('e.y()', 'mouseY'), ('e.button()', 'button'))
    if n == 5:
        edit(ui,('pushMatrix()', 'pushPose()'),('popMatrix()', 'popPose()'),
             ('translate(center, y + 10).scale(k);','translate(center, y + 10, 0);\n    g.pose().scale(k, k, 1);'),
             ('translate(left, top).scale(scale);','translate(left, top, 0);\n    g.pose().scale(scale, scale, 1);'))
    if n == 9:
        (java/'mixin/RenderScenes.java').write_text(renderer,encoding='utf8')
        edit(res/'legacykill.mixins.json', ('"Events"', '"Events","RenderScenes"'))
        edit(engine,('import net.fabricmc.fabric.api.client.rendering.v1.world.*;', 'import com.mojang.blaze3d.vertex.PoseStack;\nimport net.minecraft.client.renderer.SubmitNodeCollector;'),
             ('    WorldRenderEvents.AFTER_ENTITIES.register(Engine::draw);\n',''),
             ('private static void draw(WorldRenderContext c)', 'public static void draw(PoseStack poses, SubmitNodeCollector collector)'),
             (' || c.worldState() == null || c.matrices() == null', ''),
             ('Art.paint(c,', 'Art.paint(poses, collector,'))
        edit(art,('import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;', 'import net.minecraft.client.renderer.SubmitNodeCollector;'),
             ('WorldRenderContext c,', 'PoseStack stack, SubmitNodeCollector collector,'),
             ('    var stack = c.matrices();\n',''),
             ('      a.pose = stack.last();\n      a.out = c.consumers().getBuffer(RenderType.debugQuads());',
              '''      collector.submitCustomGeometry(stack, RenderType.debugQuads(),
          (pose, out) -> renderScene(a, pose, out, s, u));
    } finally {
      stack.popPose();
    }
  }

  private static void renderScene(Cinema a, PoseStack.Pose pose, VertexConsumer out, Engine.Scene s, double u) {
    try {
      a.pose = pose;
      a.out = out;'''),
             ('      a.pose = null;\n      stack.popPose();','      a.pose = null;'))
    (target / "checks/results.json").unlink(missing_ok=True)
    verify = target / "checks/verify.py"
    if verify.exists():
        verify.write_text(verify.read_text().replace("1.21.11", version))
    test = target/'checks/GeometryTest.java'
    if test.exists():
        test.write_text(test.read_text().replace('1.21.11',version).replace('new PoseStack.Pose()', 'new PoseStack().last()'))

if __name__ == '__main__':
    if len(sys.argv) != 4 or sys.argv[3] not in versions:
        sys.exit('Usage: python3 mid.py BASE_PROJECT NEW_DIRECTORY 1.21.X (X = 5 through 10)')
    generate(Path(sys.argv[1]),Path(sys.argv[2]),sys.argv[3])
