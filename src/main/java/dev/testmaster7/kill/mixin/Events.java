package dev.testmaster7.kill.mixin;

import dev.testmaster7.kill.Engine;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
abstract class Events {
  @Inject(method = "handleEntityEvent", at = @At("TAIL"))
  private void legacykill$event(ClientboundEntityEventPacket p, CallbackInfo ci) {
    if (p.getEventId() == 3) Engine.death(p);
  }

  @Inject(method = "handleDamageEvent", at = @At("TAIL"))
  private void legacykill$hit(ClientboundDamageEventPacket p, CallbackInfo ci) {
    Engine.hit(p);
  }
}
