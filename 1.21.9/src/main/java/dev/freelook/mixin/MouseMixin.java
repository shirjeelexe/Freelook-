package dev.freelook.mixin;
import dev.freelook.FreeLookClient; import net.minecraft.entity.Entity; import net.minecraft.client.network.ClientPlayerEntity; import org.spongepowered.asm.mixin.Mixin; import org.spongepowered.asm.mixin.injection.*; import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(Entity.class) public abstract class MouseMixin {
 @Inject(method="changeLookDirection(DD)V",at=@At("HEAD"),cancellable=true)
 private void freelook$mouse(double dx,double dy,CallbackInfo ci){if(FreeLookClient.active&&((Object)this instanceof ClientPlayerEntity)){FreeLookClient.yaw+=(float)dx*0.15f;FreeLookClient.pitch+=(float)dy*0.15f;FreeLookClient.pitch=Math.max(-90,Math.min(90,FreeLookClient.pitch));ci.cancel();}}
}
