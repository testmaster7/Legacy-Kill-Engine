package dev.testmaster7.kill;

import static java.lang.Math.*;

/** Reusable geometry, choreography and lighting. Local +Z faces the viewer. */
abstract class Cinema extends Art {
  final double[] corners = new double[72];

  void vertex(int i, int c, double alpha) {
    v(corners[i], corners[i + 1], corners[i + 2], c, alpha);
  }

  static int material(int c, double nx, double ny, double nz) {
    double sun = -nx * .43 + ny * .73 + nz * .52;
    double gloss = pow(max(0, -nx * .24 + ny * .39 + nz * .888), 18);
    return mix(shade(c, (int) (64 + 35 * sun)), WHITE, .31 * gloss + .09 * max(0, -nz));
  }

  @Override
  void bevel(
      double x,
      double y,
      double z,
      double w,
      double h,
      double d,
      double roll,
      double yaw,
      int c,
      double alpha) {
    double cr = cos(roll),
        sr = sin(roll),
        cy = cos(yaw),
        sy = sin(yaw),
        cut = min(.078, min(w, min(h, d)) * .17);
    for (int i = 0; i < 8; i++)
      for (int j = 0; j < 3; j++) {
        int k = i * 9 + 3 * j;
        double X = ((i & 1) * 2 - 1) * (w * .5 - (j == 0 ? 0 : cut)),
            Y = ((i & 2) - 1) * (h * .5 - (j == 1 ? 0 : cut)),
            Z = ((i & 4) / 2 - 1) * (d * .5 - (j == 2 ? 0 : cut)),
            a = X * cr - Y * sr;
        corners[k] = x + a * cy + Z * sy;
        corners[k + 1] = y + X * sr + Y * cr;
        corners[k + 2] = z + Z * cy - a * sy;
      }
    for (int mask = 1; mask <= 7; mask++)
      for (int i = 0; i < 8; i++) {
        if ((i & ~mask) != 0) continue;
        double f = 1 / sqrt(Integer.bitCount(mask)),
            a = (mask & 1) * ((i & 1) * 2 - 1) * f,
            b = ((mask >> 1) & 1) * ((i & 2) - 1) * f,
            e = (mask >> 2) * ((i & 4) / 2 - 1) * f,
            u = a * cr - b * sr;
        int color = material(c, u * cy + e * sy, a * sr + b * cr, e * cy - u * sy);
        int first = 3 * Integer.numberOfTrailingZeros(mask),
            other = 3 * (31 - Integer.numberOfLeadingZeros(mask)),
            idx = i * 9;
        int free = 7 - mask,
            m = Integer.lowestOneBit(free) * 9,
            n = Integer.highestOneBit(free) * 9;
        vertex(idx + first, color, alpha);
        if (mask == 7) {
          vertex(idx + 3, color, alpha);
          vertex(idx + 6, color, alpha);
          vertex(idx, color, alpha);
        } else if (first == other) {
          vertex(idx + m + first, color, alpha);
          vertex(idx + m + n + first, color, alpha);
          vertex(idx + n + first, color, alpha);
        } else {
          vertex(idx + m + first, color, alpha);
          vertex(idx + m + other, color, alpha);
          vertex(idx + other, color, alpha);
        }
      }
  }

  // Cylindrical sweep with tapered ends and a shared light direction.
  void tube(
      double x,
      double y,
      double z,
      double X,
      double Y,
      double Z,
      double r,
      double R,
      int c,
      int C) {
    double dx = X - x, dy = Y - y, dz = Z - z, l = sqrt(dx * dx + dy * dy + dz * dz);
    if (l < 1e-5) return;
    dx /= l;
    dy /= l;
    dz /= l;
    double h = hypot(dx, dz), a = h < .0001 ? 1 : dz / h, b = h < .0001 ? 0 : -dx / h;
    int n = Prefs.low ? 6 : r > .18 ? 18 : 9;
    double px = a, py = 0, pz = b;
    int prev = material(c, a, 0, b), tip = material(C, a, 0, b);
    for (int j = 1; j <= n; j++) {
      double q = j * TAU / n,
          s = sin(q),
          k = cos(q),
          nx = a * k + dy * b * s,
          ny = (dz * a - dx * b) * s,
          nz = b * k - dy * a * s;
      int cc = material(c, nx, ny, nz), tt = material(C, nx, ny, nz);
      v(x + r * px, y + r * py, z + r * pz, prev, 1);
      v(x + r * nx, y + r * ny, z + r * nz, cc, 1);
      v(X + R * nx, Y + R * ny, Z + R * nz, tt, 1);
      v(X + R * px, Y + R * py, Z + R * pz, tip, 1);
      px = nx;
      py = ny;
      pz = nz;
      prev = cc;
      tip = tt;
    }
  }

  @Override
  void rod(double x, double y, double z, double X, double Y, double Z, double r, int col) {
    if (Prefs.low || r < .07) {
      super.rod(x, y, z, X, Y, Z, r, col);
      return;
    }
    tube(x, y, z, X, Y, Z, r * .56, r * .56, col, col);
    sphere(x, y, z, r * .55, r * .55, col, shade(col, 55), 1);
    sphere(X, Y, Z, r * .55, r * .55, col, shade(col, 55), 1);
  }

  abstract void play(int i);
}
