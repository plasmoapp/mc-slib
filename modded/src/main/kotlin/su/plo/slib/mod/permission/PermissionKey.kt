package su.plo.slib.mod.permission

//? if >=26.1 {
/*import net.minecraft.resources.ResourceLocation
import su.plo.slib.util.joinToOneLine

fun String.toPermissionKey(): ResourceLocation? {
    val namespace = substringBefore('.', "")
    val path = substringAfter('.', "")
    if (namespace.isEmpty() || path.isEmpty()) return null

    return ResourceLocation.tryBuild(namespace, path)
}

fun String.toRequirementKey(): ResourceLocation =
    toPermissionKey()
        ?: throw IllegalArgumentException(
            """
                Permission "$this" can't be used as command requirement since 26.4,
                it must be "namespace.path" with lowercase [a-z0-9_.-] characters
            """.joinToOneLine()
        )
*///?}
