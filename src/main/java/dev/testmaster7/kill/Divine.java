package dev.testmaster7.kill;

import static java.lang.Math.*;

import org.joml.Matrix4f;

final class Divine extends Cinema {
  static final int B = 0xb56328, D = 0x243453, S = 0xc3deed, J = 0x008478, W = 0x773535;
  static final int[] SPECTRUM = {RED, ORANGE, GOLD, MINT, ICE, BLUE, VIOLET};
  final Matrix4f origin = new Matrix4f();

  void frame(double x, double y, double z, double angle, double size) {
    pose.pose()
        .set(origin)
        .translate((float) x, (float) y, (float) z)
        .rotateZ((float) angle)
        .scale((float) size);
  }

  void gem(double x, double y, double z, double r, int c) {
    cube(x, y, z, r, r, .48 * r, .785, t * 2 - 1, c, 1, 0, 0);
    shine(x, y, z + r * .46, r * .83, WHITE);
  }

  void shaft(double x, double y, double Y, double r, int c) {
    tube(x, y, 0, x, Y, 0, r, r, shade(c, 62), c);
    for (int k = 0; k < 2; k++) box(x, k == 0 ? y : Y, 0, r * 2.39, r * .81, r * 2.39, GOLD);
  }

  void tip(double x, double y, double X, double Y, double r, int c) {
    spike(x, y, 0, X, Y, 0, r, c, WHITE);
  }

  void wheel(double x, double y, double z, double r, int c, double a, int count) {
    loop(x, y, z, r, r, a, c, r * .12);
    loop(x, y, z, r * .82, r * .82, a, GOLD, .04);
    for (int j = 0; j < count; j++) {
      double b = a + j * TAU / count;
      rod(x, y, z, x + r * cos(b), y + r * sin(b), z, r * .063, c);
    }
    gem(x, y, z + .09, .38 * r, GOLD);
  }

  void play(int i) {
    origin.set(pose.pose());
    double q = t * TAU,
        g = ease(4 * t),
        u = ease((t - .31) * 5),
        p = ease((t - .58) * 2.5),
        f = (t - .5) * 2,
        h = 2.15 + .14 * sin(2 * q),
        m = sin(PI * u),
        r,
        a,
        x,
        y,
        z;
    int c;
    switch (i) {
      case 0 -> {
        y = 3.7 - 2.94 * u + .38 * p;
        frame(0, y, 0, (1 - u) * (.68 - g * 1.31) + .17 * p, g);
        shaft(0, .24, 2.45, .16, W);
        box(0, 0, 0, 2.3, 1.21, 1.05, D);
        for (int k = -1; k <= 1; k += 2) {
          box(k * 1.16, 0, 0, .31, 1.4, 1.24, S);
          box(k * .89, 0, 0, .1, 1.3, 1.11, GOLD);
          for (int j = -1; j <= 1; j += 2) rod(.75 * k, .45 * j, .55, .34 * k, 0, .55, .08, ICE);
          if (u > .78) arc(.85 * k, .63, k * (2 + sin(q * 7)), 3, .02, .082, k);
        }
        gem(0, 0, .62, .71, BLUE);
        frame(0, 0, 0, 0, 1);
        wave(f, 3.6, ICE);
        burst(f, .39, 3, BLUE, WHITE);
      }
      case 1 -> {
        frame(1.4 - 1.44 * u, 3.62 - 1.7 * u + .44 * p, 0, -.75 + .27 * u - .7 * p, g);
        shaft(0, -.71, 2.26, .082, D);
        tip(0, -.79, 0, -2.17, .34, ICE);
        for (int k = -1; k <= 1; k += 2) {
          tip(.19 * k, -.9, .53 * k, .26, .14, GOLD);
          for (int j = 0; j < 6; j++) rod(0, j * .26, .09, k * .19, j * .26 + .18, .09, .042, MINT);
        }
        gem(0, -.68, .21, .39, GOLD);
        frame(0, 0, 0, 0, 1);
        flash(-.94, .09, .42, f, 3, MINT);
        wave(f, 2.6, GOLD);
      }
      case 2 -> {
        frame(-.36, h, -.4, .56 - .91 * u + .2 * p, g);
        for (int j = 0; j < 18; j++) {
          double b = j * .14, d = b + .14;
          c = j % 5 == 2 ? GOLD : WHITE;
          tube(
              1.65 * sin(b),
              -1.6 * cos(b),
              0,
              1.65 * sin(d),
              -1.6 * cos(d),
              0,
              .84 - .046 * j,
              .794 - .046 * j,
              c,
              j % 5 == 2 ? B : S);
        }
        tube(-.28, -1.6, 0, 0, -1.6, 0, 1.02, .84, GOLD, B);
        for (int j = 0; j < 4; j++) {
          r = (t * 3 + j * .25) % 1;
          loop(
              -.29 - 2.1 * r,
              -1.6,
              0,
              .29 * r + .12,
              .92 + r,
              0,
              j % 2 == 0 ? ICE : GOLD,
              .1 * (1 - r));
        }
        gem(1.64, 0, .45, .42, BLUE);
      }
      case 3 -> {
        shaft(0, .12, 2.39 * g, .35, W);
        for (int j = 0; j < 13; j++) {
          a = j * 2.4 + t;
          r = 1.1 + rand(j) * 1.74;
          x = r * cos(a);
          z = r * .61 * sin(a);
          y = (3.13 + rand(j + 3)) * g - .68 * p;
          tube(0, 1.31 * g, 0, x * .51, 2.49 * g, z * .51, .24, .14, W, B);
          tube(x * .51, 2.49 * g, z * .51, x, y, z, .15, .04, B, GOLD);
          sphere(x, y, z, .69 * g, .41, J, MINT, 1);
          spike(0, .64, 0, x * (1 + u * .34), .08, z, .19, B, GOLD);
          gem(x, y - .47 - p * rand(j) * 2, z, .24, GOLD);
        }
        wave(f, 3, J);
      }
      case 4 -> {
        for (int j = -2; j <= 2; j++) {
          x = j * 1.13;
          y = (3.95 - .54 * abs(j)) * ease(5 * t - .44 * abs(j));
          frame(x, y / 2 - p * abs(j) * .63, -abs(j) * .38, -j * (.07 + .21 * p), 1);
          box(0, 0, 0, .97, y, .77, D);
          tip(0, y * .49, 0, y * .49 + .57, .47, S);
          for (int k = -1; k <= 1; k += 2) {
            rod(0, -.32 * y, .41, 0, .34 * y, .41, .052, GOLD);
            rod(0, -.19 * y, .41, k * .34, .06 * y, .41, .07, MINT);
            rod(k * .34, .06 * y, .41, 0, .21 * y, .41, .07, MINT);
          }
          gem(0, .06 * y, .5, .28, ICE);
        }
        frame(0, 0, 0, 0, 1);
        arc(0, 5, 0, 4 * g, .5, .12, 33);
        burst(f, 3.7, 3, ICE, S);
      }
      case 5 -> {
        for (int j = 0; j < 7; j++) {
          c = SPECTRUM[j];
          for (int l = 0; l < 18; l++) {
            double b = l / 18., d = b + 1. / 18;
            r = 2.48 + .14 * j;
            if (b < t * 2)
              tube(
                  -r * cos(PI * b),
                  .11 + r * sin(PI * b) - p * b,
                  -1 + j * .27,
                  -r * cos(PI * d),
                  .11 + r * sin(PI * d) - p * d,
                  -1 + j * .27,
                  .105,
                  .105,
                  c,
                  c);
          }
        }
        for (int j = -1; j <= 1; j += 2) {
          x = 2.94 * j;
          shaft(x, .15, 1.4 * g, .2, D);
          gem(x, 1.6 * g, 0, .42, GOLD);
        }
        line(0, 3 * g, 0, 0, 3 * g - 2.94 * u, 0, .19 * (1 - p), WHITE);
        wave(f, 3.4, PINK);
      }
      case 6 -> {
        frame(-2.9 + 5 * t, 1.28 + .24 * sin(3 * q), 0, .14 * sin(2 * q), .95);
        for (int j = 0; j < 5; j++)
          box(0, -.52 + j * .16, 0, 2.95 + .42 * j, .18, .92, j % 2 == 0 ? B : W);
        shaft(0, 0, 2.99, .08, W);
        box(0, 2.65, 0, 3.17, .11, .13, GOLD);
        for (int j = -4; j <= 4; j++) {
          x = j * .32;
          box(x, 1.63, .29 + .21 * cos(x * 2 + q), .33, 1.95, .15, j % 2 == 0 ? RED : WHITE);
          if (abs(j) == 4) tip(x * 1.62, .1, x * 1.96, 1.13, .32, B);
          if (j % 2 == 0) wheel(x, -.09, .55, .31, D, q, 4);
        }
        frame(0, 0, 0, 0, 1);
        for (int j = -8; j <= 8; j++)
          sphere(j * .42, .17 + .14 * sin(j + 3 * q), .85, .39, .29, ICE, BLUE, .89);
      }
      case 7 -> {
        for (int k = -1; k <= 1; k += 2) {
          a = q + .71;
          x = k * 2.19 * cos(a);
          y = 2.59 + k * .84 * sin(a) - 1.24 * m;
          frame(x, y, k * sin(a), k * .41 * sin(a), g * .83);
          sphere(0, 0, 0, .41, .69, D, INK, 1);
          sphere(0, .58, .14, .36, .35, D, INK, 1);
          spike(0, .53, .39, 0, .26, .95, .19, S, INK);
          for (int l = -1; l <= 1; l += 2) {
            shine(.17 * l, .66, .45, .14, ICE);
            for (int j = 0; j < 7; j++)
              spike(
                  .21 * l,
                  .31 - j * .1,
                  0,
                  l * (1.95 - .14 * j),
                  sin(q * 4) * .86 + .91 - j * .31,
                  -.37,
                  .196,
                  D,
                  j % 2 == 0 ? VIOLET : S);
          }
        }
        frame(0, 0, 0, 0, 1);
        flash(0, 1.5, .61, (t - .4) * 2, 2.6, VIOLET);
      }
      case 8 -> {
        frame(0, 2.3 - m * .83, 0, 2.2 * g - 3.18 * u + .38 * p, g);
        shaft(0, -1.94, .97, .12, D);
        for (int k = -1; k <= 1; k += 2)
          for (int j = -5; j <= 5; j++) {
            x = k * (1.53 - .02 * j * j);
            tube(0, 1 + j * .05, 0, x, 1 + j * .19, 0, .11, .14, D, ICE);
            tip(x, 1 + j * .19, x + .25 * k, 1 + j * .22, .14, WHITE);
          }
        gem(0, 1, .29, .49, BLUE);
        frame(0, 0, 0, 0, 1);
        for (int j = -5; j <= 5; j++)
          tip(j * .48, .05, j * .63, u * (.68 + rand(j) * 1.2), .21, ICE);
      }
      case 9 -> {
        for (int j = -1; j <= 1; j++) {
          for (int l = -8; l <= 8; l++) {
            x = l * .36 + signum(l) * p * 1.51;
            y = 2.23 + j * .83 + x * j * .16 + cos(x) * (.6 - u * .6) - p * p;
            loop(
                x,
                y,
                .69 * cos(x),
                .24,
                l % 2 == 0 ? .16 : .076,
                .14 * j,
                l % 2 == 0 ? S : B,
                .066);
          }
        }
        frame(0, 2.34, .9, q * .17, g * (1 - p));
        box(0, -.21, 0, 1.21, 1, .51, GOLD);
        loop(0, .39, 0, .42, .58, 0, S, .12);
        gem(0, -.17, .31, .51, INK);
        burst(f, 0, 3, GOLD, S);
      }
      case 10 -> {
        frame(0, h + .71 - 1.45 * u, -.32, -q, g);
        sphere(0, 0, 0, .86, .86, GOLD, RED, 1);
        for (int j = 0; j < 16; j++) {
          a = j * PI / 8;
          r = 1.58 + (j % 2) * .54 + 1.36 * p;
          tip(.84 * cos(a), .84 * sin(a), r * cos(a + .17), r * sin(a + .17), .154, GOLD);
        }
        halo(0, 1.08, WHITE, q);
        frame(0, 0, 0, 0, 1);
        wave(f, 3, ORANGE);
      }
      case 11 -> {
        frame(-.86 + u, 3.62 - 1.73 * u + .41 * p, 0, -.43 + u * .64, g);
        shaft(0, -.63, 2.35, .105, J);
        for (int j = -1; j <= 1; j++) {
          rod(0, -.44, 0, .64 * j, -.77, 0, .154, GOLD);
          tip(.64 * j, -.77, .79 * j, -2 + .45 * abs(j), .19, ICE);
        }
        gem(0, -.49, .21, .3, BLUE);
        frame(0, 0, 0, 0, 1);
        for (int j = -7; j <= 7; j++) {
          x = j * .39;
          y = .35 + (.27 + .19 * abs(j)) * u * (1 - p);
          tube(x, .01, 0, x * .77, y, .14, .31, .19, BLUE, ICE);
          sphere(x * .77, y, .14, .27, .22, WHITE, ICE, 1);
        }
      }
      case 12 -> {
        frame(0, h, 0, .41 * sin(q), g);
        shaft(0, -1.6, 1.6, .09, GOLD);
        for (int j = 0; j < 24; j++) {
          a = j * .44 + q;
          x = cos(a) * .54;
          z = sin(a) * .54;
          y = -1.6 + j * .127;
          for (int k = -1; k <= 1; k += 2)
            tube(
                k * x,
                y,
                k * z,
                k * .54 * cos(a + .44),
                y + .127,
                k * .54 * sin(a + .44),
                .113,
                .113,
                k == 1 ? J : W,
                GOLD);
        }
        for (int k = -1; k <= 1; k += 2)
          for (int j = 0; j < 6; j++)
            spike(
                0,
                1.26,
                0,
                k * (2.1 - .21 * j),
                1.83 - j * .29 + sin(q * 3) * .35,
                0,
                .16,
                S,
                WHITE);
        gem(0, 1.63, 0, .44, MINT);
        line(0, 1.59, .61, 0, 1.59 - 3.4 * u, .61, .15 * (1 - p), MINT);
      }
      case 13 -> {
        frame(0, 2.13, -.32, -.14 + .41 * u - .16 * p, g);
        for (int k = -1; k <= 1; k += 2) {
          tube(0, -1.54, 0, k * 1.34, -.63, 0, .26, .19, B, GOLD);
          tube(k * 1.34, -.63, 0, k * 1.43, 1.43, 0, .19, .11, GOLD, B);
          loop(k * 1.43, 1.54, 0, .22, .22, 0, GOLD, .072);
        }
        box(0, 1, 0, 2.82, .16, .19, W);
        for (int j = -4; j <= 4; j++) {
          x = j * .24;
          double d = .23 * sin(32 * q + j) * sin(PI * sat(2 * t - .09 * (j + 4)));
          rod(x, 1, 0, x + d, 0, .14, .04, WHITE);
          rod(x + d, 0, .14, x, -1.51 + .66 * abs(x), 0, .04, GOLD);
        }
        gem(0, -1.36, .21, .43, PINK);
        for (int j = 0; j < 3; j++) {
          r = (t * 2 + j / 3.) % 1;
          loop(0, 0, r, 3 * r, 2 * r, 0, PINK, .071 * (1 - r));
        }
      }
      case 14 -> {
        frame(-.45, 2.32, -.55, .38 - .57 * u, g);
        for (int j = -9; j < 9; j++) {
          a = j * .158;
          r = a + .158;
          tube(
              -1.21 * cos(a),
              2 * sin(a),
              0,
              -1.21 * cos(r),
              2 * sin(r),
              0,
              .16 - .012 * abs(j),
              .16 - .012 * abs(j),
              S,
              WHITE);
        }
        x = -.28 - 1.03 * g + 5 * u;
        if (u < 1)
          for (int k = -1; k <= 1; k += 2) rod(-.18, 1.98 * k, 0, min(x, .08), 0, 0, .037, ICE);
        rod(x, 0, 0, x + 2.32, 0, 0, .08, GOLD);
        tip(x + 2.32, 0, x + 3, 0, .23, ICE);
        for (int k = -1; k <= 1; k += 2) tip(x + .5, 0, x, .29 * k, .12, S);
        line(x - 4 * u, 0, 0, x, 0, 0, .103 * (1 - p), ICE);
        flash(1.4, 0, 0, (t - .37) * 2, 2, WHITE);
      }
      case 15 -> {
        frame(0, 2.23, -.58, 0, g);
        wheel(0, 0, 0, 1.44, B, -q, 10);
        sphere(0, 0, .13, .77, .46, GOLD, B, 1);
        for (int j = 0; j < 13; j++) {
          a = j * TAU / 13 + q;
          r = 1.82 + .35 * sin(a * 3 + q);
          tube(
              .67 * cos(a),
              .59 * sin(a),
              .31,
              r * cos(a + .32),
              r * sin(a + .32),
              .53,
              .16,
              .09,
              J,
              MINT);
          gem(r * cos(a + .32), r * sin(a + .32), .53, .18, RED);
        }
        for (int k = -1; k <= 1; k += 2) {
          shine(.33 * k, .09, .82, .27, RED);
          line(.33 * k, .09, .82, k * (.33 + u * 2), .09 - 2 * u, 1, .11 * (1 - p), MINT);
        }
      }
      case 16 -> {
        for (int j = -3; j <= 3; j++) {
          x = j * .82;
          y = (3.83 - .16 * abs(j)) * ease(5 * t - .31 * abs(j));
          frame(x, y / 2 - p * j * j * .14, -1.25, .14 * j * p, 1);
          shaft(0, -y / 2, y / 2, .29, S);
          for (int l = -2; l <= 2; l++)
            rod(l * .095, -y / 2, .26, l * .095, y / 2, .26, .04, WHITE);
          box(0, y / 2, 0, .79, .27, .8, GOLD);
        }
        frame(0, 0, 0, 0, 1);
        for (int k = -1; k <= 1; k += 2)
          rod(0, g * 4.71 - u, 0, k * 3, g * 3.34 - 2 * p, 0, .37, WHITE);
        arc(0, 4.5, 0, 4.5 - 4.46 * u, .4, .17, 86);
        wave(f, 3, WHITE);
      }
      case 17 -> {
        frame(0, 1.5 + g - 1.46 * u, 0, .18 * sin(q), g);
        tube(0, -.95, 0, 0, .44, 0, .37, 1.09, INK, D);
        tube(0, .44, 0, 0, .64, 0, 1.14, 1.17, GOLD, B);
        for (int k = -1; k <= 1; k += 2) loop(k * .99, .04, 0, .4, .41, 0, GOLD, .11);
        gem(0, 0, .98, .51, VIOLET);
        for (int j = 0; j < 12; j++) {
          a = j * 2.4 + q;
          r = (.51 + 2 * u) * rand(j);
          spike(
              0,
              .57,
              0,
              r * cos(a),
              .87 + rand(j + 7) * (1 + 2 * u) - p,
              r * .52 * sin(a),
              .19,
              VIOLET,
              PINK);
        }
      }
      case 18 -> {
        frame(-3.9 + 7.8 * ease(t), 1.27 + .36 * m, 0, -.09 + .18 * m, .9);
        box(0, .26, 0, 2.93, .53, 1.1, B);
        for (int k = -1; k <= 1; k += 2) {
          wheel(k * .94, -.19, .61, .78, GOLD, -q * 2, 8);
          tip(1.31 * k, .36, k * 1.72, 1.38, .29, RED);
        }
        for (int j = 0; j < 7; j++)
          spike(
              -1,
              .51 + j * .16,
              0,
              -2.1 - rand(j) * 2,
              j * .27 + .27 * sin(q * 4 + j),
              0,
              .18,
              ORANGE,
              GOLD);
        gem(0, .62, .59, .59, GOLD);
        wave(f, .98, RED);
      }
      case 19 -> {
        frame(0, 2.22, .1, -.31 + .42 * u, g);
        for (int k = -1; k <= 1; k += 2)
          for (int j = 0; j < 12; j++) {
            a = j * .205;
            x = k * 1.68 * sin(a);
            y = -1.53 * cos(a);
            rod(x, y, 0, k * 1.68 * sin(a + .205), -1.53 * cos(a + .205), 0, .12, B);
            for (int l = -1; l <= 1; l += 2)
              spike(
                  x,
                  y,
                  0,
                  x + k * .65 * cos(a) + l * k * .46 * sin(a),
                  y + .62 * sin(a) - l * .43 * cos(a) + p,
                  0,
                  .21,
                  J,
                  GOLD);
          }
        gem(0, -1.53, .23, .57, GOLD);
        halo(0, 1.25 * (1 - u) + p, WHITE, q);
        flash(0, 0, 0, f, 2, J);
      }
      case 20 -> {
        frame(0, 2.64 - .46 * u, -.26, 0, g);
        for (int k = -1; k <= 1; k += 2) {
          for (int j = 0; j < 11; j++) {
            x = .61 + j * .21;
            y = .49 + .27 * sin(j * .4 + q) + m;
            spike(.39 * k, .05, 0, x * k, y - .15 * j, -.21, .25, j % 2 == 0 ? BLUE : J, GOLD);
            rod((x - .21) * k, y + .21, 0, x * k, y + .19, 0, .21, GOLD);
          }
        }
        sphere(0, .1, 0, .82, .79, GOLD, RED, 1);
        loop(0, .1, .31, .89, .89, 0, GOLD, .089);
        beam(0, .1, .92, 0, .1 - 2.68 * u, .92, .38 * (1 - p), ORANGE, .96);
        wave(f, 3, GOLD);
      }
      case 21 -> {
        frame(0, .21, 0, .21 * sin(q), g);
        shaft(0, 0, 3.67, .14, D);
        gem(0, 3.86, .09, .46, GOLD);
        a = .46 - .88 * u + .21 * p;
        for (int k = -1; k <= 1; k += 2) {
          x = k * 1.91 * cos(a);
          y = 3.09 + k * 1.91 * sin(a);
          rod(0, 3.09, 0, x, y, 0, .13, GOLD);
          for (int l = -1; l <= 1; l += 2) rod(x, y, 0, x + l * .64, y - 1.53, 0, .04, S);
          tube(x, y - 1.86, 0, x, y - 1.48, 0, .31, .75, B, GOLD);
          if (k == 1) gem(x, y - 1.19, 0, .63, RED);
          else
            for (int j = 0; j < 6; j++)
              tip(x, y - 1.5 + j * .13, x - .38, y - 1.12 + j * .14, .12, S);
        }
        flash(1.77, .72, .65, f, 1.9, GOLD);
      }
      case 22 -> {
        frame(0, h, .04, -.21 + .41 * u, g);
        for (int j = 0; j < 24; j++) {
          a = j * TAU / 24;
          r = a + TAU / 24;
          tube(
              .76 * cos(a),
              .91 + .93 * sin(a),
              0,
              .76 * cos(r),
              .91 + .93 * sin(r),
              0,
              .147,
              .147,
              GOLD,
              B);
        }
        shaft(0, -1.85, .14, .17, B);
        box(0, 0, 0, 2.53, .36, .32, GOLD);
        gem(0, 0, .22, .48, J);
        for (int k = -1; k <= 1; k += 2) {
          gem(1.18 * k, 0, .18, .33, BLUE);
          arc(1.18 * k, 0, 1.18 * k + u * k * 1.7, -u * 1.92, .21, .09, k);
        }
        halo(.96, .43 + u * .91, MINT, q);
      }
      case 23 -> {
        frame(0, 1.82 + .63 * sin(q), 0, .25 * sin(q * 2), g);
        for (int k = -1; k <= 1; k += 2) {
          for (int j = -1; j <= 1; j++) {
            rod(k * .46, j * .49, 0, k * 1.05, j * .66, .12, .11, B);
            rod(k * 1.05, j * .66, .12, k * 1.48, j * 1.19 + .32 * sin(q * 5), .25, .09, GOLD);
          }
          for (int j = 0; j < 7; j++)
            spike(
                .21 * k,
                .61,
                0,
                k * (.85 + u * 1.71),
                1.34 - j * .35,
                -.31,
                .21,
                j % 2 == 1 ? J : GOLD,
                ICE);
          sphere(k * .37, 0, .25, .41, .92, J, D, 1);
        }
        sphere(0, .94, 0, .48, .38, GOLD, B, 1);
        gem(0, .46, .71, .37, ICE);
        sphere(0, 1.77 - 3.42 * p, -.13, .54, .54, GOLD, RED, 1);
      }
      case 24 -> {
        for (int j = 0; j < 14; j++) {
          y = (j + .5) * .29 * g;
          r = 2.39 - .16 * j;
          frame(0, y + u * (j % 2) * .1, -.71, 0, 1);
          pose.pose().rotateY((float) (.49 + t + j * .11 * u));
          box(0, 0, 0, r * 2, .29 * g, r * 2, j % 4 == 0 ? B : 0xe6ae65);
          if (j % 2 == 1) gem(0, 0, r, .23, BLUE);
        }
        frame(0, 0, 0, 0, 1);
        tip(0, 4 * g, 0, 4.65 * g, .39, GOLD);
        for (int k = -1; k <= 1; k += 2)
          line(0, 4.58 * g, .4, k * 3 * u, 4.58 * g - 4.32 * u, 1, .13 * (1 - p), GOLD);
        wave(f, 3, B);
      }
      case 25 -> {
        frame(0, h, -.4, .16 * sin(q), g);
        for (int k = -1; k <= 1; k += 2) {
          for (int j = -12; j < 12; j++) {
            x = j * .19;
            y = k * (1.39 - .0096 * j * j);
            rod(x, y, 0, x + .19, k * (1.39 - .0096 * (j + 1) * (j + 1)), 0, .19, GOLD);
          }
        }
        sphere(.79 * cos(q), 0, 0, .91, .91, ICE, J, 1);
        sphere(.79 * cos(q), 0, .73, .35, .61, D, INK, 1);
        shine(.79 * cos(q) + .17, .31, 1.03, .29, WHITE);
        beam(.79 * cos(q), 0, 1.08, cos(q) * 3 * u, -2 * u, 1.34, .31 * (1 - p), ICE, .87);
        for (int j = 0; j < 4; j++)
          tip(-.74 - j * .32, -1.12 + j * .18, -.51 - j * .44, -2 + j * .32, .112, BLUE);
      }
      case 26 -> {
        frame(0, h, 0, 0, g);
        sphere(0, -.41, 0, .91, 1.19, J, D, 1);
        tube(0, .11, 0, 0, .88, 0, .76, .51, J, GOLD);
        ring(.88, .56, .112, GOLD);
        tube(0, .93 + u, 0, 0, 1.13 + u, 0, .59, .19, GOLD, B);
        for (int j = 0; j < 22; j++) {
          a = j * 2.4 + q;
          gem(.67 * cos(a), .73 + u * rand(j) * 1.46, sin(a), .15, S);
        }
        for (int k = -1; k <= 1; k += 2) loop(k * .89, 0, 0, .32, .58, 0, GOLD, .082);
      }
      case 27 -> {
        frame(0, 2.19, -.46, -.18 + .35 * u, g);
        box(0, 0, 0, 1.64, 3.57, .97, D);
        sphere(0, 1.63, 0, .8, .57, GOLD, B, 1);
        for (int j = -4; j <= 4; j++) {
          x = j * .19;
          box(x + signum(j) * 1.5 * u, 0, .59, .19, 3.41, .23, j % 2 == 0 ? B : GOLD);
          if (j != 0) gem(x + signum(j) * 1.5 * u, .81 - .16 * abs(j), .75, .19, BLUE);
        }
        for (int j = 0; j < 7; j++) {
          y = j * .46 - 1.41;
          loop(.44 * sin(j + q), y, .89, .51 * u, .13, q + j, VIOLET, .063);
        }
        flash(0, .18, 1, f, 3, VIOLET);
      }
      case 28 -> {
        frame(0, .31, 0, 0, g);
        tube(0, 0, 0, 0, 1.31, 0, .27, .73, D, GOLD);
        for (int j = 0; j < 15; j++) {
          a = j * 2.4;
          r = (j % 2 == 1 ? .93 : 1.54) * (.29 + 1.31 * u);
          spike(
              0,
              1,
              0,
              r * cos(a),
              2.9 - .58 * u + .4 * sin(a + q),
              r * .76 * sin(a),
              .36,
              j % 2 == 1 ? BLUE : VIOLET,
              WHITE);
        }
        sphere(0, 2.28 + 2 * p, 0, .5, .51, GOLD, ORANGE, 1);
        ring(1.33, .74, .1, GOLD);
        motes(WHITE, 2, 2, 2);
      }
      case 29 -> {
        frame(0, 2.14, 0, PI * u, g);
        for (int k = -1; k <= 1; k += 2) {
          tube(0, 0, 0, 0, k * 1.68, 0, .09, 1.07, J, ICE);
          tube(0, k * 1.68, 0, 0, k * 1.89, 0, 1.24, 1.21, GOLD, B);
          for (int j = -1; j <= 1; j += 2) rod(1.1 * j, 0, 0, 1.1 * j, k * 1.67, 0, .11, GOLD);
        }
        for (int j = 0; j < 32; j++) {
          r = rand(j);
          x = sin(j) * r;
          y = (.5 - ((t * 2 + r) % 1)) * 3.32;
          dot(x * abs(y) * .58, y, .65 * abs(y) + .04, .071, GOLD);
        }
        gem(0, 0, .18, .33, ORANGE);
        burst(f, 0, 3, GOLD, S);
      }
      case 30 -> {
        frame(0, .71, 0, -.59 + .54 * g + .7 * u, g);
        for (int j = -12; j <= 12; j++) {
          a = j * .108 * g;
          r = 3.27 + .09 * cos(3 * j);
          x = sin(a);
          y = cos(a);
          rod(0, 0, j * .012, x * r, y * r, j * .012, .071, B);
          tube(
              x * 1.28,
              y * 1.28,
              j * .012,
              x * 3.09,
              y * 3.09,
              j * .012,
              .102,
              .204,
              j % 3 == 0 ? WHITE : RED,
              W);
          gem(x * 2.79, y * 2.79, .4, .14, GOLD);
        }
        gem(0, 0, .26, .37, GOLD);
        burst(f, 2, 2, RED, PINK);
      }
      case 31 -> {
        frame(0, 0, -.6, 0, g);
        for (int k = -1; k <= 1; k += 2) {
          shaft(k * 1.64, .01, 3.92, .22, RED);
          box(2.21 * k, 4.09, 0, 1.73, .28, .66, INK);
          for (int j = 1; j <= 4; j++) {
            x = j * k * .32;
            cube(
                x,
                2.84 + .06 * j - u * 1.17,
                .19,
                .26,
                .49,
                .11,
                sin(j + q) * .24,
                0,
                WHITE,
                1,
                0,
                0);
            gem(x, 2.83 + .06 * j - u * 1.17, .31, .15, RED);
          }
        }
        box(0, 3.34, 0, 4.46, .24, .49, W);
        box(0, 3.91, 0, 5.42, .35, .62, RED);
        arc(0, 3.33, 0, 3.33 - 3.27 * u, .09, .12, 17);
        wave(f, 3, RED);
      }
      case 32 -> {
        for (int l = -1; l <= 1; l += 2) {
          for (int j = 0; j < 11; j++) {
            a = j * .19;
            x = l * (.23 + 1.71 * sin(a));
            y = .53 + j * .31 * g;
            tube(
                x,
                y,
                0,
                l * (.23 + 1.71 * sin(a + .19)),
                y + .31 * g,
                0,
                .21 - .016 * j,
                .192 - .016 * j,
                GOLD,
                S);
            if (j % 2 == 0) spike(x, y, 0, x + .57 * l, y + 1.01 * g, 0, .14, B, WHITE);
          }
          if (t > .44) arc(1.71 * l, 3.3, .06, 1, .1, .077, l);
        }
      }
      case 33 -> {
        frame(0, h, 0, .21 * sin(q), g);
        for (int j = -3; j <= 3; j++) {
          a = j * .37;
          r = 1.1 * cos(a);
          tube(0, j * .36, 0, 0, j * .36 + .27, 0, r, r, j % 2 == 0 ? RED : ORANGE, W);
        }
        shaft(0, -1.14, 1.44, .43, W);
        for (int k = -1; k <= 1; k += 2) {
          for (int j = 0; j < 9; j++)
            rod(k * .13, -1.16, 0, k * (.17 + j * .067) * sin(q + j), -1.96, .12 * j, .052, GOLD);
          loop(0, 1.53, 0, .34, .44, 0, B, .076);
        }
        gem(0, 0, 1.14, .72, GOLD);
        burst(f, 0, 3, GOLD, RED);
        halo(0, 2 * u, GOLD, q);
      }
      case 34 -> {
        frame(0, 2.33, -.13, 0, g);
        for (int j = 0; j < 8; j++) {
          a = q + TAU * j / 8;
          x = 2.36 * cos(a);
          y = 1.64 * sin(a);
          rod(0, 0, 0, x, y, 0, .096, B);
          loop(x, y, 0, .35, .35, 0, J, .09);
          gem(x * (1 - u), y * (1 - u), .17, .39, j % 2 == 0 ? ICE : PINK);
        }
        sphere(0, 0, 0, .74, .74, J, INK, 1);
        loop(0, 0, .53, .76, .76, 0, GOLD, .12);
        flash(0, 0, .9, f, 3, MINT);
      }
      case 35 -> {
        frame(0, 3.28 - 1.48 * u + .35 * p, 0, .51 * sin(q), g);
        for (int j = 0; j < 9; j++) {
          r = .54 + .019 * j * j;
          tube(0, -j * .21, 0, 0, -j * .21 - .2, 0, r, r + .03 * j, j % 3 == 2 ? GOLD : J, B);
        }
        loop(0, .41, 0, .38, .48, 0, GOLD, .11);
        sphere(sin(q) * .59, -1.96, 0, .37, .33, B, GOLD, 1);
        for (int j = 0; j < 3; j++) {
          r = (t * 2 + j / 3.) % 1;
          ring(-1.96 + .38 * r, 2.95 * r, .087, ICE);
        }
      }
      case 36 -> {
        frame(0, 2.01, 0, .12 * sin(q), g);
        for (int j = 0; j < 7; j++) {
          y = j * .39 - 1.26;
          x = .51 * sin(q + j) * p;
          box(x, y, 0, 4 * g, .4, .09, 0xffdeb1);
          for (int k = -1; k <= 1; k += 2)
            rod(x, y, .08, x + k * .8 * cos(j), y + .23, .09, .099, INK);
        }
        for (int k = -1; k <= 1; k += 2) shaft(2 * g * k, -1.76, 1.76, .18, W);
        gem(1.52, -.86, .17, .48, RED);
        line(-2, 1, .28, -2 + 4 * u, 1 - 2 * u, .28, .17 * (1 - p), RED);
      }
      case 37 -> {
        frame(0, 2.33 - m, -.22, -.21 + .41 * u, g);
        for (int j = -4; j <= 4; j++) {
          a = .53 * j;
          x = .47 * j;
          y = .71 * sin(a);
          tube(x, y, 0, x + .46, .71 * sin(a + .53), 0, .43, .42, j % 2 == 0 ? J : MINT, GOLD);
          tip(x, y + .26, x - .31, y + .91, .17, GOLD);
        }
        sphere(2.14, .49, 0, .58, .49, J, D, 1);
        for (int k = -1; k <= 1; k += 2)
          spike(2.14, .71, .26 * k, 1.41, 1.76, .39 * k, .19, B, GOLD);
        shine(2.29, .59, .49, .24, ICE);
        arc(2.43, .25, 2.64 - 3 * u, .25 - 1.43 * u, .52, .14, 34);
      }
      case 38 -> {
        frame(0, 1.49, 0, .2 * sin(q), g);
        for (int j = 0; j < 9; j++) {
          a = (j - 4) * .37 * g;
          x = 2.74 * sin(a);
          y = 2.74 * cos(a);
          tube(0, 0, 0, x, y, -.31, .21, .32, W, PINK);
          spike(x, y, -.31, x * 1.24, y * 1.24, -.31, .32, PINK, WHITE);
        }
        sphere(0, 0, 0, .71, .63, ORANGE, W, 1);
        for (int k = -1; k <= 1; k += 2) {
          tip(.41 * k, .28, .78 * k, 1.21, .32, ORANGE);
          shine(k * .3, .06, .62, .23, WHITE);
        }
        gem(0, -.21, .66, .31, INK);
        wave(f, 3, PINK);
      }
      case 39 -> {
        frame(2.51 - 4.7 * t, h + .61 * cos(q), 0, .31 * sin(q), g);
        box(0, 0, 0, 2, .28, .72, B);
        box(.46, .54, 0, .87, 1.01, .69, W);
        for (int j = 0; j < 6; j++) {
          box(.46, .24 + j * .15, .38, .94, .059, .08, GOLD);
          spike(
              .76, .45, .14, 1.43 + .21 * j, 2.1 - .26 * j + .24 * sin(q * 3), .11, .181, S, WHITE);
        }
      }
      case 40 -> {
        frame(0, h, -.07, 0, g);
        sphere(0, 0, 0, 1.02, 1.02, ORANGE, RED, 1);
        sphere(-2.8 + 2.8 * u + 2.6 * p, 0, .56, 1.02, 1.02, D, INK, 1);
        for (int j = 0; j < 18; j++) {
          a = j * TAU / 18 + q;
          r = 1.19 + (j % 3) * .23 + u * .51;
          spike(cos(a), sin(a), -.22, r * cos(a), r * sin(a), -.22, .109, GOLD, WHITE);
        }
        loop(0, 0, 1, 1.07, 1.07, 0, GOLD, .066);
        flash(.93, .48, 1.28, f, 2, GOLD);
      }
      case 41 -> {
        frame(0, h, 0, .29 * sin(q), g);
        for (int j = 0; j < 6; j++) {
          a = j * .54 + q * .5;
          loop(0, 0, 0, 2.14, .44 + .37 * sin(q + j), a, j % 2 == 1 ? GOLD : ICE, .053);
          x = 2.14 * cos(q + j);
          y = .62 * sin(q + j);
          r = 1 - u + p;
          sphere(
              (x * cos(a) - y * sin(a)) * r,
              (y * cos(a) + x * sin(a)) * r,
              .36 * cos(q + j),
              .21,
              .21,
              S,
              BLUE,
              1);
        }
        sphere(0, 0, 0, .54, .54, ICE, VIOLET, 1);
        burst(f, 0, 3, BLUE, S);
      }
      case 42 -> {
        frame(0, h, .06, -.42 + u, g);
        for (int j = 0; j < 13; j++) {
          a = j * 2.4 + q;
          r = 1.1 + .86 * rand(j);
          x = r * cos(a);
          y = r * sin(a);
          shine(x, y, .21, .41, WHITE);
          if (j < 12) {
            r = 1.1 + .86 * rand(j + 1);
            line(x, y, 0, r * cos(a + 2.4), r * sin(a + 2.4), 0, .04, ICE);
          }
          tip(x, y, x * (1 + u), y - 2.44 * u, .09, ICE);
        }
        halo(0, 2.06, BLUE, q);
      }
      case 43 -> {
        frame(0, h, 0, q * .24, g);
        wheel(0, 0, 0, 1.77, GOLD, q, 12);
        for (int j = 0; j < 12; j++) {
          a = j * PI / 6;
          gem(1.7 * cos(a), 1.7 * sin(a), .11, .23, RED);
        }
        line(-2.17, 0, .21, 2.17, 0, .21, .052, GOLD);
        sphere(3.7 * t - 1.85, 0, .33, .32, .33, WHITE, GOLD, 1);
      }
      case 44 -> {
        frame(0, h, -.21, q, g);
        for (int j = 0; j < 4; j++) {
          a = j * PI / 2;
          x = cos(a);
          y = sin(a);
          tip(.27 * x, .27 * y, 2.11 * x, 2.11 * y, .44, j == 1 ? RED : S);
          gem(1.48 * (x - y), 1.48 * (y + x), 0, .37, GOLD);
        }
        wheel(0, 0, .19, 1.23, B, 0, 8);
        line(0, 0, .32, 0, 3.16 * u, .32, .09 * (1 - p), RED);
      }
      case 45 -> {
        for (int j = 0; j < 11; j++) {
          a = q + j * .39;
          y = (.26 + j * .36) * ease(t * 5 - j * .17);
          x = 1.67 * cos(a);
          z = 1.12 * sin(a);
          frame(x, y, z, 0, 1);
          pose.pose().rotateY((float) -a);
          box(0, 0, 0, 1.44, .23, .69, S);
          box(0, .09, .35, 1.44, .071, .067, GOLD);
          shaft(.71, 0, .68, .06, B);
          gem(.71, .71, 0, .24, GOLD);
        }
        frame(0, 0, 0, 0, 1);
        beam(0, 4.81, 0, 0, 4.81 - 4.8 * u, 0, .36 * (1 - p), ICE, 1);
        wave(f, 2.8, S);
      }
      case 46 -> {
        frame(0, 3.19 - 1.91 * u + .69 * p, 0, .29 * sin(q), g);
        tube(0, -.41, 0, 0, .37, 0, 1.38, 1.56, B, GOLD);
        for (int j = 0; j < 12; j++) {
          a = q + j * TAU / 12;
          x = 1.53 * cos(a);
          z = 1.46 * sin(a);
          spike(x, .29, z, x * 1.11, j % 2 == 0 ? 1.53 : .94, z, .32, GOLD, WHITE);
          gem(x, 0, z, .46, j % 2 == 0 ? RED : BLUE);
        }
        ring(-.44, 1.44, .105, GOLD);
        burst(f, -.54, 3, GOLD, RED);
      }
      case 47 -> {
        frame(0, h, 0, .28 * sin(q), g);
        for (int k = -1; k <= 1; k += 2) {
          pose.pose().rotateY((float) (k * (1 - g) * 1.35));
          box(1.14 * k, 0, 0, 2.27, 2.86, .3, W);
          box(1.12 * k, 0, .18, 2.16, 2.66, .12, WHITE);
          for (int j = -4; j <= 4; j++)
            rod(.28 * k, j * .26, .26, k * (1.34 + .57 * rand(j)), j * .26, .26, .068, INK);
          pose.pose().rotateY((float) (-k * (1 - g) * 1.35));
        }
        shaft(0, -1.49, 1.49, .15, GOLD);
        for (int j = 0; j < 7; j++) {
          a = j * 2.4 + q;
          gem(u * 1.78 * cos(a), u * 1.78 * sin(a), .55, .31, VIOLET);
        }
        flash(0, 0, .51, f, 2, PINK);
      }
      case 48 -> {
        frame(0, 2.38, -.3, .41 - .79 * u, g);
        for (int j = 0; j < 26; j++) {
          a = .21 * j + q;
          r = 2.19 - j * .067;
          tube(
              r * cos(a),
              r * sin(a),
              0,
              (r - .067) * cos(a + .21),
              (r - .067) * sin(a + .21),
              0,
              .17,
              .15,
              j % 3 == 0 ? GOLD : D,
              VIOLET);
          gem(r * cos(a), r * sin(a), .22, .18, WHITE);
        }
        sphere(0, 0, 0, .48 + .64 * u, .48 + .64 * u, INK, 0x060222, 1);
        loop(0, 0, .59, 1.46 + 1.36 * p, .37, .45, PINK, .098);
      }
      case 49 -> {
        frame(0, 1.34 + .35 * g + .84 * p, -.49, 0, g);
        box(0, 0, 0, 2, .39, 1.43, GOLD);
        box(0, 1, -.44, 2, 2.46, .6, D);
        for (int k = -1; k <= 1; k += 2) {
          shaft(k, -1.38, 2.39, .17, B);
          tip(k, 2.39, k, 2.87, .21, GOLD);
          box(k, .59, .44, .38, .31, 1.44, GOLD);
          for (int j = 0; j < 9; j++)
            spike(
                .7 * k,
                1.46 - j * .14,
                -.63,
                k * (1.76 + 1.36 * u - .14 * j),
                2.41 - .32 * j,
                -.76,
                .23,
                S,
                GOLD);
        }
        gem(0, 1.49, 0, .76, GOLD);
        halo(1.62, .88, WHITE, q);
        line(0, 1.38, .44, 0, 1.38 - 3.18 * u, .44, .25 * (1 - p), GOLD);
      }
    }
    pose.pose().set(origin);
  }
}
