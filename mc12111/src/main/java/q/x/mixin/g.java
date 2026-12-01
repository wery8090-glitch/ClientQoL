package q.x.mixin;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import q.x.b;
import q.x.e;


@Mixin(Entity.class)
public abstract class g {
    @Inject(method = "isGlowing", at = @At("HEAD"), cancellable = true)
    private void x(CallbackInfoReturnable<Boolean> cir) {
        Object self = this; MinecraftClient client = MinecraftClient.getInstance();
        if (self instanceof PlayerEntity player && player != client.player && b.current != null && b.current.r && e.b(player)) cir.setReturnValue(true);
    }
}
