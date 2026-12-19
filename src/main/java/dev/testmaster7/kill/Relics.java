package dev.testmaster7.kill;

import static java.lang.Math.*;

/** Twenty independently staged duels, all geometry in local world space. */
final class Relics extends Cinema {
  static final int BRASS = 0x975217,
      SUN = 0xffdf77,
      LAPIS = 0x273582,
      ROSE = 0xff205c,
      BONE = 0xedd4a3;
  final org.joml.Matrix4f root = new org.joml.Matrix4f();
  double q, g, p, w, f;

  void at(double x, double y, double z, double a, double yaw, double s) {
    pose.pose()
        .set(root)
        .translate((float) x, (float) y, (float) z)
        .rotateY((float) yaw)
        .rotateZ((float) a)
        .scale((float) s);
  }

  void reset() {
    pose.pose().set(root);
  }

  void crystal(double x, double y, double z, double r, int c) {
    for (int i = 0; i < 7; i++) {
      double a = i * TAU / 7 + q, b = a + TAU / 7;
      v(x, y + 1.46 * r, z, WHITE, 1);
      v(x + r * cos(a), y, z + r * sin(a), mix(c, WHITE, .22 + .18 * sin(a)), 1);
      v(x, y - 1.46 * r, z, shade(c, 45), 1);
      v(x + r * cos(b), y, z + r * sin(b), c, 1);
    }
  }

  void tablet(int rune, int c) {
    box(0, -.13, 0, 1.48, 2.07, .32, 0x675446);
    for (int j = 0; j < 15; j++) {
      double a = j * PI / 15, b = a + PI / 15;
      v(0, .88, .157, BONE, 1);
      v(.74 * cos(a), .88 + .63 * sin(a), .157, BRASS, 1);
      v(.74 * cos(b), .88 + .63 * sin(b), .157, BONE, 1);
      v(0, .88, .157, BONE, 1);
      tube(
          .74 * cos(a),
          .88 + .63 * sin(a),
          .17,
          .74 * cos(b),
          .88 + .63 * sin(b),
          .17,
          .06,
          .061,
          SUN,
          BRASS);
    }
    for (int k = -1; k < 2; k += 2) {
      box(k * .67, -.12, .181, .09, 2.1, .08, GOLD);
      for (int j = 0; j < 10; j++)
        box(k * .547, .78 - .186 * j, .179, .1, .047, .035, j % 2 == 0 ? BONE : INK);
    }
    box(0, -1.19, 0, 1.69, .21, .56, BRASS);
    loop(0, .31, .203, .435, .435, 0, GOLD, .032);
    for (int j = 0; j < rune + 3; j++) {
      double a = j * TAU / (rune + 3), b = a + TAU * 2 / (rune + 3);
      line(
          .397 * cos(a),
          .31 + .397 * sin(a),
          .228,
          .397 * cos(b),
          .31 + .397 * sin(b),
          .228,
          .019,
          c);
    }
    crystal(0, 1.06, .22, .14, c);
    for (int l = 0; l < 3; l++)
      for (int j = -1; j <= 1; j++)
        cube(
            j * .279,
            -.43 - .206 * l,
            .193,
            .159,
            .056,
            .041,
            (rand(rune * 9 + j + l) - .5) * 1.9,
            0,
            c,
            1,
            0,
            0);
  }

  void ribbon(double start, double h, int c, double rad, double turns) {
    for (int i = 0; i < 42; i++) {
      double a = i / 42.,
          b = a + 1. / 42,
          u = start + turns * a,
          U = start + turns * b,
          r = rad * sin(a * PI),
          R = rad * sin(b * PI);
      line(r * cos(u), .19 + h * a, r * sin(u), R * cos(U), .19 + h * b, R * sin(U), .03, c);
    }
  }

  void play(int id) {
    q = t * TAU;
    g = ease(t / .27);
    p = ease((t - .29) / .266);
    w = ease((t - .63) / .34);
    f = (t - .53) * 2.36;
    root.set(pose.pose());
    switch (id) {
      case 0 -> {
        double x = -1.91 + 1.26 * p, y = 2.86 + .41 * sin(q);
        at(x, y, -.29, -.36 + .74 * p, .18, g);
        tube(0, -2.71, 0, 0, 0, 0, .051, .127, BRASS, VIOLET);
        for (int i = 0; i < 6; i++) {
          double a = i * TAU / 6 + q;
          tube(0, -.53, 0, .63 * cos(a), .21, .63 * sin(a), .093, .054, GOLD, VIOLET);
          spike(
              .63 * cos(a), .21, .63 * sin(a), .38 * cos(a), .89, .38 * sin(a), .074, BRASS, WHITE);
        }
        crystal(0, .24, 0, .38, MINT);
        glow(0, .24, .24, .93, MINT, .62);
        reset();
        for (int j = 0; j < 3; j++)
          loop(x, y, -.97, g * (1.11 + j * .18), g * (.98 + j * .18), j + q, VIOLET, .022);
        for (int i = 0; i < 20; i++) {
          double a = i * TAU / 20 - q;
          crystal(x + 1.34 * g * cos(a), y + 1.34 * g * sin(a), -.88, .076, GOLD);
        }
        double u = ease((t - .39) / .19), X = x + (.73 - x) * u, Y = y * (1 - u) + .46 * u;
        sphere(X, Y, .43, .42 * g * (1 - w), .42 * g * (1 - w), PINK, LAPIS, 1);
        glow(X, Y, .76, .93, VIOLET, .7);
        line(x, y, .32, X, Y, .44, .164 * (1 - w), VIOLET);
        wave(f, 3.4, VIOLET);
        flash(.73, .46, .81, f, 2.6, MINT);
      }
      case 1 -> {
        for (int j = 0; j < 5; j++) {
          double a = j * TAU / 5 + PI / 2 + .84 * (1 - p), r = (1.94 - .39 * p + 2 * w);
          double x = cos(a) * r, y = 2.34 + sin(a) * r;
          at(x, y, -.36 + .25 * cos(a + q), w * a, (1 - g) * PI, .63 * g);
          tablet(j, GOLD);
          reset();
          for (int i = 0; i < 6; i++) {
            double u = i / 6.;
            loop(
                x * u,
                2.34 + (y - 2.34) * u,
                .12 + sin(u * PI) * .26,
                .121 * (1 - w),
                .073,
                a + i * PI / 2,
                GOLD,
                .028);
          }
        }
        crystal(0, 2.34, .6, .54 * p, ORANGE);
        flash(0, 2.34, 1, f, 2.97, SUN);
        burst(f, 2, 3.4, GOLD, BRASS);
      }
      case 2 -> {
        for (int k = -1; k < 2; k += 2) {
          double x = k * 2.12;
          box(x, 1.91 * g, 0, .77, 3.82 * g, .81, LAPIS);
          spike(x, 3.8 * g, 0, x, 4.73 * g, 0, .54, BLUE, ICE);
          for (int i = 0; i < 8; i++) crystal(x, .34 + i * .43 * g, .46, .117, ICE);
        }
        at(0, 4.93 - 3.86 * p + .72 * w, .28, -.19 * (1 - p), -.41 + .62 * p, g);
        box(0, .19, 0, 1.82, 1.42, 1.16, LAPIS);
        box(0, 1.27, 0, 1.47, 1.05, .92, BLUE);
        for (int i = 0; i < 4; i++) {
          box((i - 1.5) * .49, -.38, .53, .47, .91, .84, BLUE);
          crystal((i - 1.5) * .49, -.37, .98, .126, ICE);
        }
        cube(.87, .18, .94, .66, 1.01, .6, -.71, 0, 0x264ea3, 1, 0, 0);
        box(0, .91, 0, 2.09, .25, 1.35, GOLD);
        reset();
        wave(f, 3.16, ICE);
        burst(f, .32, 3.8, BLUE, ICE);
      }
      case 3 -> {
        for (int j = 0; j < 3; j++) {
          double x = (j - 1) * 1.79, y = 3.38 + .63 * cos(j * PI + q);
          sphere(x, y, 0, .51 * g, .33 * g, ROSE, 0x580a28, 1);
          for (int i = 0; i < 10; i++) {
            double a = i * TAU / 10 + q;
            spike(x, y, 0, x + .89 * cos(a) * g, y + .71 * sin(a) * g, -.31, .153, RED, GOLD);
          }
          if (t > .29) arc(x, y, 0, .25 + (1 - p) * 2.63, .26, .082 * (1 - w), j + (int) (t * 13));
        }
        ribbon(q, .28 + 2.71 * g, ROSE, 1.76, 8);
        wave(f, 3.22, RED);
      }
      case 4 -> {
        double y = 3.91 - 1.62 * g + .28 * w;
        for (int k = -1; k <= 1; k += 2)
          for (int j = 0; j < 18; j++) {
            double u = j / 17.,
                x = k * (.37 + 2.86 * u) * g,
                Y = y + .92 * sin(PI * u) + u * (.73 * cos(q) - .14);
            tube(.31 * k, y, -.28, x, Y, -u, .162, .08, BRASS, SUN);
            spike(
                x,
                Y,
                -u,
                x + k * (.21 + .63 * u),
                Y - .99 - .33 * sin(q + u * 3),
                -.22 - u,
                .153,
                GOLD,
                WHITE);
          }
        sphere(0, y, 0, .86 * g, .86 * g, WHITE, ORANGE, 1);
        loop(0, y, .11, 1.07 * g, 1.07 * g, 0, GOLD, .069);
        for (int j = 0; j < 28; j++) {
          double a = j * TAU / 28 + q;
          line(
              cos(a) * 1.06 * g,
              y + sin(a) * 1.06 * g,
              0,
              cos(a) * g * 1.34,
              y + sin(a) * g * 1.34,
              .04,
              .021,
              SUN);
        }
        glow(0, y, .81, 1.87, GOLD, .61);
        line(0, y, .87, 0, y * (1 - p), .87, .22 * p * (1 - w), ORANGE);
        wave(f, 3.58, GOLD);
      }
      case 5 -> {
        double h = 3.02 + .36 * cos(q);
        for (int k = -1; k <= 1; k += 2)
          for (int i = 0; i < 8; i++) {
            double u = i / 7., x = k * (1.11 + u * 1.95) * g, y = h + 1.12 - 2.21 * u;
            tube(.42 * k, h, -.36, x, y, -.73, .17, .016, ICE, WHITE);
            spike(x, y, -.73, x + .55 * k, y + .64, -1.01, .174, BLUE, WHITE);
          }
        for (int i = 0; i < N; i++) {
          double a = i * 2.4 + q * 2, d = (1 - p) * 2.37 * rand(i) + .45;
          line(d * cos(a), h + d * sin(a), -.34, cos(a) * .28, h + sin(a) * .28, .11, .019, ICE);
        }
        sphere(0, h, 0, .61 * g, .61 * g, WHITE, BLUE, 1);
        glow(0, h, .61, 1.29, ICE, .83);
        for (int i = 0; i < 7; i++) {
          double a = i * TAU / 7 + q;
          line(
              0,
              h,
              .41,
              .46 * cos(a) * p,
              h - (h - .23) * p,
              .42 + .46 * sin(a) * p,
              .14 * p * (1 - w),
              ICE);
        }
        flash(0, .27, .83, f, 2.12, BLUE);
        wave(f, 3.29, ICE);
      }
      case 6 -> {
        for (int l = 0; l < 6; l++)
          ribbon(q * 2 + l * TAU / 6, 3.81 * g, RED, (1.1 + .36 * sin(q)) * g, 6.3);
        double y = 3.74 - 3.24 * p;
        sphere(0, y, .04, .74 * g, .74 * g, 0x3a1024, INK, 1);
        for (int i = 0; i < 16; i++) {
          double a = i * 2.4 + q;
          spike(cos(a) * .61, y + sin(a) * .61, .18, cos(a), y + sin(a) + .74, -.1, .12, RED, INK);
        }
        glow(0, y, .59, 1.14, RED, .46);
        burst(f, .32, 3.62, RED, INK);
      }
      case 7 -> {
        for (int j = 0; j < 3; j++) {
          double a = TAU * j / 3 + q * .37,
              r = 1.87 * g * (1 - w),
              x = cos(a) * r,
              y = 2.47 + sin(a) * r,
              z = sin(a + q);
          sphere(x, y, z, .41 * g, .41 * g, WHITE, BLUE, 1);
          loop(x, y, z + .07, .58 * g, .58 * g, a, ICE, .034);
          line(x, y, z, 0, 2.37, .26, .137 * p, ICE);
          line(
              x,
              y,
              z,
              cos(a + TAU / 3) * r,
              2.47 + sin(a + TAU / 3) * r,
              sin(a + TAU / 3 + q),
              .034,
              BLUE);
        }
        flash(0, 2.37, .26, f, 2.89, WHITE);
        wave(f, 3.61, BLUE);
      }
      default -> traps(id);
    }
    reset();
  }

  void traps(int id) {
    switch (id) {
      case 8 -> {
        for (int i = 0; i < 28; i++) {
          double a = i * TAU / 28,
              b = a + TAU / 28,
              r = g * 1.88,
              dx = cos(a) * w * (.73 + rand(i)),
              h = 2.4 + sin(a) * w,
              z = w * rand(i);
          v(dx, h, z, WHITE, 1);
          v(dx + r * cos(a), h + r * sin(a), z, ICE, 1);
          v(dx + r * cos(b), h + r * sin(b), z, 0x447fa1, 1);
          v(dx, h, z, WHITE, 1);
          tube(
              dx + r * cos(a),
              h + r * sin(a),
              z,
              dx + r * cos(b),
              h + r * sin(b),
              z,
              .069,
              .069,
              BRASS,
              SUN);
        }
        line(-3.84, .61, 1.2, -3.84 * (1 - p), .61 + 1.77 * p, .32, .091, RED);
        line(0, 2.38, .33, 3 * w, 2.38 + w * 1.7, .76, .106 * p, ICE);
        flash(0, 2.38, .61, f, 2.21, ICE);
      }
      case 9 -> {
        for (int j = -2; j <= 2; j++) {
          double u = ease((t - .09 * abs(j)) / .37), x = j * 1.13, y = 5.56 - u * 3.13;
          at(x, y, .11 * cos(j), .087 * j, q * .16, u);
          tube(0, .09, 0, 0, -2.26, 0, .184, 0, WHITE, ICE);
          for (int k = -1; k < 2; k += 2) spike(0, 0, 0, .52 * k, .11, 0, .106, GOLD, SUN);
          tube(0, 0, 0, 0, .72, 0, .084, .068, GOLD, BRASS);
          crystal(0, .69, 0, .13, ICE);
          line(0, 0, .19, 0, -2.23, 0, .042, SUN);
          reset();
          flash(x, .25, .17, (t - .37 - .09 * abs(j)) * 4, .87, GOLD);
        }
        wave(f, 3.47, SUN);
      }
      case 10 -> {
        at(0, 1.94 + 2.01 * (1 - g) + .52 * w, 0, 0, .34 * sin(q), 1.38 * g);
        tablet(2, MINT);
        tube(0, -.86, .37, 0, .27, .37, .064, .083, MINT, WHITE);
        tube(-.33, -.23, .37, .33, -.23, .37, .068, .068, WHITE, MINT);
        loop(0, .06, .37, .19, .28, 0, MINT, .043);
        reset();
        for (int i = 0; i < 19; i++) {
          double a = i * 2.4 + q;
          crystal(1.58 * cos(a), .14 + 4 * ((rand(i) + t) % 1), 1.31 * sin(a), .084 * p, MINT);
        }
        wave(f, 2.72, MINT);
      }
      case 11 -> {
        for (int j = 0; j < 7; j++) {
          double a = TAU * j / 7 + q * .49, x = 2.68 * cos(a), z = 1.46 * sin(a);
          at(x, 1.14 + 1.83 * (1 - g) + .21 * sin(q + j), z, .11 * cos(a), -a + PI / 2, .86 * g);
          tablet(j % 4, VIOLET);
          reset();
          line(x, 2.05, z, 0, 3.76 * p, .11, .027 * p, VIOLET);
        }
        crystal(0, 3.76 * p, 0, .51 * g, VIOLET);
        glow(0, 3.76 * p, .41, 1.48, PINK, .47);
        motes(VIOLET, .09, 2.12, 3.34);
      }
      case 12 -> {
        for (int j = 0; j < 2; j++)
          for (int i = 0; i < 66; i++) {
            double a = i / 66.,
                b = a + 1. / 66,
                u = q * 2 + PI * j + 9 * a,
                U = u + 9. / 66,
                r = (.19 + 2.34 * a) * g * (1 - .74 * w),
                R = r + .038;
            int c = j == 0 ? ORANGE : BLUE;
            v(r * cos(u), 2.38 + r * sin(u), -a, c, 1);
            v(R * cos(U), 2.38 + R * sin(U), -b, c, 1);
            v((R + .66 * a) * cos(U), 2.38 + (R + .66 * a) * sin(U), -b + .21, WHITE, .06);
            v((r + .66 * a) * cos(u), 2.38 + (r + .66 * a) * sin(u), -a + .21, c, .53);
            if (i % 5 == 0) crystal(r * cos(u), 2.38 + r * sin(u), .14, .134, c);
          }
        shine(0, 2.38, .21, 1.37 * p, WHITE);
        flash(0, 2.38, .3, (t - .72) * 4, 2.68, VIOLET);
      }
      case 13 -> {
        pivotDisk();
        for (int i = 0; i < N; i++) {
          double d = 1 - ((rand(i) + t * 1.41) % 1), a = 2.4 * i + q * (1 + d);
          cube(
              cos(a) * d * 3.11,
              .38 + d * 3.83,
              sin(a) * d * 1.91,
              .19,
              .29,
              .21,
              q + i,
              a,
              shade(BONE, 62),
              .91,
              0,
              0);
        }
      }
      case 14 -> {
        for (int j = -2; j <= 2; j++) {
          double x = j * 1.32, h = 4.03 + .43 * cos(j * 2);
          sphere(x, h, 0, .97 * g, .49 * g, LAPIS, INK, .91);
          double u = (t - .18 - .08 * (j + 2)) * 2.53;
          if (u > 0 && u < 1) {
            arc(x, h, x * .78, .18, 0, .14 * sin(u * PI), j * 7 + (int) (t * 10));
            flash(x * .78, .27, .17, u, .89, ICE);
          }
        }
        burst(f, .31, 2.84, ICE, GOLD);
      }
      case 15 -> {
        for (int j = 0; j < 24; j++) {
          double a = j * TAU / 24 + q * .16,
              b = a + TAU / 24,
              r = 2.22 * g,
              x = r * cos(a),
              z = r * sin(a);
          v(0, .18, 0, INK, 1);
          v(x, .18, z, 0x34183f, 1);
          v(r * cos(b), .18, r * sin(b), INK, 1);
          v(0, .18, 0, INK, 1);
          cube(x, .29, z, .31, .42, .58, 0, -a, BRASS, 1, 0, 0);
          spike(x, .36, z, x * .46, 1.13 + 1.31 * p, z * .46, .173, BONE, WHITE);
        }
        at(0, 4.03 - 3.86 * p, 0, q * .47, q * .45, 1 - w);
        tablet(0, RED);
        reset();
        burst(f, .28, 3.1, GOLD, BRASS);
      }
      case 16 -> {
        for (int k = -1; k <= 1; k += 2) {
          cube(k * 1.32 * g, .69, 0, 2.68, .18, 1.89, .13 * k, -.03, 0x792566, 1, 0, 0);
          cube(k * 1.29 * g, .84, 0, 2.54, .16, 1.81, .13 * k, 0, BONE, 1, 0, 0);
        }
        for (int j = -2; j <= 2; j++) {
          double x = j * .84, h = (2.71 - .39 * abs(j) + .21 * sin(3 * q + j)) * p;
          box(x, .91 + h * .5, 0, .77, h, .69, j % 2 == 0 ? PINK : VIOLET);
          spike(x, .91 + h, 0, x + .13 * sin(q), 1 + h + .77 * p, 0, .62 * p, GOLD, RED);
          for (int l = 1; l <= 3; l++) box(x, .92 + .24 * h * l, .358, .18, .29 * p, .034, SUN);
        }
        motes(GOLD, .71, 2.64, 3.43);
      }
      case 17 -> {
        for (int i = 0; i < 3; i++) {
          double a = i * TAU / 3 + q * .51, r = 2.34 * g * (1 - p), x = cos(a) * r, z = sin(a) * r;
          at(x, 1.44 + 1.67 * p, z, 0, -a, .61 * g * (1 - p));
          tablet(i, RED);
          reset();
          ribbon(a, 3.24 * g, ROSE, 1.42 * (1 - w), 4.83);
        }
        crystal(0, 3.08 - 2.49 * w, 0, .8 * p, RED);
        glow(0, 3.12 - 2.49 * w, .82, 1.22, ROSE, .69);
        wave((t - .69) * 3, 3.29, RED);
      }
      case 18 -> {
        at(0, 2.29, 0, 0, .4 * cos(q), g);
        tube(0, 0, -.24, 0, 0, .15, 1.81, 1.81, BRASS, GOLD);
        tube(0, 0, .16, 0, 0, .17, 1.73, 0, LAPIS, INK);
        loop(0, 0, .21, 1.63, 1.63, 0, GOLD, .038);
        for (int i = 0; i < 12; i++) {
          double a = i * PI / 6;
          crystal(cos(a) * 1.42, sin(a) * 1.42, .24, .114, i % 3 == 0 ? ROSE : WHITE);
        }
        for (int i = 0; i < 2; i++) {
          double a = -q * (i == 0 ? 1 : 5) * (1 - w), r = i == 0 ? .83 : 1.27;
          tube(0, 0, .31, cos(a) * r, sin(a) * r, .31, .068, .038, SUN, WHITE);
        }
        shine(0, 0, .43, .46, GOLD);
        reset();
        burst(f, 1.76, 3.37, GOLD, ICE);
      }
      case 19 -> {
        for (int k = -1; k <= 1; k += 2) {
          int c = k < 0 ? VIOLET : GOLD;
          double x = k * (3.21 - 1.28 * g + .68 * w);
          at(x, 2.35, .07, -k * .16, -k * .47, 1.14 * g);
          tablet(k < 0 ? 1 : 4, c);
          reset();
          for (int j = 0; j < 3; j++) {
            double X = x, Y = 2.51;
            for (int l = 1; l <= 20; l++) {
              double u = l / 20.,
                  a = j * TAU / 3 + u * 8 + q * 2,
                  U = x * (1 - u * p),
                  V = 2.51 + .38 * sin(a) * sin(PI * u);
              line(X, Y, .39, U, V, .39, .039 * g, c);
              X = U;
              Y = V;
            }
          }
        }
        flash(0, 2.51, .61, f, 2.71, WHITE);
        wave(f, 3.61, GOLD);
        motes(WHITE, .21, 2.31, 4.1);
      }
    }
  }

  void pivotDisk() {
    at(0, 1.11, 0, 0, 0, g);
    pose.pose().rotateX(.47f);
    sphere(0, 0, 0, 1.02, .57, INK, 0x040109, 1);
    for (int j = 0; j < 7; j++) {
      double r = 1.11 + .169 * j;
      for (int i = 0; i < N; i++) {
        double a = i * TAU / N + q * (1 + j * .38), b = a + TAU / N;
        if (i % 8 != 1)
          tube(
              r * cos(a), .05 * j, r * sin(a), r * cos(b), .05 * j, r * sin(b), .045, .031, VIOLET,
              WHITE);
      }
    }
    reset();
  }
}
