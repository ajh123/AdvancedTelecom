//? if fabric {
package me.ajh123.advanced_telecom.fabric;

import net.fabricmc.api.ClientModInitializer;
import me.ajh123.advanced_telecom.client.AdvancedTelecomClient;

public class FabricClientEntry implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        AdvancedTelecomClient.init();
    }
}
//?}
