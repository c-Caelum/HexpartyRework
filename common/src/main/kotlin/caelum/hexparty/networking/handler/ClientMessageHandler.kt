package caelum.hexparty.networking.handler

import dev.architectury.networking.NetworkManager.PacketContext
import caelum.hexparty.config.HexpartyServerConfig
import caelum.hexparty.networking.msg.*

fun HexpartyMessageS2C.applyOnClient(ctx: PacketContext) = ctx.queue {
    when (this) {
        is MsgSyncConfigS2C -> {
            HexpartyServerConfig.onSyncConfig(serverConfig)
        }

        // add more client-side message handlers here
    }
}
