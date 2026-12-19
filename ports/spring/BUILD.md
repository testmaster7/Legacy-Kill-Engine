# Unobfuscated Fabric clients

Use a JDK 25 toolchain and Python 3. Run in a fresh working directory.
Set SOURCE to the project directory containing src/main and checks.
Place the exact official client JAR at client.jar and its matching game libraries,
Fabric Loader (tested with 0.20.1), Loader dependencies including Sponge Mixin,
and Mod Menu in lib/. Place the matching Fabric API bundle at api.jar.

| Minecraft | Fabric API | Mod Menu |
| --- | --- | --- |
| 26.1 | 0.145.1+26.1 | 18.0.2 |
| 26.1.1 | 0.145.4+26.1.1 | 18.0.2 |
| 26.1.2 | 0.155.5+26.1.2 | 18.0.2 |
| 26.2 | 0.161.2+26.2 | 20.0.5 |

The port regenerates VERSION/main from the project source. In Bash run

```bash
set -e
v=26.2
python3 /path/to/port.py "$v" "$SOURCE"
jar xf api.jar META-INF/jars
cp_game='client.jar:lib/*:META-INF/jars/*'
javac -proc:none -encoding UTF-8 -cp "$cp_game" -d classes $(find "$v/main/java" -name '*.java')
javac -proc:none -cp "$cp_game:classes" -d checks "$SOURCE/checks/GeometryTest.java"
java -ea -cp "$cp_game:classes:checks" dev.testmaster7.kill.GeometryTest
jar cf "Legacy-Kill-Engine-6.1.0+$v.jar" -C classes . -C "$v/main/resources" .
```

Run a fresh build for each target. These clients use official names directly.
The output contains only the mod classes and resources.
