package dev.testmaster7.kill;

import com.mojang.blaze3d.vertex.*;
import java.util.HashSet;

/** Run with assertions and a named 1.21.11 client classpath. Does not require an OpenGL context. */
public class GeometryTest implements VertexConsumer {
  int count;
  long signature;

  public VertexConsumer addVertex(float x, float y, float z) {
    assert Float.isFinite(x) && Float.isFinite(y) && Float.isFinite(z);
    count++;
    signature = 31 * signature + Float.floatToIntBits(x);
    signature = 31 * signature + Float.floatToIntBits(y);
    signature = 31 * signature + Float.floatToIntBits(z);
    return this;
  }

  public VertexConsumer setColor(int c) {
    return this;
  }

  public VertexConsumer setColor(int r, int g, int b, int a) {
    return this;
  }

  public VertexConsumer setNormal(float x, float y, float z) {
    return this;
  }

  public VertexConsumer setUv(float x, float y) {
    return this;
  }

  public VertexConsumer setUv1(int x, int y) {
    return this;
  }

  public VertexConsumer setUv2(int x, int y) {
    return this;
  }

  public VertexConsumer setLineWidth(float w) {
    return this;
  }

  public static void main(String[] args) {
    var sink = new GeometryTest();
    for (int quality = 0; quality < 2; quality++) {
      Prefs.low = quality != 0;

      var shapes = new HashSet<Long>();
      int max = 0, peak = 0;
      for (int i = 0; i < Prefs.COUNT; i++) {
        var a = Art.Library.sets[i / 50];
        a.out = sink;
        a.pose = new PoseStack.Pose();
        a.N = Prefs.low ? 18 : 36;
        a.style = i;
        sink.signature = 1;
        for (int j = 0; j <= 24; j++) {
          a.t = j / 24.;
          a.fade = 1;
          sink.count = 0;
          a.pose.setIdentity();
          a.play(i % 50);
          assert sink.count % 4 == 0 : i;
          if (j == 12) assert sink.count > 100 : i;
          if (sink.count > max) {
            max = sink.count;
            peak = i;
          }
        }
        assert shapes.add(sink.signature) : i;
      }
      System.out.println(
          "distinct geometry=" + shapes.size() + " peak vertices=" + max + " scene=" + (peak + 1));
    }
  }
}
