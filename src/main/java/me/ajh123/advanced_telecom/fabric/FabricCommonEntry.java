//? if fabric {
package me.ajh123.advanced_telecom.fabric;

import me.ajh123.advanced_telecom.common.AdvancedTelecomCommon;
import net.fabricmc.api.ModInitializer;

public class FabricCommonEntry implements ModInitializer {
    @Override
    public void onInitialize() {
        AdvancedTelecomCommon.init();
    }
}
//?}