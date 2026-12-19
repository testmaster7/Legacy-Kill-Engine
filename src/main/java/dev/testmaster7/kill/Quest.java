package dev.testmaster7.kill;

import static java.lang.Math.*;

import org.joml.Matrix4f;

final class Quest extends Cinema {
  private final Matrix4f[] frames = {
    new Matrix4f(), new Matrix4f(), new Matrix4f(), new Matrix4f()
  };
  private int depth;
  private static final int W = 0xac5535, D = 0x482541, S = 0x8194ae, L = 0xffe6a4, J = 0x158676;

  private void at(double x, double y, double z, double roll, double yaw, double pitch) {
    var m = pose.pose();
    frames[depth++].set(m);
    m.translate((float) x, (float) y, (float) z)
        .rotateY((float) yaw)
        .rotateZ((float) roll)
        .rotateX((float) pitch);
  }

  private void end() {
    pose.pose().set(frames[--depth]);
  }

  private void b(double x, double y, double z, double w, double h, double d, int c) {
    box(x, y, z, w, h, d, c);
  }

  private void p(double x, double y, double z, double r, int c) {
    sphere(x, y, z, r, r, c, shade(c, 34), 1);
  }

  private void d(double x, double y, double z, double r, int c) {
    spike(x, y, z, x, y + r * 1.6, z, r, c, WHITE);
    spike(x, y, z, x, y - r * 1.6, z, r, c, shade(c, 35));
  }

  private void f(double x, double y, double z, double w, double h, int c) {
    tube(x, y - h / 2, z, x, y + h / 2, z, w, w, c, c);
  }

  private void rim(double x, double y, double z, double r, int c) {
    loop(x, y, z, r, r, 0, c, .047);
  }

  private void a(double y, double r, double Y, double R, int c) {
    tube(0, y, 0, 0, Y, 0, r, R, c, c);
  }

  private double q(double from, double len) {
    return ease((t - from) / len);
  }

  private void hit(double start, double y, int c) {
    double k = (t - start) * 2.5;
    flash(0, y, .8, k * 1.7, 1.7, c);
    burst(k, y, 3, c, L);
    wave(k, 3.4, c);
  }

  private void coin(double x, double y, double z, double r, double spin) {
    at(x, y, z, .23, spin, 0);
    tube(0, 0, -.05, 0, 0, .05, r, r, GOLD, GOLD);
    for (int s = -1; s <= 1; s += 2) {
      tube(0, 0, .05 * s, 0, 0, .055 * s, r, 0, L, GOLD);
      b(0, 0, .062 * s, r * .43, r * 1.35, .018, ORANGE);
    }
    end();
  }

  private void tile(double x, double y, double z, double size, int c) {
    cube(x, y, z, size, size, .08, PI / 4, 0, c, 1, 0, 0);
  }

  private void fire(double x, double y, double z, double r) {
    glow(x, y + r * .5, z, 2 * r, ORANGE, .72);
    for (int j = 0; j < 8; j++) {
      double u = j * 2.4 + t * 4;
      spike(
          x + .32 * r * cos(u),
          y,
          z + .32 * r * sin(u),
          x + .26 * r * sin(u * 3),
          y + r * (1.2 + .6 * cos(4 * u)),
          z,
          r * .38,
          j % 2 == 0 ? RED : ORANGE,
          L);
    }
  }

  private void flask(double x, double y, double z, double r, int c) {
    sphere(x, y, z, r, r, c, shade(c, 35), 1);
    sphere(x, y, z, r * 1.08, r * 1.1, WHITE, ICE, .25);
    f(x, y + r, z, r * .29, r * .65, ICE);
    f(x, y + r * 1.31, z, r * .4, r * .15, GOLD);
    f(x, y + r * 1.5, z, r * .24, r * .31, W);
    shine(x - .4 * r, y + .42 * r, z + .9 * r, r * .6, WHITE);
  }

  void play(int i) {
    double g = q(0, .33),
        h = q(.31, .25),
        u = q(.58, .37),
        v = sin(PI * h),
        w = sin(PI * u),
        r = t * TAU,
        Y = 2 + .18 * sin(r),
        A = 1 - g;
    depth = 0;
    at(0, 0, 0, 0, 0, 0);
    pose.pose().scale((float) (.48 + .52 * g - .2 * q(.85, .15)));
    switch (i) {
      case 0 -> {
        at(0, .3 + 3 * A + .18 * v, 0, 0, .35 * A, 0);
        b(0, .56, 0, 2.7, 1.12, 1.48, W);
        for (int s = -1; s <= 1; s += 2) {
          b(s, .56, 0, .17, 1.14, 1.55, GOLD);
          b(0, .56 + s * .49, 0, 2.83, .13, 1.56, D);
        }
        at(0, 1.13, -.74, 0, 0, -1.27 * h);
        b(0, .24, .74, 2.76, .48, 1.5, D);
        b(0, .54, .74, 2.5, .16, 1.24, W);
        for (int s = -1; s <= 1; s += 2) b(s, .3, .74, .2, .65, 1.56, GOLD);
        tile(0, 0, 1.56, .45, GOLD);
        end();
        end();
        for (int j = 0; j < 24; j++) {
          double k = (t - .31 - rand(j) * .27) * 1.55;
          if (k > 0)
            coin(
                cos(j * 2.4) * k * 3,
                1.5 + (9 + rand(j) * 4) * k - 13 * k * k,
                sin(j * 2.4) * k,
                .17,
                r * 3 + j);
        }
        hit(.33, 1.6, GOLD);
      }
      case 1 -> {
        at(0, Y, 0, 1.2 - 2.9 * A - 1.2 * u, r * h, 0);
        rim(0, 1, 0, .74, GOLD);
        rim(0, 1, 0, .6, L);
        d(0, 1, 0, .31, ICE);
        f(0, -.76, 0, .13, 2.1, GOLD);
        for (int j = 0; j < 3; j++) {
          f(0, -.36 - j * .16, 0, .21, .09, L);
          b(.28, -1.07 - j * .29, 0, j == 1 ? .32 : .67, .17, .24, GOLD);
        }
        end();
        halo(Y, 1.96, ICE, r);
        hit(.55, Y, ICE);
      }
      case 2 -> {
        for (int s = -1; s <= 1; s += 2)
          for (int j = 0; j < 8; j++) {
            double x = s * (1.32 + 1.6 * A), y = .24 + j * .47;
            b(x, y, -.4, .67, .45, .91, j % 2 == 0 ? S : 0x596679);
            if (j == 5) fire(x, y, .2, .58);
          }
        b(0, 4, -.4, 3.8, .5, 1, S);
        tile(0, 4, .15, .5, GOLD);
        at(0, 3 * h - 2.6 * u, 0, 0, 0, 0);
        for (int j = -3; j <= 3; j++) {
          f(.29 * j, 2, 0, .065, 3.5, INK);
          spike(.29 * j, .31, 0, .29 * j, 0, 0, .12, S, L);
        }
        for (int j = 1; j <= 3; j++) b(0, j, 0, 2, .15, .19, D);
        end();
        hit(.9, .3, S);
      }
      case 3 -> {
        at(2 * A - 1.3 * u, .92 + v, 1.1 * h, -.33 * A + .22 * u, 0, 0);
        for (int s = -1; s <= 1; s += 2) {
          at(0, 0, -.83, 0, 0, -s * (.09 + .61 * v + .12 * w));
          b(0, s * .4, .82, 2.36, .8, 1.6, 0x643456);
          b(0, s * .08, .83, 2.52, .14, 1.7, GOLD);
          for (int j = -4; j <= 4; j++)
            spike(j * .26, 0, 1.56, j * .26, -s * (.15 + .28 * v), 1.6, .127, L, WHITE);
          end();
        }
        tube(0, 0, .24, 1.32 * v, -.55 * v, 1.82 * v, .17, .08, RED, PINK);
        end();
        hit(.515, 1.15, PINK);
      }
      case 4 -> {
        at(0, Y, 0, .65 * A, -.45 * u, 0);
        for (int j = -6; j <= 6; j++) {
          double x = 1.1 - abs(j - 2) * .076;
          b(0, j * .26, 0, 2 * x, .27, .83, D);
          for (int s = -1; s <= 1; s += 2) b(s * x, j * .26, 0, .09, .28, .9, GOLD);
        }
        b(0, 0, .48, .14, 2.23, .1, L);
        b(0, .46, .5, 1.1, .14, .11, L);
        for (int s = -1; s <= 1; s += 2)
          for (int j = -8; j <= 8; j++) {
            double k = .24 * j;
            loop(
                k * (2 - h + u), s * k * .77, .69, .19, j % 2 == 0 ? .099 : .045, s * .66, S, .032);
          }
        d(0, 0, .8, .27, RED);
        end();
        hit(.56, Y, RED);
      }
      case 5 -> {
        at(0, 0, 0, 0, r * .56, 0);
        a(0, 1.22, .32, .98, S);
        a(.32, .98, .45, .91, GOLD);
        a(.45, .91, 2.94 * g, .56, 0x233a53);
        spike(0, 2.94 * g, 0, 0, 3.74 * g, 0, .59, S, ICE);
        for (int j = 0; j < 6; j++) {
          at(0, 0, 0, 0, j * PI / 3, 0);
          line(0, .45, .91, 0, 2.9 * g, .56, .035, ICE);
          tile(0, 1.6, .8, .22, ICE);
          end();
        }
        end();
        ring(.46 + 3 * h, 1, .044, ICE);
        line(0, 3.65 * g, 0, 0, 3.7 + 3 * h, 0, .22 * (1 - u), ICE);
        hit(.42, 3.6, ICE);
      }
      case 6 -> {
        at(0, Y + .4 * u, 0, 0, TAU * A, 0);
        for (int s = -1; s <= 1; s += 2) {
          cube(.42 * s, -.83, 0, .7, 2, .15, .31 * s, 0, RED, 1, 0, 0);
          for (int j = 0; j < 4; j++) {
            double x = s * (.7 + j * .38 * h);
            spike(x, 0, 0, x + s * .89 * h, (1.6 - j * .35) * h, 0, .26, GOLD, L);
          }
        }
        coin(0, .1, .2, 1, 0);
        tile(0, .1, .31, 1.14, J);
        d(0, .1, .4, .41, MINT);
        end();
        for (int j = 0; j < 3; j++)
          shine((j - 1) * .77, 3.42 + .36 * h, .3, .59 * q(.3 + .1 * j, .13), GOLD);
        hit(.56, Y, GOLD);
      }
      case 7 -> {
        for (int s = -1; s <= 1; s += 2) b(s * 1.68, 1.87, 0, .24, 3.74, .25, W);
        for (int j = 0; j < 6; j++) b(0, 1 + j * .49, -.13, 4 * g, .47, .23, D);
        for (int j = -2; j <= 2; j++) {
          at(
              j * .72 + u * sin(j * 3),
              2.3 + .35 * sin(j * 2) - u * (1 + cos(j)),
              .2 + u,
              j * .12 + r * u,
              0,
              0);
          b(0, 0, 0, .76, 1.34, .05, L);
          tile(0, .24, .05, .38, D);
          dot(0, .61, .09, .1, GOLD);
          for (int k = 0; k < 3; k++) b(0, -.16 - k * .13, .05, .53 - k * .09, .045, .03, W);
          end();
        }
        for (int s = -1; s <= 1; s += 2)
          line(-s * 1.13 * h, 1.12, .52, s * 1.13 * h, 1.12 + 2.3 * h, .52, .085, RED);
        hit(.52, 2, RED);
      }
      case 8 -> {
        at(0, 1.66, 0, 0, 0, -.45);
        b(0, 0, 0, 3 * g, 1.9, .16, L);
        for (int s = -1; s <= 1; s += 2) rod(s * 1.49, .93, .12, 0, -.16, .12, .058, W);
        tube(0, 0, .1, 0, 0, .29, .66 * h, .65 * h, RED, RED);
        rim(0, 0, .3, .54 * h, ORANGE);
        tile(0, 0, .33, .47 * h, L);
        end();
        at(0, 3.59 - 1.46 * h + 1.9 * u, .32, 0, 0, .35);
        a(0, .7, .3, .69, GOLD);
        a(.3, .69, .77, .16, W);
        p(0, 1, 0, .38, D);
        end();
        hit(.54, 1.75, ORANGE);
      }
      case 9 -> {
        at(0, Y, 0, 0, 1.4 * A, -.41);
        coin(0, 0, 0, 1.73, 0);
        rim(0, 0, .12, 1.54, D);
        for (int j = 0; j < 32; j++) {
          double l = j * PI / 16;
          rod(
              1.48 * cos(l),
              1.48 * sin(l),
              .15,
              (j % 4 == 0 ? 1.12 : 1.33) * cos(l),
              (j % 4 == 0 ? 1.12 : 1.33) * sin(l),
              .15,
              .057,
              INK);
        }
        at(0, 0, .22, 12.9 * h + .85 * u, 0, 0);
        for (int s = -1; s <= 1; s += 2)
          spike(0, 0, 0, 0, 1.45 * s, 0, .26, s == 1 ? RED : BLUE, L);
        p(0, 0, .16, .19, GOLD);
        end();
        end();
        hit(.55, Y, L);
      }
      case 10 -> {
        at(-1.9 * A, 1.72 + .65 * v, 0, -1.7 * A + 1.3 * u, 0, 0);
        flask(0, 0, 0, 1.02, PINK);
        b(0, 0, 1.1, .85, .23, .08, L);
        b(0, 0, 1.11, .23, .85, .08, L);
        for (int j = 0; j < 12; j++) {
          double l = j * 2.4, k = (t * 2 + rand(j)) % 1;
          p(cos(l) * h * k, 1.52 + 1.78 * k * h, sin(l) * k, .13 * sin(k * PI), PINK);
        }
        end();
        hit(.36, 3.3, PINK);
      }
      case 11 -> {
        fire(0, .12, 0, 1);
        sphere(0, 1.4, 0, 1.28, 1.13, S, INK, 1);
        a(2, 1.11, 2.26, 1.24, INK);
        a(2.26, 1.24, 2.35, 0, MINT);
        for (int s = -1; s <= 1; s += 2) rim(s * 1.29, 1.75, 0, .32, GOLD);
        rod(0, 1.8, 0, 1.6 * cos(2 * r), 3.6, sin(2 * r), .16, W);
        for (int j = 0; j < 18; j++) {
          double k = (t * 2 + rand(j)) % 1;
          p(cos(j), 2.35 + k * (.7 + 1.32 * h), sin(j), .22 * sin(k * PI), MINT);
        }
        hit(.47, 2.4, MINT);
      }
      case 12 -> {
        fire(-1, .19, 0, 1.1);
        flask(-1, 1.64, 0, .98, VIOLET);
        flask(1.55, .88, 0, .6, mix(INK, ICE, u));
        rod(-1, 3.16, 0, -1, 4, 0, .13, GOLD);
        rod(-1, 4, 0, 1.5, 3.21, 0, .14, GOLD);
        for (int j = 0; j < 8; j++)
          loop(-.78 + .27 * j, 3.93 - .084 * j, 0, .08, .28, -.31, W, .035);
        f(1.5, 3, 0, .09, .52, GOLD);
        d(1.53, 2.73 - 1.02 * h, 0, .16, ICE);
        hit(.55, 1.7, ICE);
      }
      case 13 -> {
        a(0, 1, .44, .24, D);
        f(0, 2, 0, .13, 3.2, GOLD);
        d(0, 3.7, 0, .43, PINK);
        double k = .47 * (1 - h - u) + .22 * sin(r * 3) * A;
        for (int s = -1; s <= 1; s += 2) {
          double x = s * 1.61 * cos(k), y = 2.96 + s * 1.61 * sin(k);
          rod(0, 2.96, 0, x, y, 0, .13, L);
          for (int j = 0; j < 3; j++)
            rod(x, y, 0, x + .69 * cos(j * TAU / 3), y - 1.45, .69 * sin(j * TAU / 3), .04, GOLD);
          tube(x, y - 1.78, 0, x, y - 1.45, 0, .18, .78, GOLD, L);
          d(x, y - 1.08 + v, 0, .33, s == 1 ? PINK : ICE);
        }
        hit(.48, 3, GOLD);
      }
      case 14 -> {
        a(.1, .92, .44, .63, S);
        a(.44, .63, 1.74, 1.37, L);
        a(1.74, 1.37, 1.94, 1.4, S);
        for (int j = 0; j < 10; j++) d(cos(j) * .72, 1.94 + .46 * v, sin(j) * .7, .24, MINT);
        double k = 1.32 + 2 * A + 1.3 * v + w;
        tube(0, k, 0, 1.3 * cos(r), k + 2.1, .5 * sin(r), .38, .23, S, L);
        p(0, k, 0, .39, L);
        hit(.29, 1.9, MINT);
        hit(.54, 1.9, MINT);
      }
      case 15 -> {
        for (int j = 0; j < 5; j++) {
          double k = j * TAU / 5 + r,
              dst = 1.66 * (1 - h) + 2.3 * u,
              x = dst * cos(k),
              y = Y + dst * sin(k);
          int c =
              switch (j) {
                case 0 -> ICE;
                case 1 -> RED;
                case 2 -> MINT;
                case 3 -> GOLD;
                default -> VIOLET;
              };
          d(x, y, 0, .39, c);
          line(x, y, 0, dst * cos(k + TAU * .4), Y + dst * sin(k + TAU * .4), 0, .03, c);
        }
        halo(Y, 1.99, GOLD, r);
        p(0, Y, 0, .78 * h, L);
        hit(.53, Y, L);
      }
      case 16 -> {
        a(.1, .84, .58, 1.17, D);
        a(.58, 1.17, .72, 1.18, GOLD);
        at(0, Y, 0, 0, r, 0);
        d(0, 0, 0, 1.04, ICE);
        end();
        line(-3.5, 3, 0, 0, Y, .5, .13 * g, WHITE);
        for (int j = -3; j <= 3; j++)
          line(
              0,
              Y,
              .52,
              3.42 * h,
              Y + j * .64 * h,
              0,
              .064 * (1 - .6 * u),
              mix(PINK, MINT, (j + 3) / 6.));
        hit(.33, Y, ICE);
      }
      case 17 -> {
        b(0, .32, 0, 2, .52, 1, S);
        b(0, .84, 0, .92, .7, .86, INK);
        b(0, 1.4, 0, 2.5, .5, 1, S);
        spike(1, 1.45, 0, 2.1, 1.65, 0, .31, S, L);
        b(0, 1.73, 0, 1.69, .16, .4, ORANGE);
        for (int j = -1; j <= 1; j++) tile(j * .61, 1.4, .54, .21, GOLD);
        at(0, 3.87 - 1.72 * h + u, 0, -1.23 * (1 - h) + .51 * u, 0, 0);
        b(1, 0, 0, 2.4, .2, .23, W);
        b(0, 0, 0, .82, .77, .82, D);
        tile(0, 0, .46, .42, RED);
        end();
        hit(.54, 1.83, ORANGE);
      }
      case 18 -> {
        at(0, 1.38, 0, .2 * sin(3 * r), 0, 0);
        b(0, 0, 0, 2.31, 1.83, 1, W);
        loop(0, 1, 0, .98, .94, 0, D, .089);
        b(0, .54, .55, 2.41, .81, .15, D);
        tile(0, .13, .68, .38, GOLD);
        for (int s = -1; s <= 1; s += 2) b(s * .82, 0, .61, .16, 1.8, .11, GOLD);
        end();
        for (int j = 0; j < 14; j++) {
          double k = (t * 1.4 + rand(j)) % 1,
              x = 2.7 * cos(j * 2.4) * (1 - k),
              y = 2 + 2 * sin(PI * k);
          if (j % 2 == 0) flask(x, y, -.44, .2, ICE);
          else d(x, y, 0, .29, PINK);
        }
        hit(.57, 2, GOLD);
      }
      case 19 -> {
        for (int j = 0; j < 8; j++) {
          double k = j * PI / 4;
          rod(1.47 * cos(k), .11, 1.47 * sin(k), 0, 1.55 * g, 0, .32, W);
          p(1.62 * cos(k), .26, 1.62 * sin(k), .34, S);
        }
        fire(0, .41, 0, 1.46 * g);
        for (int j = 0; j < 3; j++) {
          double k = (t * 1.42 + j / 3.) % 1;
          ring(.32 + k * 3.8, (1.52 - k) * g, .054, GOLD);
        }
        d(0, 1.65 + 2 * h, 0, .48, ORANGE);
        hit(.56, 3.67, ORANGE);
      }
      case 20 -> {
        at(-2 * A + 2 * u, Y + .67 * u, 0, .17 * sin(r), -.3, 0);
        for (int j = -6; j <= 6; j++)
          b(.36 * j, .026 * j * j, 0, .37, .5, 1.44 - .16 * abs(j), j % 2 == 0 ? D : W);
        f(0, 1, 0, .064, 2.4, W);
        for (int j = 0; j < 10; j++)
          b(.2, .48 + j * .16, .22 * sin(j * .31), 2.52 - .21 * j, .17, .08, j == 2 ? RED : L);
        spike(0, 2.19, 0, 1, 2.34, 0, .24, PINK, L);
        end();
        motes(ICE, .3, 2.6, 2.5);
      }
      case 21 -> {
        double x = -4 * A + 4 * u;
        for (int j = -5; j <= 5; j++) b(j * .66, .21, 0, .29, .17, 1.67, W);
        at(x, 1, 0, 0, .19, 0);
        b(0, 0, 0, 3.4, .53, 1.26, RED);
        tube(-.59, .72, 0, 1.62, .72, 0, .63, .63, J, J);
        b(-1, 1, 0, 1.23, 1.88, 1.4, D);
        b(-1, 1.42, .73, .77, .64, .08, ICE);
        b(-1, 2, 0, 1.58, .2, 1.66, GOLD);
        f(.94, 1.57, 0, .26, .72, INK);
        for (int j = -1; j <= 1; j++) coin(j * 1.09, -.16, .69, .48, -r);
        for (int j = 0; j < 7; j++) {
          double k = (j / 7. + 2 * t) % 1;
          p(.94 - k, 2 + k * 1.71, 0, .36 * k, WHITE);
        }
        end();
        hit(.35, .52, GOLD);
      }
      case 22 -> {
        at(2 * A - 2 * u, Y + v, 0, -.25 + .46 * h, .46, -.47);
        for (int j = -10; j <= 10; j++) {
          double y = .31 * sin(j * .42 + 2 * r);
          b(j * .21, y, 0, .22, .12, 2, abs(j) == 9 ? GOLD : VIOLET);
          b(j * .21, y + .08, 0, .21, .052, .16 + 1.22 * (1 - abs(j) / 10.), j % 3 == 0 ? PINK : L);
          if (abs(j) == 10)
            for (int k = -3; k <= 3; k++)
              rod(j * .21, y, k * .27, j * .24, y - .16, k * .27, .05, GOLD);
          else for (int s = -1; s <= 1; s += 2) b(j * .21, y + .08, s * .88, .2, .05, .12, GOLD);
        }
        end();
        motes(GOLD, .2, 2.6, 2);
      }
      case 23 -> {
        for (int j = 0; j < 11; j++) {
          double k = q(.04 * j, .28),
              y = .33 * j + .16,
              x = 2.3 * (1 - k) * (j % 2 == 0 ? 1 : -1),
              z = 1.34 - .31 * j;
          b(x, y, z, 2.3, .25, .38, S);
          b(x, y, z + .2, 2.3, .075, .04, GOLD);
          for (int s = -1; s <= 1; s += 2) d(x + s * 1.1, y + .23, z, .11, L);
        }
        glow(0, 3.92, -1.91, 2, GOLD, h);
        shine(0, 3.92, -1.85, 1.25 * h, L);
        hit(.7, 3.85, L);
      }
      case 24 -> {
        at(1.36 * sin(r), .49 + 1.14 * h + u, 0, .14 * cos(r), 0, 0);
        b(0, 0, 0, .91, .61, .86, W);
        for (int j = 0; j < 12; j++) {
          double k = j * PI / 6;
          p(.58 * cos(k), 2.14, .58 * sin(k), .52, j % 2 == 0 ? RED : GOLD);
          if (j % 3 == 0)
            rod(.39 * cos(k), .27, .39 * sin(k), .67 * cos(k), 2, .67 * sin(k), .043, D);
        }
        sphere(0, 2.23, 0, .91, 1.17, L, RED, 1);
        fire(0, .39, 0, .7);
        end();
        motes(WHITE, 0, 2, 4);
      }
      case 25 -> {
        f(0, 2, 0, .15, 4, W);
        d(0, 4.12, 0, .31, MINT);
        for (int j = 0; j < 4; j++) {
          int s = j % 2 == 0 ? 1 : -1;
          at(0, 1 + j * .76, 0, .11 * s, s * (TAU * q(.11 * j, .38) + .38 * u), 0);
          b(.42 * s, 0, 0, 2.5, .62, .31, D);
          spike(1.65 * s, 0, 0, 2.3 * s, 0, 0, .46, W, L);
          tile(0, 0, .2, .27, GOLD);
          for (int k = 1; k <= 4; k++)
            b(.32 * s * k, 0, .2, .19, .24 * rand(k + j) + .08, .06, MINT);
          end();
        }
        hit(.64, 4, MINT);
      }
      case 26 -> {
        a(0, 1.12, 3, .61, L);
        spike(0, 3, 0, 0, 4.21, 0, .96, RED, D);
        b(0, .57, 1, .61, 1.12, .17, W);
        for (int j = 0; j < 4; j++) {
          at(0, 2.53, 1.06, j * PI / 2 + r * (1 + h), 0, 0);
          b(0, .98, 0, .12, 2, .14, W);
          for (int k = 0; k < 6; k++) b(.26, .66 + .23 * k, 0, .5, .2, .11, k == 5 ? GOLD : L);
          end();
        }
        p(0, 2.53, 1.06, .23, GOLD);
        motes(ICE, .24, 2.3, 4);
      }
      case 27 -> {
        at(0, 1.62 + .71 * h + .22 * sin(r), 0, 0, r * .26, 0);
        spike(0, 0, 0, 0, -1.52, 0, 1.85, S, D);
        b(0, 0, 0, 3.1, .29, 2, J);
        for (int j = -2; j <= 2; j++) {
          double y = 1.72 - .38 * abs(j);
          f(.72 * j, y / 2, 0, .38, y, S);
          spike(.72 * j, y, 0, .72 * j, y + .77, 0, .49, BLUE, ICE);
          b(.72 * j, y - .38, .38, .16, .32, .11, L);
        }
        end();
        wave(h, 3.1, ICE);
        motes(ICE, .1, 2.32, 3);
      }
      case 28 -> {
        double x = -3 * A + 3 * u, y = 3.82 + .27 * x;
        rod(-4, 2.74, 0, 4, 4.9, 0, .07, INK);
        at(x, y, 0, .3 * sin(2 * r), 0, 0);
        rim(0, 0, 0, .22, S);
        b(0, -.57, 0, .12, .81, .14, D);
        b(0, -1.84, 0, 2, 1.66, 1.22, BLUE);
        b(0, -1, 0, 2.23, .22, 1.46, L);
        for (int j = -1; j <= 1; j++) {
          b(j * .61, -1.56, .62, .52, .77, .08, ICE);
          tile(j * .59, -2.31, .66, .32, MINT);
        }
        end();
        motes(ICE, .1, 2.2, 4);
      }
      case 29 -> {
        for (int s = -1; s <= 1; s += 2) {
          b(s * 1.37, 2, 0, .29, 4, .38, W);
          at(s * 1.22, 2, 0, 0, s * 1.5 * h, 0);
          b(-s * .6, 0, 0, 1.2, 3.85, .15, J);
          for (int j = -1; j <= 1; j++) tile(-s * .6, j * 1.16, .11, .71, W);
          p(-s * .97, 0, .23, .12, GOLD);
          end();
        }
        b(0, 4, 0, 3.2, .35, .48, W);
        glow(0, 2, -.46, 2.4, MINT, h);
        for (int j = 0; j < N; j++) {
          double k = (t + rand(j)) % 1;
          tile(cos(j) * k * 3 * h, 2 + 1.74 * sin(k * 6 + j), k, .16 * h, j % 2 == 0 ? PINK : L);
        }
        hit(.48, 2, MINT);
      }
      case 30 -> {
        for (int j = -5; j <= 5; j++) {
          double x = .44 * j, y = 1.42 + rand(j) * 2, k = q(.26 + .025 * (j + 5), .3);
          rod(x, 0, 0, x * .82, y * g, 0, .058, J);
          for (int s = -1; s <= 1; s += 2)
            spike(x * .91, y * .52, 0, x + .36 * s, y * .72, 0, .15, J, MINT);
          d(x * .82 * (1 - k), y + (4 - y) * k - u * 2, 0, .26, ICE);
        }
        ring(4 - 2 * u, .84 * h, .043, MINT);
        hit(.82, 2, ICE);
      }
      case 31 -> {
        for (int j = 0; j < 8; j++) {
          double k = q(j * .048, .4),
              x = (rand(j) - .5) * 4 * (1 - u),
              y = 3.69 * (1 - k) + .63 + .57 * abs(sin(r * 2 + j)) * k,
              z = sin(j * 7);
          sphere(x, y, z, .64 + .25 * k, .84 - .25 * k, MINT, J, .91);
          shine(x - .28, y + .23, z + .63, .34, L);
        }
        wave(h, 3, MINT);
        hit(.82, 1, MINT);
      }
      case 32 -> {
        at(0, Y, 0, -.74 + .21 * sin(3 * r), 0, 0);
        sphere(0, -.72, 0, .97, 1.1, GOLD, W, 1);
        f(0, .95, 0, .16, 2.32, W);
        p(0, -.42, .91, .32, INK);
        for (int j = -2; j <= 2; j++) {
          rod(.07 * j, -1.18, .9, .07 * j, 1.94, .15, .022, L);
          dot(.18 * j, 1.94, .15, .19, GOLD);
        }
        end();
        for (int j = 0; j < 6; j++) {
          double k = (t + j / 6.) % 1, x = 2.4 * cos(j) * k, y = 1 + 3 * k;
          p(x, y, 1, .13, PINK);
          b(x + .1, y + .22, 1, .06, .5, .05, PINK);
        }
        hit(.51, Y, GOLD);
      }
      case 33 -> {
        for (int s = -1; s <= 1; s += 2) {
          rod(0, .33, 0, s * 1.44, 3.96, 0, .19, GOLD);
          rim(1.44 * s, 3.96, 0, .3, GOLD);
        }
        b(0, 3.68, 0, 2.8, .16, .25, W);
        p(0, .47, 0, .32, GOLD);
        for (int j = -6; j <= 6; j++) {
          double x = j * .2, k = abs(sin(31 * r + j)) * .13 * q(.25 + .022 * (j + 6), .13);
          line(x, 3.61, 0, x + k, 2.91, .27, .024, ICE);
          line(x + k, 2.91, .27, x, .46 + 2.39 * abs(x), 0, .024, L);
        }
        for (int j = 0; j < 4; j++) wave((t * 2 + j * .25) % 1, 3, ICE);
      }
      case 34 -> {
        at(0, Y, 0, -.36 * v, .35, 0);
        for (int j = 0; j < 16; j++) {
          double k = j * .164, l = k + .164;
          tube(
              -1.6 * cos(k),
              -1.52 * sin(k),
              0,
              -1.6 * cos(l),
              -1.52 * sin(l),
              0,
              .12 + .0026 * j * j,
              .12 + .0026 * (j + 1) * (j + 1),
              j % 3 == 0 ? GOLD : L,
              L);
        }
        p(-1.6, 0, 0, .22, GOLD);
        end();
        for (int j = 0; j < 4; j++) {
          double k = (t * 2 + .25 * j) % 1;
          loop(1.29 + k, 1.38 + 2 * k, 0, .89 * k, .31 * k, -.58, GOLD, .036);
        }
        hit(.49, 1.5, L);
      }
      case 35 -> {
        b(0, 4, 0, 4.6, .22, .31, D);
        for (int j = -3; j <= 3; j++) {
          at(j * .63, 4, 0, .29 * sin(r * 3 + j) * g, 0, 0);
          double y = -1.14 - .57 * (1 + cos(j));
          f(0, y * .5, 0, .029, -y, GOLD);
          a(y, .14, y - .72, .41, GOLD);
          a(y - .72, .41, y - .81, .44, W);
          p(0, y - .89, 0, .13, RED);
          shine(0, y - .95, .3, .52 * abs(sin(r * 3 + j)), L);
          end();
        }
        wave(h, 3, L);
        wave(u, 3, GOLD);
      }
      case 36 -> {
        for (int s = -1; s <= 1; s += 2) {
          b(s * 1.55, 2, 0, .21, 4, .31, W);
          b(0, 2 + s * 1.67, 0, 3.42, .24, .34, GOLD);
        }
        for (int j = -8; j <= 8; j++) rod(.17 * j, .36, 0, .17 * j, 3.71, 0, .037, L);
        for (int j = 0; j < 17; j++) {
          double k = q(j * .039, .18);
          b(1.4 * (k - 1), .51 + j * .18, .11, 2.8 * k, .17, .1, j % 4 == 0 ? GOLD : VIOLET);
          tile(0, .51 + j * .18, .19, .18 * k, MINT);
        }
        d(1.4 * sin(5 * r), .5 + 3.1 * t, .27, .26, ICE);
        hit(.76, 3.52, ICE);
      }
      case 37 -> {
        for (int s = -1; s <= 1; s += 2) {
          at(0, Y, 0, s * (.72 - .64 * h + .36 * u), 0, 0);
          loop(0, -1.04, 0, .38, .56, 0, GOLD, .1);
          rod(0, -.58, 0, 0, 0, 0, .17, D);
          spike(0, 0, 0, 0, 2, 0, .18, S, L);
          end();
          line(-3 * s, 3, .24, -2 * s * u, 3 - 1.72 * u, .22, .046, PINK);
        }
        p(0, Y, .19, .17, GOLD);
        hit(.54, 3, PINK);
      }
      case 38 -> {
        f(0, 2, 0, .068, 2.9, W);
        rim(.23, .67, 0, .23, GOLD);
        for (int j = 0; j < 16; j++) {
          double k = j * PI / 8 + r, l = k + PI / 8, x = 2 * h + .24;
          rod(0, 3.54, 0, x * cos(k), 2.61, x * sin(k), .052, L);
          v(0, 3.54, 0, L, 1);
          v(x * cos(k), 2.61, x * sin(k), j % 2 == 0 ? PINK : RED, 1);
          v(x * cos(l), 2.61, x * sin(l), RED, 1);
          v(0, 3.54, 0, L, 1);
          double y = (j * .618 + 4 * t) % 1;
          line(2.39 * cos(k), 4.4 - 4 * y, sin(k), 2.39 * cos(k), 4.72 - 4 * y, sin(k), .02, ICE);
        }
        hit(.56, 3, ICE);
      }
      case 39 -> {
        for (int j = 0; j < 9; j++) {
          double k = j * TAU / 9 + r;
          at(2.36 * cos(k), 1.3 + .55 * sin(2 * k) + 2.14 * u, 1.28 * sin(k), .23 * sin(k), k, 0);
          sphere(0, 0, 0, .39, .6, L, RED, 1);
          for (int s = -1; s <= 1; s += 2) f(0, s * .51, 0, .29, .17, D);
          d(0, -.81, 0, .16, GOLD);
          glow(0, 0, .41, .71, GOLD, .7);
          end();
        }
        motes(GOLD, .34, 2.4, 4);
      }
      case 40 -> {
        for (int j = 0; j < 9; j++) {
          double l = j * TAU / 9;
          at(0, 0, 0, 0, l, 0);
          for (int k = 0; k < 7; k++) {
            double x = 2.32 - k * k * .038 * h, y = k * .56 * g;
            tube(x, y, 0, 2.32 - (k + 1) * (k + 1) * .038 * h, y + .56 * g, 0, .16, .14, J, D);
            spike(x, y, 0, x - .66, y + .36, 0, .17, J, L);
          }
          end();
        }
        hit(.56, 3.82, MINT);
      }
      case 41 -> {
        b(0, 2, 0, 1.58, 1.53, 1.13, S);
        b(0, 3.36, 0, 1.15, .93, 1, D);
        tile(0, 2, .66, .69, GOLD);
        d(0, 2, .79, .27, ICE);
        for (int s = -1; s <= 1; s += 2) {
          b(.47 * s, .73, 0, .66, 1.42, .76, S);
          double y = 3 - 2.44 * h + u;
          b(s * 1.29, 2.62, 0, .81, .83, .96, D);
          rod(s * 1.29, 2.6, 0, s * 1.65, y, .58, .52, S);
          b(s * 1.65, y, .65, .91, .97, .91, S);
          tile(s * 1.65, y, 1.16, .44, ICE);
        }
        hit(.53, .34, ICE);
      }
      case 42 -> {
        at(3.41 - 7 * t, 1.48 + .52 * v, 0, -8 * t, .24, 0);
        p(0, 0, 0, 1.38, S);
        for (int j = 0; j < 30; j++) {
          double y = 2 * j / 30. - 1, k = j * 2.4, x = sqrt(1 - y * y);
          b(x * cos(k) * 1.24, y * 1.24, x * sin(k) * 1.24, .58, .53, .55, j % 4 == 0 ? D : S);
        }
        end();
        hit(.47, .29, S);
      }
      case 43 -> {
        for (int j = -5; j <= 5; j++) {
          double x = j * .44, y = (.93 + rand(j) * 2.56) * q(.04 * abs(j), .29);
          spike(x, .1, sin(j), x * 1.21, y, sin(j), .53, VIOLET, ICE);
        }
        at(0, 3.16 - .97 * h + u, .95, 1.42 * A - .74 * h, 0, 0);
        b(0, -.55, 0, .15, 2.32, .18, W);
        for (int s = -1; s <= 1; s += 2) spike(0, .49, 0, 1.4 * s, .12, 0, .29, GOLD, L);
        end();
        hit(.54, 2.26, ICE);
      }
      case 44 -> {
        at(0, 1.92, 0, 0, 0, -.69);
        for (int j = 0; j < 4; j++) {
          at(0, 0, 0, (j % 2 == 0 ? 1 : -1) * PI * (h + .5 * u), 0, 0);
          double x = .48 + j * .51;
          for (int k = 0; k < 4; k++) {
            at(0, 0, 0, k * PI / 2, 0, 0);
            b(.21, x, 0, 2 * x - .39, .14, .53, S);
            b(.21, x, .28, 2 * x - .39, .05, .05, J);
            end();
          }
          end();
        }
        d(0, 0, 0, .27, GOLD);
        end();
        hit(.56, 2, GOLD);
      }
      case 45 -> {
        for (int s = -1; s <= 1; s += 2) {
          b(s * 1.38, 2, -1.4, .57, 4, .69, S);
          spike(s * 1.38, 4, -1.4, s * 1.38, 4.81, -1.4, .51, BLUE, L);
          rod(
              s * 1.38,
              3.46,
              -1.4,
              s,
              .43 + 2.9 * cos(1.57 * h),
              -1.4 + 2.9 * sin(1.57 * h),
              .088,
              ICE);
        }
        at(0, .43, -1.4, 0, 0, h * PI / 2);
        for (int j = 0; j < 10; j++) b(0, .16 + .29 * j, 0, 2.3, .28, .25, j % 2 == 0 ? ICE : BLUE);
        end();
        hit(.55, .32, ICE);
      }
      case 46 -> {
        for (int j = -4; j <= 4; j++)
          for (int k = -2; k <= 2; k++) {
            double x = .53 * j, z = .57 * k, y = q(.24 + .042 * abs(j), .13) * (1 - u);
            b(x, .13, z, .51, .25, .54, INK);
            spike(x, .25, z, x * .69, .26 + y * (2.53 + rand(j + k)), z, .26, D, VIOLET);
            tile(x, .15, z + .28, .12, PINK);
          }
        hit(.4, .25, VIOLET);
      }
      case 47 -> {
        at(0, -2 * A + .3 * sin(r), 0, 0, .53 * sin(r), 0);
        a(.2, 1, .55, .82, W);
        a(.55, .82, 1.71, .4, GOLD);
        b(0, 2.29, 0, 1.37, 1.17, 1, J);
        tile(0, 2.29, .59, .63, GOLD);
        for (int s = -1; s <= 1; s += 2) {
          rim(s * .99, 2.31, 0, .4, L);
          rod(s * .56, 1.37, 0, s * 1.25, 1.79, 0, .29, GOLD);
        }
        d(0, 3.23 + .69 * h, 0, .49, MINT);
        end();
        for (int j = 0; j < 4; j++) wave((t * 2 + j * .25) % 1, 3, ICE);
        motes(ICE, .16, 1.85, 4);
      }
      case 48 -> {
        a(.12, 1.02, 3, .52, L);
        for (int j = 0; j < 3; j++) f(0, .54 + j * .85, 0, .97 - .14 * j, .31, RED);
        f(0, 3, 0, .84, .24, D);
        spike(0, 3.94, 0, 0, 4.56, 0, .84, D, GOLD);
        for (int j = 0; j < 6; j++)
          f(.56 * cos(j * PI / 3), 3.52, .56 * sin(j * PI / 3), .049, .88, GOLD);
        p(0, 3.56, 0, .37, GOLD);
        for (int s = -1; s <= 1; s += 2)
          line(0, 3.56, 0, s * 4 * cos(2 * r), 3.56, 2 * s * sin(2 * r), .23 * h, L);
        hit(.37, 3.54, GOLD);
      }
      case 49 -> {
        for (int s = -1; s <= 1; s += 2) {
          rod(0, 3.43, -.47, s * 2, .11, -.47, .17, W);
          for (int j = 0; j < 16; j++) {
            double k = j / 16.;
            b(s * 2 * k, 3.42 - 3.28 * k, -.81, .2, .26, 2.14, j % 4 == 0 ? W : L);
          }
          rod(0, 3.43, .34, s * 2.68, .07, 1, .042, GOLD);
        }
        for (int j = 0; j < 7; j++)
          p(.85 * cos(j * TAU / 7), .21, 1 + .57 * sin(j * TAU / 7), .23, S);
        fire(0, .29, 1, 1.19 * h);
        motes(GOLD, .37, 1, 3.14);
        wave(h, 2.81, GOLD);
      }
    }
    end();
  }
}
