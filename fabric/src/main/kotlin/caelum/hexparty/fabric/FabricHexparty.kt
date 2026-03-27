package caelum.hexparty.fabric

import caelum.hexparty.Hexparty
import net.fabricmc.api.ModInitializer

object FabricHexparty : ModInitializer {
    override fun onInitialize() {
        Hexparty.init()
    }
}
