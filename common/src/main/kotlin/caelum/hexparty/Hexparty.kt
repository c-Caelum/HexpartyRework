package caelum.hexparty

import net.minecraft.resources.ResourceLocation
import org.apache.logging.log4j.LogManager
import org.apache.logging.log4j.Logger
import caelum.hexparty.config.HexpartyServerConfig
import caelum.hexparty.networking.HexpartyNetworking
import caelum.hexparty.registry.HexpartyActions

object Hexparty {
    const val MODID = "hexparty"

    @JvmField
    val LOGGER: Logger = LogManager.getLogger(MODID)

    @JvmStatic
    fun id(path: String) = ResourceLocation(MODID, path)

    fun init() {
        HexpartyServerConfig.init()
        initRegistries(
            HexpartyActions,
        )
        HexpartyNetworking.init()
    }

    fun initServer() {
        HexpartyServerConfig.initServer()
    }
}
