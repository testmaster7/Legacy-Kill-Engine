## Fabric ports for Minecraft 1.21.5 through 1.21.10

Use Python 3.9+, JDK 21 and the base 1.21.11 source tree containing build.gradle, src and the Gradle wrapper. Pass a **new directory** outside the base project as the second argument. Choose any exact Minecraft version from 1.21.5 through 1.21.10.

```sh
python3 mid.py /path/to/base-project build-1.21.9 1.21.9
cd build-1.21.9
sh gradlew build
python3 checks/verify.py build/libs/legacy-kill-engine-6.1.0+1.21.9.jar
```

The generated project pins the matching Minecraft, Fabric API and Mod Menu dependencies. Use the remapped JAR in build/libs. Minecraft 1.21.9 submits the same quads via LevelRenderer.submitEntities because that release lacks the Fabric world rendering callback. The other versions use Fabric events.
