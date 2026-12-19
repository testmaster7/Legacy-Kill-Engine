package dev.testmaster7.kill;

import java.io.*;
import java.nio.file.*;
import java.util.*;

final class Prefs {
  static final int COUNT = 370;
  static final BitSet stars = new BitSet(COUNT);
  static int effect, lang, range = 32, speed = 100;
  static boolean enabled = true, low = false, random = false, ownKills = false;
  static final String[] codes = {"en_us", "es_es", "fr_fr", "de_de", "ja_jp", "ru_ru"};
  static final String[] names = {"English", "Español", "Français", "Deutsch", "日本語", "Русский"};
  static final String[][] words = new String[6][];
  static Path file;

  static void load(Path path) {
    file = path;
    stars.clear();
    for (int i = 0; i < 6; i++)
      try (var stream =
          Prefs.class.getResourceAsStream("/assets/legacykill/" + codes[i] + ".txt")) {
        words[i] =
            new String(stream.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8)
                .strip()
                .split("\\|");
        if (words[i].length != COUNT + 19) throw new IOException(codes[i]);
      } catch (IOException e) {
        throw new IllegalStateException(e);
      }
    if (!Files.isRegularFile(file)) return;
    try (var r = Files.newBufferedReader(file)) {
      Properties p = new Properties();
      p.load(r);
      boolean legacy = !"6".equals(p.getProperty("catalog"));
      for (String token : p.getProperty("favorites", "").split(",")) {
        try {
          int id = Integer.parseInt(token);
          if (legacy) id = migrate(id);
          if (id >= 0 && id < COUNT) stars.set(id);
        } catch (NumberFormatException ignored) {
        }
      }
      effect = num(p, "effect", 0, COUNT - 1, 0);
      if (legacy) effect = Math.max(0, migrate(effect));
      lang = num(p, "language", 0, 5, 0);
      range = num(p, "distance", 8, 64, 32);
      speed = num(p, "speed", 50, 150, 100);
      enabled = Boolean.parseBoolean(p.getProperty("enabled", "true"));
      low = Boolean.parseBoolean(p.getProperty("economy", "false"));
      random = Boolean.parseBoolean(p.getProperty("random", "false"));
      ownKills = Boolean.parseBoolean(p.getProperty("lastHit", "false"));
    } catch (Exception e) {
      System.err.println("Legacy Kill Engine: " + e);
    }
  }

  // Old ordinals only migrate where the motif survives.
  static int migrate(int i) {
    if (i >= 200 && i < 220) return 30 + i - 200;
    return switch (i) {
      case 12 -> 1;
      case 75 -> 3;
      case 107 -> 4;
      case 105, 61 -> 5;
      case 103, 3 -> 6;
      case 24 -> 7;
      case 25 -> 8;
      case 17 -> 9;
      case 0 -> 10;
      case 16 -> 11;
      case 8 -> 12;
      default -> -1;
    };
  }

  static int num(Properties p, String k, int lo, int hi, int fallback) {
    try {
      return Math.clamp(Integer.parseInt(p.getProperty(k)), lo, hi);
    } catch (NumberFormatException ex) {
      return fallback;
    }
  }

  static String t(int i) {
    return words[lang][i];
  }

  static void save() {
    try {
      var p = new Properties();
      p.setProperty("catalog", "6");
      StringJoiner list = new StringJoiner(",");
      stars.stream().forEach(id -> list.add(Integer.toString(id)));
      p.setProperty("favorites", list.toString());
      p.setProperty("effect", "" + effect);
      p.setProperty("language", "" + lang);
      p.setProperty("distance", "" + range);
      p.setProperty("speed", "" + speed);
      p.setProperty("enabled", "" + enabled);
      p.setProperty("economy", "" + low);
      p.setProperty("random", "" + random);
      p.setProperty("lastHit", "" + ownKills);
      Files.createDirectories(file.getParent());
      var temp = file.resolveSibling(file.getFileName() + ".tmp");
      try (var w = Files.newBufferedWriter(temp)) {
        p.store(w, "Legacy Kill Engine");
      }
      Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING);
    } catch (IOException e) {
      System.err.println("Legacy Kill Engine: " + e);
    }
  }
}
