"""Adapt a fresh src/main copy to an unobfuscated Fabric 26.x target."""

from pathlib import Path
import argparse
import json
import shutil

parser = argparse.ArgumentParser(description=__doc__)
parser.add_argument("version", choices=["26.1", "26.1.1", "26.1.2", "26.2"])
parser.add_argument("project", type=Path)
args = parser.parse_args()
version = args.version
source = args.project / "src/main"
dest = Path(version) / "main"
if not (source / "resources/fabric.mod.json").is_file():
    parser.error("Pass the project directory containing src/main/resources/fabric.mod.json")
if dest.exists():
    if not (dest / "resources/fabric.mod.json").is_file():
        parser.error(f"Use a fresh working directory. {dest} is already in use.")
    shutil.rmtree(dest)
shutil.copytree(source, dest)


def adapt(text):
    """Update the level events, key mapping and GUI extraction APIs."""
    for old, new in [
        ("rendering.v1.world.", "rendering.v1.level."),
        ("WorldRender", "LevelRender"),
        ("AFTER_ENTITIES", "COLLECT_SUBMITS"),
        ("c.worldState()", "c.levelState()"),
        ("keybinding.v1.KeyBindingHelper.registerKeyBinding",
         "keymapping.v1.KeyMappingHelper.registerKeyMapping"),
        ("c.matrices()", "c.poseStack()"),
        ("GuiGraphics", "GuiGraphicsExtractor"),
        ("renderBackground(", "extractBackground("),
        ("render(", "extractRenderState("),
        ("g.drawString(", "g.text("),
    ]:
        text = text.replace(old, new)
    if version == "26.2":
        text = text.replace(".screen ", ".gui.screen() ")
        text = text.replace(".setScreen(", ".gui.setScreen(")
        text = text.replace("getMainCamera()", "mainCamera()")
    return text


def submit_geometry(text):
    """Render into the vertex consumer supplied when the collector runs."""
    start = text.index("      a.pose = stack.last();")
    end = text.index("      stack.popPose();", start)
    body = text[text.index("      a.t =", start):end]
    body = "\n".join("    " + line for line in body.splitlines())
    return text[:start] + """      c.submitNodeCollector().submitCustomGeometry(stack, RenderTypes.debugQuads(), (pose, out) -> {
        a.pose = pose;
        a.out = out;
        try {
""" + body + """
        }
      });
    } finally {
""" + text[end:]


for name in ("Engine.java", "Art.java", "Menu.java"):
    path = dest / "java/dev/testmaster7/kill" / name
    text = adapt(path.read_text(encoding="utf-8"))
    if name == "Art.java":
        text = submit_geometry(text)
    path.write_text(text, encoding="utf-8")

metadata = dest / "resources/fabric.mod.json"
mod = json.loads(metadata.read_text(encoding="utf-8"))
mod["version"] = mod["version"].split("+")[0] + "+" + version
mod["depends"].update(java=">=25", minecraft=version)
metadata.write_text(json.dumps(mod, indent=2) + "\n", encoding="utf-8")
