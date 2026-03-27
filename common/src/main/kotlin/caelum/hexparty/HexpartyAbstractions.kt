@file:JvmName("HexpartyAbstractions")

package caelum.hexparty

import dev.architectury.injectables.annotations.ExpectPlatform
import caelum.hexparty.registry.HexpartyRegistrar

fun initRegistries(vararg registries: HexpartyRegistrar<*>) {
    for (registry in registries) {
        initRegistry(registry)
    }
}

@ExpectPlatform
fun <T : Any> initRegistry(registrar: HexpartyRegistrar<T>) {
    throw AssertionError()
}
