package dev.happyfarm.client;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextComponent;
import com.mojang.blaze3d.vertex.PoseStack;

public class FarmsScreen extends Screen {
    private Component status = new TextComponent("Выберите действие");

    public FarmsScreen() {
        super(new TextComponent("Happy Farm"));
    }

    @Override
    protected void init() {
        int buttonWidth = 200;
        int left = (this.width - buttonWidth) / 2;
        int top = this.height / 2 - 35;

        this.addRenderableWidget(new Button(left, top, buttonWidth, 20,
                new TextComponent("Моя ферма"), button -> setStatus("Личная ферма: система создания готовится.")));

        this.addRenderableWidget(new Button(left, top + 26, buttonWidth, 20,
                new TextComponent("Создать ферму"), button -> setStatus("Создание фермы будет добавлено следующим этапом.")));

        this.addRenderableWidget(new Button(left, top + 52, buttonWidth, 20,
                new TextComponent("Совместная ферма"), button -> setStatus("Приглашения и совместный доступ будут добавлены следующим этапом.")));

        this.addRenderableWidget(new Button(left, top + 88, buttonWidth, 20,
                new TextComponent("Закрыть"), button -> this.onClose()));
    }

    private void setStatus(String message) {
        this.status = new TextComponent(message);
    }

    @Override
    public void render(PoseStack poseStack, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(poseStack);
        drawCenteredString(poseStack, this.font, this.title, this.width / 2, this.height / 2 - 90, 0xFFFFFF);
        drawCenteredString(poseStack, this.font, this.status, this.width / 2, this.height / 2 + 72, 0xD0D0D0);
        super.render(poseStack, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
