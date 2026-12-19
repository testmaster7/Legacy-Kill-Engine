"""Generate a 26.x source tree from the baseline mod/src/main."""
import sys, shutil, json
from pathlib import Path

version, source, target = sys.argv[1:]
if version not in ('26.3', '26.4'):
    raise SystemExit('Choose 26.3 or 26.4')
root = Path(shutil.copytree(source, target))
pkg = root / 'java/dev/testmaster7/kill'
for name in ['Engine', 'Menu', 'Art']:
    path = pkg / (name + '.java')
    s = path.read_text(encoding='utf8')
    for old,new in {
        'keybinding.v1.KeyBindingHelper.registerKeyBinding':'keymapping.v1.KeyMappingHelper.registerKeyMapping',
        'rendering.v1.world':'rendering.v1.level', 'WorldRender':'LevelRender',
        'AFTER_ENTITIES':'COLLECT_SUBMITS', 'c.worldState()':'c.levelState()',
        'c.matrices()':'c.poseStack()', 'var pos = m.gameRenderer.getMainCamera().position()':'var pos = c.levelState().cameraRenderState.pos',
        'org.lwjgl.glfw.GLFW.GLFW_KEY_RIGHT_SHIFT':'com.mojang.blaze3d.platform.InputConstants.KEY_RSHIFT',
        'm.screen ==':'m.gui.screen() ==', '.setScreen(' : '.gui.setScreen(',
        'gameRenderer.getMainCamera()':'gameRenderer.mainCamera()', 'stack.mulPose(':'stack.rotate(',
        'GuiGraphics':'GuiGraphicsExtractor', 'renderBackground(':'extractBackground(',
        'render(':'extractRenderState(', 'g.drawString(':'g.text(',
    }.items():
        s = s.replace(old,new)
    if version == '26.4':
        s = s.replace('LevelRenderContext', 'LevelSubmitContext')
        s = s.replace('g, int x, int y, float dt)', 'g)').replace('g, int m, int n, float dt)', 'g)')
        s = s.replace('int mx = x(m), my = y(n);','int mx = x(g.mouseX()), my = y(g.mouseY());')
        s = s.replace('super.extractRenderState(g, m, n, dt)', 'super.extractRenderState(g)')
    if name == 'Art':
        body = s[s.index('      a.t ='):s.index('      stack.popPose();')]
        s = s[:s.index('      a.pose = stack.last();')] + """      c.submitNodeCollector().submitCustomGeometry(stack, RenderTypes.debugQuads(), (pose, out) -> {
        a.pose = pose;
        a.out = out;
        try {
""" + ''.join('    '+line for line in body.splitlines(keepends=True)) + """        }
      });
    } finally {
""" + s[s.index('      stack.popPose();'):]
    path.write_text(s,encoding='utf8')
res = root / 'resources'
meta = res / 'fabric.mod.json'
mod = json.loads(meta.read_text(encoding='utf8'))
mod['version'] = mod['version'].split('+')[0] + '+' + version
mod['depends'].update(minecraft=version,java='>=25',fabricloader='>=0.19.3')
meta.write_text(json.dumps(mod,indent=2)+'\n',encoding='utf8')
mix = res / 'legacykill.mixins.json'
mix.write_text(mix.read_text().replace('JAVA_21','JAVA_25'))
