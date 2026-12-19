package dev.testmaster7.kill;

import static dev.testmaster7.kill.Prefs.*;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class Menu extends Screen {
  private final Screen previous;
  private int page, drag;
  private boolean favorites;

  private int size() {
    return favorites ? stars.cardinality() : COUNT;
  }

  private int pages() {
    return Math.max(1, (size() + 11) / 12);
  }

  private int item(int cell) {
    int id = page * 12 + cell;
    if (!favorites) return id < COUNT ? id : -1;
    int k = stars.nextSetBit(0);
    while (k >= 0 && id-- > 0) k = stars.nextSetBit(k + 1);
    return k;
  }

  private int left, top;
  private float scale;
  private static final int FIRE = 0xffff831a, BRIGHT = 0xffffb458;
  private static final String[] NUM = new String[COUNT];

  static {
    for (int i = 0; i < COUNT; i++) NUM[i] = (i < 9 ? "0" : "") + (i + 1);
  }

  Menu(Screen parent) {
    super(Component.literal("Legacy Kill Engine"));
    previous = parent;
    favorites = parent == null && !stars.isEmpty();
    page = favorites ? 0 : effect / 12;
  }

  protected void init() {
    scale = Math.min(1, Math.min((width - 6) / 446f, (height - 6) / 252f));
    left = (int) ((width - 446 * scale) / 2);
    top = (int) ((height - 252 * scale) / 2);
  }

  public boolean isPauseScreen() {
    return false;
  }

  public void renderBackground(GuiGraphics g, int x, int y, float dt) {}

  public void onClose() {
    save();
    minecraft.setScreen(previous);
  }

  public void removed() {
    save();
  }

  private int x(double mx) {
    return (int) ((mx - left) / scale);
  }

  private int y(double my) {
    return (int) ((my - top) / scale);
  }

  private static boolean hit(int mx, int my, int x, int y, int w) {
    return mx >= x && mx < x + w && my >= y && my < y + 20;
  }

  private void text(GuiGraphics g, String label, int center, int y, int w, int color) {
    float k = Math.min(1f, (w - 5f) / Math.max(1, font.width(label)));
    g.pose().pushMatrix();
    g.pose().translate(center, y + 10).scale(k);
    g.drawString(font, label, -font.width(label) / 2, -4, color, false);
    g.pose().popMatrix();
  }

  private void key(
      GuiGraphics g, int x, int y, int w, String label, boolean chosen, int mx, int my) {
    boolean h = hit(mx, my, x, y, w);
    g.fill(x, y, x + w, y + 20, chosen ? 0xc16b2e04 : h ? 0xc34c2c14 : 0xaa1b1816);
    g.fill(x, y + 19, x + w, y + 20, chosen || h ? FIRE : 0x665e462f);
    text(g, label, x + w / 2, y, w, h || chosen ? BRIGHT : FIRE);
  }

  private String value(boolean v) {
    return t(COUNT + (v ? 1 : 2));
  }

  public void render(GuiGraphics g, int m, int n, float dt) {
    int mx = x(m), my = y(n);
    g.pose().pushMatrix();
    g.pose().translate(left, top).scale(scale);
    g.fill(0, 0, 446, 252, 0xd5000000);
    g.fill(0, 0, 446, 2, FIRE);
    g.drawString(font, "Legacy Kill Engine", 12, 14, FIRE, false);
    key(
        g,
        176,
        7,
        144,
        favorites ? t(COUNT + 17) : "★ " + t(COUNT + 16) + " (" + stars.cardinality() + ")",
        favorites,
        mx,
        my);
    key(g, 328, 7, 106, "文 A   " + names[lang], false, mx, my);
    g.fill(12, 32, 434, 33, 0x6aff7a00);
    for (int i = 0; i < 12; i++) {
      int k = item(i), xx = 12 + i % 3 * 142, yy = 40 + i / 3 * 23;
      if (k < 0) break;
      key(g, xx, yy, 117, NUM[k] + "  " + t(k), k == effect, mx, my);
      key(g, xx + 118, yy, 20, stars.get(k) ? "★" : "☆", stars.get(k), mx, my);
      if (k == effect) g.fill(xx, yy, xx + 2, yy + 19, FIRE);
    }
    if (size() == 0) text(g, t(COUNT + 18), 223, 70, 409, BRIGHT);
    key(g, 12, 135, 90, "‹ " + t(COUNT + 13), false, mx, my);
    text(
        g,
        t(COUNT + 15) + "  ·  " + t(effect) + "     " + (page + 1) + "/" + pages(),
        223,
        135,
        232,
        BRIGHT);
    key(g, 344, 135, 90, t(COUNT + 14) + " ›", false, mx, my);
    key(g, 12, 161, 138, t(COUNT + 0) + "  " + value(enabled), enabled, mx, my);
    key(g, 154, 161, 138, t(COUNT + 3) + "  " + value(random), random, mx, my);
    key(g, 296, 161, 138, t(COUNT + 4) + "  " + value(low), low, mx, my);
    key(g, 12, 185, 138, t(COUNT + (ownKills ? 10 : 9)), ownKills, mx, my);
    key(g, 154, 185, 138, t(COUNT + 5) + "  " + range, false, mx, my);
    key(g, 296, 185, 138, t(COUNT + 6) + "  " + speed + "%", false, mx, my);
    g.fill(154, 203, 154 + (range - 8) * 138 / 56, 205, FIRE);
    g.fill(296, 203, 296 + (speed - 50) * 138 / 100, 205, FIRE);
    if (!enabled) text(g, t(COUNT + 12), 152, 219, 280, BRIGHT);
    else if (minecraft.player != null)
      key(g, 12, 219, 280, "▷  " + t(COUNT + 7) + "   ·   " + t(effect), true, mx, my);
    else text(g, t(COUNT + 11), 152, 219, 280, BRIGHT);
    key(g, 296, 219, 138, t(COUNT + 8), false, mx, my);
    g.pose().popMatrix();
    super.render(g, m, n, dt);
  }

  private void slide(int mx) {
    if (drag == 1) range = Math.clamp(8 + Math.round((mx - 154) * 56 / 137f), 8, 64);
    if (drag == 2) speed = Math.clamp(50 + Math.round((mx - 296) * 20 / 137f) * 5, 50, 150);
  }

  public boolean mouseClicked(MouseButtonEvent e, boolean twice) {
    int a = x(e.x()), b = y(e.y());
    drag = 0;
    if (hit(a, b, 328, 7, 106)) {
      lang = (lang + (e.button() == 1 ? 5 : 1)) % 6;
      save();
      return true;
    }
    if (hit(a, b, 176, 7, 144)) {
      favorites = !favorites;
      page = favorites ? 0 : effect / 12;
      return true;
    }
    if (e.button() > 1) return false;
    for (int i = 0; i < 12; i++) {
      int id = item(i), x0 = 12 + i % 3 * 142;
      if (id >= 0 && hit(a, b, x0, 40 + i / 3 * 23, 138)) {
        if (a >= x0 + 118 || e.button() == 1) {
          stars.flip(id);
          page = Math.min(page, pages() - 1);
          save();
        } else {
          effect = id;
          random = false;
        }
        return true;
      }
    }
    if (e.button() != 0) return false;
    if (hit(a, b, 12, 135, 90)) page = (page + pages() - 1) % pages();
    else if (hit(a, b, 344, 135, 90)) page = (page + 1) % pages();
    else if (hit(a, b, 12, 161, 138)) Engine.setEnabled(!enabled);
    else if (hit(a, b, 154, 161, 138)) random = !random;
    else if (hit(a, b, 296, 161, 138)) low = !low;
    else if (hit(a, b, 12, 185, 138)) ownKills = !ownKills;
    else if (hit(a, b, 154, 185, 138)) drag = 1;
    else if (hit(a, b, 296, 185, 138)) drag = 2;
    else if (hit(a, b, 296, 219, 138)) onClose();
    else if (hit(a, b, 12, 219, 280) && enabled && minecraft.player != null) {
      save();
      minecraft.setScreen(null);
      Engine.preview();
    }
    slide(a);
    return true;
  }

  public boolean mouseDragged(MouseButtonEvent e, double dx, double dy) {
    slide(x(e.x()));
    return drag != 0;
  }

  public boolean mouseReleased(MouseButtonEvent e) {
    drag = 0;
    return true;
  }

  public boolean mouseScrolled(double a, double b, double dx, double dy) {
    if (dy != 0) page = Math.clamp(page + (dy > 0 ? -1 : 1), 0, pages() - 1);
    return true;
  }
}
