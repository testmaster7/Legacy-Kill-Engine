"""Generate a standalone Loom project. Usage: python port.py SOURCE VERSION DEST."""
from pathlib import Path
from shutil import copytree, copy2
import re
import sys

VERSIONS = {
    "1.21": ("0.102.0", "11.0.3"),
    "1.21.1": ("0.116.19", "11.0.3"),
    "1.21.2": ("0.106.1", "12.0.0"),
    "1.21.3": ("0.114.1", "12.0.0"),
    "1.21.4": ("0.119.4", "13.0.3"),
}
src, version, dest = sys.argv[1:]
src, dest = Path(src), Path(dest)
api, menu = VERSIONS[version]
dest.mkdir(parents=True)
for name in ("gradlew", "gradlew.bat", "settings.gradle"):
    copy2(src/name, dest/name)
for name in ("src/main", "checks", "gradle"):
    copytree(src/name, dest/name)
(dest/"checks/results.json").unlink(missing_ok=True)
build = (src/"build.gradle").read_text(encoding="utf8")
build = re.sub(r"fabric-api:[\d.]+\+", f"fabric-api:{api}+", build)
build = re.sub(r"modmenu:[\d.]+", f"modmenu:{menu}", build)
(dest/"build.gradle").write_text(build.replace("1.21.11", version), encoding="utf8")

edits = {
    "1.21.11": version,
    "rendering.v1.world.": "rendering.v1.",
    "rendertype.RenderTypes": "RenderType",
    "RenderTypes.": "RenderType.",
    "c.worldState()": "c.consumers()",
    "c.matrices()": "c.matrixStack()",
    "m.getDeltaTracker()": "c.tickCounter()",
    "Identifier": "ResourceLocation",
    "KeyMapping.Category.MISC": "KeyMapping.CATEGORY_MISC",
    "getMainCamera().position()": "getMainCamera().getPosition()",
    "cam.position()": "cam.getPosition()",
    "cam.yRot()": "cam.getYRot()",
    "getSkin().body().texturePath()": "getSkin().texture()",
    "import net.minecraft.client.input.MouseButtonEvent;\n": "",
    "MouseButtonEvent e, boolean twice": "double mx, double my, int button",
    "MouseButtonEvent e": "double mx, double my, int button",
    "e.x()": "mx", "e.y()": "my", "e.button()": "button",
    "pushMatrix()": "pushPose()", "popMatrix()": "popPose()",
    "translate(center, y + 10).scale(k)": "translate(center, y + 10, 0);\n    g.pose().scale(k, k, 1)",
    "translate(left, top).scale(scale)": "translate(left, top, 0);\n    g.pose().scale(scale, scale, 1)",
    "new PoseStack.Pose()": "new PoseStack().last()",
    "a.pose.setIdentity()": "a.pose = new PoseStack().last()",
}
for file in [dest/"src/main/resources/fabric.mod.json", dest/"checks/GeometryTest.java", dest/"checks/verify.py",
             *(dest/"src/main/java/dev/testmaster7/kill"/name for name in ("Engine.java","Art.java","Menu.java"))]:
    code = file.read_text(encoding="utf8")
    for old, new in edits.items():
        code = code.replace(old, new)
    file.write_text(code, encoding="utf8")
