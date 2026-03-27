package caelum.hexparty.fabric

import caelum.hexparty.Hexparty
import net.fabricmc.api.DedicatedServerModInitializer

object FabricHexpartyServer : DedicatedServerModInitializer {
    override fun onInitializeServer() {
        Hexparty.initServer()
    }
}
