//? if neoforge && >=26.4 {
/*package su.plo.slib.mod.mixin;

import net.minecraft.server.permissions.PermissionCheck;
import net.minecraft.server.permissions.PermissionProviderCheck;
import net.minecraft.server.permissions.PermissionSetSupplier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.plo.slib.mod.permission.NeoForgePermissionRequirements;

@Mixin(PermissionProviderCheck.class)
public abstract class MixinPermissionProviderCheck {
    @Shadow
    @Final
    private PermissionCheck test;

    @Inject(
            method = "test(Lnet/minecraft/server/permissions/PermissionSetSupplier;)Z",
            at = @At("HEAD"),
            cancellable = true
    )
    private void slib_test(PermissionSetSupplier source, CallbackInfoReturnable<Boolean> cir) {
        Boolean passed = NeoForgePermissionRequirements.INSTANCE.test(test, source);
        if (passed != null) cir.setReturnValue(passed);
    }
}
*///?}
