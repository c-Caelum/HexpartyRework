package caelum.hexparty

import caelum.hexparty.config.HexpartyClientConfig
import me.shedaniel.autoconfig.AutoConfig
import net.minecraft.client.gui.screens.Screen

object HexpartyClient {
    fun init() {
        HexpartyClientConfig.init()
    }

    fun getConfigScreen(parent: Screen): Screen {
        return AutoConfig.getConfigScreen(HexpartyClientConfig.GlobalConfig::class.java, parent).get()
    }
}
