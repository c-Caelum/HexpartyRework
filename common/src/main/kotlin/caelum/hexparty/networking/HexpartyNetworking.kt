package caelum.hexparty.networking

import dev.architectury.networking.NetworkChannel
import caelum.hexparty.Hexparty
import caelum.hexparty.networking.msg.HexpartyMessageCompanion

object HexpartyNetworking {
    val CHANNEL: NetworkChannel = NetworkChannel.create(Hexparty.id("networking_channel"))

    fun init() {
        for (subclass in HexpartyMessageCompanion::class.sealedSubclasses) {
            subclass.objectInstance?.register(CHANNEL)
        }
    }
}
