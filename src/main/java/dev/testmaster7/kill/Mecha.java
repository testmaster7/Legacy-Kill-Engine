package dev.testmaster7.kill;

import static java.lang.Math.*;

import org.joml.Matrix4f;

final class Mecha extends Cinema {
  static final int D = 0x21283b, S = 0x7385a1, W = 0xe5efff, H = 0xff8033;
  final Matrix4f home = new Matrix4f();

  void frame(double x, double y, double z, double a, double scale) {
    pose.pose()
        .set(home)
        .translate((float) x, (float) y, (float) z)
        .rotateZ((float) a)
        .scale((float) scale);
  }

  void resetFrame() {
    pose.pose().set(home);
  }

  double at(double start, double duration) {
    return ease((t - start) / duration);
  }

  void plate(double x, double y, double z, double w, double h, double d, double a, int c) {
    cube(x, y, z, w, h, d, a, 0, c, 1, 0, 0);
  }

  void hub(double x, double y, double z, double r, int c) {
    tube(x, y, z - r * .5, x, y, z + r * .38, r, r * .91, D, S);
    tube(x, y, z + r * .38, x, y, z + r * .54, r * .74, r * .62, S, D);
    dot(x, y, z + r * .54, r * .45, c);
    glow(x, y, z + r * .81, r * .78, c, .65);
  }

  void fin(double x, double y, double X, double Y, double z, double r, int c) {
    spike(x, y, z, X, Y, z, r, c, W);
    line(x, y, z + r * .6, X, Y, z, .019, c);
  }

  void exhaust(double x, double y, double a, double r, int c) {
    double l = r * (3.6 + .6 * cos(87 * t + x * 4));
    spike(x, y, 0, x + l * cos(a), y + l * sin(a), 0, r, WHITE, c);
    glow(x, y, .07, r * 2, c, .81);
  }

  void hit(double start, double y, int c) {
    double p = (t - start) / .38;
    flash(0, y, .62, p * 1.52, 1.92, c);
    burst(p, y, 3, c, W);
    wave(p, 2.7, c);
  }

  void gear(double x, double y, double z, double r, double a, int c) {
    hub(x, y, z, r * .48, c);
    loop(x, y, z, r * .83, r * .83, 0, S, .118 * r);
    for (int k = 0; k < 12; k++) {
      double b = a + k * PI / 6, u = r * cos(b), v = r * sin(b);
      plate(x + u * .97, y + v * .97, z, .26 * r, .25 * r, r * .32, b, k % 3 == 0 ? c : D);
      if (k % 2 == 0) rod(x, y, z, x + .82 * u, y + .82 * v, z, .125 * r, S);
    }
  }

  void jet(double x, double y, double z, double a, double scale, int c) {
    frame(x, y, z, a, scale);
    for (int s = -1; s <= 1; s += 2) {
      fin(0, .13 * s, -.94, 1.04 * s, 0, .31, W);
      rod(-.72, .39 * s, 0, .15, .39 * s, 0, .22, D);
      exhaust(-.77, .39 * s, PI, .16, c);
      fin(-.63, s * .41, -1, s * .71, .09, .13, c);
    }
    tube(-.78, 0, 0, 1.13, 0, 0, .31, .035, S, W);
    plate(.14, 0, .19, .63, .24, .17, 0, c);
    resetFrame();
  }

  void play(int i) {
    home.set(pose.pose());
    try {
      double e = at(0, .29),
          p = at(.36, .21),
          q = at(.57, .32),
          f = at(.78, .22),
          a = t * TAU,
          b = sin(PI * p),
          j = sin(PI * q);
      switch (i) {
        case 0 -> {
          double y = 5.4 - 1.37 * e + .33 * j + f;
          for (int s = -1; s <= 1; s += 2) {
            rod(0, y, 0, s * 2.78, y, 0, .15, S);
            for (int k = 0; k < 5; k++) {
              double x = s * (.91 + .42 * k);
              box(x, y, 0, .39, e * .92, .18, BLUE);
              for (int l = -1; l <= 1; l++) box(x, y + .26 * l, .1, .36, .018, .03, ICE);
            }
          }
          tube(0, y + .45, 0, 0, y - .57, 0, .71, .39, S, D);
          for (int k = 0; k < 3; k++) ring(y - .29 * k, .68 - .09 * k, .065, ICE);
          shine(0, y - .61, .22, .7 * b, ICE);
          line(0, y - .57, 0, 0, .1, 0, .32 * j, ICE);
          hit(.565, .22, ICE);
        }
        case 1 -> {
          frame(-4 + 2 * e - .36 * j, 1.4, 0, .34, 1);
          box(-.31, 0, 0, 1.44, 1, .85, D);
          for (int s = -1; s <= 1; s += 2) {
            box(.85, s * .32, 0, 2.03, .22, .43, W);
            box(.92, s * .18, .16, 1.87, .056, .12, MINT);
            for (int k = 0; k < 5; k++)
              plate(-.84 + k * .28, s * .47, .41, .14, .45, .15, -.3, GOLD);
          }
          hub(-.26, 0, .51, .39, MINT);
          double x = .1 + 1.8 * p + 4 * at(.57, .12);
          fin(x - .8, 0, x + .46, 0, 0, .14, MINT);
          line(0, 0, 0, x, 0, 0, .11 * (b + j), MINT);
          resetFrame();
          hit(.57, 2.1, MINT);
        }
        case 2 -> {
          for (int k = 0; k < 9; k++) {
            double u = at(.14 + k * .048, .36),
                x = (k - 4) * .72 * (1 - u),
                y = 4.45 - 3.37 * u + sin(u * PI) * .59;
            if (u < 1) {
              frame(x, y, rand(k) - .5, -PI / 2 + atan2(4 - k, 5), .73);
              tube(-.42, 0, 0, .22, 0, 0, .14, .14, S, W);
              fin(.22, 0, .54, 0, 0, .16, RED);
              for (int s = -1; s <= 1; s += 2) fin(-.31, 0, -.56, .26 * s, 0, .12, D);
              exhaust(-.43, 0, PI, .22, H);
              resetFrame();
            }
            flash(0, 1.08, .34, (t - .5 - k * .048) * 7, 1.4, H);
          }
          burst(q, 1, 3, GOLD, RED);
        }
        case 3 -> {
          double y = 5.53 - 1.4 * e - 2 * p + 2 * q;
          tube(0, y, 0, 0, y + 1.87, 0, .56, .78, D, S);
          for (int k = 0; k < 4; k++) ring(y + .28 * k, .72, .11, k % 2 == 0 ? GOLD : D);
          for (int k = 0; k < 19; k++) {
            double u = k / 19., r = (1 - u) * .8;
            ring(y - u * 1.89, r, .105, S);
            dot(r * cos(59 * t - u * 14), y - u * 1.89, r * sin(59 * t - u * 14), r * .23, H);
          }
          hit(.55, .23, GOLD);
        }
        case 4 -> {
          double x = -4.6 + 2.55 * e + 2.13 * p - 4 * q;
          frame(x, 1.85 + .37 * b, 0, -.19 * b, 1);
          tube(-1.46, 0, 0, -.47, 0, 0, .63, .48, RED, D);
          exhaust(-1.46, 0, PI, .36, H);
          box(-.12, 0, 0, 1.21, 1.54, .98, RED);
          for (int k = 0; k < 4; k++) {
            double y = k * .4 - .6;
            box(.5, y, 0, .57, .36, 1.06, W);
            hub(.44, y, .56, .14, H);
          }
          plate(-.18, -.34, .62, .89, .42, .44, .56, D);
          resetFrame();
          hit(.54, 1.83, H);
        }
        case 5 -> {
          double x = 4.7 * t - 2.4, y = 4.1 - .7 * sin(a * .5);
          jet(x, y, -.74, -.22 * cos(a * .5), 1.36, ICE);
          for (int k = 0; k < 5; k++) {
            double u = at(.29 + k * .065, .21), X = (.29 + k * .065) * 4.7 - 2.4;
            if (u > 0 && u < 1) {
              double Y = 3 - 2.67 * u * u;
              hub(X, Y, 0, .19, H);
              line(X, Y, 0, X, Y + .61, 0, .04, GOLD);
            }
            flash(X, .32, .2, (t - .5 - k * .065) * 5, 1.32, H);
          }
          wave(q, 3, H);
        }
        case 6 -> {
          for (int s = -1; s <= 1; s += 2) {
            double x = s * (4 - 1.89 * e - 1.68 * p + q);
            frame(x, 2, 0, 0, 1);
            gear(0, 0, 0, .84, -s * 34 * t, RED);
            for (int k = 0; k < 12; k++) {
              double u = k * PI / 6 - s * 34 * t;
              fin(
                  .71 * cos(u),
                  .71 * sin(u),
                  1.19 * cos(u + s * .39),
                  1.19 * sin(u + s * .39),
                  .12,
                  .135,
                  W);
            }
            rod(0, 0, -.31, s * 3, 1, -.31, .42, D);
            resetFrame();
          }
          hit(.49, 2, RED);
        }
        case 7 -> {
          double y = 5.2 - 1.49 * e + .35 * f;
          tube(0, y - .32, 0, 0, y + .43, 0, 1.65, .46, S, W);
          sphere(0, y + .28, 0, .67, .49, ICE, BLUE, 1);
          for (int k = 0; k < 12; k++) {
            double u = a + k * PI / 6;
            dot(1.49 * cos(u), y - .24, 1.49 * sin(u), .145, MINT);
          }
          double h = (y - .36) * p * (1 - f);
          if (h > .01) tube(0, y - .34, 0, 0, y - .34 - h, 0, .33, 1.37, MINT, ICE);
          for (int k = 0; k < 13; k++) {
            double u = (k / 13. + t * 2) % 1;
            ring(y - .34 - u * h, .34 + u, .037, MINT);
          }
          for (int k = 0; k < 16; k++)
            dot(sin(k * 3) * .62, .17 + 3 * at(.4 + .018 * k, .29), cos(k * 3) * .62, .14, S);
        }
        case 8 -> {
          for (int s = -1; s <= 1; s += 2) {
            frame(0, 2.47, -.27, s * (1.15 - e * .61 - .91 * p + .76 * q), 1);
            rod(-2.8, 0, 0, -.77, 0, 0, .29, D);
            for (int k = 0; k < 6; k++) box(-1 - .26 * k, 0, 0, .14, .37, .37, GOLD);
            box(-.66, 0, 0, .26, 1, .45, S);
            fin(-.49, 0, 2.92, 0, 0, .27, s > 0 ? PINK : ICE);
            line(-.44, .08, .23, 2.91, 0, .01, .053, W);
            resetFrame();
          }
          hit(.47, 2.47, PINK);
        }
        case 9 -> {
          double x = -4.7 + 3.21 * e - .34 * j - 2 * f;
          frame(x, .81, 0, 0, 1);
          box(0, 0, 0, 2.84, .71, 1.34, D);
          for (int k = 0; k < 5; k++) gear(.52 * k - 1.04, -.23, .73, .31, -16 * e, H);
          plate(-.24, .61, 0, 1.55, .69, 1, .08, 0x81ac89);
          tube(.23, .65, 0, 1.69 - .39 * j, .94, 0, .21, .12, S, D);
          box(-.45, 1.05, 0, .6, .28, .72, D);
          box(-.45, 1.06, .38, .44, .083, .05, RED);
          line(1.52, .91, 0, 5, 1.61, 0, .13 * j, H);
          resetFrame();
          hit(.57, 1.77, GOLD);
        }
        case 10 -> {
          double y = 5.5 - 2 * e - .63 * p + 2 * q;
          tube(0, y, 0, 0, 5.8, 0, .11, .11, S, D);
          hub(0, y, 0, .47, GOLD);
          for (int k = 0; k < 4; k++) {
            double u = k * PI / 2 + .36 + a * .24, x = cos(u), z = sin(u), r = 1.42 - .68 * p;
            rod(0, y, 0, x * r, y - .61, z * r, .34, D);
            rod(x * .21, y, 0, x * r, y - .49, z * r, .11, GOLD);
            hub(x * r, y - .61, z * r, .24, H);
            spike(x * r, y - .64, z * r, x * (r - .69), y - 1.87, z * (r - .69), .24, S, W);
          }
          sphere(0, y - 1.31, 0, .47 * p, .47 * p, GOLD, H, .87);
          flash(0, 1.61, .4, (t - .51) * 6, 1.8, GOLD);
        }
        case 11 -> {
          double y = 4.6 - 1.1 * e - 2.91 * p + q;
          frame(.12, y, 0, -.23 * (1 - p), 1);
          box(-.54, 1.23, 0, 1, 1.6, 1.09, D);
          plate(.04, .82, 0, .35, 1.18, 1.26, .27, BLUE);
          hub(-.49, .24, .64, .5, ICE);
          tube(-.89, 0, 0, 1.09, 0, 0, .57, .39, BLUE, W);
          for (int k = 0; k < 7; k++) box(k * .329 - .93, -.48, 0, .29, .19, 1.2, D);
          for (int k = 0; k < 3; k++) plate(.45 + .21 * k, .08, .48, .1, .46, .11, .26, ICE);
          resetFrame();
          hit(.55, .2, ICE);
        }
        case 12 -> {
          for (int s = -1; s <= 1; s += 2) {
            double x = 2.19 * s, y = .31 + 2.74 * e - q;
            tube(x, .1, 0, x, y, 0, .37, .16, D, S);
            for (int k = 0; k < 8; k++)
              tube(x, y * k / 9, 0, x, y * k / 9 + .13, 0, .48, .46, H, GOLD);
            sphere(x, y, 0, .51, .47, W, S, 1);
            if (p > 0 && q < 1)
              for (int k = 0; k < 3; k++) arc(x, y, 0, 1.63, .12 * k, .05 * (1 - q), s * k + 31);
          }
          shine(0, 1.63, 0, p * (1 - q), VIOLET);
          hit(.59, 1.63, VIOLET);
        }
        case 13 -> {
          frame(3.4 - 5.85 * t, 3.62 - .61 * b, -.7, .15 * cos(a), 1);
          sphere(0, 0, 0, 1.03, .53, S, D, 1);
          sphere(-.55, .07, .18, .59, .43, ICE, BLUE, 1);
          fin(.39, 0, 2.07, .39, 0, .29, S);
          hub(1.85, .33, .11, .22, H);
          box(0, .6, 0, .14, .56, .14, D);
          rod(
              2 * cos(62 * t),
              .83,
              2 * sin(62 * t),
              -2 * cos(62 * t),
              .83,
              -2 * sin(62 * t),
              .11,
              S);
          for (int s = -1; s <= 1; s += 2) rod(-.86, -.64, s * .43, .8, -.64, s * .43, .09, W);
          resetFrame();
          for (int k = 0; k < 6; k++) {
            double u = at(.3 + k * .055, .13), x = 3.4 - 5.85 * (.3 + k * .055);
            if (u > 0 && u < 1)
              line(x * (1 - u), 3 - 2.7 * u, 0, x * (1.18 - u), 3.5 - 2.7 * u, 0, .08, H);
            flash(0, .3, 0, (t - .43 - k * .055) * 8, 1.16, H);
          }
          wave(q, 2.75, GOLD);
        }
        case 14 -> {
          for (int s = -1; s <= 1; s += 2) {
            frame(s * (4 - 2.18 * e), 2, -.24, s * (.14 + .13 * j), 1);
            box(0, 0, 0, 1.53, 3.23, .83, D);
            for (int k = 0; k < 2; k++) {
              double y = k * 1.48 - .74, r = .55 + .051 * cos(76 * t);
              tube(0, y, .39, 0, y, .59, r, r, S, D);
              loop(0, y, .61, r, r, 0, PINK, .057);
              hub(0, y, .64, .28, PINK);
              double u = (t * 4 + .5 * k) % 1;
              loop(-s * .85 * u, y, .69 + u, r + .62 * u, r + .62 * u, 0, VIOLET, .056 * (1 - u));
            }
          }
          resetFrame();
          hit(.48, 2, PINK);
        }
        case 15 -> {
          frame(0, 4.78 - 1.16 * e + .69 * q, -.47, .21 * sin(a), 1);
          for (int k = 0; k < 16; k++) {
            double u = PI * k / 15;
            plate(.95 * cos(u), .95 * sin(u), 0, .49, .26, .64, u, RED);
          }
          for (int s = -1; s <= 1; s += 2) {
            box(s * .95, -.42, 0, .49, .96, .64, RED);
            box(s * .95, -1.06, 0, .51, .41, .68, W);
            if (b > .01) arc(.95 * s, -1, 0, -2.39, .13, .06 * b, s + 7);
          }
          resetFrame();
          for (int k = 0; k < 28; k++) {
            double u = at(.24 + .17 * rand(k), .35),
                x = (rand(k) - .5) * 5.6 * (1 - u) + cos(k) * u;
            plate(x, .24 + u * (2.25 + rand(k + 31)), sin(k), .24, .16, .27, k + a * u, S);
          }
          hit(.53, 1.4, RED);
        }
        case 16 -> {
          for (int s = -1; s <= 1; s += 2) {
            double x = s * (4.3 - 2 * e - 1.91 * p + 1.5 * q);
            tube(x, 2, 0, s * 5, 2, 0, .47, .85, W, D);
            box(x, 2, 0, .64, 3, 1.25, S);
            for (int k = 0; k < 8; k++)
              plate(x, 3.29 - k * .36, .65, .54, .19, .06, -s * .41, k % 2 == 0 ? GOLD : D);
            for (int h = -1; h <= 1; h += 2) rod(x, 2 + h, 0, s * 4, 2 + h, 0, .21, GOLD);
          }
          hit(.54, 2, GOLD);
        }
        case 17 -> {
          frame(0, 2.28, -1.09, 0, e);
          tube(0, 0, -1, 0, 0, 0, 1.31, 1.93, D, S);
          loop(0, 0, .1, 1.73, 1.73, 0, ICE, .075);
          for (int k = 0; k < 15; k++) {
            double u = k * TAU / 15 + a * 2 + 19 * p;
            plate(1.03 * cos(u), 1.03 * sin(u), .16, 1.3, .31, .23, u + .35, k % 3 == 0 ? BLUE : W);
          }
          hub(0, 0, .24, .55, ICE);
          for (int k = 0; k < 6; k++) {
            double u = (k / 6. + t * 3) % 1, r = .49 + 1.06 * u;
            loop(0, 0, .7 + 1.71 * u, r, r, 0, ICE, .046 * p * (1 - f));
          }
          resetFrame();
          hit(.58, 2.28, ICE);
        }
        case 18 -> {
          for (int k = 0; k < 6; k++) {
            double u = a + PI * k / 3,
                r = 4 - 1.88 * e - 1.32 * p + 3 * q,
                x = r * cos(u),
                y = 2.37 + r * sin(u);
            frame(x, y, .37 * sin(2 * u), u, .79);
            hub(0, 0, 0, .44, MINT);
            for (int s = -1; s <= 1; s += 2) {
              fin(0, 0, .49, .58 * s, .03, .18, W);
              exhaust(.29, s * .31, 0, .08, MINT);
            }
            resetFrame();
            line(
                x,
                y,
                0,
                r * cos(u + PI / 3),
                2.37 + r * sin(u + PI / 3),
                0,
                .043 * e * (1 - q),
                MINT);
          }
          hit(.55, 2.37, MINT);
        }
        case 19 -> {
          frame(0, 2.36, -.57, 0, e);
          loop(0, 0, 0, 1.97, 1.97, 0, GOLD, .12);
          gear(-.73, -.46, 0, .77, -a, GOLD);
          gear(.55, -.78, 0, .55, a * 1.4, H);
          for (int k = 0; k < 12; k++) {
            double u = k * PI / 6;
            plate(1.72 * cos(u), 1.72 * sin(u), .19, .26, .08, .15, u, W);
          }
          double u = PI / 2 + 5.24 * (1 - p) - q * PI;
          fin(0, 0, 1.63 * cos(u), 1.63 * sin(u), .26, .14, RED);
          fin(0, 0, 0, 1.37, .25, .19, GOLD);
          hub(0, 0, .34, .21, W);
          resetFrame();
          hit(.57, 3.94, GOLD);
        }
        case 20 -> {
          double x = -4 + 1.79 * e + 2.69 * p - 2.49 * q, y = 2.83 - .88 * p;
          gear(-2.73, 2.99, -.24, .58, a + 8 * p - 8 * q, H);
          for (int k = 0; k < 15; k++) {
            double u = k / 15.;
            loop(
                -2.7 + (x + 2.7) * u,
                2.99 + (y - 2.99) * u - .35 * sin(u * PI) * q,
                0,
                .15,
                .05 + .035 * (k % 2),
                -.3,
                S,
                .037);
          }
          frame(x, y, 0, -.32, 1);
          tube(-.36, 0, 0, .56, 0, 0, .18, .13, D, W);
          for (int s = -1; s <= 1; s += 2) fin(.65, 0, -.09, .53 * s * p, 0, .17, GOLD);
          resetFrame();
          hit(.54, 1.91, H);
        }
        case 21 -> {
          for (int s = -1; s <= 1; s += 2) {
            double x = s * 1.72 * e;
            box(x, 2.5, 0, .26, 5, .42, D);
            for (int k = 0; k < 13; k++)
              box(x, k * .39, .22, .21, .22, .06, k / 13. < p ? MINT : S);
          }
          double y = .37 + 3.68 * p - 2.3 * q;
          box(0, y, 0, e * 3.3, .37, 1.84, S);
          for (int k = 0; k < 8; k++)
            plate((k - 3.5) * .36 * e, y, .93, .21, .26, .09, .46, k % 2 == 0 ? D : GOLD);
          for (int s = -1; s <= 1; s += 2)
            exhaust(1.26 * s * e, y - .19, -PI / 2, .09 + .22 * b, MINT);
          hit(.56, 4.23, MINT);
        }
        case 22 -> {
          for (int s = -1; s <= 1; s += 2) {
            frame(0, 2.23 + .42 * j, -.47, s * (.74 * e - .83 * p + .43 * q), 1);
            if (s < 0) pose.pose().rotateY((float) PI);
            rod(0, 0, 0, 2.35, 0, 0, .24, S);
            for (int k = 0; k < 7; k++) {
              double x = .29 * k + .32;
              fin(x, 0, x + .58, -(.73 + k * .185) * (1 - .76 * p), 0, .23, k % 2 == 0 ? W : BLUE);
              hub(x, 0, .14 * s, .132, ICE);
            }
            resetFrame();
            for (int k = 0; k < 6; k++) {
              double u = at(.36 + .03 * k, .23);
              if (u > 0 && u < 1)
                fin(s * (2.21 - .22 * k) * (1.28 - u), 3.42 - 2 * u, 0, 1, -.12, .09, ICE);
            }
          }
          hub(0, 2.23, 0, .51, ICE);
          hit(.61, 1, ICE);
        }
        case 23 -> {
          double y = 5.88 - 3.63 * e + .38 * j;
          tube(0, y - 1.49, 0, 0, y + 1.49, 0, .94, .94, D, S);
          for (int s = -1; s <= 1; s += 2) {
            ring(y + s * 1.49, 1.02, .13, W);
            tube(0, y + s * 1.49, 0, 0, y + s * 1.72, 0, .46, .42, GOLD, H);
          }
          for (int k = 0; k < 8; k++)
            box(0, y - 1.11 + .31 * k, .95, 1, .24, .08, k < 8 * (at(.14, .43) - q) ? MINT : D);
          for (int k = 0; k < 7; k++) {
            double u = k * TAU / 7 + a;
            if (j > .02) arc(0, y, 3.46 * cos(u), y + 3.46 * sin(u), 1, .065 * j, k);
          }
          hit(.57, y, MINT);
        }
        case 24 -> {
          for (int s = -1; s <= 1; s += 2) {
            for (int k = 0; k < 6; k++) {
              double r = 3.88 - 1.58 * e - 1.68 * p + 2.4 * q, x = s * r, y = .47 + .69 * k;
              hub(x, y, 0, .22, RED);
              hub((k - 2.5) * .76, 2.23 + x, -.37, .19, ICE);
              if (s > 0) {
                line(x, y, 0, -x, y, 0, .045 * e * (1 - f), RED);
                line(
                    (k - 2.5) * .76,
                    2.23 + x,
                    -.37,
                    (k - 2.5) * .76,
                    2.23 - x,
                    -.37,
                    .043 * e * (1 - f),
                    ICE);
              }
            }
          }
          hit(.55, 2.23, W);
        }
        case 25 -> {
          double y = -1.78 + 3.97 * e + .19 * sin(54 * t) * b + 4.51 * q;
          tube(0, y - 1, 0, 0, y + .8, 0, .51, .51, S, W);
          spike(0, y + .8, 0, 0, y + 1.89, 0, .52, RED, W);
          hub(0, y + .35, .52, .27, BLUE);
          for (int s = -1; s <= 1; s += 2) {
            fin(.4 * s, y - .62, 1.14 * s, y - 1.39, 0, .36, RED);
            tube(s * .63, y - 1.08, 0, s * .63, y - .2, 0, .21, .13, D, S);
            exhaust(s * .63, y - 1.08, -PI / 2, .09 + .25 * p, H);
          }
          exhaust(0, y - 1, -PI / 2, .16 + .42 * p, GOLD);
          hit(.56, .39, H);
        }
        case 26 -> {
          double y = 4.8 - 2.24 * e - .89 * p + q;
          sphere(0, y, 0, .86, .51, S, D, 1);
          hub(0, y, .71, .38, RED);
          for (int k = 0; k < 8; k++) {
            double u = k * PI / 4 + .32 + .28 * sin(a),
                x = cos(u),
                z = sin(u) * .62,
                r = 2.51 - 1.39 * p + q;
            rod(x * .52, y, 0, x * 1.68, y + .5, z * 1.68, .23, D);
            hub(x * 1.68, y + .5, z * 1.68, .19, H);
            spike(
                x * 1.68,
                y + .5,
                z * 1.68,
                x * r,
                .19 + abs(sin(19 * t + k)) * (1 - p),
                z * r,
                .22,
                S,
                RED);
          }
          line(0, y, .74, 0, .18, .62, .19 * j, RED);
          hit(.57, .18, RED);
        }
        case 27 -> {
          double u = -1.06 + .26 * e + 1.61 * at(.31, .47) - .49 * f,
              x = 3.14 * sin(u),
              y = 4.71 - 3.14 * cos(u);
          box(0, 4.79, 0, 5.12, .23, .45, GOLD);
          hub(0, 4.71, 0, .37, H);
          for (int k = 1; k <= 10; k++)
            loop(x * k / 10, 4.71 + (y - 4.71) * k / 10, 0, .069 + .044 * (k % 2), .19, u, D, .056);
          sphere(x, y, 0, .82, .82, S, D, 1);
          for (int k = 0; k < 9; k++) {
            double h = k * TAU / 9 + a;
            fin(
                x + .71 * cos(h),
                y + .71 * sin(h),
                x + 1.09 * cos(h),
                y + 1.09 * sin(h),
                0,
                .16,
                H);
          }
          hub(x, y, .74, .32, GOLD);
          hit(.52, 1.56, H);
        }
        case 28 -> {
          for (int s = -1; s <= 1; s += 2) rod(.75 * s, .14, -6, .75 * s, .14, 2, .16, S);
          for (int k = 0; k < 9; k++) box(0, .07, 2 - k * .9, 2.24, .13, .22, D);
          frame(0, .22, -5 + 4.18 * e + 1.76 * p + 1.16 * q, 0, .4 + .6 * e);
          box(0, 1.32, -2, 2.36, 2.57, 4, D);
          box(0, 1.96, .09, 2.13, .86, .19, BLUE);
          box(0, 1.96, .19, .14, .86, .14, W);
          box(0, 1.19, .26, 2.51, .34, .55, RED);
          for (int s = -1; s <= 1; s += 2) {
            hub(.78 * s, .72, .34, .28, GOLD);
            shine(.78 * s, .72, .57, .48, GOLD);
          }
          for (int k = 0; k < 8; k++) plate((k - 3.5) * .27, .28, .34, .14, .49, .32, -.26, S);
          resetFrame();
          hit(.54, 1.24, GOLD);
        }
        case 29 -> {
          double u = at(.17, .52), y = .24 + 3.5 * u, x = 1.35 * sin(u * PI * 8);
          for (int s = -1; s <= 1; s += 2) box(s * 2.12, 2, 0, .23, 4 * e, .38, S);
          box(0, y + .54, 0, 4.29 * e, .17, .24, D);
          box(x, y + .46, 0, .64, .62, .56, W);
          tube(x, y + .24, 0, x, y, 0, .23, .06, S, H);
          shine(x, y, .17, .29, MINT);
          for (int k = 0; k < 18 * u; k++) {
            double r = 1.46 - .48 * cos(k * .71), v = at(.7 + .006 * k, .16);
            frame(sin(k) * v * 2.61, .21 + .19 * k - v, -.29, v * k, 1);
            ring(0, r, .088, k % 4 == 0 ? MINT : BLUE);
            resetFrame();
          }
          hit(.71, 1.89, MINT);
        }
        case 30 -> {
          frame(-3.92 + 2.09 * e + 1.32 * p - 1.41 * q, .99 + .31 * b, 0, -.16 * b, 1);
          for (int k = 0; k < 3; k++) {
            double x = k * .73 - .73;
            gear(x, -.36, 0, .48, -a * 2, GOLD);
            rod(x, -.35, -.14, 0, .56, -.14, .22, S);
          }
          box(0, .64, 0, 1.57, .77, .87, H);
          hub(0, .62, .46, .33, ICE);
          for (int s = -1; s <= 1; s += 2) {
            rod(.76, .62, 0, 1.18, .62 + s * .36, 0, .21, D);
            fin(1.18, .62 + s * .36, 1.8, .62 + s * (.92 - .91 * p), 0, .22, S);
          }
          resetFrame();
          hit(.55, 1.61, H);
        }
        case 31 -> {
          double y = 2.41 + 2.93 * (1 - e);
          for (int s = -1; s <= 1; s += 2) {
            frame(s * 1.83, y, 0, -s * .48 * p, 1);
            box(0, 0, 0, .85, 2.44, .68, D);
            for (int k = 0; k < 5; k++) {
              double v = .46 * k - .92;
              hub(0, v, .34, .18, ICE);
              if (p > 0 && q < 1) line(0, v, 0, -s * 1.83, 0, 0, .072 * (1 - q), ICE);
            }
            resetFrame();
          }
          sphere(0, y, 0, p * .66, p * .66, W, BLUE, .91);
          for (int k = 0; k < 3; k++) loop(0, y, 0, p * 1.01, p * .33, a + k * PI / 3, ICE, .05);
          spike(0, y, 0, 0, y, 2.7 * q, .46 * j, ICE, W);
          hit(.61, y, BLUE);
        }
        case 32 -> {
          double x = -4.6 + 2.66 * e + 1.61 * p - 1.4 * q;
          frame(x, 2.15, -.2, .68 - 1.08 * p + .5 * q, 1);
          box(-.37, 0, 0, 1.5, .83, .76, RED);
          hub(-.42, 0, .38, .34, H);
          rod(-.79, .48, 0, .12, .48, 0, .13, D);
          box(1.43, 0, 0, 2.02, .51, .28, S);
          hub(2.4, 0, 0, .27, GOLD);
          for (int k = 0; k < 20; k++) {
            double u = (k / 20. + t * 3) % 1;
            plate(.46 + 1.95 * (1 - abs(2 * u - 1)), u > .5 ? -.3 : .3, 0, .17, .16, .37, -.42, D);
          }
          resetFrame();
          hit(.48, 2.1, GOLD);
        }
        case 33 -> {
          double y = 5.27 - 1.74 * e - 2.71 * p + 2.45 * q;
          for (int k = 0; k < 6; k++) {
            double u = k * PI / 3 + a;
            frame(1.18 * cos(u), y, 1.18 * sin(u), 0, 1);
            tube(0, 0, 0, 0, 1.22, 0, .15, .15, S, W);
            spike(0, 0, 0, 0, -.74, 0, .17, RED, W);
            for (int s = -1; s <= 1; s += 2) fin(0, 1, s * .28, 1.46, 0, .12, D);
            resetFrame();
          }
          ring(y + 1.02, 1.18, .084, RED);
          hit(.55, .18, RED);
        }
        case 34 -> {
          frame(0, 2.36, -.31, a * .16, e);
          loop(0, 0, 0, 2.06, 2.06, 0, S, .19);
          for (int k = 0; k < 10; k++) {
            double u = k * PI / 5, r = 1.91 - .86 * p + .73 * q;
            plate(r * cos(u), r * sin(u), .03 * k, 1.81, .61, .18, u + .54, D);
            fin(r * cos(u), r * sin(u), .32 * cos(u + .45), .32 * sin(u + .45), .34, .14, VIOLET);
          }
          hub(0, 0, .36, .32 + .34 * b, PINK);
          for (int k = 0; k < 4; k++)
            loop(0, 0, .76 + k * .31, .21 + j * k * .48, .21 + j * k * .48, 0, PINK, .065 * j);
          resetFrame();
          hit(.57, 2.36, PINK);
        }
        case 35 -> {
          double x = 4.57 - 2.31 * e - 4.9 * at(.35, .48);
          frame(x, 1.4, .13, -.11 * b, 1);
          for (int s = -1; s <= 1; s += 2) {
            gear(s * .94, -.61, 0, .59, a * 3, ICE);
            rod(s * .94, -.61, -.21, s * .53, .38, -.21, .18, W);
          }
          plate(0, .06, 0, 1.66, .66, .67, -.22, BLUE);
          fin(-.52, .28, -1.49, .13, .18, .32, W);
          fin(-.64, .38, -.39, 1.03, 0, .29, ICE);
          exhaust(1, .11, .14, .22, ICE);
          resetFrame();
          line(x, .74, 0, x + 2.31, .74, 0, .08, BLUE);
          hit(.57, 1, ICE);
        }
        case 36 -> {
          double y = .24 + 3.77 * e - .62 * p + q;
          for (int s = -1; s <= 1; s += 2) {
            double x = s * 2.29;
            tube(x, .11, 0, x, y, 0, .27, .15, S, D);
            hub(x, y, 0, .44, MINT);
            for (int k = 0; k < 8; k++) plate(x, y * k / 8, 0, .48, .12, .47, .21 * s, GOLD);
            line(x, y, .21, 0, 1.73, 0, b * .11, MINT);
          }
          for (int k = 0; k < 14; k++) {
            double u = k * TAU / 14, r = 2.28 * (1 - p) + 2.85 * q;
            fin(r * cos(u), 1.73 + r * .64 * sin(u), 0, 1.73, -.29, .08 * e, MINT);
          }
          hit(.55, 1.73, MINT);
        }
        case 37 -> {
          frame(0, 2.1, -.41, -.34 + 1.14 * p - 1.6 * q, e);
          box(0, 0, 0, .24, 4.6, .31, S);
          for (int k = 0; k < 8; k++) box(0, k * .22 - 1.99, 0, .36, .11, .37, D);
          box(0, 1.63, 0, 2.41, 1.09, .91, D);
          for (int s = -1; s <= 1; s += 2) {
            box(s * 1.18, 1.63, 0, .36, 1.42, 1.09, GOLD);
            exhaust(s * 1.41, 1.63, s > 0 ? 0 : PI, .09 + .21 * b, H);
          }
          gear(0, 1.63, .54, .46, a, H);
          resetFrame();
          hit(.5, 3.42, GOLD);
        }
        case 38 -> {
          for (int k = 0; k < 3; k++) {
            double u = at(.13 + k * .12, .49),
                x = (u - .5) * 8,
                y = 1.51 + k * .62 + .64 * sin(u * TAU);
            jet(x, y, -.43 * k, .44 * cos(u * TAU), .65, RED);
            line(x - .54, y, 0, x - 1.51, y - .61 * cos(u * TAU), 0, .07, H);
            flash(0, 1.51 + k * .62, 0, (t - .375 - k * .12) * 6, 1.58, GOLD);
          }
          wave(q, 3, H);
        }
        case 39 -> {
          frame(0, 2.34, -.67, 0, e);
          box(0, 0, 0, 2.31, 2.31, .54, 0x184842);
          box(0, 0, .32, 1.48, 1.48, .25, D);
          hub(0, 0, .49, .44, MINT);
          for (int k = 0; k < 4; k++) {
            double u = PI * k / 2;
            for (int h = -2; h <= 2; h++) {
              double x = cos(u),
                  y = sin(u),
                  dx = y * h * .39,
                  dy = -x * h * .39,
                  r = 1.29 + 1.41 * at(.17 + h * .036, .38);
              rod(x + dx, y + dy, .14, x * r + dx, y * r + dy, .14, .107, GOLD);
              dot(x * r + dx, y * r + dy, .14, .14, MINT);
              line(
                  x * r * q + dx, y * r * q + dy, .36, x * r + dx, y * r + dy, .36, .035 * j, MINT);
            }
          }
          resetFrame();
          hit(.56, 2.34, MINT);
        }
        case 40 -> {
          double y = 4.84 - 1.5 * e - 1.7 * p + q;
          for (int s = -1; s <= 1; s += 2) {
            frame(s * 1.54, y, -.31, s * (.65 - .58 * e - .78 * p), 1);
            box(0, 0, 0, .71, 2.34, .72, BLUE);
            for (int k = 0; k < 4; k++) plate(0, .26 + k * .21, .38, .49, .11, .12, .28 * s, ICE);
            hub(0, -.66, .37, .29, ICE);
            for (int k = -1; k <= 1; k++) fin(k * .21, -1.14, k * .36, -2.1, 0, .11, W);
          }
          resetFrame();
          hit(.55, .3, ICE);
        }
        case 41 -> {
          double y = 2.43 + .18 * cos(2 * a);
          frame(0, y, 0, -.28 * a, e);
          for (int k = 0; k < 4; k++) {
            double u = k * PI / 2, r = 1.56 - .93 * p + q;
            rod(0, 0, 0, r * cos(u), r * sin(u), 0, .23, D);
            hub(r * cos(u), r * sin(u), 0, .31, H);
            for (int h = 0; h < 2; h++) {
              double v = t * 52 + h * PI;
              fin(
                  r * cos(u),
                  r * sin(u),
                  r * cos(u) + .82 * cos(v),
                  r * sin(u) + .82 * sin(v),
                  .21,
                  .13,
                  S);
            }
          }
          hub(0, 0, 0, .62, GOLD);
          resetFrame();
          for (int k = 0; k < 8; k++) {
            double u = k * PI / 4 + a;
            line(0, y, .41, 2.75 * j * cos(u), y + 2.75 * j * sin(u), .41, .08 * j, H);
          }
          hit(.56, y, H);
        }
        case 42 -> {
          double r = 2.3 * e * (1 - q);
          for (int k = 0; k < 9; k++) {
            double u = k * TAU / 9 + a * .5,
                x = r * cos(u),
                z = .64 * r * sin(u),
                y = .39 + 2.96 * at(.07 + .018 * k, .29);
            tube(x, .1, z, x, y, z, .21, .13, D, S);
            hub(x, y, z, .21, VIOLET);
            line(x, y, z, 0, .29 + (1 - p) * 2.7, 0, .054 * e, VIOLET);
          }
          ring(.16, r, .071, VIOLET);
          hit(.56, .22, VIOLET);
        }
        case 43 -> {
          frame(0, 2.4, -.44, 0, e);
          for (int s = -1; s <= 1; s += 2) {
            plate(1.45 * s, .28, 0, .43, 2.23, .61, .46 * s, W);
            fin(1.81 * s, -.51, 2.7 * s, 1.44, .12, .33, GOLD);
            line(1.89 * s, -.69, 0, 0, -.58 - 1.41 * b, 0, .041, ICE);
          }
          box(0, -.76, 0, 3.91, .39, .52, D);
          hub(0, -.73, .29, .34, ICE);
          double y = -.29 - 1.01 * b + 4 * q;
          rod(0, y - 1, 0, 0, y + .52, 0, .14, S);
          fin(0, y + .52, 0, y + 1.42, 0, .31, ICE);
          resetFrame();
          hit(.61, 3.79, ICE);
        }
        case 44 -> {
          double y = -1.43 + 2.71 * e + 1.41 * p - 1.41 * q;
          frame(0, y, 0, 0, 1);
          box(0, 0, 0, 1.24, 1.38, .98, D);
          hub(0, .09, .53, .48, RED);
          for (int s = -1; s <= 1; s += 2) {
            plate(s * .94, 0, 0, .61, 1.66, .93, s * .19, RED);
            rod(s * .95, .63, 0, s * (1.54 + .54 * p), 1.11, 0, .28, S);
            hub(s * (1.54 + .54 * p), 1.11, 0, .31, H);
            fin(s * (1.54 + .54 * p), 1.11, s * 2.81, 1.72, 0, .21, GOLD);
            exhaust(s * .94, -.89, -PI / 2, .17 + .18 * b, H);
          }
          resetFrame();
          hit(.57, y, H);
        }
        case 45 -> {
          double y = 2.14 + .43 * sin(a), x = -4.3 + 2.16 * e + 4.22 * at(.29, .54);
          frame(x, y, -.11, .25 * cos(a), 1);
          sphere(0, 0, 0, 1.29, .56, W, S, 1);
          fin(-.71, 0, -1.82, .76, 0, .27, BLUE);
          fin(-.71, 0, -1.82, -.76, 0, .27, BLUE);
          fin(0, 0, -.51, .98, 0, .28, D);
          hub(.69, .12, .44, .21, ICE);
          fin(.97, 0, 2.16, 0, 0, .18, GOLD);
          for (int k = 0; k < 3; k++) plate(.12 - .19 * k, 0, .58, .067, .43, .08, -.31, D);
          resetFrame();
          hit(.4, 2.36, ICE);
        }
        case 46 -> {
          double y = 3.4 - .56 * p;
          for (int s = -1; s <= 1; s += 2) {
            double x = 4 * s - 2.03 * s * e;
            tube(x, y - .74, 0, x, y + .81, 0, .48, .48, D, S);
            for (int k = 0; k < 4; k++) {
              double u = at(.25 + k * .07, .31), h = y + .53 - .34 * k;
              hub(x, h, .48, .12, GOLD);
              if (u > 0 && u < 1) {
                double X = x * (1 - u), Y = h * (1 - u) + sin(u * PI) * 1.14;
                hub(X, Y, 0, .21, H);
                line(X, Y, 0, X + .47 * s, Y - .31 * cos(u * PI), 0, .065, GOLD);
              }
              flash(s * .18, .24, .31, (t - .56 - k * .07) * 7, 1.71, H);
            }
          }
          wave(q, 3, H);
        }
        case 47 -> {
          frame(0, 2.23, -.44, .18 * sin(a), e);
          for (int k = 0; k < 3; k++) {
            double y = .74 * k - .74;
            box(0, y, 0, 2.52, .65, 1.01, D);
            for (int n = 0; n < 6; n++)
              box(
                  -.94 + n * .36,
                  y,
                  .53,
                  .21,
                  .33,
                  .11,
                  at(.12 + n * .047 + .056 * k, .12) > .5 ? RED : S);
          }
          for (int s = -1; s <= 1; s += 2) {
            rod(1.43 * s, -1.31, 0, 1.43 * s, 1.31, 0, .21, S);
            arc(s * 1.41, 1.27, 0, 1.54, .14, .04 * b, s + 11);
          }
          resetFrame();
          for (int k = 0; k < 14; k++) {
            double u = k * TAU / 14;
            plate(
                3 * q * cos(u),
                2.23 + 2.31 * q * sin(u),
                .81,
                .31 * q,
                .46 * q,
                .21,
                3 * u + 8 * q,
                H);
          }
          hit(.58, 2.23, RED);
        }
        case 48 -> {
          double v = at(.1, .64);
          for (int k = 0; k < 17; k++) {
            double u = v * 6.4 - .21 * k,
                x = 2.18 * sin(u),
                y = 2.33 + 1.53 * cos(u * 1.5),
                z = .73 * cos(u);
            frame(x, y, z, atan2(-2.29 * sin(1.5 * u), 2.18 * cos(u)), 1 - .031 * k);
            tube(-.39, 0, 0, .24, 0, 0, .36, .26, k % 2 == 0 ? D : S, W);
            hub(0, 0, .26, .21, MINT);
            if (k == 0)
              for (int s = -1; s <= 1; s += 2) fin(.14, .2 * s, .89, .43 * s, 0, .17, MINT);
          }
          resetFrame();
          hit(.42, .85, MINT);
        }
        case 49 -> {
          double y = 2.28 + 2.94 * (1 - e) + .38 * j;
          frame(0, y, -.44, 0, 1);
          plate(0, .21, 0, 1.26, 1.56, 1.09, 0, BLUE);
          hub(0, .22, .61, .54, GOLD);
          for (int s = -1; s <= 1; s += 2) {
            double x = s * (1.57 - 1.03 * p + .92 * q);
            box(.94 * s, .68, 0, .73, .73, .87, W);
            rod(.94 * s, .68, 0, 1.61 * s, -.33, 0, .42, D);
            tube(1.61 * s, -.33, 0, x, -.36, .88, .29, .43, BLUE, W);
            hub(x, -.36, .97, .31, GOLD);
            rod(.34 * s, -.38, 0, .69 * s, -1.44, 0, .46, D);
            plate(.77 * s, -1.56, 0, .54, 1, .76, .22 * s, W);
            exhaust(.84 * s, -2, -PI / 2, .15, ICE);
            for (int k = 0; k < 4; k++)
              fin(
                  .64 * s,
                  .68,
                  (2.79 - .24 * k) * s,
                  .35 + .61 * k,
                  -.54,
                  .26,
                  k % 2 == 0 ? GOLD : W);
          }
          tube(0, .98, 0, 0, 1.47, 0, .34, .28, D, S);
          box(0, 1.27, .31, .41, .16, .09, ICE);
          shine(0, -.31, 1.14, .84 * b, GOLD);
          resetFrame();
          hit(.57, 1.97, GOLD);
        }
      }
    } finally {
      resetFrame();
    }
  }
}
