package com.mrmelon54.ArmoredElytra.fabric;

import com.mrmelon54.ArmoredElytra.ArmoredElytra;
import net.fabricmc.api.ClientModInitializer;

public class ArmoredElytraFabric implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ArmoredElytra.init();
    }
}
