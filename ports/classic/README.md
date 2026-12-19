# Fabric ports for 1.21 through 1.21.4

Use Python 3.9+ and JDK 21. Run the following from the source project root, adjusting the script path as needed. The target directory must be new.

```sh
python3 ports/classic/port.py . 1.21.1 ../legacy-1.21.1
cd ../legacy-1.21.1
bash gradlew build
python3 checks/verify.py build/libs/legacy-kill-engine-6.1.0+1.21.1.jar
```

Replace 1.21.1 throughout with 1.21, 1.21.2, 1.21.3 or 1.21.4 for another target. The script copies the source and Gradle wrapper, selects matching Fabric API and Mod Menu dependencies, and adapts the renderer, camera, keybinding, skin, menu and tests. The remapped release JAR is in build/libs. Use Fabric Loader 0.18.4 or newer with the matching Fabric API. Mod Menu is optional.
