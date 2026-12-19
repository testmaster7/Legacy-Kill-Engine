package dev.testmaster7.kill;

import static dev.testmaster7.kill.Prefs.*;

import java.nio.file.*;
import java.util.*;

public class SettingsTest {
  public static void main(String[] args) throws Exception {
    Path p = Files.createTempDirectory("legacykill").resolve("settings.properties");
    load(p);
    assert lang == 0 && enabled && !low && range == 32 && speed == 100;
    for (int i = 0; i < 6; i++) {
      assert words[i].length == 389;
      assert new HashSet<>(Arrays.asList(words[i]).subList(0, 370)).size() == 370;
      for (String s : words[i]) assert !s.isBlank();
      enabled = false;
      lang = i;
      effect = 369 - i;
      random = true;
      low = true;
      speed = 145;
      range = 60;
      ownKills = true;
      stars.set(i);
      stars.set(369);
      save();
      stars.clear();
      enabled = true;
      lang = 0;
      effect = 0;
      random = false;
      low = false;
      speed = 50;
      range = 8;
      ownKills = false;
      load(p);
      assert stars.get(i)
          && stars.get(369)
          && !enabled
          && lang == i
          && effect == 369 - i
          && random
          && low
          && speed == 145
          && range == 60
          && ownKills;
    }
    Files.writeString(p, "catalog=6\nspeed=z\nlanguage=-1\neffect=1000\ndistance=300");
    load(p);
    assert speed == 100 && lang == 0 && effect == 369 && range == 64;
    // Import preferences from 3.0 without a favorites property.
    Files.writeString(p, "effect=12\nlanguage=1\nenabled=true\n");
    load(p);
    assert stars.isEmpty() && lang == 1 && enabled && t(effect).equals("Corona real");
    Files.writeString(p, "favorites=12,75,75,219,76,-1,abc\n");
    load(p);
    assert stars.cardinality() == 3 && stars.get(1) && stars.get(3) && stars.get(49);
    stars.set(0, COUNT);
    save();
    stars.clear();
    load(p);
    assert stars.cardinality() == COUNT;
    Files.delete(p);
    Files.delete(p.getParent());
    System.out.println("PASS");
  }
}
