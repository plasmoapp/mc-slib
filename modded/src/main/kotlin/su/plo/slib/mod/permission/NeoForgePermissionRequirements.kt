package su.plo.slib.mod.permission

//? if neoforge && >=26.4 {
/*import net.minecraft.commands.CommandSourceStack
import net.minecraft.server.permissions.PermissionSetSupplier
import net.minecraft.server.permissions.Permissions
import net.neoforged.neoforge.server.permission.handler.NeoPermissionProviderCheck
import su.plo.slib.mod.ModServerLib
import java.util.function.Predicate

object NeoForgePermissionRequirements {
    fun requirement(permission: String): Predicate<CommandSourceStack> {
        // called to throw if permission is invalid
        permission.toRequirementKey()

        return NeoPermissionProviderCheck { it.passes(permission) }
    }

    private fun PermissionSetSupplier.passes(permission: String): Boolean {
        val isGameMaster = permissions().hasPermission(Permissions.COMMANDS_GAMEMASTER)
        val player = player()?.takeIf { ModServerLib.isBound } ?: return isGameMaster

        val isElevated = isGameMaster && !player.permissions().hasPermission(Permissions.COMMANDS_GAMEMASTER)

        return isElevated || ModServerLib.permissionSupplier.hasPermission(player, permission)
    }
}
*///?}
