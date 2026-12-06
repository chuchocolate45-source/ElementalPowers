package com.chucho.elementalpowers;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.network.NetworkRegistry;
import net.minecraftforge.fml.network.simple.SimpleChannel;

public final class ModNetwork {
    private static final String PROTOCOL = "1";
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(ElementalPowers.MODID, "main"),
            () -> PROTOCOL,
            PROTOCOL::equals,
            PROTOCOL::equals
    );

    private static boolean registered = false;

    private ModNetwork() {}

    public static void register() {
        if (registered) return;
        CHANNEL.registerMessage(0, PowerPacket.class,
                PowerPacket::encode, PowerPacket::decode, PowerPacket::handle);
        registered = true;
    }
}
