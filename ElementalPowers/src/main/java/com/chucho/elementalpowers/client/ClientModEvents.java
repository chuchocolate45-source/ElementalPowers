package com.chucho.elementalpowers.client;

import com.chucho.elementalpowers.ElementalPowers;
import com.chucho.elementalpowers.ModNetwork;
import com.chucho.elementalpowers.PowerPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.client.util.InputMappings;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import org.lwjgl.glfw.GLFW;

@Mod.EventBusSubscriber(modid = ElementalPowers.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientModEvents {
    public static KeyBinding OPEN_MENU;
    public static KeyBinding USE_POWER;

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            OPEN_MENU = new KeyBinding("key.elementalpowers.menu",
                    KeyConflictContext.IN_GAME, InputMappings.Type.KEYSYM, GLFW.GLFW_KEY_M,
                    "key.categories.elementalpowers");
            USE_POWER = new KeyBinding("key.elementalpowers.use",
                    KeyConflictContext.IN_GAME, InputMappings.Type.KEYSYM, GLFW.GLFW_KEY_R,
                    "key.categories.elementalpowers");
            ClientRegistry.registerKeyBinding(OPEN_MENU);
            ClientRegistry.registerKeyBinding(USE_POWER);
        });
    }

    @Mod.EventBusSubscriber(modid = ElementalPowers.MODID, value = Dist.CLIENT)
    public static class ForgeEvents {
        @SubscribeEvent
        public static void onKeyInput(InputEvent.KeyInputEvent event) {
            if (OPEN_MENU == null || USE_POWER == null) return;

            if (event.getAction() == GLFW.GLFW_PRESS) {
                if (event.getKey() == OPEN_MENU.getKey().getValue()) {
                    Minecraft.getInstance().setScreen(new PowerMenuScreen());
                } else if (event.getKey() == USE_POWER.getKey().getValue()) {
                    ModNetwork.CHANNEL.sendToServer(
                            new PowerPacket(ClientPowerState.selectedPower));
                }
            }
        }
    }
}
