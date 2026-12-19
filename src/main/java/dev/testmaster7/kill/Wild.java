package dev.testmaster7.kill;

import static java.lang.Math.*;

final class Wild extends Cinema {
  static final int J = 0x127762,
      L = 0xb6fc46,
      W = 0x693530,
      B = 0x183d91,
      P = 0xffa5c8,
      D = 0x542573,
      C = 0xff7356;
  double g, q, h, u, r, p;

  void play(int i) {
    g = ease(t * 3.6);
    q = t * TAU;
    u = ease((t - .28) * 4);
    r = ease((t - .66) * 3);
    p = sin(PI * ease((t - .32) * 2.5));
    h = 2.15 * g + .12 * sin(q * 2);
    if (i < 10) garden(i);
    else if (i < 20) sea(i);
    else if (i < 30) skyArt(i);
    else if (i < 40) stoneArt(i);
    else air(i);
  }

  // A folded, curved blade with a central rib and two independently lit faces.
  void leaf(
      double x, double y, double z, double a, double len, double w, double bend, int c, int d) {
    double A = cos(a), S = sin(a);
    for (int k = -1; k <= 1; k += 2) {
      double X = x, Y = y, Z = z, U = x, V = y, F = z;
      int old = c;
      for (int j = 1; j <= 8; j++) {
        double f = j / 8.,
            b = sin(PI * f),
            m = w * b * k * (.7 + .6 * f),
            xx = x + A * len * f,
            yy = y + S * len * f,
            zz = z + bend * f * f,
            xx2 = xx - S * m,
            yy2 = yy + A * m,
            zz2 = zz - .42 * w * b;
        int col = mix(c, d, f), sh = k < 0 ? 71 : 93;
        v(X, Y, Z, old, 1);
        v(U, V, F, shade(old, sh), 1);
        v(xx2, yy2, zz2, shade(col, sh), 1);
        v(xx, yy, zz, col, 1);
        X = xx;
        Y = yy;
        Z = zz;
        U = xx2;
        V = yy2;
        F = zz2;
        old = col;
      }
    }
  }

  void bloom(double x, double y, double z, double s, int c) {
    for (int j = 0; j < 5; j++) leaf(x, y, z, j * TAU / 5 + q * .12, s, s * .39, s * .19, c, WHITE);
    shine(x, y, z + .08, s * .68, GOLD);
  }

  void bud(double x, double y, double z, double w, int c) {
    sphere(x, y, z, w, w, c, shade(c, 37), 1);
    glow(x, y, z + w, w * 2, c, .4);
  }

  void garden(int i) {
    switch (i) {
      case 0 -> {
        for (int j = 0; j < 30; j++) {
          int row = j / 10;
          double a = j * PI / 5 + row * .31 + q * .28, rho = (2.18 - row * .45) * g;
          leaf(
              0,
              h,
              row * .24,
              a,
              rho * (.51 + .49 * u) + r,
              .55 * g,
              .9 * (1 - u) - .4 + row * .38,
              0xc7115b,
              row == 2 ? WHITE : P);
          double x = .56 * cos(a), y = h + .56 * sin(a);
          if (row == 2) {
            rod(0, h, .54, x, y, .99, .03, GOLD);
            bud(x, y, .99, .07, WHITE);
          }
        }
        bud(0, h, .86, .32, GOLD);
        flash(0, h, 1.2, (t - .39) * 2, 3, PINK);
      }
      case 1 -> {
        for (int j = 0; j < 4; j++) {
          double x = 0, y = 0, z = 0;
          for (int n = 1; n <= 22; n++) {
            double f = n / 22. * g,
                a = 6 * f + j * PI / 2 + q,
                R = (.65 + 1.3 * f) * (1 - .64 * p) + r,
                X = R * cos(a),
                Z = R * sin(a),
                Y = f * 4.45;
            tube(x, y, z, X, Y, Z, .17 - .11 * f, .16 - .11 * f, J, L);
            spike(X, Y, Z, X + .55 * cos(a), Y + .39, Z + .42 * sin(a), .106, J, WHITE);
            if (n % 6 == 0) bloom(X, Y, Z + .13, .36 * u, RED);
            x = X;
            y = Y;
            z = Z;
          }
        }
        burst((t - .46) * 2, 2, 3, L, RED);
      }
      case 2 -> {
        for (int j = -4; j <= 4; j++) {
          double x = j * .62, H = (4.47 - .12 * j * j) * ease(4 * t - .18 * abs(j)) * (1 - .46 * r);
          for (int n = 0; n < 6; n++) {
            double y = n * H / 6, X = x + .18 * sin(q + n * .31 + j);
            tube(X, y, 0, x + .18 * sin(q + (n + 1) * .31 + j), y + H / 6, 0, .121, .1, J, L);
            box(X, y, 0, .28, .052, .28, 0xffe798);
            if (n > 2) leaf(X, y, .11, j + n + q * .1, .93 * g, .12, .25, J, L);
          }
        }
        for (int s = -1; s <= 1; s += 2)
          line(-3, h - s * 1.4, .7, 3, h + s * 1.4, .7, .086 * p, WHITE);
        burst((t - .39) * 2, 2, 3, L, J);
      }
      case 3 -> {
        double x = .55 * sin(q) * g, y = 3 * g - r;
        tube(-.72, 0, 0, x, y, 0, .11, .055, J, L);
        bud(x, y, 0, .27, GOLD);
        for (int j = 0; j < 54; j++) {
          double a = j * 2.4,
              R = 1.31 * g + 3 * ease((t - .37 - rand(j) * .29) * 3),
              X = x + R * cos(a) + r * 2,
              Y = y + R * sin(a) * .84,
              Z = sin(5 * j) * .6;
          rod(x + .26 * cos(a), y + .26 * sin(a), 0, X, Y, Z, .016 * (1 - u), WHITE);
          for (int k = -1; k <= 1; k++)
            spike(
                X, Y, Z, X + .27 * cos(a + k * .7), Y + .27 * sin(a + k * .7), Z, .059, WHITE, ICE);
          dot(X, Y, Z, .087, GOLD);
        }
        leaf(-.4, 1, 0, .4, 2 * g, .45, .35, J, L);
      }
      case 4 -> {
        for (int j = -3; j <= 3; j++) {
          double x = j * .74,
              y = (2.75 - .17 * j * j + .15 * sin(q * 3 + j)) * ease(4 * t - abs(j) * .26),
              w = (.97 - .14 * abs(j)) * (1 + .19 * p);
          tube(x, 0, 0, x, y, 0, .29 * w, .15 * w, 0xd78257, WHITE);
          sphere(x, y, 0, w, .56 * w, j % 2 == 0 ? RED : VIOLET, D, 1);
          sphere(x, y - .09 * w, 0, w * 1.01, .15 * w, WHITE, P, 1);
          for (int n = 0; n < 8; n++)
            dot(x + .82 * w * cos(n * .785), y + .31 * w, .82 * w * sin(n * .785), .14 * w, WHITE);
        }
        motes(GOLD, 1, 2.9, 3);
        burst((t - .44) * 2, 2.7, 2, PINK, WHITE);
      }
      case 5 -> {
        for (int j = -4; j <= 4; j++) {
          double x = .62 * j, y = 4.31 - .08 * j * j, z = .5 * cos(j);
          tube(0, .08, -1, x, y * g, z, .24, .077, W, J);
          for (int k = -1; k <= 1; k++) {
            double X = x + .27 * k, Y = y * g;
            for (int n = 1; n <= 11; n++) {
              double a = j + n * .4 + q * 1.8,
                  b = x + .27 * k + .32 * sin(a),
                  d = y * g - n * .29 * u;
              tube(X, Y, z, b, d, z, .039, .034, J, L);
              leaf(b, d, z, a * .18 - 2.6, .39, .084, .15, J, n == 11 ? GOLD : L);
              X = b;
              Y = d;
            }
            shine(X, Y, z, .19, GOLD);
          }
        }
        wave((t - .4) * 2, 3, MINT);
      }
      case 6 -> {
        double y = 2.4 * g;
        for (int j = 0; j < 24; j++) {
          double a = j * PI / 12 + q * .5;
          leaf(0, y, 0, a, (2.23 - j % 2 * .35) * g, .35 * g, .2 * cos(q + j), ORANGE, GOLD);
        }
        bud(0, y, .04, .9, 0x8f4222);
        for (int j = 0; j < 71; j++) {
          double a = j * 2.4 + q, R = .094 * sqrt(j), z = sqrt(.82 - R * R) + .06;
          dot(R * cos(a), y + R * sin(a), z, .108, j % 3 == 0 ? GOLD : W);
        }
        line(0, y, 1, 0, .04, 1, .22 * p, GOLD);
        burst((t - .48) * 2, .25, 3, ORANGE, GOLD);
      }
      case 7 -> {
        for (int s = -1; s <= 1; s += 2) {
          double x = 0, y = .1;
          for (int j = 1; j <= 20; j++) {
            double a = j * .247 * g,
                X = s * (1.36 * (1 - cos(a)) - .92 * u),
                Y = 1.89 + 1.79 * sin(a - PI / 2);
            tube(x, y, 0, X, Y, 0, .17, .15, W, 0xbc7251);
            if (j % 2 == 0) bloom(X, Y, .19, (.36 + .2 * sin(j + q)) * g, PINK);
            x = X;
            y = Y;
          }
        }
        for (int j = 0; j < N; j++)
          leaf(
              2.75 * cos(j + q * .45),
              4.6 * ((t + rand(j)) % 1),
              sin(j),
              j + 3 * q,
              .24,
              .083,
              .07,
              RED,
              P);
        flash(0, 2, 0, (t - .43) * 2, 2, P);
      }
      case 8 -> {
        for (int j = 0; j < 9; j++) {
          double a = j * TAU / 9 + q * .19,
              x = cos(a) * 1.78,
              z = sin(a),
              H = (2.48 + .79 * cos(3 * a)) * g;
          tube(0, 0, 0, x, H, z, .15, .08, J, L);
          for (int s = -1; s <= 1; s += 2) {
            double b = s * (1.19 - .91 * u + .74 * r);
            leaf(x, H, z, PI / 2 + b, 1.48 * g, .54 * g, .14, J, RED);
            for (int k = 1; k <= 6; k++) {
              double f = k * .18, X = x - sin(b) * f, Y = H + cos(b) * f;
              spike(X, Y, z + .12, X + s * .26, Y + .12, z + .19, .062, GOLD, WHITE);
            }
          }
          shine(x, H, z + .21, .48 * p, PINK);
        }
        burst((t - .52) * 2, 2, 3, RED, L);
      }
      case 9 -> {
        for (int j = -3; j <= 3; j++) {
          double x = j * .78, y = (3.56 - .19 * j * j) * ease(4 * t - abs(j) * .23), z = cos(j);
          tube(x * .71, 0, z, x, y, z, .13, .044, J, L);
          for (int n = 0; n < 9; n++) {
            double a = n * 2.4 + q * .14;
            leaf(x, y, z, a, .96 * g, .25, .19, D, n % 2 == 0 ? PINK : VIOLET);
            double X = x + .43 * cos(a), Y = y + .43 * sin(a);
            rod(x, y, z, X, Y, z + .51, .023, P);
            dot(X, Y, z + .53, .093, GOLD);
          }
        }
        for (int j = 0; j < N; j++) {
          double f = (rand(j) + t * 1.8) % 1;
          shine((f * 6 - 3), 2.24 + sin(q + j + f * 4), sin(j), .22 * p, GOLD);
        }
      }
    }
  }

  void sea(int i) {
    switch (i) {
      case 10 -> {
        double y = 1.06 * g;
        for (int s = -1; s <= 1; s += 2)
          for (int j = -6; j <= 6; j++) {
            double a = j * .176,
                w = (2.97 - .026 * j * j) * g,
                x = w * sin(a),
                Y = y + w * cos(a) * (s > 0 ? .08 + .92 * u - .87 * r : -.28),
                z = w * (s > 0 ? .52 - u + .94 * r : .51);
            tube(0, y, 0, x, Y, z, .049, .25, D, j % 2 == 0 ? P : WHITE);
            dot(x, Y, z, .124, GOLD);
          }
        double H = y + 1.26 * u + 2 * r;
        bud(0, H, .67, .63 * g, WHITE);
        shine(.19, H + .26, 1.26, .54, ICE);
        flash(0, H, 1, (t - .46) * 2, 2, P);
      }
      case 11 -> {
        for (int j = -5; j <= 5; j++) {
          double x = -3, y = .14, z = j * .29;
          for (int n = 1; n <= 26; n++) {
            double f = n / 26.,
                a = 4.75 * f * g + .17 * cos(j + q),
                X = -1.48 - 1.73 * cos(a) + 2.78 * u,
                Y = .17 + (1.94 + 1.65 * sin(a - PI / 2)) * (1 - .85 * r),
                w = .65 - .53 * f;
            tube(x, y, z, X, Y, z, w, w, mix(B, ICE, f), n > 22 ? WHITE : ICE);
            x = X;
            y = Y;
          }
          for (int k = 0; k < 6; k++)
            dot(x + rand(k + j * 9) * u, y + .59 * sin(k + q) - r, z, .21, WHITE);
        }
        wave((t - .59) * 3, 3, ICE);
      }
      case 12 -> {
        double y = 3.42 * g + .27 * sin(q * 2) - r;
        sphere(0, y, 0, 1.63 * g, .91 * g, P, D, .7);
        for (int j = 0; j < 14; j++) {
          double a = j * PI / 7, x = 1.47 * cos(a), z = 1.18 * sin(a), Y = y;
          bud(x, y, z, .21, PINK);
          for (int n = 1; n <= 13; n++) {
            double f = n / 13.,
                X = 1.47 * cos(a) * (1 - .86 * p * f) + f * .48 * sin(q * 3 + n * .42 + j),
                H = y - f * (2.52 + .59 * cos(a * 2)) * g;
            tube(x, Y, z, X, H, z, .08 - .04 * f, .076 - .04 * f, D, ICE);
            x = X;
            Y = H;
          }
          shine(x, Y, z, .27, ICE);
          if (j % 4 == 0) arc(x, Y, 0, .15, z, .052 * p, j);
        }
        wave((t - .41) * 2, 3, PINK);
      }
      case 13 -> {
        for (int j = -3; j <= 3; j++) {
          double x = j * .31, y = 0, z = sin(j * 4);
          for (int n = 1; n <= 6; n++) {
            double X = x + j * .082 + .29 * sin(n + j),
                Y = y + (.68 - .085 * abs(j)) * ease(5 * t - .36 * n);
            tube(x, y, z, X, Y, z, .28 - .024 * n, .25 - .024 * n, RED, C);
            if (n % 2 == 1) {
              double b = (j + n) % 2 == 0 ? .51 : -.51;
              tube(X, Y, z, X + b, Y + .47 * u, z + .21, .134, .062, C, P);
              bud(X + b, Y + .47 * u, z + .21, .124, WHITE);
            }
            x = X;
            y = Y;
          }
          bud(x, y, z, .21, GOLD);
        }
        for (int j = 0; j < N; j++)
          loop(2.38 * sin(j + q * .22), 4.64 * ((t + rand(j)) % 1), .93, .14, .16, 0, ICE, .018);
        burst((t - .52) * 2, 1, 3, C, P);
      }
      case 14 -> {
        for (int s = -1; s <= 1; s += 2) {
          double x = 0, y = 0, z = 0;
          for (int n = 0; n <= 16; n++) {
            double a = q * 1.42 - n * .085,
                R = (2.47 - 1.29 * p) * g + 2 * r,
                X = s * R * cos(a),
                Y = 2.34 + s * 1.49 * sin(a) * g,
                Z = s * .78 * sin(a * 2),
                w = .38 * sqrt(1 - n / 17.);
            if (n > 0)
              tube(
                  x,
                  y,
                  z,
                  X,
                  Y,
                  Z,
                  w + .032,
                  w,
                  n % 5 < 2 ? RED : WHITE,
                  n % 5 < 2 ? ORANGE : WHITE);
            else {
              bud(X, Y, Z, .37, WHITE);
              bud(X, Y + .12, Z + .34, .08, INK);
            }
            if (n == 5 || n == 16)
              for (int k = -1; k <= 1; k += 2)
                leaf(X, Y, Z, a - s * PI / 2 + k * .61, .84, .22, .29, ORANGE, WHITE);
            x = X;
            y = Y;
            z = Z;
          }
        }
        flash(0, 2.34, 0, (t - .42) * 2, 2, GOLD);
      }
      case 15 -> {
        for (int j = 0; j < 13; j++) {
          double a = j * TAU / 13 + q, x = 0, y = 0, z = 0;
          for (int n = 1; n <= 15; n++) {
            double f = n / 15. * g,
                X = cos(a) * f * f * 2.77,
                Y = (6.78 * f - 3.91 * f * f * f) * (1 + .18 * sin(a * 3)) * (1 - r),
                Z = 1.65 * sin(a) * f * f;
            tube(x, y, z, X, Y, Z, .22 - .12 * f, .21 - .12 * f, BLUE, WHITE);
            x = X;
            y = Y;
            z = Z;
          }
          spike(x, y, z, x * 1.14, y - 1.55 * u, z, .21, ICE, WHITE);
        }
        wave((t - .32) * 1.7, 3, WHITE);
        motes(ICE, 0, 2, 4);
      }
      case 16 -> {
        double y = 3.17 - 1.32 * p, z = 2.39 * u - 1.7;
        for (int s = -1; s <= 1; s += 2) {
          for (int j = 0; j <= 14; j++) {
            double f = j / 14.,
                x = s * 3.12 * f * g,
                Y = y + f * sin(q * 2 + 3 * f),
                Z = z - .41 * f;
            tube(
                x,
                Y,
                Z,
                x,
                Y - (1 - f) * 1.62,
                Z - .77,
                .27 * (1 - f),
                .093,
                B,
                j % 4 == 0 ? ICE : BLUE);
          }
          leaf(.32 * s, y, z, PI / 2 + s * .26, .83, .22, .43, B, ICE);
          bud(s * .36, y - .17, z + .28, .11, GOLD);
        }
        for (int j = 0; j < 17; j++)
          rod(
              .42 * sin(j * .27 + q),
              y - 1.39 - .134 * j,
              z - 1,
              .42 * sin((j + 1) * .27 + q),
              y - 1.524 - .134 * j,
              z - 1,
              .056,
              ICE);
        burst((t - .48) * 2, 1, 3, BLUE, WHITE);
      }
      case 17 -> {
        for (int j = -12; j <= 12; j++) {
          double x = j * .22,
              y = 4.47 - .008 * j * j,
              Y = y * (1 - ease(t * 5 - abs(j) * .27)),
              z = .56 * cos(j * .35 + q);
          tube(x, y, z, x * (1 - .74 * p), Y, z + .42, .19, .14, j % 2 == 0 ? B : BLUE, ICE);
          for (int n = 0; n < 3; n++) {
            double f = (t * 3 + rand(j * 4 + n)) % 1;
            rod(
                x * (1 - .74 * p * f),
                y - (y - Y) * f,
                z + .57,
                x * (1 - .74 * p * f),
                y - (y - Y) * f + .42,
                z + .57,
                .039,
                WHITE);
          }
          bud(x * (1 - .74 * p), Y, z + .42, .26, ICE);
        }
        wave((t - .49) * 2, 3, ICE);
      }
      case 18 -> {
        double x = 0, y = h, z = .67;
        for (int j = 1; j <= 64; j++) {
          double f = j / 64. * g,
              a = f * 13.9 - q * 1.5,
              R = 2.09 * f * f + .14,
              X = R * cos(a),
              Y = h + R * sin(a),
              Z = .67 - f;
          tube(x, y, z, X, Y, Z, .08 + .59 * f, .09 + .59 * f, j % 4 == 0 ? W : ORANGE, WHITE);
          if (j % 4 == 0)
            spike(
                X, Y, Z, X + .78 * f * cos(a), Y + .78 * f * sin(a), Z + .31, .19 * f, GOLD, WHITE);
          x = X;
          y = Y;
          z = Z;
        }
        line(x, y, z, -x, 4.5 - y, .94, .14 * p, ICE);
        burst((t - .5) * 2, 2, 3, WHITE, ICE);
      }
      case 19 -> {
        sphere(0, .28, 0, 1.25, .5, D, VIOLET, 1);
        for (int j = 0; j < 24; j++) {
          double a = j * 2.4, x = .72 * cos(a), y = .29, z = .67 * sin(a);
          for (int n = 1; n <= 9; n++) {
            double f = n / 9. * g,
                R = .74 + f * (1.72 - 2.36 * p),
                X = R * cos(a) + f * .47 * sin(n * .67 + q * 2 + j),
                Y = .29 + f * (2.91 + .97 * cos(j)),
                Z = R * .63 * sin(a);
            tube(x, y, z, X, Y, Z, .18 - .08 * f, .17 - .08 * f, D, MINT);
            x = X;
            y = Y;
            z = Z;
          }
          bud(x, y, z, .17, PINK);
        }
        flash(0, 2.65, 0, (t - .41) * 2, 3, MINT);
      }
    }
  }

  void skyArt(int i) {
    switch (i) {
      case 20 -> {
        for (int j = 0; j < 38; j++) {
          double a = j * 2.4 + q,
              d = 2.93 * (1 - u) + .46 + r * 1.9,
              x = cos(a) * d,
              y = .31 + rand(j) * 3.43,
              z = d * sin(a) * .55;
          sphere(x, y, z, .085, .097, L, J, 1);
          glow(x, y, z, .41, L, .78);
          for (int k = -1; k <= 1; k += 2)
            spike(x, y, z, x + .19 * k, y + .18 * cos(q * 8 + j), z - .12, .052, WHITE, MINT);
        }
        for (int j = 0; j < 13; j++) leaf(0, .14, 0, j * PI / 13, 2 * g, .17, sin(j), J, L);
      }
      case 21 -> {
        double y = 4.49 - 2.24 * g - 1.94 * r;
        for (int j = 0; j < 6; j++) {
          double a = j * PI / 3 + q * .49;
          for (int n = 1; n <= 4; n++) {
            double R = .45 * n * g, x = cos(a) * R, Y = y + sin(a) * R;
            tube(0, y, 0, x, Y, 0, .094, .067, B, ICE);
            for (int s = -1; s <= 1; s += 2)
              spike(
                  x,
                  Y,
                  0,
                  x + .63 * cos(a + s * .82) * u,
                  Y + .63 * sin(a + s * .82) * u,
                  .21,
                  .118,
                  ICE,
                  WHITE);
          }
          leaf(0, y, 0, a + .524, 1.18 * g, .23, .59, BLUE, ICE);
        }
        bud(0, y, .39, .36, WHITE);
        burst((t - .53) * 2, y, 3, ICE, WHITE);
      }
      case 22 -> {
        for (int j = 0; j < 3; j++)
          for (int n = 0; n < 44; n++) {
            double f = n / 43.,
                a = f * 7 + q + j * 1.7,
                x = 6 * f - 3,
                y = 3.48 + .67 * sin(a),
                z = 1.27 * cos(a),
                Y = y - (1.32 + 1.78 * p + .61 * sin(2 * a)) * g;
            int c = mix(MINT, VIOLET, .5 + .5 * sin(a));
            v(x, y, z, WHITE, .88);
            v(x + .146, y, z, c, .88);
            v(x + .146, Y, z, c, .15);
            v(x, Y, z, c, .15);
            if (n % 3 == 0) line(x, y, z, x, Y, z, .023, c);
          }
        motes(WHITE, .2, 3, 4);
        flash(0, 1.4, 1, (t - .48) * 2, 2, MINT);
      }
      case 23 -> {
        for (int j = 0; j < 63; j++) {
          double x = (j - 31) * .1, z = sin(2 * x + q), y = 2.18 + .61 * sin(x * 3 + q);
          beam(x, y, z, x + .37, 4.86, z - .63, .068, j % 2 == 0 ? ICE : MINT, .51 * g);
          if (j % 4 == 0) spike(x, y, z, x, y - .83 * rand(j), z, .106, WHITE, ICE);
        }
        motes(MINT, .26, 2.91, 2.3);
      }
      case 24 -> {
        for (int j = 0; j < 32; j++) {
          double a = j * TAU / 32 + q,
              R = 2.78 * g,
              x = R * cos(a),
              y = 2.48 + 1.3 * sin(a) * (1 - .85 * p),
              z = .51 * sin(a * 3);
          bud(x, y, z, .48 + .16 * cos(j * 4), j % 3 == 0 ? VIOLET : B);
          if (j % 4 == 0) arc(x, y, 0, 2.48, z, .061, j);
        }
        double x = 1.18 * sin(q) * (1 - u);
        bud(x, 2.48, 0, .91 * g, ICE);
        sphere(x, 2.48, .88, .23, .62, INK, B, 1);
        line(x, 2.48, 1, 0, 0, .39, .24 * p, VIOLET);
        burst((t - .49) * 2, 1, 3, ICE, VIOLET);
      }
      case 25 -> {
        for (int j = -14; j <= 14; j++) {
          double x = j * .21, z = .44 * sin(x * 2 + q), y = 4.34 - 2.64 * u * rand(j);
          tube(x, 4.56, z, x, y, z, .153, .097, WHITE, ICE);
          spike(x, y, z, x, y - 1.28 * g, z, .131, B, ICE);
          if (j % 4 == 0) shine(x, y - .42, z + .16, .33, ICE);
        }
        burst((t - .59) * 2.71, 2.51, 3, WHITE, ICE);
      }
      case 26 -> {
        double y = h + .15;
        bud(0, y, 0, 1.28 * g, ORANGE);
        loop(0, y, .62, 1.41 * g, 1.41 * g, 0, GOLD, .068);
        for (int j = 0; j < 24; j++) {
          double a = j * PI / 12 + q * .22, R = (j % 3 == 0 ? 2.42 : 1.84) * g;
          spike(cos(a), y + sin(a), 0, R * cos(a), y + R * sin(a), .14, .17, RED, WHITE);
          dot(.99 * cos(a), y + .99 * sin(a), .89, .094, GOLD);
        }
        double a = PI * .5 + TAU * u;
        spike(0, y, 1.28, 2.34 * cos(a), y + 2.34 * sin(a), 1.43, .17, INK, GOLD);
        flash(0, y, 1.45, (t - .44) * 2, 2, WHITE);
      }
      case 27 -> {
        for (int j = -3; j <= 3; j++) {
          double x = .81 * j, y = 4.44 - 3.87 * ease(4 * t - .23 * abs(j) - .91), z = cos(j);
          bud(x, y, z, .48 * g, ICE);
          for (int k = 0; k < 7; k++) {
            double a = k * TAU / 7 + q;
            spike(x, y, z, x + .78 * cos(a), y + .78 * sin(a), z + .32, .21, BLUE, WHITE);
          }
          if (y < .76) spike(x, .04, z, x * 1.3, .42 + 2.36 * r, z - .52, .39, ICE, WHITE);
        }
        burst((t - .5) * 2, .31, 3, WHITE, BLUE);
      }
      case 28 -> {
        double x = 4.9 * u - 2.44, y = 2.36 + .48 * sin(q);
        for (int n = 0; n < 13; n++)
          bud(x - .77 + .93 * cos(n * 2.4), y + .76 * sin(n * 2.4), -.41 * sin(n), .69 * g, WHITE);
        sphere(x, y, .33, .69, .91, D, INK, 1);
        for (int s = -1; s <= 1; s += 2) {
          bud(x + .34 * s, y + .16, 1, .12, GOLD);
          double X = x, Y = y + .68;
          for (int j = 1; j <= 21; j++) {
            double a = j * .31,
                R = (1.05 - .038 * j) * g,
                H = x + s * (1.07 - R * cos(a)),
                V = y + .63 + R * sin(a);
            tube(X, Y, .54, H, V, .54, .29 - .011 * j, .27 - .011 * j, W, GOLD);
            X = H;
            Y = V;
          }
          spike(x - .77, y - .51, 0, x - 3, y + s * .52, 0, .41, WHITE, ICE);
        }
        wave((t - .52) * 2, 3, WHITE);
      }
      case 29 -> {
        bud(0, 2.34, -.36, 1.63 * g, GOLD);
        sphere(4.72 * (.5 - u), 2.34, .38, 1.49 * g, 1.49 * g, D, INK, 1);
        for (int j = 0; j < 32; j++) {
          double a = j * PI / 16 + q * .28, R = (1.82 + .79 * p * rand(j)) * g;
          leaf(
              1.49 * g * cos(a),
              2.34 + 1.49 * g * sin(a),
              -.49,
              a + .36,
              R - 1.49 * g,
              .16,
              .41,
              ORANGE,
              WHITE);
        }
        shine(1.52, 2.34, .97, 1.32 * p, WHITE);
        burst((t - .48) * 2, 2.34, 3, GOLD, VIOLET);
      }
    }
  }

  void stoneArt(int i) {
    switch (i) {
      case 30 -> {
        for (int j = 0; j < 19; j++) {
          double a = j * 2.4,
              x = 1.08 * cos(a),
              z = .77 * sin(a),
              Y = (2.83 + 1.61 * cos(j)) * ease(5 * t - rand(j)),
              X = x * (2.19 - 1.87 * p);
          tube(x, 0, z, X, Y * .78, z, .24, .38, D, VIOLET);
          spike(X, Y * .78, z, X * 1.2, Y, z, .41, VIOLET, P);
          shine(X * 1.2, Y, z, .29, WHITE);
        }
        burst((t - .53) * 2, 2, 3, PINK, VIOLET);
      }
      case 31 -> {
        for (int s = -1; s <= 1; s += 2)
          for (int j = -3; j <= 3; j++) {
            double x = s * (2.88 - 2.41 * u + 1.85 * r), z = .43 * j, y = (3.52 + .68 * sin(j)) * g;
            box(x, y * .5, z, .97, y, .46, W);
            for (int n = 0; n < 5; n++)
              box(x, y * (n + .5) * .2, z, 1.03, y * .168, .47, n % 2 == 0 ? 0xad6e50 : 0x814533);
            spike(x, y, z, x - s * .49, y + .49, z, .34, W, GOLD);
          }
        for (int j = -2; j <= 2; j++) arc(0, .08, j, 3.74, 1.51, .041 * p, j);
        burst((t - .51) * 2, 2, 3, GOLD, W);
      }
      case 32 -> {
        double y = 4.84 - 3.55 * u + .68 * r;
        for (int j = 0; j < 7; j++) {
          double R = (1.54 - .19 * abs(j - 3)) * g;
          tube(0, y - .98 + j * .29, 0, 0, y - .69 + j * .29, 0, R, R, INK, j % 2 == 0 ? RED : W);
          for (int k = 0; k < 6; k++) {
            double a = k * PI / 3 + q + j * .46;
            dot(R * cos(a), y - .85 + j * .29, R * sin(a), .21, ORANGE);
          }
        }
        wave((t - .49) * 2.5, 3, GOLD);
        burst((t - .5) * 2, 1, 3, RED, ORANGE);
      }
      case 33 -> {
        for (int j = -4; j <= 4; j++)
          for (int k = -1; k <= 1; k++) {
            double x = .67 * j,
                z = .67 * k,
                y =
                    (3.4 - .11 * j * j + .85 * sin(q * 2 + j * .79 + k))
                        * ease(5 * t - abs(j) * .31);
            tube(x, 0, z, x, y, z, .36, .35, INK, 0x50639b);
            tube(x, y, z, x, y + .14, z, .34, .31, B, ICE);
            if (k == 1) line(x, 0, z + .34, x, y, z + .34, .031, ICE);
          }
        for (int j = 0; j < 4; j++) arc(j - 2, 4.38, 2 - j, .1, 1.24, .05 * p, j);
      }
      case 34 -> {
        for (int j = 0; j < 46; j++) {
          double a = j * 2.4 + q * 1.16,
              R = (1.9 + .69 * sin(j)) * (g - .68 * p) + 1.66 * r,
              x = R * cos(a),
              y = 2.24 + .68 * R * sin(a) + .54 * cos(j),
              z = sin(j * .7);
          box(x, y, z, .37, .32, .46, j % 2 == 0 ? W : INK);
          spike(x, y, z, x * .68, y * .68 + .72, z * .68, .17, W, GOLD);
          if (j % 5 == 0) line(x, y, z, 0, 2.24, 0, .031, ORANGE);
        }
        bud(0, h, 0, .69 * g, RED);
        flash(0, 2.24, .94, (t - .45) * 2, 3, GOLD);
      }
      case 35 -> {
        for (int n = 0; n < 14; n++) {
          double y = .31 * n * g, x = .35 * sin(q + n * .31) * (1 - p), w = (2.58 - n * .163) * g;
          box(x, y, 0, 2 * w, .29, 1.7, 0xb66a2c);
          box(x, y + .16, 0, 2 * w, .047, 1.74, GOLD);
          for (int s = -1; s <= 1; s += 2) box(x + s * .44, y, .91, .094, .31, .13, B);
        }
        bud(0, 4.36 * g, 0, .39, ICE);
        line(0, 4.36 * g, .1, 0, .09, 1.12, .18 * p, ICE);
        wave((t - .46) * 2, 3, GOLD);
      }
      case 36 -> {
        for (int j = 0; j < 28; j++) {
          double a = j * TAU / 28,
              R = (1.73 + .24 * sin(j * 3)) * g + u * .51,
              x = R * cos(a),
              y = 2.37 + R * sin(a);
          tube(x, y, -.76, x, y, .17, .38, .27, INK, W);
          spike(x, y, .17, x * (1 - .55 * p), y * (1 - .55 * p) + 1.31 * p, .85, .26, J, MINT);
        }
        bud(0, h, .12, .78 * g, MINT);
        burst((t - .47) * 2, 2, 3, MINT, J);
      }
      case 37 -> {
        for (int j = 0; j < 11; j++) {
          double a = j * TAU / 11 + q * .23, x = .61 * cos(a), z = .61 * sin(a);
          for (int n = 0; n < 6; n++) {
            double X = x * (1 + .61 * n * u),
                Z = z * (1 + .27 * n * u),
                y = (.51 * n + .29 + .77 * sin(a) * n / 6) * g;
            box(X, y, Z, .51, .49, .48, W);
            line(X, y - .24, Z + .24, X, y + .24, Z + .24, .037, ORANGE);
          }
          spike(x, 0, z, x * 4.21, .12 + 3.34 * r, z * 2, .31, RED, GOLD);
        }
        motes(ORANGE, .2, 2, 4);
        wave((t - .43) * 2, 3, RED);
      }
      case 38 -> {
        for (int j = 0; j < 12; j++) {
          double f = j / 11.,
              a = f * PI,
              x = -2.31 * cos(a),
              y = (1.28 + 2.44 * sin(a)) * ease(5 * t - j * .14) - 2.24 * r;
          box(x, y, 0, .72, .82, 1.07, 0x726559);
          box(x, y, .59, .51, .58, .16, W);
          loop(x, y, .68, .18, .24, a, GOLD, .029);
        }
        for (int s = -1; s <= 1; s += 2) box(2.31 * s, .62, 0, .86, 1.24, 1.13, W);
        for (int j = -3; j <= 3; j++)
          spike(
              j * .49,
              3.49 - .09 * j * j,
              0,
              j * .49,
              3.48 - .09 * j * j - 3 * u,
              0,
              .24,
              INK,
              GOLD);
        wave((t - .55) * 2.6, 3, GOLD);
      }
      case 39 -> {
        for (int j = -3; j <= 3; j++) {
          double x = .76 * j, H = (3.67 - .23 * j * j) * g, z = sin(j);
          tube(x, 0, z, x, H, z, .49, .16, B, WHITE);
          for (int s = -1; s <= 1; s += 2)
            spike(x, H * .67, z, x + .63 * s * u, H + .59, z + .12, .27, ICE, WHITE);
        }
        for (int j = 0; j < N; j++) {
          double x = 3 * cos(j), y = 4.46 * (1 - (t * 1.93 + rand(j)) % 1), z = sin(j);
          spike(x, y, z, x - .87 * p, y - .69, z, .094, ICE, WHITE);
        }
        burst((t - .47) * 2, 1, 3, BLUE, WHITE);
      }
    }
  }

  void air(int i) {
    switch (i) {
      case 40 -> {
        for (int j = -10; j <= 10; j++) {
          double a = PI * .5 + j * .122 * g + .67 * sin(q),
              x = 3.62 * cos(a),
              y = .62 + 3.62 * sin(a);
          leaf(0, .62, 0, a, 3.68, .39, .07, J, j % 2 == 0 ? MINT : WHITE);
          rod(0, .62, .13, x, y, .13, .036, GOLD);
          bud(x, y, .13, .084, RED);
        }
        bud(0, .62, .21, .29, GOLD);
        for (int n = 0; n < 6; n++) loop(0, 1.45 + .36 * n, 1, 2.66 * p, .28, q * .14, ICE, .025);
        wave((t - .42) * 2, 3, MINT);
      }
      case 41 -> {
        tube(0, 0, -.42, 0, h, -.42, .116, .081, W, GOLD);
        for (int j = 0; j < 5; j++) {
          double a = j * TAU / 5 + q + TAU * u,
              R = 2.11 * g + r,
              X = R * cos(a),
              Y = h + R * sin(a),
              x = R * .68 * cos(a + .86),
              y = h + R * .68 * sin(a + .86);
          int c = j % 2 == 0 ? C : GOLD;
          v(0, h, 0, c, 1);
          v(X, Y, 0, WHITE, 1);
          v(x, y, .38, c, 1);
          v(0, h, .63, RED, 1);
          tube(x, y, .38, 0, h, .63, .17, .071, RED, c);
          shine(X, Y, 0, .29, WHITE);
        }
        bud(0, h, .67, .32, WHITE);
        burst((t - .47) * 2, 2, 3, ORANGE, WHITE);
      }
      case 42 -> {
        for (int j = 0; j < 9; j++) {
          double a = j * TAU / 9 + q * .37,
              R = 2.24 * g - 2.1 * p + r,
              x = R * cos(a),
              y = 2.26 + R * sin(a),
              z = .67 * sin(j);
          rod(x, y, z, x + 1.48 * cos(a), y + 1.48 * sin(a), z, .029, GOLD);
          for (int n = 1; n <= 8; n++)
            for (int s = -1; s <= 1; s += 2) {
              double f = n * .17;
              leaf(
                  x + f * cos(a),
                  y + f * sin(a),
                  z,
                  a + .72 * s,
                  .54 - .03 * n,
                  .087,
                  .13,
                  ICE,
                  WHITE);
            }
        }
        flash(0, 2.26, 1, (t - .43) * 2, 3, WHITE);
      }
      case 43 -> {
        double x = 1.64 * sin(q), y = 3.37 * g - 1.45 * p;
        for (int s = -1; s <= 1; s += 2) {
          v(x, y + 1.2, 0, GOLD, 1);
          v(x + s * 1.37, y, 0, RED, 1);
          v(x, y - 1.66, 0, B, 1);
          v(x, y, .61, WHITE, 1);
          rod(x, y, .61, x + s * 1.37, y, 0, .053, GOLD);
          double X = x, Y = y - 1.66;
          for (int j = 1; j <= 14; j++) {
            double a = x + .74 * sin(j * .39 + q * 2) + s * j * .061, b = y - 1.66 - .14 * j;
            tube(X, Y, 0, a, b, 0, .061, .054, BLUE, ICE);
            if (j % 3 == 0) leaf(a, b, 0, s * 1.2, .41, .18, .07, RED, GOLD);
            X = a;
            Y = b;
          }
        }
        arc(x, y, 0, 0, .71, .085 * p, 1);
        wave((t - .44) * 2, 3, ICE);
      }
      case 44 -> {
        for (int j = -2; j <= 2; j++) {
          double x = 6.58 * (ease(1.73 * t - .15 * abs(j)) - .5),
              y = 2.27 + j * .72 + .41 * sin(q + j),
              z = .62 * cos(j);
          tube(x - .54, y, z, x + .47, y, z, .14, .081, INK, ICE);
          for (int s = -1; s <= 1; s += 2) {
            leaf(x, y, z, PI + s * (1.04 + .36 * sin(q * 4 + j)), 1.08, .25, .38 * s, B, ICE);
            spike(x - .36, y, z, x - 1.18, y + s * .38, z, .13, INK, WHITE);
          }
          spike(x + .39, y, z, x + .76, y, z, .099, RED, GOLD);
          line(x - .72, y, z, x - 3, y + .21, z, .03, WHITE);
        }
        burst((t - .44) * 2, 2, 3, ICE, B);
      }
      case 45 -> {
        for (int j = 0; j < 12; j++) {
          double a = j * 2.4 + q,
              R = 2.37 * g - 1.71 * p,
              x = R * cos(a),
              z = R * .46 * sin(a),
              y = 4.28 * (1 - ease(1.53 * t - .44 * rand(j))) + .22;
          bud(x, y, z, .21, W);
          for (int s = -1; s <= 1; s += 2) {
            double b = s * cos(5 * q + j);
            leaf(x, y, z, PI * .5 - b * 1.21, .98, .24, s * .63 * sin(5 * q + j), ORANGE, L);
          }
          loop(x, y, z, .81, .17, .06, L, .021);
        }
        wave((t - .57) * 2.5, 3, L);
      }
      case 46 -> {
        for (int j = -3; j <= 3; j++) {
          double x = .78 * j,
              Y = 4.46 - .066 * j * j,
              X = x + .49 * sin(q * 2 + j * .38) * u,
              y = Y - (1.35 + .71 * cos(j)) * g;
          rod(x, Y, 0, X, y, 0, .024, GOLD);
          tube(X, y, 0, X, y - .56, 0, .21, .35, B, ICE);
          bud(X, y - .64, 0, .14, GOLD);
          double a = X + .48 * sin(q * 3 + j);
          rod(X, y - .61, 0, a, y - 1.11, 0, .026, GOLD);
          box(a, y - 1.42, 0, .27, .62, .054, j % 2 == 0 ? P : MINT);
          loop(X, y - .56, 0, 1.28 * p, .42 * p, 0, WHITE, .027);
        }
        motes(ICE, 0, 3, 4);
      }
      case 47 -> {
        for (int j = 0; j < 7; j++) {
          double x = -3.2, y = .39, z = .48 * cos(j);
          for (int n = 1; n <= 29; n++) {
            double f = n / 29. * g,
                a = f * 7.31,
                R = (2.24 - 1.87 * f) * (1 - .68 * r),
                X = -2.46 + 4.78 * u + R * cos(a),
                Y = 2.14 + .21 * (j - 3) + R * sin(a);
            tube(x, y, z, X, Y, z, .111 - .071 * f, .107 - .071 * f, J, j % 2 == 0 ? WHITE : MINT);
            if (n % 5 == 0) leaf(X, Y, z, a + PI * .5, .53, .12, .16, J, L);
            x = X;
            y = Y;
          }
        }
        burst((t - .53) * 2, 2, 3, MINT, L);
      }
      case 48 -> {
        for (int j = 0; j < 8; j++) {
          double x = 0, y = 0, z = 0;
          for (int n = 1; n <= 23; n++) {
            double f = n / 23. * g,
                a = j * PI / 4 + f * 9 + q * 2,
                R = .31 + 2.39 * pow(f, 2) * (1 - .69 * p),
                X = R * cos(a) + .71 * sin(f * 4 + q),
                Y = f * 4.43,
                Z = R * .65 * sin(a);
            tube(x, y, z, X, Y, Z, .061 + .11 * f, .069 + .11 * f, BLUE, j % 2 == 0 ? WHITE : ICE);
            if (n % 5 == 0) box(X, Y, Z, .23, .18, .25, W);
            x = X;
            y = Y;
            z = Z;
          }
        }
        wave((t - .48) * 2, 3, ICE);
      }
      case 49 -> {
        double y = 2.37 * g + .17 * sin(q * 3), z = 1.37 * u - .77;
        tube(0, y - .93, z, 0, y + .92, z, .09, .15, INK, GOLD);
        for (int s = -1; s <= 1; s += 2) {
          double b = .72 + .28 * sin(4 * q);
          rod(0, y + .78, z, s * .41, y + 1.41, z, .043, INK);
          bud(s * .41, y + 1.41, z, .094, PINK);
          for (int j = -8; j <= 8; j++) {
            double a = j * .148,
                R = (1.62 + 1.34 * abs(sin(a * 2)) + .34 * a) * g,
                x = s * b * R * cos(a),
                Y = y + R * .73 * sin(a),
                Z = z - R * (1 - b);
            tube(0, y, z, x, Y, Z, .08, .19, D, j % 3 == 0 ? PINK : VIOLET);
            bud(x, Y, Z, .14, GOLD);
            if (abs(j) == 4) bud(x * .68, y + .68 * (Y - y), Z + .24, .33, ICE);
          }
        }
        burst((t - .49) * 2, y, 3, PINK, GOLD);
        motes(P, .32, 3, 4);
      }
    }
  }
}
