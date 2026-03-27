@file:JvmName("HexpartyAbstractionsImpl")

package caelum.hexparty.fabric

import caelum.hexparty.registry.HexpartyRegistrar
import net.minecraft.core.Registry

fun <T : Any> initRegistry(registrar: HexpartyRegistrar<T>) {
    val registry = registrar.registry
    registrar.init { id, value -> Registry.register(registry, id, value) }
}
