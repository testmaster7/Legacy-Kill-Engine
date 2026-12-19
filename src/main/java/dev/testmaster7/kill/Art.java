package dev.testmaster7.kill;

import static java.lang.Math.*;

import com.mojang.blaze3d.vertex.*;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.phys.Vec3;

/** One render-thread work area. All distances are in blocks and t is normalized scene time. */
abstract class Art {
  static final int WHITE = 0xfff6df,
      ICE = 0x64e8ff,
      BLUE = 0x3277ff,
      GOLD = 0xffbb32,
      ORANGE = 0xff620c,
      RED = 0xe82d16,
      INK = 0x171327,
      VIOLET = 0x9947ff,
      PINK = 0xff4ca4,
      MINT = 0x45ffc1;
  static final double TAU = PI * 2;

  private static final int[] FACE = {
    4, 5, 7, 6, 1, 0, 2, 3, 0, 4, 6, 2, 5, 1, 3, 7, 6, 7, 3, 2, 0, 1, 5, 4
  };
  private static final int[] SHADE = {97, 65, 73, 81, 100, 57};
  final float[] coords = new float[24];
  PoseStack.Pose pose;
  VertexConsumer out;
  double t, fade;
  int N, style;
  boolean skin;

  static final class Library {
    static final Cinema[] sets = {
      new Signature(), new Duel(), new Divine(), new Veil(), new Wild(), new Mecha(), new Quest(), new Relics()
    };
  }

  static void paint(WorldRenderContext c, Engine.Scene s, Vec3 pos, double u) {
    var stack = c.matrices();
    Cinema a = Library.sets[s.style() / 50];
    stack.pushPose();
    try {
      var at = s.at();
      stack.translate(at.x - pos.x, at.y - pos.y, at.z - pos.z);
      stack.mulPose(com.mojang.math.Axis.YP.rotation(s.yaw()));
      a.pose = stack.last();
      a.out = c.consumers().getBuffer(RenderTypes.debugQuads());
      a.t = .81 * u + .19 * ease(u);
      a.style = s.style();
      a.N = Prefs.low ? 18 : 36;
      a.fade = ease(u / .112) * (1 - ease((u - .83) / .17));
      a.play(a.style % 50);
    } finally {
      a.out = null;
      a.pose = null;
      stack.popPose();
    }
  }

  static double sat(double x) {
    return max(0, min(1, x));
  }

  static double ease(double x) {
    x = sat(x);
    return x * x * (3 - 2 * x);
  }

  static double rand(int i) {
    double r = sin(i * 78.233 + 19.41) * 43758.5453;
    return r - floor(r);
  }

  static int shade(int c, int n) {
    return ((c >> 16 & 255) * n / 100 << 16)
        | ((c >> 8 & 255) * n / 100 << 8)
        | (c & 255) * n / 100;
  }

  abstract void tube(
      double x, double y, double z, double X, double Y, double Z, double r, double R, int c, int C);

  abstract void bevel(
      double x,
      double y,
      double z,
      double w,
      double h,
      double d,
      double roll,
      double yaw,
      int color,
      double alpha);

  void box(double x, double y, double z, double w, double h, double d, int color) {
    cube(x, y, z, w, h, d, 0, 0, color, 1, 0, 0);
  }

  void dot(double x, double y, double z, double r, int c) {
    box(x, y, z, r, r, r, c);
  }

  // A cuboid rotated first around Z then Y. For player parts, U/V point at the skin's front
  // rectangle.
  void cube(
      double x,
      double y,
      double z,
      double w,
      double h,
      double d,
      double roll,
      double yaw,
      int color,
      double alpha,
      int U,
      int V) {
    if (w < .0001 || h < .0001 || d < .0001 || alpha * fade < .004) return;
    if (!skin && !Prefs.low && min(w, min(h, d)) > .072 && alpha > .74) {
      bevel(x, y, z, w, h, d, roll, yaw, color, alpha);
      return;
    }
    double cr = cos(roll), sr = sin(roll), cy = cos(yaw), sy = sin(yaw);
    for (int i = 0; i < 8; i++) {
      double a = (i % 2 - .5) * w,
          b = ((i >> 1 & 1) - .5) * h,
          f = ((i >> 2) - .5) * d,
          xx = a * cr - b * sr;
      coords[i * 3] = (float) (x + xx * cy + f * sy);
      coords[i * 3 + 1] = (float) (y + b * cr + a * sr);
      coords[i * 3 + 2] = (float) (z + f * cy - xx * sy);
    }
    for (int j = 0; j < 6; j++) {
      int argb = ((int) (255 * sat(alpha * fade)) << 24) | shade(color, SHADE[j]);
      int uw = (int) round(w * 16), vh = (int) round(h * 16), dep = (int) round(d * 16);
      int u = U, v = V;
      if (skin)
        switch (j) {
          case 1 -> u += uw + dep;
          case 2 -> {
            u -= dep;
            uw = dep;
          }
          case 3 -> {
            u += uw;
            uw = dep;
          }
          case 4, 5 -> {
            v -= dep;
            vh = dep;
            if (j == 5) u += uw;
          }
        }
      for (int i = 0; i < 4; i++) {
        int k = FACE[j * 4 + i] * 3;
        var vert = out.addVertex(pose, coords[k], coords[k + 1], coords[k + 2]).setColor(argb);
        if (skin)
          vert.setUv((u + (i == 0 || i == 3 ? 0 : uw)) / 64f, (v + (i < 2 ? vh : 0)) / 64f)
              .setOverlay(OverlayTexture.NO_OVERLAY)
              .setLight(0xf000f0)
              .setNormal(pose, 0, 1, 0);
      }
    }
  }

  void rod(double x, double y, double z, double X, double Y, double Z, double r, int col) {
    double dx = X - x, dy = Y - y, dz = Z - z;
    cube(
        (x + X) / 2,
        (y + Y) / 2,
        (z + Z) / 2,
        sqrt(dx * dx + dy * dy + dz * dz) + r * .38,
        r,
        r,
        atan2(dy, hypot(dx, dz)),
        atan2(-dz, dx),
        col,
        1,
        0,
        0);
  }

  void ring(double y, double radius, double w, int col) {
    if (radius < .03) return;
    double x = radius, z = 0;
    for (int i = 1; i <= N; i++) {
      double a = i * TAU / N, X = radius * cos(a), Z = radius * sin(a);
      if (Prefs.low || w < .035) rod(x, y, z, X, y, Z, w, col);
      else tube(x, y, z, X, y, Z, w * .55, w * .55, col, col);
      x = X;
      z = Z;
    }
  }

  void burst(double p, double y, double r, int c, int alt) {
    if (p < 0 || p >= 1) return;
    for (int i = 0; i < N; i++) {
      double a = TAU * i / N, s = p * r * (.45 + rand(i) * .55);
      double v = y + (1.5 + rand(i + 8) * 3) * p - 4.4 * p * p;
      if (v > 0)
        cube(
            cos(a) * s,
            v,
            sin(a) * s,
            .11 * (1 - p),
            .15 * (1 - p),
            .11 * (1 - p),
            a + p * 6,
            a,
            i % 3 == 0 ? alt : c,
            1,
            0,
            0);
    }
  }

  void v(double x, double y, double z, int c, double a) {
    out.addVertex(pose, (float) x, (float) y, (float) z)
        .setColor(c | ((int) (255 * sat(a * fade)) << 24));
  }

  static int mix(int a, int b, double t) {
    t = sat(t);
    return shade(a, (int) (100 - 100 * t)) + shade(b, (int) (100 * t));
  }

  void glow(double x, double y, double z, double radius, int col, double strength) {
    if (strength <= .005 || radius <= 0) return;
    for (int i = 0; i < 16; i++) {
      double a = i * TAU / 16, b = a + TAU / 16;
      v(x, y, z, col, strength);
      v(x + cos(a) * radius, y + sin(a) * radius, z, col, 0);
      v(x + cos(b) * radius, y + sin(b) * radius, z, col, 0);
      v(x, y, z, col, strength);
    }
  }

  void beam(
      double x, double y, double z, double X, double Y, double Z, double w, int c, double alpha) {
    double len = hypot(X - x, Y - y);
    if (len < .001) return;
    double a = (y - Y) * w / len, b = (X - x) * w / len;
    v(x - a, y - b, z, c, alpha);
    v(X - a, Y - b, Z, c, alpha);
    v(X + a, Y + b, Z, c, alpha);
    v(x + a, y + b, z, c, alpha);
  }

  void shine(double x, double y, double z, double r, int c) {
    glow(x, y, z, r * .73, c, .48);
    for (int i = 0; i < 4; i++) {
      double a = i * PI / 2, dx = cos(a) * r, dy = sin(a) * r;
      v(x - dy * .073, y + dx * .073, z + .01, WHITE, 1);
      v(x, y, z + .01, WHITE, 1);
      v(x + dy * .073, y - dx * .073, z + .01, WHITE, 1);
      v(x + dx, y + dy, z + .01, c, 0);
    }
  }

  void wave(double p, double radius, int col) {
    if (p <= 0 || p >= 1) return;
    double r = radius * (1 - pow(1 - p, 3)), w = r * (.68 + .29 * p);
    for (int i = 0; i < N; i++) {
      double a = i * TAU / N, b = (i + 1) * TAU / N;
      v(w * cos(a), .06, w * sin(a), col, 0);
      v(w * cos(b), .06, w * sin(b), col, 0);
      v(r * cos(b), .12, r * sin(b), col, 1 - p);
      v(r * cos(a), .12, r * sin(a), col, 1 - p);
    }
    ring(.13, r, .052 * (1 - p), col);
  }

  void sphere(double x, double y, double z, double r, double h, int light, int dark, double alpha) {
    if (r < .002) return;
    int n = Prefs.low ? 8 : r > .45 ? 26 : r < .09 ? 8 : 14;
    int bands = n / 2;
    for (int i = 0; i < n; i++) {
      double a = i * TAU / n, b = (i + 1) * TAU / n;
      for (int j = 0; j < bands; j++) {
        double l = PI * (j * 1.0 / bands - .5), k = l + PI / bands, d = r * cos(l), e = r * cos(k);
        int c = mix(dark, light, .46 + .36 * sin(l + .25) + .22 * cos(a - 2.4) * cos(l));
        v(x + d * cos(b), y + h * sin(l), z + d * sin(b), c, alpha);
        v(x + d * cos(a), y + h * sin(l), z + d * sin(a), c, alpha);
        v(x + e * cos(a), y + h * sin(k), z + e * sin(a), c, alpha);
        v(x + e * cos(b), y + h * sin(k), z + e * sin(b), c, alpha);
      }
    }
  }

  void arc(double x, double y, double X, double Y, double z, double width, int seed) {
    int n = width > .09 ? 24 : 8;
    double a = x, b = y;
    for (int i = 1; i <= n; i++) {
      double u = i / (double) n,
          j = sin(PI * u),
          c = x + (X - x) * u + (rand(seed + i) - .5) * j * width * 8,
          d = y + (Y - y) * u + (rand(seed + 30 + i) - .5) * j * width * 3;
      double w = width * (1 - .55 * u) * (.8 + .45 * rand(i));
      beam(a, b, z, c, d, z, w * 3.9, 0x5141ff, .14);
      beam(a, b, z + .01, c, d, z + .01, w * 2.1, 0x106bff, .39);
      beam(a, b, z + .02, c, d, z + .02, w, ICE, .9);
      beam(a, b, z + .03, c, d, z + .03, w * .54, 0xffffff, 1);
      if (width > .09 && i % 3 == 1 && i < 16) {
        double side = i % 2 == 0 ? 1 : -1;
        arc(
            c,
            d,
            c + side * (1.3 + rand(i) * 1.9),
            max(.12, d - 2.2),
            z - .07,
            width * .33,
            i + seed * 2);
      }
      a = c;
      b = d;
    }
  }

  void motes(int color, double y, double spread, double rise) {
    for (int i = 0; i < N; i++) {
      double u = (t + rand(i + 44)) % 1,
          a = TAU * (rand(i) + .36 * u),
          r = spread * (.48 + rand(i + 8) * .52);
      double x = cos(a) * r, z = sin(a) * r, Y = y + rise * u, s = .056 * sin(PI * u);
      if (i % 5 == 0) shine(x, Y, z, s * 4, color);
      else beam(x, Y, z, x + .048 * sin(a), Y - .13, z, s * .48, color, .92);
    }
  }

  void halo(double h, double r, int col, double roll) {
    for (int i = 0; i < N; i++) {
      double a = TAU * i / N + roll, b = a + TAU / N;
      beam(r * cos(a), h + r * sin(a), -.61, r * cos(b), h + r * sin(b), -.61, .021, col, .95);
      if (i % 3 == 0)
        beam(
            r * cos(a),
            h + r * sin(a),
            -.61,
            1.11 * r * cos(a),
            h + 1.11 * r * sin(a),
            -.61,
            .035,
            col,
            .94);
    }
  }

  void spike(double x, double y, double z, double X, double Y, double Z, double r, int c, int tip) {
    double dx = X - x,
        dy = Y - y,
        dz = Z - z,
        L = sqrt(dx * dx + dy * dy + dz * dz),
        b = hypot(dx, dy);
    if (L < .001 || r < .001) return;
    double ux = b < .001 ? r : -dy * r / b,
        uy = b < .001 ? 0 : dx * r / b,
        vx = -uy * dz / L,
        vy = ux * dz / L,
        vz = (uy * dx - ux * dy) / L;
    for (int i = 0; i < 6; i++) {
      double a = i * PI / 3, f = a + PI / 3;
      int col = shade(c, 65 + (i * 13) % 36);
      v(x + ux * cos(a) + vx * sin(a), y + uy * cos(a) + vy * sin(a), z + vz * sin(a), col, 1);
      v(x + ux * cos(f) + vx * sin(f), y + uy * cos(f) + vy * sin(f), z + vz * sin(f), col, 1);
      v(X, Y, Z, tip, 1);
      v(X, Y, Z, tip, 1);
    }
  }

  void line(double x, double y, double z, double X, double Y, double Z, double r, int color) {
    double len = hypot(X - x, Y - y);
    if (len < .0001 || r <= 0) return;
    double ux = (Y - y) * r * 3.4 / len, uy = (x - X) * r * 3.4 / len;
    for (int s = -1; s <= 1; s += 2) {
      v(x, y, z, color, .47);
      v(X, Y, Z, color, .47);
      v(X + s * ux, Y + s * uy, Z, color, 0);
      v(x + s * ux, y + s * uy, z, color, 0);
    }
    beam(x, y, z + .01, X, Y, Z + .01, r, color, .95);
    beam(x, y, z + .02, X, Y, Z + .02, r * .42, WHITE, .98);
  }

  void flash(double x, double y, double z, double u, double size, int c) {
    if (u < 0 || u > 1) return;
    double p = 1 - u;
    shine(x, y, z, p * size, c);
    for (int i = 0; i < N; i++) {
      double a = i * 2.4,
          r = size * (.45 + rand(i)) * (1 - p * p),
          dx = cos(a) * r,
          dy = sin(a) * r;
      beam(x + dx * .64, y + dy * .64, z, x + dx, y + dy, z, .045 * p, i % 4 == 0 ? WHITE : c, p);
    }
  }

  void loop(double x, double y, double z, double w, double h, double angle, int col, double thick) {
    double u = cos(angle), l = sin(angle), X = x + w * u, Y = y + w * l;
    int n = thick > .022 ? N : 16;
    for (int i = 1; i <= n; i++) {
      double a = i * TAU / n,
          dx = cos(a) * w,
          dy = sin(a) * h,
          U = x + u * dx - l * dy,
          V = y + l * dx + u * dy;
      beam(X, Y, z, U, V, z, thick, col, .97);
      X = U;
      Y = V;
    }
  }
}
