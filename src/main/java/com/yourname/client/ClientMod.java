package com.yourname.client;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.text.Text;

public class ClientMod implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        System.out.println("TurboClient загружен!");
    }
}
