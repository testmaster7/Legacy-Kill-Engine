package dev.testmaster7.kill;

import static java.lang.Math.*;

final class Veil extends Cinema {
  private final org.joml.Matrix4f saved = new org.joml.Matrix4f();
  private static final int K = 0x100b24,
      T = 0x243058,
      A = 0xf5c769,
      B = 0x982043,
      R = 0xff2253,
      J = 0x08a19b,
      L = 0xbea0ff,
      W = 0xffeed1;

  private void at(double x, double y, double z, double roll, double yaw) {
    var m = pose.pose();
    saved.set(m);
    m.translate((float) x, (float) y, (float) z).rotateY((float) yaw).rotateZ((float) roll);
  }

  private void end() {
    pose.pose().set(saved);
  }

  private double step(double a, double b) {
    return ease((t - a) / (b - a));
  }

  private void jewel(double x, double y, double z, double r, int c) {
    spike(x, y, z, x, y + r * 1.65, z, r, K, c);
    spike(x, y, z, x, y - r * 1.65, z, r, c, W);
    shine(x, y, z + r, r * 1.7, c);
  }

  private void charm(double x, double y, double z, double r, int c) {
    box(x, y, z, .45 * r, r, .027, W);
    box(x, y + .35 * r, z + .018, .4 * r, .115 * r, .02, c);
    for (int j = -1; j <= 1; j++)
      box(x, y + j * .145 * r, z + .02, (2 + cos(4 * j)) * .1 * r, .045 * r, .02, K);
    box(x, y, z + .024, .044 * r, .55 * r, .02, c);
  }

  private void rim(double r, double y, int c) {
    tube(0, y - .07, 0, 0, y + .07, 0, r, r, c, c);
  }

  private void hit(double when, double y, int c) {
    flash(0, y, .89, (t - when) * 3.7, 2.2, c);
    wave((t - when) * 2.3, 2.65, c);
  }

  void play(int i) {
    double q = t * TAU,
        g = step(0, .31),
        f = step(.67, .98),
        u = step(.34, .59),
        p = sin(PI * t),
        h = 2 + .16 * sin(2 * q);
    switch (i) {
      case 0 -> {
        for (int j = 0; j < 4; j++) {
          double y = (3.9 - j * .57) * step(.06 * j, .27 + .06 * j) * (1 - .85 * f),
              x = 1.68 - j * .25;
          at(0, y, .36 - j * .8, 0, 0);
          for (int s = -1; s <= 1; s += 2) {
            box(s * x, -y / 2, 0, .21, y, .23, B);
            box(s * x, -.25, 0, .27, .21, .29, A);
            rod(s * x, 0, 0, s * (x + .7), .19, 0, .22, K);
          }
          box(0, 0, 0, x * 2, .23, .31, K);
          box(0, -.56, 0, 2 * x + .91, .15, .19, RED);
          charm(0, -.41, .19, .78, B);
          end();
        }
        for (int j = -4; j <= 4; j++)
          line(j * .26, .09, -2, j * .26, 3.2 * u * (1 - f), 1.3, .034 * p, R);
        hit(.54, 1.6, R);
      }
      case 1 -> {
        at(0, 4 - 1.31 * g + .34 * f, 0, .34 * sin(q * 2) * p, 0);
        loop(0, 1, 0, .25, .32, 0, A, .08);
        for (int j = 0; j < 10; j++) {
          double r = .57 + .007 * j * j;
          tube(0, .87 - j * .2, 0, 0, .67 - j * .2, 0, r, r + .014 * j, j % 4 == 0 ? A : J, T);
        }
        rim(1.27, -1.14, A);
        for (int j = -3; j <= 3; j++) jewel(j * .31, -.61, sqrt(1.15 - j * j * .096), .1, A);
        end();
        for (int j = 0; j < 4; j++) wave((t - .25 - j * .13) * 2.8, 3, A);
        burst((t - .49) * 2, 1, 2.6, ICE, A);
      }
      case 2 -> {
        double y = 4.53 - 3.12 * u + 1.14 * f;
        for (int j = -4; j <= 4; j++) {
          double x = j * .47 * g;
          at(x, y + .12 * j * j, .51 * cos(j), -.22 * j, .21 * cos(j + q));
          rod(0, 0, 0, 0, 1.5, 0, .085, K);
          loop(0, 1.56, 0, .19, .19, 0, A, .044);
          spike(0, .37, 0, 0, -1.32, 0, .27, T, ICE);
          line(0, .31, .24, 0, -1.31, 0, .018, ICE);
          end();
        }
        hit(.56, .4, ICE);
      }
      case 3 -> {
        for (int s = -1; s <= 1; s += 2) {
          at(0, 2, .22 * s, s * (1.28 - .99 * u + .64 * f), 0);
          loop(-1.39, 0, 0, .64, .38, 0, B, .119);
          rod(-.86, 0, 0, 0, 0, 0, .18, A);
          spike(0, 0, 0, 3.22, -.35 * s, 0, .29, K, L);
          line(0, -.23 * s, .24, 3.22, -.35 * s, 0, .031, PINK);
          end();
        }
        jewel(0, 2, .49, .23, PINK);
        for (int j = -5; j <= 5; j++) {
          double x = j * .51;
          line(x, 4.6, -.56, x + .27 * sin(j + q), .2 + 4 * f, -.36, .017, L);
        }
        hit(.56, 2, PINK);
      }
      case 4 -> {
        tube(0, .21, 0, 0, 3.83, 0, .062, .062, A, W);
        for (int j = 0; j < 28; j++) {
          double ang = q + j * TAU / 28, ang2 = ang + TAU / 28, rad = 2.41 * g * (1 - .71 * f);
          v(0, 3.83, 0, A, 1);
          v(rad * cos(ang), 2.49, rad * sin(ang), j % 2 == 0 ? R : B, 1);
          v(rad * cos(ang2), 2.49, rad * sin(ang2), B, 1);
          v(0, 3.83, 0, A, 1);
          tube(0, 3.83, 0, rad * cos(ang), 2.49, rad * sin(ang), .026, .031, W, A);
          if (j % 2 == 0) charm(rad * cos(ang), 2.09, rad * sin(ang), .61, R);
        }
        hit(.61, 1, A);
      }
      case 5 -> {
        for (int s = -1; s <= 1; s += 2) {
          at(s * (2.9 - 2.34 * u + f), .8 + g + .45 * f, -.1, -s * (.51 - .39 * u), 0);
          box(0, 0, 0, 1.16, 1.48, .51, T);
          for (int j = -2; j <= 1; j++) {
            double x = .31 * j + .15, y = 2.19 - .16 * j * j;
            tube(x, .64, 0, x, y, 0, .17, .125, K, L);
            spike(x, y, 0, x - .32 * s * u, y + .49, .13, .133, L, W);
          }
          spike(-s * .5, .37, 0, -s * 1.23, 1.06, .22, .29, T, L);
          loop(0, 0, .3, .4, .4, q, VIOLET, .042);
          jewel(0, 0, .36, .25, L);
          end();
        }
        hit(.56, 2, L);
      }
      case 6 -> {
        double y = 3.5 * g - 2.27 * f;
        at(0, y, 0, .13 * sin(q), q);
        rod(0, -2.32, 0, 0, .23, 0, .12, K);
        for (int j = 0; j < 20; j++) {
          double a = j * PI / 10, x = 2.29 * u * cos(a), z = 2.29 * u * sin(a);
          rod(0, 0, 0, x, -.81, z, .055, A);
          spike(x, -.81, z, 0, 0, 0, .36 * u, j % 2 == 0 ? B : R, K);
          if (j % 2 == 0) charm(x, -1.22, z, .73, B);
        }
        end();
        for (int j = 0; j < N; j++) {
          double x = rand(j) * 5 - 2.5, Y = 4.72 * ((rand(j + 1) + 3 * t) % 1);
          line(x, Y, cos(j), x - .09, Y + .54, cos(j), .016, RED);
        }
        hit(.71, 1, R);
      }
      case 7 -> {
        for (int j = 0; j < 12; j++) {
          double a = j * PI / 6 + q, r = 2.2 - 1.94 * u + 2 * f, y = .26 + j * .32;
          at(r * cos(a), y, r * .67 * sin(a), a * 2, -a);
          charm(0, 0, 0, 1.1, B);
          end();
          line(
              r * cos(a),
              y,
              r * .67 * sin(a),
              r * cos(a + PI / 6),
              y + .32,
              r * .67 * sin(a + PI / 6),
              .022,
              A);
        }
        spike(0, .12, 0, 0, 4 * g, 0, .76 * u, K, R);
        hit(.57, 2, A);
      }
      case 8 -> {
        double y = .52 + 3.08 * (1 - u) + .37 * sin(5 * q) * f;
        at(0, y, 0, 0, 1.57 * g);
        box(0, 0, 0, 2.09, .67, 2.09, B);
        box(0, .38, 0, 2.22, .14, 2.22, A);
        tube(0, .44, 0, 0, 1.56, 0, .47, .75, K, B);
        rim(.85, 1.5, A);
        for (int j = -2; j <= 2; j++) box(j * .32, 0, 1.06, .14, .21 + .2 * abs(cos(j)), .04, W);
        end();
        for (int j = 0; j < 6; j++) ring(.12, .29 * j * u, .04, R);
        hit(.58, .31, R);
      }
      case 9 -> {
        for (int j = -5; j <= 5; j++) {
          double x = j * .5,
              y = .5 + step(.039 * abs(j), .3 + .039 * abs(j)) * (3.39 - .55 * cos(j * 2)),
              z = .13 * j * j - 1.53;
          tube(x, 0, z, x, y, z, .17, .13, T, J);
          for (double k = .58; k < y; k += .68) {
            box(x, k, z, .35, .073, .35, A);
            spike(x, k, z, x + .66 * cos(j + k + q), k + .45, z + .18, .112, J, MINT);
          }
          spike(x, y, z, x - .51 * x * u, y + .65, z, .19, T, MINT);
        }
        for (int s = -1; s <= 1; s += 2)
          line(-2.53 * s, 3.52, .81, (-2.53 + 5.06 * u) * s, 3.52 - 3 * u, .8, .06 * p, MINT);
        burst((t - .5) * 2, 2.2, 3, MINT, A);
      }
      case 10 -> {
        for (int j = 0; j < 7; j++) {
          double a = j * .98 + q, r = (1 - u) * 2.53 + f * 2.4;
          at(r * cos(a), h + r * .66 * sin(a), .18 * j - .61, a + 3 * q, 0);
          loop(0, 0, 0, .25, .25, 0, A, .051);
          for (int k = -1; k <= 1; k += 2) {
            spike(.2 * k, 0, 0, .89 * k, .24 * k, 0, .21, K, ICE);
            spike(0, .2 * k, 0, -.24 * k, .89 * k, 0, .21, T, ICE);
          }
          end();
        }
        hit(.55, 2, ICE);
      }
      case 11 -> {
        for (int j = 0; j < 9; j++) {
          double a = j * 2.4 + q,
              y = 4.2 - 3.7 * step(.03 * j, .4 + .04 * j),
              x = 2.5 * cos(a) * (1 - u) + f * cos(j),
              z = sin(a);
          at(x, y, z, .39 * sin(a), 0);
          spike(0, 0, 0, 0, -.71, 0, .14, T, K);
          spike(0, 0, 0, 0, .45, 0, .19, K, B);
          for (int s = -1; s <= 1; s += 2)
            for (int k = 1; k <= 4; k++)
              spike(
                  0,
                  .2,
                  0,
                  s * (1.41 - .15 * k),
                  .83 - .23 * k + .44 * sin(5 * q + j),
                  -.25,
                  .14,
                  K,
                  VIOLET);
          end();
        }
        burst((t - .6) * 2.5, .3, 3, K, L);
      }
      case 12 -> {
        for (int s = -1; s <= 1; s += 2) {
          at(s * (3.41 - 3.17 * u + 2 * f), 2, 0, s * .42, 0);
          for (int j = -1; j <= 1; j++) {
            double y = .47 * j;
            tube(s * .82, y, -.23, 0, y, 0, .22, .15, K, T);
            spike(0, y, 0, -1.84 * s, y - .59, .31, .156, T, L);
            line(0, y, .14, -1.84 * s, y - .59, .31, .022, VIOLET);
          }
          end();
        }
        for (int j = -3; j <= 3; j++)
          loop(0, h, -.69, 2 * g, 1.84 - .17 * abs(j), j * .41, L, .014);
        hit(.51, 1.66, VIOLET);
      }
      case 13 -> {
        for (int j = 0; j < 6; j++) {
          double a = j * PI / 3 + .3 * q, x = 2.1 * cos(a), z = 1.24 * sin(a);
          for (int k = 0; k < 12; k++) {
            double d = k / 12., e = d * u, y = 4 * d * g * (1 - .62 * f);
            loop(
                x * (1 - e),
                y,
                z * (1 - e),
                k % 2 == 0 ? .07 : .17,
                .23,
                .53 * cos(a),
                k % 3 == 0 ? A : T,
                .044);
          }
          jewel(x * (1 - u), 3.95 * g * (1 - .62 * f), z * (1 - u), .21, R);
        }
        ring(.13, 2.1 * g, .085, B);
        hit(.59, 3.38, R);
      }
      case 14 -> {
        for (int j = 0; j < 17; j++) {
          double a = j * .36 - q * 1.53,
              y = .39 + (3.11 - .15 * j) * g + .32 * sin(a),
              x = (2 - .092 * j) * sin(a),
              z = cos(a);
          at(x, y, z, .35 * sin(a), a);
          spike(0, 0, 0, .8, 0, 0, .18, K, J);
          for (int s = -1; s <= 1; s += 2) {
            spike(0, 0, 0, .55 * s, .33 + .35 * sin(6 * q + j), -.21, .21, T, MINT);
            spike(0, 0, 0, .39 * s, -.38, -.18, .12, J, MINT);
          }
          end();
        }
        motes(MINT, .14, 2.41, 4);
        hit(.52, 1.92, MINT);
      }
      case 15 -> {
        for (int j = 0; j < 7; j++) {
          double a = j * .9 + q * .2,
              r = 2.08 * g * (1 - .62 * f),
              x = r * cos(a),
              z = .67 * r * sin(a),
              y = 2.9 + .45 * sin(j + q);
          tube(x, .06, z, x, y, z, .24, .13, K, T);
          spike(x, y, z, x * .57, y + .68, z, .23, T, B);
          for (int k = -1; k <= 1; k += 2) spike(x, y - .3, z, x + k * .38, y + .44, z, .13, B, R);
          line(x, y, z, x * (1 - u), y * (1 - .93 * u), z * (1 - u), .048 * p, R);
          charm(x, y - .66, z + .24, .63, B);
        }
        hit(.6, .27, R);
      }
      case 16 -> {
        double a = 2.7 * g + 2.4 * u + .9 * f;
        at(0, h, 0, a, .27 * sin(q));
        rod(0, -2, 0, 0, 1.66, 0, .131, K);
        for (int j = 0; j < 12; j++) {
          double b = j * .18, x = 2.12 * sin(b), y = -.35 + 2 * cos(b);
          tube(
              x,
              y,
              0,
              2.12 * sin(b + .18),
              -.35 + 2 * cos(b + .18),
              0,
              .23 - .017 * j,
              .215 - .017 * j,
              T,
              L);
          shine(x, y, .19, .14, L);
        }
        jewel(0, 1.67, .27, .24, PINK);
        end();
        for (int j = 0; j < 4; j++)
          loop(0, h, -.57, 2.13, .22 + j * .28, a - j * .12, VIOLET, .017);
        hit(.47, 2, PINK);
      }
      case 17 -> {
        for (int s = -1; s <= 1; s += 2) {
          double x = s * (2.71 - 1.6 * g + .71 * f);
          at(x, h, -.5, s * .31, 0);
          box(0, 0, 0, 1.63, 3.35, .34, K);
          for (int k = -1; k <= 1; k += 2) {
            box(k * .76, 0, .22, .08, 3.18, .08, A);
            box(0, k * 1.53, .22, 1.56, .08, .08, A);
          }
          loop(0, 0, .24, .61, 1.34, 0, L, .035);
          for (int j = -3; j <= 3; j++)
            line(.5 * cos(q + j), j * .29, .27, -s * 1.13 * u, .32 * j - u, .72, .025, L);
          end();
        }
        burst((t - .48) * 2, 2.3, 3, L, A);
      }
      case 18 -> {
        for (int l = 0; l < 4; l++) {
          double ang = q * .45 + l * PI / 2;
          for (int j = 0; j < 14; j++) {
            double d = j * .18;
            loop(d * cos(ang), h + d * d * .43, d * sin(ang), .112, .16, ang + j * .7, A, .031);
          }
        }
        sphere(0, h, 0, .63, .95, R, B, 1);
        ring(h - .89, .73, .12, A);
        ring(h + .89, .73, .12, A);
        for (int l = 0; l < 10; l++) {
          double ang = q + l * TAU / 10;
          rod(
              .71 * cos(ang),
              h - .89,
              .71 * sin(ang),
              .71 * cos(ang),
              h + .89,
              .71 * sin(ang),
              .054,
              K);
        }
        glow(0, h, .72, 1.32, R, .71);
        hit(.58, h, R);
      }
      case 19 -> {
        for (int j = -3; j <= 3; j++) {
          double x = j * .67 * g,
              y = .5 + 2.8 * g - 2.07 * step(.4 + .04 * abs(j), .58 + .04 * abs(j)) + .55 * f,
              z = .4 * cos(j);
          rod(x, y, z, x, 4.72, z, .034, A);
          sphere(x, y, z, .31, .4, L, T, 1);
          for (int k = -2; k <= 2; k++)
            spike(x + .093 * k, y, z, x + .21 * k + .23 * sin(q + j), y - .89, z + .25, .102, T, L);
          loop(x, y, z + .31, .18, .17, q, A, .024);
        }
        wave((t - .59) * 2.7, 3, L);
        motes(L, .05, 2.4, 3);
      }
      case 20 -> {
        for (int j = 0; j < 13; j++) {
          double x = (j - 6) * .42 * g, z = cos(j * .73), y = 1.46 + 1.24 * abs(sin(j * 3.74)) + u;
          tube(x, .2, z, x, y, z, .14, .19, W, A);
          for (int k = 0; k < 3; k++) box(x, y - .17 * k, z, .35, .057, .35, T);
          double b = .66 + .29 * sin(q * 5 + j);
          spike(x, y, z, x * (1 - u), y + b, z * (1 - u), .25, J, MINT);
          shine(x, y + .22, z + .24, .44, MINT);
        }
        hit(.57, 3.5, MINT);
      }
      case 21 -> {
        at(0, 1.1 * g, 0, 0, q);
        tube(0, -.71, 0, 0, .16, 0, .64, 1.31, K, J);
        rim(1.35, .18, A);
        for (int s = -1; s <= 1; s += 2) loop(s * 1.36, .2, 0, .39, .46, 0, A, .082);
        end();
        for (int j = 0; j < N; j++) {
          double d = j / (double) N, a = d * 11 + q * 2, r = .41 + d * (1.76 - 1.31 * u + f);
          sphere(
              r * cos(a),
              1.06 + 3.2 * d * g,
              r * .6 * sin(a),
              .34 - d * .19,
              .27,
              MINT,
              T,
              .73 - d * .39);
        }
        burst((t - .62) * 2.5, 3.41, 3, J, A);
      }
      case 22 -> {
        for (int j = -4; j <= 4; j++) {
          double x = j * .59,
              y = 1.5 * step(.03 * abs(j), .26 + .033 * abs(j)),
              z = -1.3 + .13 * j * j;
          at(x, y, z, -.1 * j * u, 0);
          box(0, 0, 0, .55, 2 * y, .51, T);
          box(0, y, 0, .63, .16, .63, K);
          charm(0, y - .69, .28, .91, B);
          jewel(0, y + .26, 0, .14, A);
          end();
        }
        for (int j = -4; j <= 4; j++)
          line(j * .5, 4.73, -1, j * .5 * (1 - u), 4.61 - 4.42 * u, .34, .03 * p, A);
        hit(.58, .22, A);
      }
      case 23 -> {
        for (int j = 0; j < 9; j++) {
          double a = j * TAU / 9 + q * .42,
              x = 2.15 * cos(a) * g,
              z = 1.31 * sin(a) * g,
              y = .79 + 2.86 * ((rand(j) + t) % 1);
          at(x, y, z, .52 * sin(a + q), 0);
          for (int k = -2; k <= 2; k++)
            box(0, .16 * k, 0, .71 - .089 * k * k, .17, .38, k == 0 ? R : B);
          box(0, 0, .22, .11, .69, .074, A);
          jewel(0, 0, .28, .14, W);
          end();
          line(x, y, z, 0, 2, .14, .03 * sin(u * PI), R);
        }
        hit(.54, 2, R);
      }
      case 24 -> {
        double b = 1.99 * g * (1 - f);
        for (int s = -1; s <= 1; s += 2) {
          tube(b * s, .43, 0, b * s, 3.89, 0, .21, .21, B, A);
          for (int j = 0; j < 4; j++) box(b * s, .6 + j, 0, .54, .17, .54, K);
        }
        box(0, 2.12, -.17, 2 * b, 3.04, .09, W);
        for (int j = 0; j < 26; j++) {
          double a = j * .29 * u, r = .19 + .051 * j;
          rod(
              r * sin(a),
              2.12 + r * cos(a),
              0,
              r * sin(a + .29 * u),
              2.12 + r * cos(a + .29 * u),
              0,
              .16 - .004 * j,
              K);
        }
        jewel(0, 2.12, .24, .39 * u, R);
        burst((t - .64) * 2.6, 2, 2.5, K, R);
      }
      case 25 -> {
        for (int j = -4; j <= 4; j++) {
          double x = j * .58 * g, y = 1.91 + 1.65 * cos(.29 * j), b = .5 * sin(q * 3 + j);
          at(x, y, 0, b, 0);
          tube(0, 0, 0, 0, .44, 0, .34, .13, J, MINT);
          rim(.33, 0, A);
          rod(0, 0, 0, 0, -1.32, 0, .031, A);
          charm(0, -1.32, .04, .85, J);
          end();
          rod(x, y, 0, x, 4.61, 0, .03, T);
          loop(x, y, .21, u * .57, u * .44, b, MINT, .019);
        }
        wave((t - .41) * 2, 2.81, MINT);
      }
      case 26 -> {
        double x = -2.92 + 5.84 * t, y = .68 + 2.3 * p;
        at(x, y, 0, .31 - .68 * t, 0);
        for (int j = 0; j < 10; j++) {
          double r = .39 + .37 * sin(j * .39);
          tube(1 - j * .28, 0, 0, .72 - j * .28, 0, 0, r, r - .07, j % 3 == 0 ? R : W, A);
        }
        for (int s = -1; s <= 1; s += 2) {
          spike(-1.53, 0, 0, -2.64, s * (.79 + .38 * cos(q * 4)), 0, .33, R, W);
          spike(.26, 0, .55, -.61, s * .88, 1, .19, A, W);
        }
        shine(.66, .16, .71, .27, GOLD);
        end();
        for (int j = 0; j < 6; j++) wave((t - j * .14) * 2.36, 2.2, ICE);
      }
      case 27 -> {
        for (int j = 0; j < 8; j++) {
          double a = j * PI / 4 + q * .32,
              x = 2.4 * cos(a),
              z = 1.19 * sin(a),
              y = 2.77 * g + .37 * cos(3 * q + j);
          rod(x, 0, z, x, y, z, .059, J);
          for (int k = 0; k < 7; k++) {
            double b = k * TAU / 7 + q, r = .24 + .61 * u;
            spike(x, y, z, x + r * cos(b), y + .64 - .45 * u, z + r * sin(b), .19, B, PINK);
          }
          line(x, y, z, x * (1 - u), y + .63, z * (1 - u), .024 * p, A);
          shine(x, y + .28, z, .43, A);
        }
        burst((t - .54) * 2.3, 3.28, 3, PINK, W);
      }
      case 28 -> {
        for (int j = -3; j <= 3; j++) {
          double y = .16 + (j + 3) * .54 * g,
              x = .86 * sin(q + j * .43) * (1 - u),
              z = .36 * cos(q + j);
          at(x, y, z, .22 * sin(q + j) * (1 - u), q);
          tube(0, -.24, 0, 0, .24, 0, .96 - .11 * j, .84 - .11 * j, T, K);
          rim(.91 - .11 * j, .21, A);
          for (int k = 0; k < 6; k++)
            jewel((.95 - .11 * j) * sin(k * 1.047), 0, (.95 - .11 * j) * cos(k * 1.047), .12, MINT);
          end();
        }
        spike(0, 3.69 * g, 0, 0, 4.79 * g, 0, .42 * u, A, MINT);
        hit(.61, 3.81, MINT);
      }
      case 29 -> {
        for (int j = 0; j < 4; j++)
          for (int l = 0; l < 15; l++) {
            double an = (l + .5 * j) * TAU / 15;
            cube(1.42 * cos(an), .21 + j * .39, 1.42 * sin(an), .39, .38, .574, 0, -an, T, 1, 0, 0);
          }
        for (int l = 0; l < 32; l++) {
          double an = l * 2.4 + t * 7, yy = 1.62 + ((t + rand(l)) % 1) * 2.49;
          jewel(cos(an), yy, sin(an), .107, L);
        }
        glow(0, 1.72, 0, 2.07, J, .71);
      }
      case 30 -> {
        for (int j = 0; j < 16; j++) {
          double a = j * PI / 8,
              r = (2.2 - 1.69 * u + f),
              x = r * cos(a),
              z = .7 * r * sin(a),
              y = 3.4 * g + .4 * sin(2 * q + j);
          tube(x, .16, z, x, y, z, .12, .056, K, B);
          spike(x, y, z, x * .53, y + .66, z * .53, .16, B, A);
          for (int k = 1; k <= 3; k++)
            spike(x, y * .22 * k, z, x * .72, y * .22 * k + .26, z * .72, .09, K, R);
        }
        ring(.14, 2.22 - 1.69 * u + f, .087, A);
        burst((t - .58) * 2.3, 2.6, 3, R, A);
      }
      case 31 -> {
        for (int j = 0; j < 5; j++) {
          double d = step(j * .082, .42 + j * .082),
              x = 2.7 * cos(PI * d),
              y = .59 + 3.12 * sin(PI * d),
              z = -1 + .37 * j;
          at(x, y, z, PI * d, q);
          tube(0, -.66, 0, 0, .58, 0, .22, .31, J, T);
          for (int s = -1; s <= 1; s += 2) rim(.34, s * .51, A);
          spike(0, .59, 0, 0, 1.22, 0, .21, MINT, W);
          end();
          for (int k = 1; k < 10; k++)
            glow(
                2.7 * cos(PI * d - .05 * k),
                .59 + 3.12 * sin(max(0, PI * d - .05 * k)),
                z,
                .33,
                MINT,
                .42 - .04 * k);
        }
        flash(-2.7, .59, .72, (t - .6) * 2.5, 1.71, MINT);
      }
      case 32 -> {
        double y = 3.81 * g - .94 * u;
        for (int j = 0; j < 12; j++) {
          double a = j * PI / 6 + q, x = 1.8 * cos(a), z = sin(a);
          rod(0, y, 0, x, y + .36, z, .075, A);
          rod(x, y + .36, z, x * .58, .21, z * .58, .037, J);
          for (int k = 0; k < 3; k++)
            jewel(x * (1 - k * .12), y * (1 - .23 * k), z * (1 - k * .12), .129, ICE);
        }
        sphere(0, y, 0, .61, .48, MINT, T, 1);
        line(0, y, 0, 0, .12, 0, .29 * u * (1 - f), MINT);
        wave((t - .46) * 2, 2.87, MINT);
      }
      case 33 -> {
        for (int j = -5; j <= 5; j++) {
          double x = j * .48, y = 1.03 * g + .58 * sin(2 * q + j) + 1.81, z = .46 * cos(j);
          tube(x, y - .71, z, x, y + .71, z, .18, .19, T, K);
          for (int s = -1; s <= 1; s += 2) box(x, y + s * .59, z, .44, .09, .44, A);
          spike(x, y - .71, z, x * (1 - u), y - .71 - 1.21 * u, z * .41, .17, K, L);
          line(x, y + .72, z, x, 4.7, z, .024, L);
        }
        for (int j = 0; j < 5; j++) wave((t - j * .135 - .12) * 3, 3, L);
      }
      case 34 -> {
        for (int j = 0; j < 36; j++) {
          double a = j * .42 + q,
              r = (.89 + .62 * sin(a * 3)) * (1 + .59 * f),
              x = r * cos(a),
              y = .24 + j * .11 * g,
              z = r * sin(a);
          at(x, y, z, a * .3, a);
          box(0, 0, 0, 1.31, .24, .17, j % 2 == 0 ? W : A);
          box(0, 0, .1, .79, .043, .04, B);
          end();
        }
        for (int s = -1; s <= 1; s += 2) spike(0, 1, 0, s * 2.31 * u, 3.84 * u, .51, .33, B, R);
        hit(.56, 2, R);
      }
      case 35 -> {
        for (int j = 0; j < 13; j++) {
          double a = j * 2.4,
              r = 2.46 * rand(j + 14),
              x = r * cos(a),
              z = .71 * r * sin(a),
              y = 3.72 * step(.018 * j, .31 + .018 * j);
          for (int k = 0; k < 7; k++) {
            double b = a + k * .31 + q;
            tube(
                x,
                y * k / 7,
                z,
                x + .14 * sin(b),
                y * (k + 1) / 7,
                z + .14 * cos(b),
                .16 - .014 * k,
                .13 - .014 * k,
                T,
                J);
            spike(
                x,
                y * k / 7,
                z,
                x + .64 * sin(b),
                y * k / 7 + .35,
                z + .51 * cos(b),
                .139,
                J,
                MINT);
          }
          jewel(x, y, z, .21, A);
        }
        wave((t - .53) * 2.2, 3, A);
        motes(A, .3, 2.41, 4);
      }
      case 36 -> {
        double y = 1.73 * g + .83;
        for (int j = 0; j < 10; j++) {
          double a = j * .628 + q * .4, r = 1.74 - .9 * u + f;
          at(r * cos(a), y + .21 * cos(j * 2 + q), r * .69 * sin(a), 0, -a - PI / 2);
          box(0, 0, 0, .85, 2.89, .11, K);
          for (int k = -1; k <= 1; k += 2) box(k * .37, 0, .08, .041, 2.89, .05, B);
          charm(0, 0, .12, 1.12, R);
          spike(0, -1.39, 0, 0, -1.96, 0, .34, B, A);
          end();
        }
        line(0, 0, 0, 0, 4.8, 0, .24 * p, R);
        hit(.57, 3.51, R);
      }
      case 37 -> {
        for (int j = 0; j < 7; j++) {
          double x = 2.93 - 5.86 * step(.056 * j, .6 + .056 * j),
              y = .62 + 2.83 * rand(j + 4) + .52 * sin(q + j);
          at(x, y, .93 * cos(j), .26 * sin(q + j), 0);
          spike(.42, 0, 0, -1.04, 0, 0, .28, J, MINT);
          for (int k = 0; k < 5; k++)
            spike(.22, 0, 0, 1.76 - k * .23, .71 * sin(q + k * .56), k * .11, .17, T, ICE);
          shine(-.34, .11, .19, .26, W);
          end();
        }
        burst((t - .48) * 2, 1.8, 2.9, MINT, J);
      }
      case 38 -> {
        for (int j = -4; j <= 4; j++) {
          double x = .54 * j, y = (1.52 - .066 * j * j) * g + .22, z = .37 * cos(j);
          box(x, y, z, .47, 2 * y, .58, T);
          box(x, 2 * y, z, .51, .14, .63, A);
          for (int k = -1; k <= 1; k += 2) box(x + k * .15, y, z + .31, .048, y * 1.79, .06, J);
          spike(x, y * 2, z, x, y * 2 + u * (1 + .55 * sin(q * 3 + j)), z, .24, T, ICE);
        }
        for (int j = 0; j < 6; j++)
          loop(0, h, .79, 2.58, .26 + .19 * sin(q * 2 + j), .072 * j, ICE, .014);
        hit(.59, 3.52, ICE);
      }
      case 39 -> {
        at(0, h, 0, q * .21 + u * 1.63, 0);
        loop(0, .87, 0, .91, .91, 0, A, .16);
        for (int j = -1; j <= 1; j++) jewel(j * .53, 1.16 - .18 * abs(j), 0, .17, VIOLET);
        rod(0, 0, 0, 0, -1.98, 0, .19, A);
        for (int j = 0; j < 3; j++) box(.38, -1.93 + j * .26, 0, .75 - .14 * j, .16, .22, A);
        end();
        for (int j = 0; j < 7; j++)
          loop(0, 2, -.72, 1.3 + .16 * j, 2.1 - .13 * j, q * .33 + j * .44, VIOLET, .018);
        hit(.58, 2, L);
      }
      case 40 -> {
        for (int j = 0; j < 3; j++) {
          double y = .74 + 1.35 * j * g, r = 2.28 - .48 * j;
          box(0, y - .43, -.67, r * 1.49, .86, .94, B);
          for (int k = -3; k <= 3; k++) box(k * r * .19, y - .41, -.16, .13, .67, .11, A);
          for (int s = -1; s <= 1; s += 2) {
            rod(0, y + .41, -.67, s * r, y, -.67, .49, K);
            rod(s * r, y, -.67, s * (r + .45), y + .19, -.67, .21, J);
            jewel(s * r, y - .31, -.67, .16, A);
          }
        }
        for (int j = -3; j <= 3; j++)
          line(j * .56, 3.51, .24, 0, 3.51 - 3.38 * u, .91, .032 * p, A);
        hit(.58, .28, A);
      }
      case 41 -> {
        for (int j = 0; j < 30; j++) {
          double a = j * .37 + q,
              r = 2.12 - .054 * j,
              x = r * cos(a),
              y = .32 + .11 * j * g,
              z = .68 * r * sin(a);
          at(x, y, z, .22 * sin(2 * q + j), -a - 1.57);
          box(0, 0, 0, .74, .39, .13, T);
          for (int s = -1; s <= 1; s += 2) dot(s * .27, 0, .1, .084, A);
          spike(0, 0, .09, 0, .68 * u, .36, .16, B, R);
          end();
        }
        sphere(0, 3.78 * g, 0, .43, .41, R, K, 1);
        burst((t - .58) * 2.29, 3.7, 3, B, A);
      }
      case 42 -> {
        double y = 3.89 - 2.41 * u;
        at(0, y, 0, .33 * cos(q), 0);
        tube(0, 0, 0, 0, 1.61, 0, .31, .19, B, K);
        rim(.35, 0, A);
        for (int j = -4; j <= 4; j++)
          spike(.068 * j, 0, 0, -.17 + .04 * j, -1.29 + .021 * j * j, .13, .089, W, K);
        end();
        for (int j = 0; j < 28; j++) {
          double a = j * .44 * f, r = .062 * j;
          box(r * cos(a), .13, r * sin(a), .59, .1, .59, j % 4 == 0 ? B : K);
        }
        burst((t - .55) * 2.3, .38, 3, K, R);
      }
      case 43 -> {
        for (int j = 0; j < 7; j++) {
          double x = (j - 3) * .71 * g, y = 1.91 + .85 * cos(q * 2 + j), z = .61 * cos(j);
          at(x, y, z, .21 * cos(q + j), 0);
          loop(0, 0, 0, .37, 1, 0, A, .044);
          tube(0, -.24, 0, 0, .25, 0, .29, .29, T, B);
          for (int k = 0; k < 6; k++) box(0, -.19 + .08 * k, .29, .49, .043, .06, R);
          end();
          line(x, y, z + .39, -x, 4 - y, .43, .031 * u, R);
        }
        hit(.57, 2, R);
      }
      case 44 -> {
        for (int s = -1; s <= 1; s += 2) {
          at(1.19 * s * g, 2, 0, s * .51 * sin(q), s * .71 * u);
          for (int j = 0; j < 13; j++) {
            double x = s * (.47 + .085 * j), y = 1.94 - .28 * j;
            spike(0, 0, 0, x, y, -.31, .26, T, J);
            spike(x, y, -.31, x + .84 * s, y + .31, .03, .21, J, MINT);
            jewel(x, y, -.02, .096, A);
          }
          end();
        }
        sphere(0, 2, 0, .72, .79, J, K, 1);
        loop(0, 2, .71, .54, .54, 0, A, .038);
        jewel(0, 2, .73, .36, MINT);
        hit(.62, 2, MINT);
      }
      case 45 -> {
        for (int j = 0; j < 18; j++) {
          double a = j * 2.4 + q,
              r = .43 + 2.07 * rand(j + 5),
              x = r * cos(a),
              z = .65 * r * sin(a),
              y = 4.4 * (1 - step(.02 * j, .4 + .025 * j));
          at(x, y + .63, z, a * .11, 0);
          spike(0, .61, 0, 0, -.64, 0, .13, T, W);
          for (int k = -1; k <= 1; k += 2)
            for (int n = 0; n < 4; n++)
              spike(0, n * .16, 0, .25 * k, .36 + n * .16, .08, .081, J, ICE);
          end();
        }
        for (int j = 0; j < 5; j++) wave((t - .33 - j * .09) * 3, 2.7, ICE);
      }
      case 46 -> {
        for (int j = 0; j < 7; j++) {
          double a = j * .89 + q * .21,
              x = 2.12 * cos(a),
              z = 1.11 * sin(a),
              y = 3.89 * g - .69 * abs(sin(q + j));
          tube(x, 0, z, x, y, z, .19, .14, K, B);
          for (int k = 0; k < 5; k++) box(x, y - .14 * k, z, .43, .059, .43, A);
          spike(x, y, z, x + .29 * sin(q + j), y + .64, z, .24, R, W);
          line(x, y, z, x * (1 - u), y * (1 - .57 * u), z * (1 - u), .032, R);
        }
        sphere(0, 1.51, 0, .83 * u, .83 * u, R, B, .84);
        hit(.57, 1.52, R);
      }
      case 47 -> {
        double x = 2.54 * cos(PI * t), y = 1.32 + .71 * p;
        at(x, y, 0, .23 * cos(q), 0);
        for (int j = -4; j <= 4; j++) {
          double Y = .048 * j * j;
          box(j * .47, Y, 0, .49, .38, .96, K);
          box(j * .47, Y + .23, 0, .51, .11, 1.07, A);
        }
        rod(0, 0, 0, .56, 2.18, 0, .12, T);
        charm(.57, 1.52, .08, 1.29, B);
        for (int s = -1; s <= 1; s += 2) jewel(1.89 * s, 1.39, 0, .32, MINT);
        end();
        for (int j = 0; j < 7; j++) wave((t - .12 * j) * 2.81, 2.65, J);
        motes(MINT, .23, 2.61, 3);
      }
      case 48 -> {
        for (int j = -3; j <= 3; j++) {
          double x = .68 * j,
              y = .51 + 3.71 * step(.04 * abs(j), .31 + .05 * abs(j)),
              z = .61 * cos(j);
          rod(x, .15, z, x, y, z, .089, A);
          for (int k = 0; k < 6; k++) {
            double Y = y * (k + 1) / 7;
            at(x, Y, z, .21 * sin(q + j + k), q + j + k * .67);
            box(0, 0, 0, .61, .52, .085, K);
            jewel(0, 0, .1, .145, k % 2 == 0 ? A : VIOLET);
            end();
          }
        }
        for (int s = -1; s <= 1; s += 2)
          line(2.53 * s, 4.46, .91, -s * 2.53 * u, .31, 1, .065 * p, L);
        hit(.52, 2, L);
      }
      case 49 -> {
        for (int j = 0; j < 6; j++) {
          double a = j * PI / 3 + q * .45,
              r = 1.8 * g + f * .61,
              x = r * cos(a),
              z = .71 * r * sin(a);
          tube(x, .13, z, x, 3.57 * g, z, .21, .12, K, A);
          jewel(x, 3.81 * g, z, .24, R);
          for (int k = 0; k < 5; k++)
            line(
                x,
                3.6 * g,
                z,
                r * cos(a + PI / 3),
                .41 + k * .57,
                r * .71 * sin(a + PI / 3),
                .015,
                A);
        }
        at(0, 2.34, 0, q, q * .71);
        for (int j = 0; j < 5; j++) {
          double r = (1.77 - .29 * j) * g * (1 - .81 * u + f);
          cube(0, 0, 0, r, r, r, .33 * j, .51 * j, j % 2 == 0 ? B : A, .36, 0, 0);
        }
        end();
        hit(.59, 2.34, A);
        burst((t - .59) * 2.39, 2.34, 3.3, R, K);
      }
    }
  }
}
