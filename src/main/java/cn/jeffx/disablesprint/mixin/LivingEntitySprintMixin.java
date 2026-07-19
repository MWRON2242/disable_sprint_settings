package cn.jeffx.disablesprint.mixin;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntitySprintMixin {
    @Inject(method = "setSprinting(Z)V", at = @At("HEAD"), cancellable = true)
    private void disableSprintSettings$preventPlayerSprinting(boolean sprinting, CallbackInfo callback) {
        if (sprinting && (Object) this instanceof Player) {
            callback.cancel();
        }
    }
}
