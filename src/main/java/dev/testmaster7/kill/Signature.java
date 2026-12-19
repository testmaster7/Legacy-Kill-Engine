package dev.testmaster7.kill;

import static java.lang.Math.*;

final class Signature extends Cinema {
  static final int RUBY = 0xf5093f, ONYX = 0x160f21, BRASS = 0xa04a13, LEAF = 0xffdc71;
  final org.joml.Matrix4f base = new org.joml.Matrix4f(), local = new org.joml.Matrix4f();
  double q, g, p, w, f;

  void play(int i) {
    q = t * TAU;
    g = ease(t / .26);
    p = ease((t - .28) / .29);
    w = ease((t - .61) / .34);
    f = (t - .54) / .42;
    base.set(pose.pose());
    switch (i) {
      case 0 -> edict();
      case 1 -> regalia();
      case 2 -> ledger();
      case 3 -> cage();
      case 4 -> tear();
      case 5 -> time();
      case 6 -> bolide();
      case 7 -> flight();
      case 8, 9 -> lunar(i == 9);
      case 10 -> thunder();
      case 11 -> caldera();
      case 12 -> cyclone();
      default -> {
        if (i < 30) story(i);
        else gambit(i - 30);
      }
    }
    pose.pose().set(base);
  }

  void pivot(double x, double y, double z, double yaw, double pitch, double s) {
    pose.pose()
        .set(base)
        .translate((float) x, (float) y, (float) z)
        .rotateY((float) yaw)
        .rotateX((float) pitch)
        .scale((float) s);
  }

  void gem(double x, double y, double z, double r, int c) {
    for (int i = 0; i < 8; i++) {
      double a = i * PI / 4 + q * .37, b = a + PI / 4;
      int tint = mix(c, WHITE, .11 + .62 * pow(max(0, cos(a + q)), 5));
      v(x, y + r * 1.46, z, c, 1);
      v(x + r * cos(a), y, z + r * sin(a), tint, 1);
      v(x, y - r * 1.46, z, shade(c, 43), 1);
      v(x + r * cos(b), y, z + r * sin(b), mix(c, WHITE, .26), 1);
    }
  }

  void edict() {
    double opening = g * (1 - w * .95),
        r = .98 * opening,
        cx = -.42 * (1 - p) + .09 * sin(q),
        h = 2.45;
    glow(0, h, -.35, 3.2, RUBY, .63);
    for (int j = 0; j < 80; j++) {
      double a = j * PI / 80,
          b = a + PI / 80,
          x = 2.51 * cos(a),
          X = 2.51 * cos(b),
          d = 1.11 * opening * sin(a),
          D = 1.11 * opening * sin(b);
      v(x, h + d, 0, 0x994d72, 1);
      v(X, h + D, 0, 0xffb6bc, 1);
      v(X, h - D, 0, 0xffebe0, 1);
      v(x, h - d, 0, 0xad657e, 1);
      for (int s = -1; s < 2; s += 2) {
        tube(
            x,
            h + s * d,
            .07,
            X,
            h + s * D,
            .07,
            .052 + .06 * sin(a),
            .055 + .06 * sin(b),
            ONYX,
            RUBY);
        if (j % 4 == 0)
          spike(x, h + s * d, .06, x * 1.17, h + s * (d + .36 * sin(a)), .08, .067, ONYX, RED);
      }
    }
    if (r < .012) return;
    loop(cx, h, .16, r, r, 0, ONYX, .065);
    for (int i = 0; i < 112; i++) {
      double a = i * TAU / 112, b = a + TAU / 112, k = r * (.3 + .25 * p);
      int c = mix(RUBY, ORANGE, rand(i) * .84);
      v(cx + r * cos(a), h + r * sin(a), .17, ONYX, 1);
      v(cx + r * cos(b), h + r * sin(b), .17, RUBY, 1);
      v(cx + k * cos(b), h + k * sin(b), .31, c, 1);
      v(cx + k * cos(a), h + k * sin(a), .31, RED, 1);
      v(cx, h, .36, ONYX, 1);
      v(cx + k * cos(a), h + k * sin(a), .31, ONYX, 1);
      v(cx + k * cos(b), h + k * sin(b), .31, ONYX, 1);
      v(cx, h, .36, ONYX, 1);
    }
    for (int j = -1; j <= 1; j += 2)
      for (int l = 0; l < 3; l++) {
        double a = cx + j * r * (.83 - .124 * l);
        line(cx, h - r * .41, .39, a, h + .38 * r, .398, .043 * r, RUBY);
        line(a, h + .38 * r, .398, a - j * .19 * r, h + .012 * r, .39, .026 * r, RED);
      }
    shine(cx - .41 * r, h + .47 * r, .41, .25 * r, WHITE);
    flash(cx, h, .48, f * 1.9, 1.83, RUBY);
    for (int i = 0; i < 5; i++) {
      double u = (t - .49 - i * .049) * 3.1;
      if (u > 0 && u < 1) loop(cx, h, .53 + u, r + 2.09 * u, r + 1.2 * u, 0, RUBY, .038 * (1 - u));
    }
  }

  void regalia() {
    double y = 2.16 + 2.33 * (1 - g) - .58 * p + .21 * cos(q);
    pivot(0, y, 0, -1.44 * (1 - g) + .28 * sin(q), .19 + .061 * cos(2 * q), .76 + .28 * g);
    int n = 96;
    for (int i = 0; i < n; i++) {
      double a = TAU * i / n,
          b = TAU * (i + 1) / n,
          x = 1.52 * cos(a),
          z = 1.52 * sin(a),
          X = 1.52 * cos(b),
          Z = 1.52 * sin(b);
      double u = pow(abs(cos(a * 4)), 5), U = pow(abs(cos(b * 4)), 5);
      int c = mix(BRASS, LEAF, .54 + .44 * sin(3 * a + q));
      v(x, 0, z, c, 1);
      v(X, 0, Z, GOLD, 1);
      v(X * 1.07, .54 + .71 * U, Z * 1.07, c, 1);
      v(x * 1.07, .54 + .71 * u, z * 1.07, LEAF, 1);
      tube(
          x * 1.07,
          .54 + .71 * u,
          z * 1.07,
          X * 1.07,
          .54 + .71 * U,
          Z * 1.07,
          .045,
          .045,
          LEAF,
          WHITE);
      if (i % 3 == 0) sphere(x * 1.035, .12, z * 1.035, .054, .054, WHITE, BRASS, 1);
    }
    ring(0, 1.52, .104, LEAF);
    ring(.26, 1.56, .067, BRASS);
    for (int j = 0; j < 8; j++) {
      double a = j * PI / 4, x = cos(a), z = sin(a);
      for (int i = 0; i < 14; i++) {
        double b = i * PI / 28, B = b + PI / 28, r = 1.5 * cos(b), R = 1.5 * cos(B);
        tube(
            r * x,
            .41 + sin(b) * 1.34,
            r * z,
            R * x,
            .41 + sin(B) * 1.34,
            R * z,
            .064,
            .064,
            GOLD,
            LEAF);
        if (i % 2 == 0) sphere(r * x, .49 + sin(b) * 1.34, r * z, .055, .055, WHITE, GOLD, 1);
      }
      gem(1.66 * x, .58, 1.66 * z, .19, j % 2 == 0 ? RUBY : BLUE);
      sphere(1.63 * x, 1.31, 1.63 * z, .089, .1, LEAF, BRASS, 1);
      if (j % 2 == 0) shine(x * 1.72, .69, z * 1.72, .23, LEAF);
    }
    sphere(0, 1.88, 0, .213, .196, GOLD, BRASS, 1);
    gem(0, 2.22, 0, .169, RUBY);
    pose.pose().set(base);
    wave(f, 3.12, GOLD);
    motes(LEAF, .16, 2.3, 4);
  }

  void ledger() {
    pivot(0, 2.26 + .16 * sin(q), 0, -.27 + .36 * p, .19, .94);
    double angle = 1.55 * (1 - g) + 1.44 * w;
    for (int side = -1; side < 2; side += 2) {
      double x = side * cos(angle), z = sin(angle);
      cube(x, 0, z, 2.11, 2.81, .14, 0, -side * angle, ONYX, 1, 0, 0);
      cube(x, 0, z + .118, 1.95, 2.65, .12, 0, -side * angle, 0xf5d7ab, 1, 0, 0);
      for (int i = 0; i < 10; i++) {
        double y = .99 - i * .21, L = .85 + rand(i) * .8;
        beam(x * .19, y, .19 + z * .19, x * L, y, .19 + z * L, .018, BRASS, .5);
        if (side > 0 && i < 6 * p)
          line(
              x * .28, y - .03, .21 + z * .28, x * L * .86, y + .05, .21 + z * L * .86, .023, RUBY);
      }
    }
    tube(0, -1.42, 0, 0, 1.42, 0, .087, .087, BRASS, GOLD);
    double x = .36 + 1.08 * ((p * 6) % 1), y = 1 - 1.26 * p;
    tube(x, y, .26, x + .94, y + 1.41, .6, .034, .011, INK, GOLD);
    for (int i = 0; i < 22; i++) {
      double u = i / 22., a = .35 + .63 * u;
      for (int j = -1; j <= 1; j += 2)
        tube(
            x + a,
            y + 1.5 * a,
            .26 + a * .32,
            x + a + .27 * j * sin(u * PI),
            y + 1.5 * a + .19,
            .33 + a * .32,
            .04,
            0,
            ONYX,
            RUBY);
    }
    for (int i = 0; i < 23; i++) {
      double a = i * 2.4, u = (i * .618 + t) % 1;
      cube(
          2.31 * cos(a + q * u),
          1.89 - 3.9 * u,
          sin(a) * 1.31,
          .23,
          .36,
          .013,
          a + q,
          u * 9,
          0xffe4c6,
          .81,
          0,
          0);
    }
    flash(0, 0, .52, f, 1.31, RUBY);
  }

  void cage() {
    double r = 2.47 - 1.27 * p + 1.47 * w, h = 4.22 * g * (1 - w * .84);
    for (int j = 0; j < 14; j++) {
      double a = j * TAU / 14 + q * .26, x = r * cos(a), z = r * sin(a);
      for (int i = 0; i <= 1; i++) {
        cube(x, .16 + h * i, z, .25, .31, .26, 0, -a, INK, 1, 0, 0);
        gem(x, .18 + h * i, z, .112, RUBY);
      }
      line(x, .21, z, x, h + .16, z, .041, RUBY);
      if (j % 2 == 0) line(x, .16, z, r * cos(a + .89), h + .16, r * sin(a + .89), .021, RED);
    }
    for (int j = 0; j < 5; j++) ring(.16 + h * j / 4, r, .044, j == 2 ? WHITE : RUBY);
    wave(f, 3.1, RUBY);
  }

  void tear() {
    double d = sin(PI * t) * 1.32;
    for (int j = 0; j < 48; j++) {
      double a = j / 48.,
          b = a + 1. / 48,
          x = .23 * sin(35 * a) + .56 * (a - .5),
          X = .23 * sin(35 * b) + .56 * (b - .5),
          y = .12 + a * 4.62,
          Y = .12 + b * 4.62;
      for (int k = -1; k < 2; k += 2) {
        double r = k * d * pow(sin(PI * a), .81), R = k * d * pow(max(0, sin(PI * b)), .81);
        v(x, y, -.58, ONYX, 1);
        v(X, Y, -.58, ONYX, 1);
        v(X + R, Y, .13, BRASS, 1);
        v(x + r, y, .13, ONYX, 1);
        line(x + r, y, .14, X + R, Y, .14, .028, GOLD);
        if (j % 2 == 0) {
          double z = rand(j), u = .17 + w * .94 + z * .28;
          spike(x + r, y, .12, x + r + k * u, Y + .38, z, .116, BRASS, WHITE);
          cube(x + r + k * u * 1.33, y, z, .123, .239, .11, t * 7 + j, k * q, LEAF, .88, 0, 0);
        }
      }
    }
    glow(0, 2.37, .16, d * .82, ORANGE, .72);
    motes(GOLD, .18, d, 4.22);
  }

  void time() {
    pivot(0, 2.37, 0, q * .27, .13, g);
    pose.pose().rotateZ((float) (PI * p));
    for (int side = -1; side < 2; side += 2) {
      double a = 1.59 * side;
      tube(0, a, 0, 0, a + side * .16, 0, 1.11, 1.19, BRASS, GOLD);
      tube(0, a + .16 * side, 0, 0, a + .161 * side, 0, 1.19, 0, LEAF, BRASS);
      double h = 1.5 * (side > 0 ? 1 - t : t);
      tube(0, a, 0, 0, a - side * h, 0, .047 + h * .51, .036, GOLD, LEAF);
      for (int j = 0; j < 28; j++) {
        double b = TAU * j / 28, B = b + TAU / 28;
        v(0, 0, 0, WHITE, .25);
        v(.91 * cos(b), a, .91 * sin(b), ICE, .24);
        v(.91 * cos(B), a, .91 * sin(B), WHITE, .1);
        v(0, 0, 0, ICE, .11);
        if (j % 7 == 0) {
          tube(cos(b), 0, sin(b), cos(b), a, sin(b), .052, .087, LEAF, BRASS);
          gem(cos(b), a * .8, sin(b), .138, BLUE);
        }
      }
    }
    for (int i = 0; i < 52; i++)
      dot(.08 * sin(i), 1.54 - 3.08 * ((t * 2.37 + rand(i)) % 1), .07 * cos(i), .041, LEAF);
    halo(0, 2.14, GOLD, q);
    shine(0, 0, .22, .42, WHITE);
  }

  void bolide() {
    double x = -3.74 * (1 - p) + 1.21 * (1 - g), y = 4.61 - 3.85 * p;
    for (int j = 0; j < N * 2; j++) {
      double a = j * 2.4 + q,
          r = .74 * sqrt(rand(j)),
          X = x + r * cos(a),
          Y = y + r * sin(a),
          Z = sin(a) * .51,
          L = (1 + rand(j) * 3.52) * (1 - w);
      tube(
          X,
          Y,
          Z,
          X - L,
          Y + .81 * L,
          Z - .31 * L,
          .17 * (1 - w),
          0,
          mix(ORANGE, LEAF, rand(j)),
          RED);
      gem(X, Y, Z + .32, .143 * (1 - w), j % 4 == 0 ? BRASS : ORANGE);
    }
    sphere(x, y, 0, .66 * (1 - w), .66 * (1 - w), WHITE, RED, 1);
    glow(x, y, .69, 1.42, ORANGE, .71);
    wave(f, 3.45, ORANGE);
    burst(f, .39, 3.12, RED, BRASS);
    flash(x, y, 1, f, 2.13, LEAF);
  }

  void flight() {
    double x = -3.8 * (1 - g) + 4.3 * w + .46 * cos(q),
        y = 2.17 + 2.7 * (1 - g) + 2.42 * w + .24 * cos(q * 2),
        z = .52 - 3.21 * (1 - g) - 2 * w;
    int c = 0x145678;
    double X = x, Y = y, Z = z;
    for (int j = 1; j <= 38; j++) {
      double u = j / 38.,
          xx = x + 1.9 * sin(u * 7 - q) * u,
          yy = y + u * (1.19 + sin(9 * u - q)),
          zz = z - 7.46 * u,
          r = (.406 + .19 * sin(8 * u)) * (1 - u);
      tube(X, Y, Z, xx, yy, zz, r + .037, r, c, ICE);
      if (j % 2 == 1) {
        sphere(xx, yy, zz, r, r, 0x319ac6, c, 1);
        spike(xx, yy + r, zz, xx, yy + 2 * r, zz - r, .35 * r, c, ICE);
      }
      if (j == 8)
        for (int s = -1; s <= 1; s += 2) {
          double d = sin(3 * q), A = xx + 1.76 * s, B = yy + .87 + .44 * d;
          tube(xx, yy, zz, A, B, zz, .19, .083, c, ICE);
          double a = xx, b = yy, h = zz;
          for (int i = 0; i <= 40; i++) {
            double l = i / 40.,
                lobe = abs(sin(l * PI * 4)),
                U = xx + s * (.24 + 3.44 * sin(1.54 * l)),
                V = yy - .8 + l * (2.16 + 1.42 * d) - .49 * lobe,
                W = zz - 2.26 + 2.48 * l;
            v(A, B, zz, c, 1);
            v(a, b, h, 0x37baca, .84);
            v(U, V, W, ICE, .77);
            v(A, B, zz, c, 1);
            if (i % 10 == 0) tube(A, B, zz, U, V, W, .081, .021, c, WHITE);
            beam(a, b, h, U, V, W, .023, ICE, .93);
            a = U;
            b = V;
            h = W;
          }
          tube(xx, yy, zz, xx + s * .72, yy - .73, zz - .16, .2, .137, c, c);
          tube(xx + s * .72, yy - .73, zz - .16, xx + s * .81, yy - 1, zz + .46, .13, .091, c, ICE);
          for (int l = -1; l <= 1; l++)
            spike(
                xx + s * .81 + l * .06,
                yy - 1,
                zz + .46,
                xx + s * .81 + l * .14,
                yy - 1.26,
                zz + .59,
                .057,
                WHITE,
                ICE);
        }
      X = xx;
      Y = yy;
      Z = zz;
    }
    pivot(x, y, z, .17 * sin(q), .13 + .12 * sin(2 * q), 1.18);
    sphere(0, 0, 0, .596, .53, 0x368ec1, 0x07214e, 1);
    box(0, -.14, .49, .78, .29, .72, c);
    double jaw = .42 + .19 * sin(p * PI) + .05 * cos(3 * q);
    box(0, -jaw, .47, .67, .119, .65, c);
    for (int s = -1; s <= 1; s += 2) {
      tube(.27 * s, .31, 0, .59 * s, .77, -.41, .166, .089, c, LEAF);
      tube(.59 * s, .77, -.41, .67 * s, 1.19, -.88, .097, 0, LEAF, WHITE);
      for (int i = 0; i < 6; i++)
        spike(.38 * s, .25 - i * .08, .04, (.98 - .043 * i) * s, .69 - .22 * i, -.63, .205, c, ICE);
      tube(.05 * s, .16, .54, .57 * s, .32, .31, .1, .049, ONYX, c);
      line(.13 * s, .079, .61, .41 * s, .175, .54, .051, ICE);
      shine(.26 * s, .13, .65, .215, ICE);
      sphere(.231 * s, -.082, .852, .056, .038, INK, ONYX, 1);
      for (int j = 0; j < 4; j++)
        spike(
            (.3 - j * .08) * s,
            -.274,
            .819,
            (.29 - j * .081) * s,
            -.47 + .041 * j,
            .851,
            .045,
            WHITE,
            LEAF);
      for (int j = 0; j < 20; j++) {
        double a = j * .05, b = a + .05;
        tube(
            s * (.33 + 1.27 * a),
            -.14 - .39 * sin(a * 5 + t * 4),
            .72 - 1.9 * a * a,
            s * (.33 + 1.27 * b),
            -.14 - .39 * sin(b * 5 + t * 4),
            .72 - 1.9 * b * b,
            .032 * (1 - a),
            .032 * (1 - b),
            GOLD,
            LEAF);
      }
    }
    gem(0, .33, .427, .103, ICE);
  }

  void lunar(boolean solar) {
    double y = 2.52 + (1 - g) * 1.83,
        r = 1.78 * g * (1 - w * .32),
        offset = (ease(t / .45) + ease((t - .54) / .46) - 1) * 2.23;
    int c = solar ? GOLD : RUBY;
    glow(0, y, -.12, 3.61, c, .54);
    for (int i = 0; i < 128; i++) {
      double a = i * PI / 128 - PI / 2,
          b = a + PI / 128,
          u = cos(a),
          U = cos(b),
          l = sin(a),
          L = sin(b);
      double A = solar ? max(-u, min(u, offset - u)) : u * (2 * p - 1),
          B = solar ? max(-U, min(U, offset - U)) : U * (2 * p - 1);
      double D = solar ? max(-u, min(u, offset + u)) : u,
          E = solar ? max(-U, min(U, offset + U)) : U;
      int m = mix(c, solar ? WHITE : 0xff8868, .33 + .22 * l + .064 * cos(a * 18));
      strip(-u, A, l, -U, B, L, r, y, m);
      strip(A, D, l, B, E, L, r, y, 0x100b23);
      strip(D, u, l, E, U, L, r, y, m);
      double h = i * TAU / 128 + q * .16, R = r * (1 + .37 * rand(i) * (.46 + .54 * p));
      beam(
          r * cos(h),
          y + r * sin(h),
          .005,
          R * cos(h + .061),
          y + R * sin(h + .061),
          .025,
          .035,
          c,
          .69);
    }
    loop(0, y, .051, r, r, 0, c, .034);
    if (solar) {
      for (int i = -1; i <= 1; i += 2)
        loop(0, y, .11, r * 1.66, r * .25 + i * .103, .38 + .14 * sin(q), LEAF, .019);
      shine(r * cos(q), y + r * sin(q), .14, .91, WHITE);
    } else {
      for (int i = 0; i < 17; i++) {
        double a = 2.4 * i + q * .43, x = r * rand(i) * cos(a), Y = y + r * .88 * rand(i) * sin(a);
        if (x < r * (2 * p - 1) * .6)
          loop(x, Y, .032, .041 + .088 * rand(i), .071, 0, 0x911325, .012);
      }
      for (int j = 0; j < 9; j++) {
        double x = 3.44 - ((t + j * .11) % 1) * 6.88,
            Y = y + .67 * sin(j + q),
            fl = .19 * sin(q * 6 + j);
        for (int k = -1; k <= 1; k += 2)
          tube(x, Y, .27, x + k * .23, Y + fl, .29, .046, 0, INK, ONYX);
      }
    }
  }

  void strip(
      double a, double b, double l, double c, double d, double L, double r, double y, int col) {
    v(a * r, y + r * l, 0, col, 1);
    v(b * r, y + r * l, 0, col, 1);
    v(d * r, y + r * L, 0, col, 1);
    v(c * r, y + r * L, 0, col, 1);
  }

  void thunder() {
    for (int i = 0; i < 17; i++) {
      double x = 3.11 * cos(i + q * .19), z = sin(i) * 1.65;
      sphere(x, 4.86 + .16 * cos(i), z, .93, .49, 0x467099, INK, .91);
      glow(x, 4.51, z, .81, ICE, .32);
    }
    double h = 4.54 * (1 - ease((t - .21) * 6));
    if (t > .2 && t < .8) {
      arc(.12, 4.6, 0, .18 + h, .11, .163 * (1 - w), ((int) (t * 12)) * 7);
      glow(0, .35 + h, .35, 1.56, ICE, .63);
    }
    for (int j = 0; j < 9; j++) {
      double a = j * TAU / 9, u = sat((t - .34) * 3);
      if (u > 0) arc(0, .19, cos(a) * u * 3.22, .11, sin(a) * u * 2.13, .045 * (1 - w), j);
    }
    wave((t - .34) * 2.38, 3.67, ICE);
    burst((t - .34) * 2, .11, 3.91, BLUE, WHITE);
  }

  void caldera() {
    for (int j = 0; j < 56; j++) {
      double a = j * TAU / 56, b = a + TAU / 56;
      for (int i = 0; i < 8; i++) {
        double u = i / 8., U = u + .125, r = 2.2 - 1.57 * sqrt(u), R = 2.2 - 1.57 * sqrt(U);
        int c = mix(0x351c28, 0x955339, rand(j + i * 61));
        v(r * cos(a), u * 2.17 * g, r * sin(a), c, 1);
        v(r * cos(b), u * 2.17 * g, r * sin(b), c, 1);
        v(R * cos(b), U * 2.17 * g, R * sin(b), c, 1);
        v(R * cos(a), U * 2.17 * g, R * sin(a), c, 1);
        if (j % 6 == 0 && p > 1 - u)
          line(
              r * cos(a),
              u * 2.17 * g + .051,
              r * sin(a),
              R * cos(a),
              U * 2.17 * g + .051,
              R * sin(a),
              .047,
              ORANGE);
      }
    }
    ring(2.18 * g, .63, .13, ORANGE);
    glow(0, 2.34 * g, .2, 1.33, ORANGE, .86);
    for (int i = 0; i < 2 * N; i++) {
      double u = sat((t - .24 - .29 * rand(i)) * 2.44),
          r = u * (.84 + 2.26 * rand(i + 1)),
          a = i * 2.4,
          y = 2.17 * g + u * (3.29 + rand(i) * 4.8) - 9.11 * u * u;
      if (y > .14 && u > 0) {
        gem(r * cos(a), y, r * sin(a), .089, ORANGE);
        glow(r * cos(a), y, r * sin(a), .3, GOLD, .69);
      }
      if (i % 4 == 0)
        sphere(
            cos(a) * p,
            2.28 * g + p * (1.51 + rand(i)),
            sin(a),
            .754 * p,
            .51 * p,
            0x664549,
            INK,
            .88);
    }
  }

  void cyclone() {
    for (int j = 0; j < 9; j++) {
      double X = 0, Y = .14, Z = 0;
      for (int i = 0; i <= 56; i++) {
        double u = i / 56.,
            a = 12 * u + j * TAU / 9 - 4 * q,
            r = (.21 + 2.24 * u * u) * g,
            xx = .43 * sin(7 * u + q) + r * cos(a),
            yy = .16 + 4.87 * u,
            zz = r * sin(a);
        tube(
            X,
            Y,
            Z,
            xx,
            yy,
            zz,
            .061 + .19 * u,
            .064 + .19 * u,
            mix(0x354760, WHITE, u * .62),
            0x728da1);
        if (i % 12 == 0) cube(xx * 1.34, yy, zz * 1.43, .17, .19, .23, q + j, a, 0x6c4d31, 1, 0, 0);
        X = xx;
        Y = yy;
        Z = zz;
      }
    }
    for (int i = 0; i < N; i++) {
      double a = i * 2.4 + q * 2;
      sphere(cos(a) * g, .23, sin(a) * g, .41, .25, 0x947964, INK, .65);
    }
  }

  void story(int id) {
    switch (id) {
      case 13 -> { // portal relay
        for (int j = -1; j <= 1; j += 2) {
          double x = j * 1.98, y = 2.36 + j * .61;
          for (int i = 0; i < 64; i++) {
            double a = i * TAU / 64 + j * q,
                b = a + TAU / 64,
                r = g * (1.31 + .09 * cos(a * 8 - q));
            double X = x + r * cos(a), Y = y + r * sin(a);
            line(X, Y, 0, x + r * cos(b), y + r * sin(b), 0, .026, GOLD);
            double h = (rand(i) + 2 * t) % 1;
            beam(
                X,
                Y,
                0,
                X - h * .71 * sin(a),
                Y + .71 * h * cos(a) - h * h,
                .2,
                .021,
                ORANGE,
                1 - h);
            if (i % 8 == 0) line(X, Y, 0, x - r * sin(a), y + r * cos(a), 0, .012, LEAF);
          }
          loop(x, y, .04, g, g, q, GOLD, .019);
        }
        for (int j = 0; j < 4; j++)
          for (int i = 0; i < 21; i++) {
            double a = i / 21., b = a + .048, h = j * PI / 2 + q * 2;
            line(
                3.96 * a - 1.98,
                1.75 + 1.22 * a + sin(a * TAU + h) * .39,
                cos(h + a * TAU),
                3.96 * b - 1.98,
                1.75 + 1.22 * b + sin(b * TAU + h) * .39,
                cos(h + b * TAU),
                .022 * g,
                GOLD);
          }
        flash(0, 2.4, 1, f, 1.39, WHITE);
      }
      case 14 -> { // violin
        pivot(0, 2.12, 0, .26 * sin(q), .13, g);
        pose.pose().rotateZ(-.39f);
        for (int j = -1; j <= 1; j += 2) {
          for (int l = 0; l < 2; l++)
            sphere(.29 * j, -1.05 + .95 * l, 0, .51 - .09 * l, .62 - .18 * l, BRASS, 0x3b1014, 1);
          tube(.31 * j, -.87, .18, .46 * j, -.06, .16, .29, .17, BRASS, ORANGE);
          beam(.42 * j, -.85, .52, .36 * j, -.35, .46, .032, ONYX, 1);
        }
        box(0, .81, .22, .291, 2.09, .16, INK);
        box(0, -.88, .54, .61, .07, .15, GOLD);
        for (int j = 0; j < 4; j++) {
          double x = (j - 1.5) * .065;
          beam(x, -1.32, .63, x, 1.75, .34, .008, WHITE, 1);
          sphere(.22 * (j % 2 * 2 - 1), 1.38 + j * .15, .2, .088, .066, LEAF, BRASS, 1);
        }
        double a = sin(q * 3);
        rod(-1.83 + a, -.67, .69, 1.83 + a, -.33, .69, .067, GOLD);
        for (int j = 0; j < 7; j++) {
          double u = (t + j / 7.) % 1;
          loop(0, -.64, 0, u * 2.56, u * .74, .11, GOLD, .023 * (1 - u));
        }
      }
      case 15 -> { // keys
        for (int i = 0; i < 23; i++) {
          double a = (i - 11) * .098,
              x = 3.31 * sin(a),
              y = 2.31 + .71 * sin(4 * a - q * 2),
              z = 2.61 * cos(a) - 2.22;
          cube(x, y, z, .284, 1.83 * g, .24, -a, -a, WHITE, 1, 0, 0);
          if (i % 7 != 2 && i % 7 != 6)
            cube(x + .116, y + .39, z + .19, .146, 1.06 * g, .16, -a, -a, INK, 1, 0, 0);
          if (sin(a * 4 - 2 * q) > .64) {
            shine(x, y - .88, z + .26, .34, ICE);
            line(x, y - .89, z, x, .09, z, .017, BLUE);
          }
        }
        wave(f, 3, ICE);
      }
      case 16 -> { // tuning bells
        for (int i = 0; i < 5; i++) {
          double x = (i - 2) * 1.22, y = 2.62 + .61 * cos(i + q), a = .42 * sin(i + q * 3);
          pivot(x, y, 0, 0, 0, g);
          pose.pose().rotateZ((float) a);
          tube(0, 1.63, 0, 0, .43, 0, .019, .019, LEAF, WHITE);
          sphere(0, .19, 0, .337, .384, LEAF, BRASS, 1);
          tube(0, .21, 0, 0, -.32, 0, .33, .472, GOLD, BRASS);
          ring(-.33, .48, .067, LEAF);
          sphere(-a * .57, -.44, 0, .124, .117, LEAF, BRASS, 1);
          double u = (2 * t + i * .2) % 1;
          loop(0, -.38, 0, .32 + u, .14 + .21 * u, 0, LEAF, .024 * (1 - u));
        }
      }
      case 17 -> { // looking glass
        for (int i = 0; i < 24; i++) {
          double a = i * TAU / 24,
              b = a + TAU / 24,
              d = p * rand(i),
              x = cos(a) * d,
              y = 2.52 + sin(a) * d - w * 1.93,
              z = d * 1.52;
          double r = 1.49 * g, h = 1.98 * g;
          v(x, y, z, 0x312565, 1);
          v(x + r * cos(a), y + h * sin(a), z, ICE, 1);
          v(x + r * cos(b), y + h * sin(b), z - .09 * p, BLUE, 1);
          v(x, y, z, WHITE, 1);
          tube(
              x + r * cos(a),
              y + h * sin(a),
              z,
              x + r * cos(b),
              y + h * sin(b),
              z,
              .072,
              .07,
              BRASS,
              GOLD);
          if (i % 3 == 0) gem(x + r * cos(a), y + h * sin(a), z + .06, .136, VIOLET);
        }
        flash(0, 2.4, .7, (t - .36) * 3, 2.3, ICE);
      }
      case 18 -> { // library
        for (int j = 0; j < 25; j++) {
          double a = q + 2.4 * j,
              r = (1.91 + .46 * sin(j)) * (1 - p * .77 + w),
              h = .39 + 3.79 * rand(j);
          pivot(r * cos(a), h, r * sin(a), -a, q * .25, g);
          pose.pose().rotateZ((float) (sin(a) * .48));
          box(0, 0, 0, .43, .61, .148, WHITE);
          box(0, 0, .091, .46, .65, .057, j % 2 == 0 ? 0x841844 : 0x0a4e53);
          for (int i = -1; i <= 1; i += 2) box(0, .18 * i, .135, .37, .024, .011, LEAF);
          gem(0, 0, .15, .069, GOLD);
        }
        pose.pose().set(base);
        motes(GOLD, .13, 1.8, 4.14);
      }
      case 19 -> { // quasar
        pivot(0, 2.28, 0, .25, .36, g);
        pose.pose().rotateZ((float) (.31 + q * .26));
        sphere(0, 0, 0, .81, .81, VIOLET, INK, 1);
        for (int j = 0; j < 7; j++) {
          double r = 1 + j * .21;
          for (int i = 0; i < N; i++) {
            double a = i * TAU / N + q * (3 - j * .28), b = a + TAU / N;
            if (i % 7 != 0)
              tube(
                  r * cos(a),
                  .043 * j,
                  r * sin(a),
                  r * cos(b),
                  .043 * j,
                  r * sin(b),
                  .042,
                  .035,
                  j % 2 == 0 ? ICE : VIOLET,
                  WHITE);
          }
        }
        for (int s = -1; s <= 1; s += 2) tube(0, 0, 0, 0, s * 3.7 * p, 0, .39, .012, WHITE, ICE);
      }
      case 20 -> { // cosmic staircase
        for (int i = 0; i < 28; i++) {
          double a = i * .29 + q, y = .14 + i * .151, r = 1.68 * g;
          cube(
              cos(a) * r,
              y,
              sin(a) * r,
              .97,
              .12,
              .47,
              0,
              -a,
              i % 2 == 0 ? 0x43377b : 0x796ba8,
              1,
              0,
              0);
          tube(
              cos(a) * (r + .43),
              y,
              sin(a) * (r + .43),
              cos(a) * (r + .43),
              y + .62,
              sin(a) * (r + .43),
              .037,
              .027,
              GOLD,
              LEAF);
          if (abs(i - p * 27) < 2) shine(cos(a) * r, y + .34, sin(a) * r, .49, WHITE);
        }
        motes(VIOLET, .1, 1, 4.3);
      }
      case 21 -> { // pearl strings
        for (int j = 0; j < 6; j++) {
          double a = j * PI / 3 + q;
          for (int i = 0; i <= 22; i++) {
            double u = i / 22., r = 1.42 + .93 * cos(PI * u * 2) - p * .41, b = a + u * TAU;
            sphere(
                r * cos(b),
                .21 + u * 4.04 * g,
                r * sin(b),
                .108,
                .121,
                i % 3 == 0 ? GOLD : WHITE,
                i % 3 == 0 ? BRASS : 0x7f589b,
                1);
          }
        }
        gem(0, 2.34, 0, .65 * g, MINT);
        glow(0, 2.34, .67, 1.32, MINT, .5);
      }
      case 22 -> { // observatory
        pivot(0, 2.21, 0, q, .43, g);
        for (int i = 0; i < 4; i++) {
          double r = .74 + i * .43, a = q * (1 + i * .41);
          ring(0, r, .032, LEAF);
          sphere(
              r * cos(a),
              0,
              r * sin(a),
              .14 + i * .046,
              .14 + i * .046,
              i % 2 == 0 ? ICE : ORANGE,
              INK,
              1);
          pose.pose().rotateX(.78f);
        }
        sphere(0, 0, 0, .48, .48, LEAF, ORANGE, 1);
        glow(0, 0, .5, 1.05, GOLD, .65);
      }
      case 23 -> { // threads of fate
        for (int j = 0; j < 11; j++) {
          double X = -3, Y = 1 + j * .23, Z = 0;
          for (int i = 1; i <= 36; i++) {
            double a = i / 36.,
                x = a * 6 - 3,
                y = 1 + j * .23 + sin(a * PI) * sin(8 * a + q * 2 + j) * 1.21 * g,
                z = sin(j + a * 8 + q);
            tube(X, Y, Z, x, y, z, .029, .022, RUBY, LEAF);
            X = x;
            Y = y;
            Z = z;
            if (abs(a - p) < .026) gem(x, y, z, .104, WHITE);
          }
        }
        burst(f, 2, 2.79, RUBY, GOLD);
      }
      case 24 -> { // wax
        for (int i = 0; i < 12; i++) {
          double a = i * TAU / 12 + q * .41,
              x = cos(a) * 2.06,
              z = sin(a) * 1.61,
              y = (.67 + rand(i) * 1.93) * g;
          tube(x, .12, z, x, y, z, .152, .152, 0xba8a73, WHITE);
          tube(x, y, z, x, y + .02, z, .152, 0, WHITE, LEAF);
          spike(x, y, z, x + .13 * sin(i + q * 4), y + .47, z, .129, GOLD, RED);
          glow(x, y + .21, z, .49, ORANGE, .71);
        }
        tube(0, 4.92 - 2.61 * p, 0, 0, 2.51 - 2.21 * p, 0, .24, .46, BRASS, LEAF);
        tube(0, .13, 0, 0, .23, 0, 1.14 * p, .97 * p, RUBY, RED);
        wave(f, 3, RUBY);
      }
      case 25 -> { // kaleidoscope window
        for (int i = 0; i < 16; i++) {
          double a = i * PI / 8 + q * .27,
              x = cos(a),
              y = sin(a),
              r = 2.01 * g,
              d = w * (1 + rand(i));
          int c = i % 3 == 0 ? RUBY : i % 3 == 1 ? BLUE : VIOLET;
          v(x * d, 2.45 + y * d, d, WHITE, 1);
          v(x * (r * .58 + d) - y * .22, 2.45 + y * (r * .58 + d) + x * .22, d, c, 1);
          v(x * (r + d), 2.45 + y * (r + d), .34 + d, LEAF, 1);
          v(x * (r * .58 + d) + y * .22, 2.45 + y * (r * .58 + d) - x * .22, d, c, 1);
          loop(x * (r * .58 + d), 2.45 + y * (r * .58 + d), d + .15, .76 * g, .227, a, GOLD, .019);
        }
        loop(0, 2.45, 0, 2.14 * g, 2.14 * g, 0, LEAF, .051);
        shine(0, 2.45, .39, .73, GOLD);
      }
      case 26 -> { // eclipse loom
        for (int j = 0; j < 2; j++) {
          double a = q + j * PI, x = cos(a) * 2.16 * (1 - p), y = 2.45 + sin(a) * 1.62 * (1 - p);
          int c = j == 0 ? PINK : ICE;
          for (int i = 0; i < N; i++) {
            double u = i / (double) N, b = a - u * 2.3, r = 2.16 * (1 - p) + u;
            glow(cos(b) * r, 2.45 + sin(b) * r * .75, -u, .64 * (1 - u), c, .39);
          }
          sphere(x, y, 0, .47 * g, .47 * g, WHITE, c, 1);
        }
        for (int i = 0; i < 12; i++) {
          double a = i * PI / 6 + q;
          line(0, 2.45, .11, p * 3 * cos(a), 2.45 + p * 2.1 * sin(a), sin(a), .029 * p, VIOLET);
        }
        flash(0, 2.45, .52, f, 2.35, WHITE);
      }
      case 27 -> { // pendulum
        double a = 1.19 * cos(q * 1.53) * (1 - w), x = 3.33 * sin(a), y = 4.61 - 3.33 * cos(a);
        for (int i = 0; i < 18; i++) {
          double u = i / 18.;
          loop(x * u, 4.61 + (y - 4.61) * u, 0, .076, .137, a, i % 2 == 0 ? GOLD : BRASS, .028);
        }
        for (int i = -10; i <= 10; i++) {
          double b = i * .112, X = 4.06 * sin(b), Y = 4.61 - 4.06 * cos(b);
          rod(X, Y, 0, X * 1.06, Y - .13, 0, .054, LEAF);
        }
        sphere(x, y, 0, .56, .56, LEAF, BRASS, 1);
        gem(x, y, .55, .24, RUBY);
        shine(x, y, .79, .28, WHITE);
      }
      case 28 -> { // tower of paper
        for (int j = 0; j < 42; j++) {
          double u = j / 42., a = u * PI + q * w * 2, r = 2.52 * (1 - g) + w * (.81 + rand(j));
          cube(
              r * cos(a),
              .12 + 3.84 * u,
              r * sin(a),
              1.02,
              .074,
              1.37,
              w * 1.61,
              a,
              WHITE,
              1,
              0,
              0);
          box(r * cos(a), .19 + 3.84 * u, r * sin(a), .14, .086, .11, RUBY);
        }
        wave(f, 3.34, WHITE);
      }
      case 29 -> { // metronome
        for (int s = -1; s <= 1; s += 2) {
          tube(1.27 * s, .18, 0, .34 * s, 3.88 * g, 0, .11, .066, BRASS, LEAF);
          tube(1.27 * s, .18, 0, 0, .18, 1, .16, .14, INK, GOLD);
        }
        double a = sin(q * 3) * .72;
        rod(0, .74, .71, 3.24 * sin(a), .74 + 3.24 * cos(a), .71, .086, LEAF);
        cube(2 * sin(a), .74 + 2 * cos(a), .71, .47, .39, .37, -a, 0, GOLD, 1, 0, 0);
        gem(0, .74, .84, .26, RUBY);
        for (int i = 0; i < 4; i++) wave(t * 3 - i, 2.86, LEAF);
      }
    }
  }

  // Choreographed tactical vignettes. Squares encoded as file/rank pairs (11 .. 88).
  static final int PAWN = 1, KNIGHT = 2, BISHOP = 3, ROOK = 4, QUEEN = 5, KING = 6;

  double file(int sq) {
    return (sq / 10 - 4.5) * .68;
  }

  double rank(int sq) {
    return (sq % 10 - 4.5) * .68;
  }

  void solo(int piece, int at) {
    move(piece, at, at, 0, 1);
  }

  void target(int piece, int at, double strike) {
    double u = ease((t - strike + .053) / .19);
    double old = fade;
    fade *= 1 - u;
    solo(-piece, at);
    fade = old;
    if (u > 0 && u < 1)
      for (int j = 0; j < 18; j++) {
        double a = j * 2.4;
        gem(
            file(at) + u * cos(a),
            .33 + u * (1.05 + rand(j)),
            rank(at) + u * sin(a),
            .074 * (1 - u),
            j % 2 == 1 ? RUBY : LEAF);
      }
  }

  void move(int kind, int from, int to, double start, double end) {
    double m = ease((t - start) / (end - start)),
        x = file(from) + (file(to) - file(from)) * m,
        z = rank(from) + (rank(to) - rank(from)) * m;
    int a = abs(kind),
        c = kind > 0 ? 0xfff1d1 : 0x564d85,
        d = kind > 0 ? 0xa96937 : ONYX,
        e = kind > 0 ? LEAF : 0xff497a;
    boolean still = from == to;
    double y = .09 + (still ? 0 : sin(m * PI) * (a == KNIGHT ? 1.39 : a == KING ? .88 : .19));
    if (!still && m > 0) {
      line(file(from), .102, rank(from), x, .102, z, .024, e);
      flash(x, .49, z, (t - end) * 5, 1.06, e);
    }
    if (fade < .002) return;
    local.set(pose.pose());
    pose.pose()
        .translate((float) x, (float) y, (float) z)
        .scale((float) (ease((t - .096) / .133) * (a == PAWN ? .76 : 1)));
    if (kind < 0) pose.pose().rotateY((float) PI);
    double h = a == KING || a == QUEEN ? .72 : .53;
    tube(0, 0, 0, 0, .092, 0, .293, .278, d, c);
    tube(0, .092, 0, 0, .157, 0, .281, .209, c, c);
    tube(0, .157, 0, 0, .19, 0, .221, .215, e, d);
    tube(0, .19, 0, 0, h - .082, 0, .201, .093, c, d);
    tube(0, h - .082, 0, 0, h, 0, .093, .176, d, c);
    tube(0, h, 0, 0, h + .045, 0, .179, .164, c, e);
    switch (a) {
      case PAWN -> sphere(0, h + .189, 0, .182, .186, c, d, 1);
      case KNIGHT -> {
        tube(0, h - .13, 0, -.103, h + .284, 0, .197, .138, c, d);
        sphere(-.047, h + .317, 0, .169, .15, c, d, 1);
        tube(-.02, h + .344, 0, .221, h + .191, 0, .146, .078, c, c);
        sphere(.22, h + .19, 0, .079, .08, c, d, 1);
        for (int k = -1; k < 2; k += 2) {
          spike(-.081, h + .396, .077 * k, -.137, h + .562, .113 * k, .071, c, e);
          sphere(.053, h + .353, .119 * k, .032, .028, e, d, 1);
        }
        for (int j = 0; j < 7; j++)
          spike(-.161, h + .386 - .055 * j, 0, -.306, h + .323 - .072 * j, 0, .059, d, e);
      }
      case BISHOP -> {
        sphere(0, h + .18, 0, .172, .207, c, d, 1);
        tube(0, h + .241, 0, 0, h + .461, 0, .167, .021, c, e);
        sphere(0, h + .465, 0, .049, .053, e, d, 1);
        for (int k = -1; k <= 1; k += 2)
          beam(-.02, h + .176, k * .179, .115, h + .345, k * .113, .019, d, 1);
      }
      case ROOK -> {
        tube(0, h, 0, 0, h + .246, 0, .185, .224, c, c);
        tube(0, h + .246, 0, 0, h + .249, 0, .224, 0, d, d);
        for (int j = 0; j < 8; j++) {
          double A = j * TAU / 8;
          cube(.181 * cos(A), h + .286, .181 * sin(A), .09, .108, .095, 0, -A, c, 1, 0, 0);
        }
      }
      case KING, QUEEN -> {
        tube(0, h, 0, 0, h + .216, 0, .139, .231, d, c);
        sphere(0, h + .211, 0, .218, .129, c, d, 1);
        if (a == KING) {
          box(0, h + .394, 0, .074, .304, .083, e);
          box(0, h + .439, 0, .224, .066, .083, e);
        } else
          for (int j = 0; j < 7; j++) {
            double A = j * TAU / 7;
            spike(
                .157 * cos(A),
                h + .184,
                .157 * sin(A),
                .237 * cos(A),
                h + .397,
                .237 * sin(A),
                .083,
                c,
                e);
          }
        gem(0, h + .298, 0, .076, e);
      }
    }
    pose.pose().set(local);
  }

  void gambit(int i) {
    pivot(
        0,
        2.02 + .94 * (1 - g),
        -.22,
        (t - .5) * .54 * (i % 2 == 0 ? 1 : -1),
        .456 + .12 * (1 - g),
        .73 + .24 * g - .18 * w);
    for (int j = 1; j <= 8; j++)
      for (int k = 1; k <= 8; k++) {
        int at = j * 10 + k;
        double l = ease((t - .011 * abs(j - k)) / .14);
        if (l > 0)
          box(
              file(at),
              -.049 - .61 * (1 - l),
              rank(at),
              .674 * l,
              .23,
              .674 * l,
              (j + k) % 2 == 0 ? 0xd8c4aa : 0x30294c);
      }
    for (int k = 1; k <= 8; k++)
      for (int j = -1; j <= 1; j += 2) {
        box(file(k * 10), -.076, j * 2.765, .68, .273, .087, LEAF);
        box(j * 2.765, -.076, file(k * 10), .087, .273, .68, LEAF);
      }
    switch (i) {
      case 0 -> {
        if (t < .55) move(2, 37, 45, .21, .46);
        else move(2, 45, 53, .55, .78);
        solo(-6, 33);
        target(5, 53, .78);
      }
      case 1 -> {
        move(6, 58, 78, .25, .54);
        move(4, 88, 68, .31, .68);
        solo(-6, 51);
      }
      case 2 -> {
        move(6, 58, 38, .26, .61);
        move(4, 18, 48, .31, .68);
        solo(-6, 71);
        solo(-3, 22);
      }
      case 3 -> {
        double a = fade;
        fade *= 1 - ease((t - .58) / .16);
        move(-1, 52, 54, .21, .4);
        fade = a;
        move(1, 44, 53, .43, .65);
        flash(file(54), .4, rank(54), f * 2, 1.14, RUBY);
      }
      case 4, 14 -> {
        double a = fade;
        fade *= 1 - ease((t - .43) / .15);
        move(1, 42, 41, .22, .44);
        fade = a * ease((t - .47) / .18);
        solo(i == 4 ? 5 : 2, 41);
        fade = a;
        solo(-6, i == 4 ? 73 : 62);
        shine(file(41), 1.23, rank(41), 1.19 * sin(p * PI), LEAF);
      }
      case 5 -> {
        move(3, 17, 62, .29, .57);
        target(4, 62, .57);
        solo(-6, 71);
      }
      case 6 -> {
        if (t < .43) move(4, 27, 24, .21, .43);
        else move(4, 24, 74, .43, .72);
        target(3, 74, .72);
      }
      case 7 -> {
        move(-6, 42, 43, .21, .47);
        move(6, 46, 45, .5, .73);
        flash(file(44), .62, rank(44), f, 1.36, LEAF);
      }
      case 8 -> {
        double a = fade;
        fade *= 1 - ease((t - .66) / .13);
        move(5, 27, 63, .23, .46);
        fade = a;
        target(2, 63, .46);
        move(-3, 81, 63, .51, .71);
      }
      case 9 -> {
        for (int j = 2; j < 8; j++) move(1, 10 * j + 7, 10 * j + 5, .16 + .039 * j, .43 + .039 * j);
        solo(-6, 42);
      }
      case 10 -> {
        solo(4, 57);
        move(3, 55, 33, .29, .61);
        solo(-6, 51);
        if (p > .9) {
          line(.34, .76, 1.7, .34, .76, -2.38, .027, RUBY);
          line(-1.02, .76, -1.02, .34, .76, -2.38, .026, RUBY);
        }
      }
      case 11 -> {
        solo(-6, 72);
        solo(-5, 54);
        move(3, 16, 27, .21, .52);
        if (t > .52) line(file(27), .74, rank(27), file(72), .74, rank(72), .029, LEAF);
      }
      case 12 -> {
        solo(3, 27);
        solo(-6, 72);
        if (t < .46) move(4, 63, 33, .24, .46);
        else move(4, 33, 63, .48, .73);
        target(5, 33, .46);
      }
      case 13 -> {
        solo(-6, 61);
        for (int j = 5; j <= 7; j++) solo(-1, 10 * j + 2);
        move(4, 16, 11, .29, .62);
      }
      case 15 -> {
        move(3, 17, 53, .24, .47);
        move(3, 87, 43, .46, .72);
        target(2, 53, .47);
        target(4, 43, .72);
      }
      case 16 -> {
        solo(-6, 81);
        solo(-4, 71);
        solo(-1, 72);
        solo(-1, 82);
        move(2, 43, 62, .28, .59);
      }
      case 17 -> {
        move(4, 27, 57, .22, .47);
        move(4, 85, 55, .51, .72);
        solo(-6, 51);
      }
      case 18 -> {
        move(6, 55, 54, .24, .46);
        move(1, 44, 43, .49, .71);
        solo(-6, 41);
      }
      case 19 -> {
        solo(6, 43);
        move(5, 75, 42, .25, .57);
        target(6, 41, .74);
        flash(file(41), 1.13, rank(41), (t - .71) * 4, 2.04, LEAF);
      }
    }
  }
}
