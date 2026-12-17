package dev.freelook.mixin;
import dev.freelook.FreeLookClient; import net.minecraft.client.render.Camera; import org.spongepowered.asm.mixin.Mixin; import org.spongepowered.asm.mixin.injection.*; import org.spongepowered.asm.mixin.injection.invoke.arg.*;
@Mixin(Camera.class) public abstract class CameraMixin {
 @ModifyVariable(method="update",at=@At("HEAD"),argsOnly=true,ordinal=0)
 private boolean freelook$thirdPerson(boolean original){FreeLookClient.vanillaThirdPerson=original;return FreeLookClient.cameraThirdPerson(original);}
 @ModifyVariable(method="update",at=@At("HEAD"),argsOnly=true,ordinal=1)
 private boolean freelook$frontView(boolean original){return FreeLookClient.cameraFrontView(original);}
 @ModifyArg(method="update",at=@At(value="INVOKE",target="Lnet/minecraft/client/render/Camera;clipToSpace(F)F"),index=0)
 private float freelook$animateZoom(float distance){return FreeLookClient.cameraDistance(distance);}
 @ModifyArgs(method="update",at=@At(value="INVOKE",target="Lnet/minecraft/client/render/Camera;setRotation(FF)V",ordinal=0))
 private void freelook$rotate(Args a){if(FreeLookClient.active||FreeLookClient.zoomProgress>0f){a.set(0,FreeLookClient.yaw);a.set(1,FreeLookClient.pitch);}}
 @ModifyArgs(method="update",at=@At(value="INVOKE",target="Lnet/minecraft/client/render/Camera;setRotation(FF)V",ordinal=1))
 private void freelook$rotatePlayerView(Args a){if(FreeLookClient.active||FreeLookClient.zoomProgress>0f){a.set(0,FreeLookClient.yaw);a.set(1,FreeLookClient.pitch);}}
}

