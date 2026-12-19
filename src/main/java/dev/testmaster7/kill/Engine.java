package dev.testmaster7.kill;

import static dev.testmaster7.kill.Prefs.*;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.*;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.network.protocol.game.*;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;

public class Engine implements ClientModInitializer {
  record Scene(int id, int style, Vec3 at, Identifier skin, float yaw, long start, int duration) {}

  static final List<Scene> active = new ArrayList<>(3);
  private static final Map<Integer, Long> hits = new HashMap<>();
  private static final Map<Integer, Long> recent = new HashMap<>();
  private static ClientLevel world;
  static long ticks;
  static net.minecraft.client.KeyMapping open;

  public void onInitializeClient() {
    open =
        net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper.registerKeyBinding(
            new net.minecraft.client.KeyMapping(
                "key.legacykill.menu",
                org.lwjgl.glfw.GLFW.GLFW_KEY_RIGHT_SHIFT,
                net.minecraft.client.KeyMapping.Category.MISC));
    Prefs.load(FabricLoader.getInstance().getConfigDir().resolve("legacy-kill-engine.properties"));
    ClientTickEvents.END_CLIENT_TICK.register(Engine::tick);
    WorldRenderEvents.AFTER_ENTITIES.register(Engine::draw);
  }

  static void setEnabled(boolean value) {
    enabled = value;
    if (!value) {
      active.clear();
      hits.clear();
      recent.clear();
    }
    Prefs.save();
  }

  private static void tick(Minecraft m) {
    while (open.consumeClick())
      if (m.screen == null && m.player != null) m.setScreen(new Menu(null));
    if (world != m.level) {
      active.clear();
      hits.clear();
      recent.clear();
      world = m.level;
    }
    if (!enabled || world == null || m.isPaused()) return;
    if (active.isEmpty() && hits.isEmpty() && recent.isEmpty()) return;
    ticks++;
    for (int i = active.size() - 1; i >= 0; i--) {
      Scene s = active.get(i);
      if (ticks - s.start >= s.duration) active.remove(i);
    }
    if ((ticks & 31) == 0) {
      hits.values().removeIf(t -> ticks - t > 40);
      recent.values().removeIf(t -> ticks - t > 25);
    }
  }

  public static void hit(ClientboundDamageEventPacket p) {
    if (!ownKills || !enabled) return;
    var mc = Minecraft.getInstance();
    if (mc.player == null || mc.level == null) return;
    if (p.getSource(mc.level).getEntity() == mc.player) hits.put(p.entityId(), ticks);
    else hits.remove(p.entityId());
  }

  public static void death(ClientboundEntityEventPacket packet) {
    var m = Minecraft.getInstance();
    if (!enabled
        || m.level == null
        || m.player == null
        || !(packet.getEntity(m.level) instanceof AbstractClientPlayer p)) return;
    if (p == m.player
        || p.isInvisible()
        || p.isSpectator()
        || p.isAlliedTo(m.player)
        || m.player.distanceToSqr(p) > range * range
        || !m.player.hasLineOfSight(p)) return;
    int id = p.getId();
    if (ticks - recent.getOrDefault(id, -100L) < 20) return;
    Long hit = hits.remove(id);
    if (ownKills && (hit == null || ticks - hit > 40)) return;
    recent.put(id, ticks);
    int which = random ? ThreadLocalRandom.current().nextInt(COUNT) : effect;
    spawn(id, which, p.position(), p);
  }

  private static void spawn(int id, int style, Vec3 pos, AbstractClientPlayer player) {
    var cam = Minecraft.getInstance().gameRenderer.getMainCamera().position();
    float yaw = (float) Math.atan2(cam.x - pos.x, cam.z - pos.z);
    while (active.size() >= (low ? 1 : 3)) active.removeFirst();
    active.add(
        new Scene(
            id,
            style,
            pos,
            player.getSkin().body().texturePath(),
            yaw,
            ticks,
            Math.round(6600f / speed)));
  }

  static void preview() {
    if (!enabled) return;
    var m = Minecraft.getInstance();
    if (m.player == null || m.level == null) return;
    var cam = m.gameRenderer.getMainCamera();
    double a = Math.toRadians(cam.yRot());
    Vec3 at = cam.position().add(-Math.sin(a) * 6, -1.55, Math.cos(a) * 6);
    active.removeIf(s -> s.id == -1);
    spawn(-1, effect, at, m.player);
  }

  private static void draw(WorldRenderContext c) {
    if (!enabled || active.isEmpty() || c.worldState() == null || c.matrices() == null) return;
    var m = Minecraft.getInstance();
    var pos = m.gameRenderer.getMainCamera().position();
    float partial = m.getDeltaTracker().getGameTimeDeltaPartialTick(false);
    for (int i = 0; i < active.size(); i++) {
      var s = active.get(i);
      if (s.at.distanceToSqr(pos) > range * range) continue;
      double u = (ticks - s.start + partial) / s.duration;
      if (u >= 0 && u < 1) Art.paint(c, s, pos, u);
    }
  }
}
