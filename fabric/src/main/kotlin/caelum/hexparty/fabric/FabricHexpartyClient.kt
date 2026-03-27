package caelum.hexparty.fabric

import caelum.hexparty.HexpartyClient
import net.fabricmc.api.ClientModInitializer

object FabricHexpartyClient : ClientModInitializer {
    override fun onInitializeClient() {
        HexpartyClient.init()
    }
}
