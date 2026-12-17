package dev.freelook.mixin;
import dev.freelook.FreeLookClient;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(GameRenderer.class) public abstract class HandMixin {
 @Inject(method="renderHand",at=@At("HEAD"),cancellable=true)
 private void freelook$hideHand(CallbackInfo ci){if(FreeLookClient.hideHand())ci.cancel();}
}

