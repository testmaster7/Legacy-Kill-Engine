# Legacy Kill Engine for Fabric 26.3 and 26.4

Use JDK 25 and Python 3. The script takes a Minecraft version, the baseline source directory and a fresh output directory. Run the following with Bash from this folder, setting BASE to the project directory containing src/main and checks.

For each target, put the unmodified matching Minecraft client in $V/client.jar, the Java libraries from that version's official manifest in $V/lib/, and the matching Fabric API and Mod Menu JARs in $V/mods/. Put Fabric Loader 0.20.1 and its libraries from the Fabric launcher profile in extra/. The test builds used Fabric API 0.169.4+26.3 or 0.169.4+26.4 and Mod Menu 21.0.3 or 22.0.0-rc.2 respectively.

```bash
set -e
V=26.3  # or 26.4
python3 port.py "$V" "$BASE/src/main" "$V/src"
unzip -qo "$V"/mods/fabric-api-*.jar 'META-INF/jars/*' -d "$V"
CP="$V/client.jar:$V/lib/*:extra/*:$V/META-INF/jars/*:$V/mods/*"
javac -proc:none -encoding UTF-8 -cp "$CP" -d "$V/classes" $(find "$V/src/java" -name '*.java')
jar cf "Legacy-Kill-Engine-6.1.0+$V.jar" -C "$V/classes" . -C "$V/src/resources" .
sed '/int count;/a\  public VertexConsumer setUv3(float u, float v) { return this; }' "$BASE/checks/GeometryTest.java" > "$V/GeometryTest.java"
javac -proc:none -cp "$CP:$V/classes" -d "$V/checks" "$V/GeometryTest.java"
java -ea -cp "$CP:$V/classes:$V/checks" dev.testmaster7.kill.GeometryTest
```

The clients use official names directly. The extra UV method implements the new vertex interface for the geometry test only. Keep the generated src, classes and checks directories separate for each clean build.
