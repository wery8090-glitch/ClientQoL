package q.x.mixin;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import q.x.e;
@Mixin(Entity.class)
public abstract class g {
    @Inject(method = "isGlowing", at = @At("HEAD"), cancellable = true)
    private void x(CallbackInfoReturnable<Boolean> cir) { if (e.d(this)) cir.setReturnValue(true); }
}
