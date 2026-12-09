//? if neoforge && >=26.4 {
/*package su.plo.slib.mod.mixin;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.ParseContext;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.plo.slib.mod.permission.NeoForgePermissionRequirements;

@Mixin(ParseContext.class)
public interface MixinParseContext {
    @Inject(
            method = "of(Lnet/minecraft/server/level/ServerPlayer;)Lnet/minecraft/commands/ParseContext;",
            at = @At("RETURN")
    )
    private static void slib_rememberSender(ServerPlayer sender, CallbackInfoReturnable<ParseContext> cir) {
        NeoForgePermissionRequirements.INSTANCE.rememberSender(cir.getReturnValue(), sender);
    }

    @Inject(
            method = "of(Lnet/minecraft/commands/CommandSourceStack;)Lnet/minecraft/commands/ParseContext;",
            at = @At("RETURN")
    )
    private static void slib_rememberSender(CommandSourceStack sender, CallbackInfoReturnable<ParseContext> cir) {
        NeoForgePermissionRequirements.INSTANCE.rememberSender(cir.getReturnValue(), sender);
    }
}
*///?}
