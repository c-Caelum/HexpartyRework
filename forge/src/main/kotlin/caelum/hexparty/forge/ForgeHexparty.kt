package caelum.hexparty.forge

import dev.architectury.platform.forge.EventBuses
import caelum.hexparty.Hexparty
import caelum.hexparty.forge.datagen.ForgeHexpartyDatagen
import net.minecraftforge.fml.common.Mod
import thedarkcolour.kotlinforforge.forge.MOD_BUS

@Mod(Hexparty.MODID)
class ForgeHexparty {
    init {
        MOD_BUS.apply {
            EventBuses.registerModEventBus(Hexparty.MODID, this)
            addListener(ForgeHexpartyClient::init)
            addListener(ForgeHexpartyDatagen::init)
            addListener(ForgeHexpartyServer::init)
        }
        Hexparty.init()
    }
}
