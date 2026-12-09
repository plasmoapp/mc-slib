package su.plo.slib.mod.permission

//? if neoforge && >=26.4 {
/*import com.google.common.collect.MapMaker
import net.minecraft.commands.CommandSourceStack
import net.minecraft.commands.Commands
import net.minecraft.commands.ParseContext
import net.minecraft.commands.suggestions.SuggestionContext
import net.minecraft.server.level.ServerPlayer
import net.minecraft.server.permissions.Permission
import net.minecraft.server.permissions.PermissionCheck
import net.minecraft.server.permissions.PermissionSetSupplier
import net.minecraft.server.permissions.Permissions
import su.plo.slib.mod.ModServerLib
import su.plo.slib.mod.mixin.accessor.CommandSourceStackAccessor
import su.plo.slib.mod.mixin.accessor.ServerPlayerCommandSourceAccessor
import java.util.concurrent.ConcurrentHashMap
import java.util.function.Predicate

object NeoForgePermissionRequirements {
    private val permissionByAtom = ConcurrentHashMap<Permission, String>()

    private val senderByContext: MutableMap<ParseContext, ServerPlayer> =
        MapMaker().weakKeys().weakValues().makeMap()

    fun requirement(permission: String): Predicate<CommandSourceStack> {
        val atom = Permission.Atom.create(permission.toRequirementKey())
        permissionByAtom[atom] = permission

        return Commands.hasPermission(PermissionCheck.Require(atom))
    }

    fun rememberSender(context: ParseContext, sender: ServerPlayer) {
        senderByContext[context] = sender
    }

    fun rememberSender(context: ParseContext, sender: CommandSourceStack) {
        sender.sourcePlayer()?.let { rememberSender(context, it) }
    }

    fun test(check: PermissionCheck, source: PermissionSetSupplier): Boolean? {
        if (check !is PermissionCheck.Require) return null
        val permission = permissionByAtom[check.permission] ?: return null

        val player = source.sender()
            ?.takeIf { ModServerLib.isBound }
            ?: return source.permissions().hasPermission(Permissions.COMMANDS_GAMEMASTER)

        return ModServerLib.permissionSupplier.hasPermission(player, permission)
    }

    private fun PermissionSetSupplier.sender(): ServerPlayer? =
        when (this) {
            is SuggestionContext -> entity() as? ServerPlayer
            is ParseContext -> senderByContext[this]
            is CommandSourceStack -> sourcePlayer()
            else -> null
        }

    private fun CommandSourceStack.sourcePlayer(): ServerPlayer? {
        val source = (this as CommandSourceStackAccessor).slib_getSource()

        return (source as? ServerPlayerCommandSourceAccessor)?.slib_getServerPlayer()
    }
}
*///?}
