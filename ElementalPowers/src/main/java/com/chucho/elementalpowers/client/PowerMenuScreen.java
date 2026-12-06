package com.chucho.elementalpowers.client;

import com.chucho.elementalpowers.ModNetwork;
import com.chucho.elementalpowers.PowerPacket;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.button.Button;
import net.minecraft.util.text.StringTextComponent;
import com.mojang.blaze3d.matrix.MatrixStack;

public class PowerMenuScreen extends Screen {
    private static final String[] POWERS = {
            "Fuego", "Hielo", "Rayo", "Viento", "Oscuridad", "Teletransporte"
    };

    public PowerMenuScreen() {
        super(new StringTextComponent("Elemental Powers"));
    }

    @Override
    protected void init() {
        int buttonWidth = 180;
        int startX = (this.width - buttonWidth) / 2;
        int startY = this.height / 2 - 65;

        for (int i = 0; i < POWERS.length; i++) {
            final int powerId = i;
            int x = startX + (i % 2) * (buttonWidth + 12) - 96;
            int y = startY + (i / 2) * 27;
            this.addButton(new Button(x, y, buttonWidth, 20,
                    new StringTextComponent(POWERS[i]),
                    button -> {
                        ClientPowerState.selectedPower = powerId;
                        ModNetwork.CHANNEL.sendToServer(new PowerPacket(powerId));
                        this.onClose();
                    }));
        }
    }

    @Override
    public void render(MatrixStack matrixStack, int mouseX, int mouseY, float partialTicks) {
        this.renderBackground(matrixStack);
        drawCenteredString(matrixStack, this.font, this.title,
                this.width / 2, this.height / 2 - 100, 0xFFFFFF);
        drawCenteredString(matrixStack, this.font,
                new StringTextComponent("Selecciona un poder"),
                this.width / 2, this.height / 2 - 82, 0xAAAAAA);
        super.render(matrixStack, mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
