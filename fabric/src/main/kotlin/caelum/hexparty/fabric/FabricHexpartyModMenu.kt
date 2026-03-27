package caelum.hexparty.fabric

import com.terraformersmc.modmenu.api.ConfigScreenFactory
import com.terraformersmc.modmenu.api.ModMenuApi
import caelum.hexparty.HexpartyClient

object FabricHexpartyModMenu : ModMenuApi {
    override fun getModConfigScreenFactory() = ConfigScreenFactory(HexpartyClient::getConfigScreen)
}
