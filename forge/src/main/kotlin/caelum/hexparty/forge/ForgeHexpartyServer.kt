package caelum.hexparty.forge

import caelum.hexparty.Hexparty
import net.minecraftforge.fml.event.lifecycle.FMLDedicatedServerSetupEvent

object ForgeHexpartyServer {
    @Suppress("UNUSED_PARAMETER")
    fun init(event: FMLDedicatedServerSetupEvent) {
        Hexparty.initServer()
    }
}
