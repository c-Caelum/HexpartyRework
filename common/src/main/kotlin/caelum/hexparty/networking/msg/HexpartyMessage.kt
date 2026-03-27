package caelum.hexparty.networking.msg

import dev.architectury.networking.NetworkChannel
import dev.architectury.networking.NetworkManager.PacketContext
import caelum.hexparty.Hexparty
import caelum.hexparty.networking.HexpartyNetworking
import caelum.hexparty.networking.handler.applyOnClient
import caelum.hexparty.networking.handler.applyOnServer
import net.fabricmc.api.EnvType
import net.minecraft.network.FriendlyByteBuf
import net.minecraft.server.level.ServerPlayer
import java.util.function.Supplier

sealed interface HexpartyMessage

sealed interface HexpartyMessageC2S : HexpartyMessage {
    fun sendToServer() {
        HexpartyNetworking.CHANNEL.sendToServer(this)
    }
}

sealed interface HexpartyMessageS2C : HexpartyMessage {
    fun sendToPlayer(player: ServerPlayer) {
        HexpartyNetworking.CHANNEL.sendToPlayer(player, this)
    }

    fun sendToPlayers(players: Iterable<ServerPlayer>) {
        HexpartyNetworking.CHANNEL.sendToPlayers(players, this)
    }
}

sealed interface HexpartyMessageCompanion<T : HexpartyMessage> {
    val type: Class<T>

    fun decode(buf: FriendlyByteBuf): T

    fun T.encode(buf: FriendlyByteBuf)

    fun apply(msg: T, supplier: Supplier<PacketContext>) {
        val ctx = supplier.get()
        when (ctx.env) {
            EnvType.SERVER, null -> {
                Hexparty.LOGGER.debug("Server received packet from {}: {}", ctx.player.name.string, this)
                when (msg) {
                    is HexpartyMessageC2S -> msg.applyOnServer(ctx)
                    else -> Hexparty.LOGGER.warn("Message not handled on server: {}", msg::class)
                }
            }
            EnvType.CLIENT -> {
                Hexparty.LOGGER.debug("Client received packet: {}", this)
                when (msg) {
                    is HexpartyMessageS2C -> msg.applyOnClient(ctx)
                    else -> Hexparty.LOGGER.warn("Message not handled on client: {}", msg::class)
                }
            }
        }
    }

    fun register(channel: NetworkChannel) {
        channel.register(type, { msg, buf -> msg.encode(buf) }, ::decode, ::apply)
    }
}
