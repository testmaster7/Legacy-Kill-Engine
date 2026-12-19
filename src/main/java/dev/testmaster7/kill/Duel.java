package dev.testmaster7.kill;

import static java.lang.Math.*;

import org.joml.Matrix4f;

final class Duel extends Cinema {
  private final Matrix4f[] frames = {
    new Matrix4f(), new Matrix4f(), new Matrix4f(), new Matrix4f()
  };
  private int depth;
  static final int lapis = 0x174493, bronze = 0xa14a19, sand = 0xffdb89, jade = 0x09ad9b;

  void place(double x, double y, double z, double roll, double yaw, double size) {
    Matrix4f m = pose.pose();
    frames[depth++].set(m);
    m.translate((float) x, (float) y, (float) z)
        .rotateY((float) yaw)
        .rotateZ((float) roll)
        .scale((float) size);
  }

  void back() {
    pose.pose().set(frames[--depth]);
  }

  void tile(double x, double y, double z, double w, double h, double d, double a, int c) {
    cube(x, y, z, w, h, d, a, 0, c, 1, 0, 0);
  }

  void jewel(double x, double y, double z, double r, int c) {
    tile(x, y, z, r, r, r * .7, .785, GOLD);
    tile(x, y, z + .38 * r, r * .71, r * .71, r * .25, .785, c);
    shine(x - r * .09, y + r * .18, z + .53 * r, r * .43, WHITE);
  }

  void card(double x, double y, double z, double a, double yaw, double r, int c) {
    place(x, y, z, a, yaw, r);
    box(0, 0, 0, 1, 1.48, .085, GOLD);
    for (int s = -1; s <= 1; s += 2) {
      box(0, 0, s * .048, .92, 1.4, .021, INK);
      tile(0, 0, s * .067, .62, .62, .021, .785, c);
      tile(0, 0, s * .082, .41, .41, .02, .785, lapis);
      tile(0, 0, s * .1, .21, .21, .02, .785, WHITE);
      box(0, s * .56, .069, .67, .04, .03, GOLD);
      dot(s * .37, s * .62, .085, .094, c);
    }
    back();
  }

  void staff(double x, double y, double z, double h, int c) {
    tube(x, y, z, x, y + h, z, .078, .107, c, c);
    for (int j = 0; j <= 6; j++) if (j != 3) box(x, y + h * j / 6, z, .24, .093, .24, GOLD);
  }

  void plume(double x, double y, double z, double X, double Y, double Z, double r, int c) {
    tube(x, y, z, X, Y, Z, r, .02, c, WHITE);
    rod(x, y, z + r * .68, X, Y, Z, .028, GOLD);
  }

  double stage(double start, double span) {
    return ease((t - start) / span);
  }

  void play(int i) {
    double a = stage(0, .31),
        b = stage(.29, .27),
        d = stage(.63, .36),
        p = 1 - d,
        q = 1 - b,
        u = t * TAU,
        f = sin(PI * b),
        h = 2.2 + .12 * sin(u);
    int s, j, k;
    switch (i) {
      case 0 -> {
        for (j = -4; j <= 4; j++) {
          double l = j * .32 * a, r = 1.74 + .63 * f + 2 * d;
          card(
              sin(l) * r,
              .65 + cos(l) * r + d,
              .15 - .09 * abs(j) + .54 * f,
              -l + d * j,
              TAU * (1 - a),
              1.12,
              j == 0 ? PINK : VIOLET);
          line(0, .4, -.4, sin(l) * r, .65 + cos(l) * r, -.33, .034, GOLD);
        }
        jewel(0, .52, .27, .65, PINK);
        flash(0, 2.4, .8, (t - .44) * 3, 2, PINK);
      }
      case 1 -> {
        card(0, h, -1.15, 0, 3 * (1 - a), 2.92 * a, RED);
        place(.62 * q, h + .84 * q, -.83 + 1.38 * b - d, -.58 * q, .32, p * b);
        sphere(0, 0, 0, .75, .68, 0x805969, INK, 1);
        for (j = -1; j <= 1; j++) {
          sphere(j * .55, .48 - .16 * abs(j), .15, .33, .43, INK, lapis, 1);
          spike(j * .55, .56, .32, j * .76, -.84, 1.04, .187, GOLD, WHITE);
          line(j * .52, .37, .64, j * .83, -1.62 * b, .92, .044, RED);
        }
        back();
        flash(0, 2, .9, (t - .53) * 3, 1.74, ORANGE);
      }
      case 2 -> {
        for (j = 0; j < 7; j++) {
          double l = j * TAU / 7 + u * .41;
          place(1.27 * cos(l), .56 * a, 1.27 * sin(l), 0, -l, 1);
          pose.pose().rotateX((float) (1.21 * b));
          card(0, 0, 0, 0, PI / 2, 1.06, ORANGE);
          back();
        }
        for (j = 0; j < 23; j++) {
          double r = rand(j) * 1.8, l = j * 2.4, v = stage(.19 + .25 * rand(j), .54);
          double y = .37 + sin(v * PI) * (2 + rand(j + 15) * 2.3);
          spike(r * cos(l) * v, y, r * sin(l) * v, 0, .16, 0, .19 * (1 - v), GOLD, RED);
          dot(r * cos(l) * v, y, r * sin(l) * v, .21 * (1 - v), INK);
        }
        wave(t - .24, 3.1, ORANGE);
      }
      case 3 -> {
        double x = 2.62 * sin(u), y = h - 1.13 * cos(u);
        place(x, y, -.55 * cos(u), u * 3, .39 * sin(u), a * .45 + .71);
        for (s = -1; s <= 1; s += 2) {
          card(s * .83, .33, 0, s * .67, 0, 1, ICE);
          spike(s * 1.09, .58, 0, s * 1.76, 1.42, 0, .16, lapis, ICE);
        }
        jewel(0, 0, 0, .72, ICE);
        back();
        for (j = 0; j < 19; j++) {
          double l = u - j * .074;
          line(
              2.62 * sin(l),
              2.2 - 1.13 * cos(l),
              -.55 * cos(l),
              2.62 * sin(l - .074),
              2.2 - 1.13 * cos(l - .074),
              -.55 * cos(l - .074),
              .09 - j * .0045,
              ICE);
        }
        burst((t - .49) * 2, 3, 2, BLUE, ICE);
      }
      case 4 -> {
        for (j = 0; j < 8; j++) {
          double l = j * PI / 4 + u, r = 2.84 - 1.58 * b;
          card(
              r * sin(l),
              2.18 * a + d * 2,
              r * cos(l),
              d * PI,
              l,
              1.04 * p,
              j % 2 == 0 ? PINK : RED);
          for (s = -1; s <= 1; s += 2)
            spike(
                r * sin(l),
                2.18 * a + d * 2,
                r * cos(l),
                0,
                2.18 + s * 2.04,
                0,
                .096 * b,
                GOLD,
                PINK);
        }
        ring(2.18 * a, 2.84 - 1.58 * b, .054 * p, PINK);
        shine(0, 2, .84, 1.84 * f, PINK);
      }
      case 5 -> {
        for (s = -1; s <= 1; s += 2) {
          staff(s * 2.25, .52, 0, 3.33 * a, lapis);
          jewel(s * 2.25, .52 + 3.33 * a, 0, .48, ICE);
        }
        for (j = -3; j <= 3; j++) {
          double x = j * .55, y = 3.63 - .12 * j;
          line(x, .64, 0, x, y * a, 0, .026, ICE);
          card(x, .74 + (y - 1) * stage(.09 + .04 * j, .33), 0, 0, u + j, .44, BLUE);
          if (t > .33 + j * .04 && t < .66 + j * .04)
            arc(x, y - .33, 0, .63, .23, .049, 31 * j + (int) (t * 18));
        }
        rod(-2.25, 4 * a, 0, 2.25, 3.19 * a, 0, .16, GOLD);
        wave(t - .33, 3, ICE);
      }
      case 6 -> {
        card(0, .84, -.5, PI / 2, 0, 1.55 * a, ORANGE);
        place(0, 1.1 + 1.48 * a + 1.84 * d, 0, 0, .34 * sin(u), a);
        for (s = -1; s <= 1; s += 2)
          for (j = 0; j < 8; j++) {
            double l = .42 + .76 * sin(2 * u) + j * .145;
            plume(
                s * .25,
                0,
                0,
                s * (2.88 - .15 * j),
                1.1 - l,
                -.26 * j,
                .24,
                j % 2 == 0 ? RED : ORANGE);
          }
        for (j = -2; j <= 2; j++) spike(0, 0, 0, j * .47, -2, .31, .28, RED, GOLD);
        sphere(0, .16, 0, .38, .66, GOLD, RED, 1);
        spike(0, .58, 0, 0, .32, .84, .21, GOLD, WHITE);
        back();
        motes(ORANGE, .3, 2.6, 4);
        flash(0, 2, .63, (t - .46) * 3, 2, GOLD);
      }
      case 7 -> {
        card(0, 2.41 * a, -.8, 0, 0, 2.32, lapis);
        box(0, 2.68 * a, 0, 1.72, 1.44, .99, 0x53627a);
        for (j = -1; j <= 1; j++) box(.59 * j, 3.49 * a, 0, .38, .47, .93, sand);
        jewel(0, 2.61 * a, .54, .71, BLUE);
        for (s = -1; s <= 1; s += 2) {
          double y = 2.92 * a - 2.13 * b + 1.2 * d;
          rod(.6 * s, 2.93 * a, 0, s * 1.69, y, .48, .59, INK);
          box(1.69 * s, y, .5, 1.05, 1.02, 1.08, lapis);
          for (j = -1; j <= 1; j++) box(1.69 * s + j * .33, y - .12, 1.05, .28, .68, .32, GOLD);
          flash(s * 1.69, .31, 1, (t - .55) * 3, 1.14, ICE);
        }
        wave((t - .54) * 2.3, 3.4, GOLD);
      }
      case 8 -> {
        card(-2 + 2 * a, 1, -1.24, -.45, 0, 1.2, MINT);
        place(
            1.2 * cos(u), 1 + 1.66 * a + .66 * sin(u), -1.3 + 2 * b, -.49 * cos(u), sin(u), a * p);
        for (s = -1; s <= 1; s += 2) {
          for (j = 0; j < 10; j++) {
            double v = j * .1;
            spike(
                0,
                0,
                .68 - v * 2,
                s * (2.45 - 1.72 * v),
                sin(u * 2 + v) * .84 - v * .61,
                -v,
                .23,
                j % 3 == 0 ? ICE : jade,
                MINT);
          }
          spike(.23 * s, 0, .53, s * .47, .33, 1, .099, jade, WHITE);
        }
        sphere(0, 0, 0, .57, .36, MINT, lapis, 1);
        back();
        for (j = 0; j < 14; j++)
          loop(2.7 * sin(j * 4), 4 * ((t + rand(j)) % 1), -.9, .12, .135, 0, ICE, .018);
      }
      case 9 -> {
        for (j = 0; j < 9; j++) {
          double l = j * TAU / 9 + u * .26;
          place(0, 2.34 * a, 0, l, 0, 1);
          card(0, 1.29 * b, .24 * cos(3 * u + j), .16, 1.51 * q, 1.19, PINK);
          spike(0, .49, .13, 0, 1.74, -.61, .24, jade, MINT);
          back();
        }
        sphere(0, 2.34 * a, 0, .61 * p, .64, GOLD, ORANGE, 1);
        burst((t - .56) * 2.3, 2.34, 3.12, PINK, GOLD);
      }
      case 10 -> {
        place(0, 1 + 1.4 * a + d, .21 * sin(u), .13 * cos(u), .41 * sin(u), a);
        for (s = -1; s <= 1; s += 2) {
          for (j = 0; j < 3; j++) {
            rod(.41 * s, .54 - j * .62, 0, s * 1.04, .77 - j * .77, 0, .094, bronze);
            rod(
                s * 1.04,
                .77 - j * .77,
                0,
                s * 1.25,
                .94 - j * 1.02 + .19 * cos(u * 3),
                .31,
                .071,
                GOLD);
          }
          for (j = 0; j < 7; j++)
            plume(
                .43 * s,
                .48,
                -.17,
                s * (.62 + b * (2.34 - .17 * j)),
                1.32 - j * .44,
                .47 * sin(3 * u),
                .205,
                j % 2 == 0 ? jade : lapis);
          sphere(s * .28, 0, .19, .38, .94, MINT, lapis, 1);
        }
        sphere(0, .93, 0, .44, .39, GOLD, bronze, 1);
        jewel(0, 0, .59, .45, GOLD);
        back();
        halo(2.34, 1.71 * b, GOLD, u);
        motes(MINT, 0, 2, 4);
      }
      case 11 -> {
        place(-1.24 + 1.24 * b, 2.09 + .81 * f, 0, .91 * a - 1.56 * b + .65 * d, .34 * sin(u), a);
        staff(0, -2, 0, 3.15, lapis);
        for (j = 0; j < 16; j++) {
          double l = j * .243;
          rod(
              .69 - .69 * cos(l),
              1.15 + .69 * sin(l),
              0,
              .69 - .69 * cos(l + .243),
              1.15 + .69 * sin(l + .243),
              0,
              .216,
              j % 3 == 1 ? lapis : GOLD);
        }
        jewel(1.2, .62, 0, .39, MINT);
        back();
        for (j = 0; j < 6; j++)
          loop(
              .75 * q,
              1.05 + j * .29,
              .08,
              1.52 * p * (1 - .59 * b),
              .18,
              .14 * cos(u),
              MINT,
              .031);
        flash(0, 1.44, .53, (t - .54) * 3, 1.61, MINT);
      }
      case 12 -> {
        place(0, 2.46, 0, 1.35 - 2.72 * b + 1.19 * d, 0, a);
        staff(0, -1.65, 0, 2.03, bronze);
        for (j = -1; j <= 1; j++) {
          double x = 0, y = .38;
          for (k = 1; k <= 9; k++) {
            double l = j * .41 + sin(u - k * .22) * 1.22,
                X = x + .227 * sin(l),
                Y = y + .227 * cos(l);
            rod(x, y, 0, X, Y, 0, .083, GOLD);
            dot(X, Y, 0, .149, k % 2 == 0 ? RED : GOLD);
            x = X;
            y = Y;
          }
          sphere(x, y, 0, .22, .28, GOLD, bronze, 1);
          spike(x, y, 0, x, y + .48, 0, .11, RED, WHITE);
        }
        back();
        burst((t - .49) * 2, 2, 3.4, RED, GOLD);
      }
      case 13 -> {
        place(0, 2.17, 0, 0, TAU * (1 - a) + .32 * sin(u), a * p);
        for (j = 0; j < 22; j++) {
          double l = j * TAU / 22, L = l + TAU / 22;
          rod(
              .73 * cos(l),
              .99 + .92 * sin(l),
              0,
              .73 * cos(L),
              .99 + .92 * sin(L),
              0,
              .226,
              j % 4 == 0 ? jade : GOLD);
        }
        staff(0, -1.88, 0, 1.98, jade);
        box(0, 0, 0, 2.37, .26, .26, GOLD);
        jewel(0, 0, .19, .51, jade);
        back();
        for (s = -1; s <= 1; s += 2)
          line(0, 3.15, 0, 3.34 * s * b, 3.15 - 2.91 * b, 0, .079 * p, MINT);
        flash(0, 3.16, .32, (t - .32) * 2.2, 1.48, MINT);
      }
      case 14 -> {
        staff(0, .23, 0, 3.06 * a, bronze);
        box(0, .23, 0, 1.75, .36, 1, lapis);
        double l = .38 * sin(u * 1.4) * a;
        tile(0, 3.29 * a, 0, 4.62, .17, .21, l, GOLD);
        jewel(0, 3.29 * a, .18, .48, RED);
        for (s = -1; s <= 1; s += 2) {
          double x = s * 2.06 * cos(l), y = 3.29 * a + x * tan(l);
          for (j = -1; j <= 1; j += 2) rod(x, y, 0, x + .68 * j, y - 1.54, 0, .04, GOLD);
          sphere(x, y - 1.54, 0, .74, .17, sand, bronze, 1);
          if (s < 0) sphere(x, y - 1.12, .08, .37, .37, RED, INK, 1);
          else
            for (j = 0; j < 8; j++)
              plume(
                  x + .06 * j,
                  y - 1.48 + .11 * j,
                  0,
                  x + .06 * j - .41,
                  y - .97 + .11 * j,
                  0,
                  .089,
                  WHITE);
          flash(x, y - 1.13, .5, (t - .68) * 4, 1, GOLD);
        }
      }
      case 15 -> {
        for (j = -1; j <= 1; j++) {
          double x = j * 1.88, y = (3.63 - .98 * abs(j)) * stage(.13 * abs(j), .33);
          tube(x, 0, 0, x, y, 0, .62, .32, bronze, sand);
          spike(x, y, 0, x, y + .74, 0, .4, GOLD, WHITE);
          for (k = 1; k <= 5; k++) jewel(x, y * k / 6, .64 - .048 * k, .24, lapis);
          line(x, y + .73, 0, 0, 4.6, 0, .053 * b, ORANGE);
        }
        line(0, 4.6, .71, 0, 4.6 - 4.5 * b, .71, .16 * p, ORANGE);
        wave((t - .55) * 2.3, 3, GOLD);
      }
      case 16 -> {
        place(0, 2 * a, -.35, 0, -.31, a);
        for (j = -3; j <= 3; j++) {
          double w = j == 2 ? 2.12 : j == 3 ? 1.72 : 1.62 + j * .13;
          box(0, j * .52, 0, w, .54, .8, j % 2 == 0 ? lapis : INK);
          for (s = -1; s <= 1; s += 2) box(s * (w * .5 - .067), j * .52, .44, .13, .55, .14, GOLD);
        }
        shine(0, 0, .48, 2.39 * b, VIOLET);
        place(-.84, 0, .52, 0, -1.62 * b * p, 1);
        box(.84, 0, 0, 1.66, 3.64, .24, bronze);
        for (j = -4; j <= 4; j++) box(.84, j * .38, .14, 1.54, .21, .11, j % 2 == 0 ? GOLD : lapis);
        jewel(.84, .47, .27, .8, VIOLET);
        back();
        back();
        motes(VIOLET, 0, 1.47, 4);
      }
      case 17 -> {
        for (s = -1; s <= 1; s += 2) {
          double x = s * (3.18 - 2.12 * b + d);
          for (j = 0; j < 6; j++) {
            box(x, .33 + j * .63, 0, 1.35, .61, 1.38, j % 2 == 0 ? sand : bronze);
            spike(x - s * .61, .33 + j * .63, 0, x - s * 1.02, .33 + j * .63, 0, .21, INK, RED);
            jewel(x, .33 + j * .63, .72, .26, RED);
          }
          box(x, 4, 0, 1.88, .46, 1.81, GOLD);
        }
        flash(0, 1.92, .8, (t - .54) * 3, 2.29, RED);
        wave((t - .55) * 2.2, 3, RED);
      }
      case 18 -> {
        for (j = 0; j < 16; j++) {
          double l = u * 1.72 + j * 1.73, r = (.43 + .115 * j) * a, y = .29 + j * .215 * p;
          for (k = 0; k < 10; k++) {
            double L = l + .132 * k;
            cube(
                r * cos(L),
                y + .09 * k,
                r * sin(L),
                .16 + .012 * j,
                .162,
                .18,
                .31,
                -L,
                GOLD,
                .89,
                0,
                0);
          }
        }
        for (j = 0; j < 6; j++)
          box(
              0,
              .17 + j * .29,
              0,
              (3.5 - j * .49) * b,
              .3,
              (3.5 - j * .49) * b,
              j % 2 == 0 ? sand : bronze);
        motes(sand, .4, 2.57, 4);
      }
      case 19 -> {
        for (int l = 0; l < 14; l++) {
          double xx = (l - 6.5) * .274, hh = 2.81 + .63 * sin(xx + t * TAU);
          tube(xx, .46, 0, xx, hh, 0, .021, .022, sand, WHITE);
          sphere(xx, hh, 0, .191, .164, GOLD, bronze, 1);
          shine(xx, .46 + (hh - .46) * (.5 + .47 * cos(l + t * 9)), 0, .224, ICE);
        }
        box(0, .29, 0, 4, .33, .61, bronze);
        wave((t - .46) * 2, 3, ICE);
      }
      case 20 -> {
        double l = 1.22 * cos(1.84 * u) * p;
        place(0, 4.33, 0, l, 0, a);
        for (j = 0; j < 8; j++) loop(0, -j * .325, 0, .12, .21, j % 2 * .14, GOLD, .039);
        sphere(0, -2.82, 0, .61, .61, lapis, INK, 1);
        for (j = -3; j <= 3; j++)
          spike(0, -2.82, 0, sin(j * .5), -2.82 - cos(j * .5), 0, .19, bronze, RED);
        jewel(0, -2.82, .61, .39, RED);
        back();
        for (j = 0; j < 3; j++) flash(0, 1.42, .67, (t - .137 - .272 * j) * 7, 1.44, RED);
      }
      case 21 -> {
        place(0, h, -.42, u * .31, 0, a);
        for (j = 0; j < 12; j++) {
          place(0, 0, 0, j * TAU / 12, 0, 1);
          tile(0, 1.94, 0, 1.14, .24, .42, 0, GOLD);
          double x = 1.42 * (q + d);
          spike(0, 1.92, .08, x, x * .61, .34, .54, lapis, ICE);
          jewel(0, 1.92, .25, .29, ICE);
          back();
        }
        back();
        line(0, h, 0, 0, h, 1.71, .38 * b * p, ICE);
        flash(0, h, .5, (t - .55) * 3, 2.22, ICE);
      }
      case 22 -> {
        card(0, .89, -.75, 0, u, 1.07, RED);
        for (s = -1; s <= 1; s += 2) {
          place(0, .22, 0, s * (PI * .5 - 1.48 * b + .32 * d), 0, a);
          box(0, 1.41, 0, .28, 2.7, 2.3, bronze);
          for (j = -3; j <= 3; j++) {
            spike(-s * .07, 2.69, .31 * j, -s * .77, 2.63, .31 * j, .19, GOLD, WHITE);
            box(0, .96, .31 * j, .37, .24, .13, INK);
          }
          jewel(0, 1.88, 1.17, .33, RED);
          back();
        }
        tube(0, .24, -1.36, 0, .24, 1.36, .26, .26, INK, GOLD);
        burst((t - .49) * 2.3, 2.62, 2.3, GOLD, RED);
      }
      case 23 -> {
        for (j = 0; j < 10; j++) {
          double l = j * TAU / 10 + u * d,
              x = cos(l) * (1.67 - .85 * b),
              z = sin(l) * (1.67 - .85 * b),
              y = 3.32 * stage(j * .024, .27) * p;
          staff(x, 0, z, y, INK);
          spike(x, y, z, 0, y + .98 * b, 0, .12, VIOLET, PINK);
        }
        ring(.11, 1.67 - .85 * b, .09, GOLD);
        halo(3.3 * p, .87, VIOLET, u);
        arc(0, 4 * p, 0, .1, .39, .086 * b, (int) (t * 27));
      }
      case 24 -> {
        for (s = -1; s <= 1; s += 2) {
          place(2.27 * s, 2.22, 0, s * .19, s * (-1.16 * a), a);
          box(0, 0, 0, 1.99, 3.64, .28, lapis);
          box(0, 0, .18, 1.77, 3.43, .12, ICE);
          for (j = -1; j <= 1; j += 2) jewel(0, j * 1.73, .28, .34, BLUE);
          back();
        }
        for (j = 0; j < 8; j++) {
          double v = stage(.19 + j * .046, .18), x = j % 2 == 0 ? -2 : 2;
          line(x, 4 - j * .48, 0, x * (1 - 2 * v), 4 - (j + v) * .48, 0, .052 * p, ICE);
        }
        burst((t - .61) * 2.7, 2, 2.6, ICE, BLUE);
      }
      case 25 -> {
        place(0, h, 0, PI * a, .45 * sin(u), 1 - .57 * d);
        for (s = -1; s <= 1; s += 2) {
          tube(0, 0, 0, 0, s * 1.63, 0, .08, 1.08, lapis, ICE);
          tube(0, s * 1.63, 0, 0, s * 1.88, 0, 1.25, 1.27, bronze, GOLD);
          for (j = -1; j <= 1; j += 2) staff(s * 1.09, -1.66, j * .57, 3.32, bronze);
          for (j = 0; j < 9; j++)
            if (j < 9 * (s < 0 ? q : b))
              box(0, s * (1.48 - j * .148), 1.04 - j * .097, 1.22 - .128 * j, .134, .13, sand);
        }
        jewel(0, 0, .22, .34, ORANGE);
        back();
        for (j = 0; j < 14; j++) dot(0, 2.93 - 1.55 * ((t * 3 + rand(j)) % 1), .91, .071 * f, GOLD);
        wave((t - .58) * 2.38, 3.4, GOLD);
      }
      case 26 -> {
        for (s = -1; s <= 1; s += 2)
          for (k = -1; k <= 1; k += 2) {
            double v = stage(.08 * (s + k + 2), .27);
            for (j = 0; j < 11; j++) {
              double w = (1 - j * .1 * v),
                  x = s * (.46 + 2.53 * w),
                  y = 2 + k * 1.87 * w - .41 * q * sin(j * .314);
              loop(x, y, .3 * s * k, .24, j % 2 == 0 ? .121 : .053, .64 * s * k, bronze, .061);
            }
            jewel(s * (.46 + 2.53 * (1 - v)), 2 + k * 1.87 * (1 - v), .3 * s * k, .4, VIOLET);
          }
        box(0, 2, .39, 1.23 * b, 1.12 * b, .41, GOLD);
        dot(0, 2, .62, .32 * b, INK);
        burst((t - .64) * 2.76, 2, 3, VIOLET, GOLD);
      }
      case 27 -> {
        for (j = 0; j < 9; j++) {
          double v = ((t * 1.29 + j / 9.) % 1), r = 2.33 * v * a;
          ring(v * .81, r, .11, j % 2 == 0 ? VIOLET : INK);
          double l = u + j * 2.4;
          card(r * cos(l), v * v * 3.45, r * sin(l), l, v * PI, .83 * v, VIOLET);
        }
        sphere(0, .11, 0, 1.56 * a * p, .24, INK, VIOLET, 1);
        flash(0, .61, .41, (t - .62) * 2.62, 2, VIOLET);
      }
      case 28 -> {
        for (s = -1; s <= 1; s += 2) {
          double x = s * 2.74, y = .11;
          for (j = 1; j <= 19; j++) {
            double v = j / 19.,
                X = s * (2.74 - 3.36 * v * b + .41 * sin(u + v * 8)),
                Y = .11 + 3.92 * v * a * p;
            tube(x, y, .51 * s, X, Y, .51 * s, .14, .129, jade, INK);
            spike(
                x,
                y,
                .51 * s,
                x + s * (j % 2 == 0 ? -.58 : .58),
                y + .47,
                .66 * s,
                .12,
                jade,
                PINK);
            x = X;
            y = Y;
          }
          for (j = 0; j < 6; j++)
            plume(
                x,
                y,
                .51 * s,
                x + .59 * cos(j * 1.047),
                y + .59 * sin(j * 1.047),
                .66 * s,
                .18,
                PINK);
        }
        motes(PINK, 0, 2, 4);
      }
      case 29 -> {
        for (j = -3; j <= 3; j++) {
          double v = stage(.21 + .035 * abs(j), .31), x = j * (.86 - .61 * v), y = 4.93 - 4.66 * v;
          place(x, y, -.09 * j, -j * .14, 0, a * p);
          rod(0, 0, 0, 0, 1.95, 0, .077, bronze);
          spike(0, .47, 0, 0, -.27, 0, .24, GOLD, RED);
          for (s = -1; s <= 1; s += 2) plume(0, 1.42, 0, s * .27, 2.06, 0, .105, RED);
          back();
          flash(x, .18, 0, (t - .52 - .035 * abs(j)) * 4, 1.01, ORANGE);
        }
        wave((t - .58) * 2.3, 3.15, ORANGE);
      }
      case 30 -> {
        for (j = -2; j <= 2; j++)
          card(j * .68 * q, 3.61 - 1.37 * b, -.19 * j, j * .38, u, .78 * a * q, RED);
        place(0, .38 + .67 * a + f, 0, 0, .47 * cos(u), a);
        box(0, 0, 0, 2.91, 1.31, 1.76, bronze);
        for (s = -1; s <= 1; s += 2) box(1.17 * s, 0, 0, .19, 1.42, 1.83, GOLD);
        jewel(0, 0, .92, .57, RED);
        for (j = -3; j <= 3; j++) spike(.37 * j, .64, .73, .37 * j, 1.04, .77, .17, WHITE, sand);
        place(0, .68, -.85, 0, 0, 1);
        pose.pose().rotateX((float) (-1.25 * (a - b + .35 * d)));
        box(0, .54, .85, 2.93, .81, 1.79, bronze);
        for (j = -3; j <= 3; j++) spike(.37 * j, .14, 1.52, .37 * j, -.35, 1.47, .19, WHITE, sand);
        for (s = -1; s <= 1; s += 2) tile(.63 * s, .54, 1.77, .63, .16, .09, s * .38, RED);
        back();
        back();
        burst((t - .51) * 2.2, 1.94, 2.4, RED, GOLD);
      }
      case 31 -> {
        place(4.21 * (t - .5), .44 + 2.32 * sin(t * PI), 0, .78 * cos(t * PI), -.21, a * p);
        sphere(.31, 0, 0, 1.17, .79, ICE, lapis, 1);
        tube(-.42, 0, 0, -1.8, .23 * cos(2 * u), 0, .69, .14, BLUE, lapis);
        for (s = -1; s <= 1; s += 2) {
          plume(-1.77, .23 * cos(2 * u), 0, -2.54, s * .67 + .24 * cos(2 * u), 0, .29, ICE);
          plume(0, 0, s * .66, -.69, -.74, s * 1.33, .26, lapis);
        }
        dot(.92, .11, .65, .21, GOLD);
        for (j = -4; j <= 4; j++)
          spike(.34, .68, 0, .34 + j * .29, 1.23 + f * (1.04 - .12 * abs(j)), 0, .081, ICE, WHITE);
        back();
        wave((t - .68) * 3.12, 3.42, ICE);
      }
      case 32 -> {
        for (int l = 0; l < 11; l++) {
          double ang = l * TAU / 11 + t * 3;
          for (int idx = 0; idx < 18; idx++) {
            double progress = (idx + t * 18) % 18 / 18.;
            sphere(
                2 * progress * cos(ang),
                .32 + 12 * progress * (1 - progress),
                2 * d * sin(ang),
                .135,
                .172,
                lapis,
                INK,
                1);
          }
        }
        ring(.23, 2.11, .15, GOLD);
        glow(0, .35, 0, 1.62, VIOLET, .51);
      }
      case 33 -> {
        place(0, 2.19 * a + d, 0, .17 * sin(u), .28 * sin(u), a);
        for (s = -1; s <= 1; s += 2) {
          place(s * .21, 0, 0, 0, s * .98 * cos(3 * u), 1);
          for (j = -1; j <= 1; j += 2) {
            double x = s * (1.48 + .34 * j), y = j * .77;
            sphere(x, y, 0, abs(x) * .77, .81, VIOLET, INK, 1);
            loop(x, y, abs(x) * .79, .54, .41, s * j * .24, GOLD, .068);
            jewel(x, y, abs(x) * .8, .33, PINK);
          }
          back();
          rod(0, .67, 0, s * .57, 1.48, 0, .046, GOLD);
        }
        sphere(0, 0, 0, .33, 1.1, GOLD, INK, 1);
        back();
        motes(PINK, .11, 2.77, 3.77);
        flash(0, h, 1.21, (t - .53) * 2.31, 1.62, VIOLET);
      }
      case 34 -> {
        for (j = 0; j < 17; j++) {
          double l = u * 1.34 - .29 * j,
              x = 2.26 * sin(l),
              y = 2.17 + 1.46 * sin(2 * l),
              z = .65 * cos(l);
          place(x, y, z, atan2(2.92 * cos(2 * l), 2.26 * cos(l)), 0, (1 - .026 * j) * a);
          sphere(0, 0, 0, .46, .38, j % 2 == 0 ? RED : bronze, INK, 1);
          for (s = -1; s <= 1; s += 2) {
            spike(
                0,
                0,
                0,
                (j == 0 ? .94 : -.44),
                s * (.63 + .18 * cos(3 * u + j)),
                0,
                .131,
                GOLD,
                WHITE);
          }
          if (j == 0) jewel(0, 0, .39, .31, RED);
          back();
        }
        burst((t - .37) * 1.72, 2.14, 3.16, RED, ORANGE);
      }
      case 35 -> {
        place(0, h + .37 * f, -1.78 + 2.28 * b, 0, .63 * q, a * p);
        for (j = 0; j < 19; j++) {
          double l = j * TAU / 19;
          plume(
              .69 * cos(l),
              .69 * sin(l),
              0,
              2 * cos(l + f * .57),
              2 * sin(l + f * .57),
              -.41,
              .41,
              j % 2 == 0 ? ORANGE : bronze);
        }
        sphere(0, 0, 0, 1.04, 1.08, sand, bronze, 1);
        for (s = -1; s <= 1; s += 2) {
          tile(.46 * s, .31, .91, .44, .16, .19, s * .29, INK);
          sphere(.31 * s, -.22, .98, .37, .31, WHITE, sand, 1);
          spike(.4 * s, -.33, 1.1, .43 * s, -1.12, 1.21, .16, WHITE, sand);
        }
        dot(0, -.046, 1.23, .32, INK);
        back();
        for (j = 0; j < 4; j++) {
          double v = stage(.41 + j * .057, .33);
          loop(0, 1.84, 1.22, 2.66 * v, 1.47 * v, 0, GOLD, .096 * (1 - v));
        }
      }
      case 36 -> {
        for (s = -1; s <= 1; s += 2) {
          staff(s * 1.94, 0, 0, 3.41 * a, lapis);
          sphere(s * 1.94, 3.42 * a, 0, .47, .48, GOLD, bronze, 1);
          for (j = 0; j < 5; j++)
            box(
                s * (1.94 - .39 * j),
                (3.66 + .171 * j) * a,
                0,
                .49,
                .48,
                .83,
                j % 2 == 0 ? lapis : GOLD);
          place(1.94 * s, 1.72 * a, 0, 0, s * 1.44 * b * p, 1);
          box(-s * .96, 0, 0, 1.91, 3.34 * a, .25, INK);
          for (j = 0; j < 6; j++)
            tile(-s * .96, (j - 2.5) * .53 * a, .16, 1.93, .098, .08, .16 * s, GOLD);
          jewel(-s * 1.58, 0, .28, .46, VIOLET);
          back();
        }
        halo(2, 1.43 * b, VIOLET, u);
        flash(0, 2, .3, (t - .43) * 2, 2.39, VIOLET);
      }
      case 37 -> {
        place(-.54 + .54 * b, 1.21 * a, 0, 0, .26, a);
        for (s = -1; s <= 1; s += 2) {
          box(1.19 * s, -.54, 0, .68, 1.22, 1.55, INK);
          for (j = -2; j <= 2; j++) box(1.19 * s, -.54, .33 * j, .77, .41, .14, GOLD);
        }
        box(0, 0, 0, 2.81, .83, 1.47, bronze);
        sphere(0, .63, -.04, .96, .79, RED, INK, 1);
        tube(0, .69, -.04, 0, 1.52 - .61 * f, 1.34 - f, .43, .58, INK, GOLD);
        tube(0, 1.52 - .61 * f, 1.34 - f, 0, 1.59 - .61 * f, 1.45 - f, .4, .41, INK, INK);
        back();
        sphere(0, 2.78 + 1.41 * f - 2.49 * b, 1.24, .63 * b, .63 * b, GOLD, RED, p);
        wave((t - .55) * 2.27, 3.45, ORANGE);
      }
      case 38 -> {
        place(-1.78 + 3.71 * t, 1.35, 0, 0, -.28, a);
        sphere(0, -.81, 0, 1.79, .43, MINT, jade, 1);
        sphere(0, .24, 0, 1.18, 1.21, bronze, lapis, 1);
        for (j = 0; j < 38; j++) {
          double l = j * .37 + u, r = j * .031;
          rod(
              r * cos(l),
              .24 + r * sin(l),
              1.23 - .43 * r,
              (r + .031) * cos(l + .37),
              .24 + (r + .031) * sin(l + .37),
              1.22 - .43 * r,
              .082,
              GOLD);
        }
        for (s = -1; s <= 1; s += 2) {
          double x = 1.53 + .54 * f;
          rod(1.38, -.8, s * .29, x, .72, s * .48, .16, jade);
          sphere(x, .72, s * .48, .24, .24, WHITE, jade, 1);
          line(x, .72, s * .48, x + 1.62 * b, -.84, s * .48, .067 * p, MINT);
        }
        back();
        motes(MINT, .1, 2.2, 1.3);
      }
      case 39 -> {
        double y = 4.19 - .72 * f;
        tile(0, y, 0, 4.37, .18, .32, .22 * sin(u), bronze);
        for (j = -1; j <= 1; j++) {
          double x = 1.76 * j, Y = 1.94 + .84 * j * sin(u) + .48 * cos(u * 2) - .77 * f;
          line(x, y + .37 * j * sin(u), 0, x, Y, 0, .026, GOLD);
          if (j == 0) {
            box(0, Y, 0, 1.1, 1.27, .61, lapis);
            jewel(0, Y, .34, .51, RED);
            sphere(0, Y + .86, 0, .42, .41, GOLD, bronze, 1);
          } else {
            rod(j * .49, 1.96, 0, j * 1.25, 1.55, 0, .24, bronze);
            rod(j * 1.25, 1.55, 0, x, Y, 0, .18, GOLD);
            box(x, Y, 0, .63, .61, .77, RED);
            card(x, Y - .76, .24, j * .25, 0, .8, RED);
          }
        }
        burst((t - .51) * 2, 1.08, 2.64, GOLD, RED);
      }
      case 40 -> {
        place(0, h, 0, .17 * sin(u), .33 * cos(u), a);
        staff(0, -1.32, 0, 2.64, bronze);
        for (s = -1; s <= 1; s += 2) {
          place(0, 0, 0, 0, -s * 1.41 * (1 - a + d), 1);
          box(s * 1.17, 0, 0, 2.31, 2.94, .24, lapis);
          box(s * 1.11, 0, .16, 2.14, 2.71, .19, sand);
          for (j = -4; j <= 4; j++)
            box(s * 1.09, j * .26, .27, .94 + rand(j) * .71, .068, .03, j == 3 ? RED : bronze);
          back();
        }
        back();
        for (j = -2; j <= 2; j++)
          card(j * .87 * b, h + 1.33 * b - .14 * j * j, .42 + b, -j * .32, u, .67 * b * p, MINT);
        flash(0, h, .47, (t - .38) * 2.37, 1.49, GOLD);
      }
      case 41 -> {
        double x = 4.6 * t - 2.3, y = h + sin(3 * u);
        rod(x, y, 0, x + .81, y + 1.93, 0, .064, GOLD);
        for (j = 1; j <= 12; j++) {
          double w = j / 12.;
          for (s = -1; s <= 1; s += 2)
            plume(
                x + .81 * w,
                y + 1.93 * w,
                0,
                x + .81 * w + s * .31,
                y + 1.93 * w + .41,
                0,
                .102,
                ICE);
        }
        for (j = 0; j < 48 * t; j++) {
          double v = j / 48.;
          line(
              4.6 * v - 2.3,
              2.2 + sin(3 * TAU * v),
              0,
              4.6 * v - 2.204,
              2.2 + sin(3 * TAU * (v + 1. / 48)),
              0,
              .056,
              ICE);
        }
        burst((t - .59) * 2.4, 2, 2.36, ICE, GOLD);
      }
      case 42 -> {
        place(0, 3.34 - 2.96 * b + 2 * d, 0, .36 * q, .57 * sin(u), a);
        tube(0, 0, 0, 0, .52, 0, 1.41, 1.39, GOLD, bronze);
        tube(0, .52, 0, 0, 1.52, 0, .79, .32, bronze, RED);
        sphere(0, 1.61, 0, .54, .54, RED, INK, 1);
        jewel(0, 1.62, .49, .37, GOLD);
        back();
        for (j = 0; j < 8; j++) {
          double l = j * PI / 4;
          cube(1.17 * cos(l), .14, 1.17 * sin(l), .74 * b, .21, .29, 0, -l + PI * .5, RED, 1, 0, 0);
        }
        wave((t - .53) * 2.25, 3.37, RED);
      }
      case 43 -> {
        sphere(0, h, 0, .76 * a * p, .77 * a * p, GOLD, ORANGE, 1);
        for (j = 0; j < 4; j++) {
          double l = u * (j + 1) * .51, r = (1.38 + j * .32) * a * (1 - .82 * b + d);
          place(0, h, 0, j * .79 + u * .18, 0, 1);
          loop(0, 0, 0, r, .37 * r, 0, GOLD, .037);
          sphere(
              r * cos(l),
              .37 * r * sin(l),
              .71 * sin(l),
              .34,
              .34,
              j % 2 == 0 ? MINT : PINK,
              lapis,
              1);
          back();
        }
        flash(0, h, .79, (t - .49) * 2.12, 2.56, GOLD);
      }
      case 44 -> {
        for (s = -1; s <= 1; s += 2) {
          double x = s * (2.28 * q), y = h + 1.23 * s * sin(u) * q;
          card(x, y, 0, s * u, 0, 1.68 * a * (1 - b), s < 0 ? ICE : RED);
          for (j = 0; j < 9; j++) {
            double l = u * 2 + j * .25;
            dot(x + .76 * cos(l), y + sin(l), .37, .17 * q, s < 0 ? ICE : RED);
          }
        }
        place(0, h, 0, 0, PI * q, b * p);
        card(0, 0, 0, 0, 0, 2.39, VIOLET);
        for (s = -1; s <= 1; s += 2)
          for (j = 0; j < 4; j++)
            plume(
                1.17 * s,
                .51 - j * .27,
                0,
                (2.87 - j * .29) * s,
                1.64 - j * .62,
                0,
                .29,
                j % 2 == 0 ? ICE : RED);
        back();
        burst((t - .55) * 2.24, 2, 3, PINK, ICE);
      }
      case 45 -> {
        for (j = 0; j < 6; j++) {
          double l = u * .51 + j * PI / 3;
          card(2.21 * cos(l), 2.22 + 1.69 * sin(l), -.81, l, 0, .61 * a, ICE);
        }
        box(0, 2.12, -1.27, 2.88, 3.54, .49, bronze);
        sphere(0, 2.62, -1, .61, .61, INK, INK, 1);
        box(0, 1.79, -.96, .61, 1.45, .21, INK);
        place(0, h, 1.43 - 2.19 * a, PI / 2 * b, 0, 1);
        tube(0, 0, -.78, 0, 0, 1, .145, .136, GOLD, bronze);
        for (j = 0; j < 3; j++) box(0, -.31, -.72 + j * .24, .22, .63 - j * .096, .12, GOLD);
        loop(0, 0, 1, .68, .68, 0, GOLD, .147);
        jewel(0, .67, 1, .38, MINT);
        back();
        for (j = 0; j < 8; j++)
          line(0, h, -.84, 3 * d * cos(j * .785), h + 3 * d * sin(j * .785), -.81, .089 * p, MINT);
        flash(0, h, .49, (t - .56) * 2.32, 2.36, MINT);
      }
      case 46 -> {
        place(0, h, 0, -.19 * sin(u), .26 * cos(u), 1);
        double w = 2.46 * a * p;
        box(0, 0, 0, w * 2, 2.49, .084, sand);
        for (s = -1; s <= 1; s += 2) staff(w * s, -1.51, 0, 3.02, bronze);
        for (j = -3; j <= 3; j++) {
          double x = j * w * .257;
          for (k = -1; k <= 1; k++)
            tile(x, k * .68, .066, .33 * a * p, .32 * a * p, .05, j * k * .78, bronze);
          spike(x, 0, .09, x, .89 * sin(j * 2 + u), 1.41 * b, .23 * b * p, RED, GOLD);
        }
        back();
        burst((t - .57) * 2.25, 2.3, 2.74, RED, sand);
      }
      case 47 -> {
        double y = 2.73 * a;
        sphere(0, y, -.47, 1.46, 1.46, GOLD, ORANGE, 1);
        sphere(-3.91 + 3.91 * b + 3.91 * d, y, .29, 1.31, 1.31, INK, lapis, 1);
        for (j = 0; j < 22; j++) {
          double l = j * TAU / 22 + u * .38, r = 1.84 + .54 * b * (j % 2 + 1);
          spike(
              1.34 * cos(l),
              y + 1.34 * sin(l),
              -.46,
              r * cos(l),
              y + r * sin(l),
              -.48,
              .15,
              ORANGE,
              WHITE);
        }
        line(0, y, .48, 0, 0, .53, .18 * b * p, VIOLET);
        wave((t - .54) * 2.31, 3.29, VIOLET);
      }
      case 48 -> {
        for (j = 0; j < 5; j++) {
          double v = stage(.057 * j, .48), x = (j - 2) * 1.17 + 1.19 * (1 - v), y = 5.34 - 4.87 * v;
          place(x, y, .49 * cos(j), -.31, u + j, 1 - .85 * d);
          jewel(0, 0, 0, .61, ICE);
          for (k = -1; k <= 1; k++)
            spike(.17 * k, 0, 0, .12 * k, 2.61 - .61 * abs(k), 0, .17, BLUE, WHITE);
          back();
          flash(x, .33, .47, (t - .48 - .057 * j) * 3.48, 1.4, ICE);
        }
      }
      case 49 -> {
        place(0, .71 + 1.14 * a + .87 * d, 0, 0, u * .76, a);
        for (j = 0; j < 10; j++) {
          double l = j * TAU / 10, r = 1.37 + .69 * q;
          place(r * cos(l), 0, r * sin(l), 0, PI / 2 - l, 1);
          card(0, .59, 0, 0, 0, 1.02, j % 2 == 0 ? GOLD : RED);
          spike(0, 1.31, 0, 0, 1.92 + .51 * (j % 2), .29, .28, GOLD, WHITE);
          jewel(0, .15, .16, .37, RED);
          back();
        }
        ring(.11, 1.37 + .69 * q, .115, GOLD);
        back();
        for (j = 0; j < 3; j++) wave((t - .42 - j * .094) * 2.31, 3.46, GOLD);
        flash(0, 2.34, 1.46, (t - .57) * 2.63, 2.48, GOLD);
      }
    }
  }
}
