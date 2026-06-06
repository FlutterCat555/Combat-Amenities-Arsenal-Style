package net.hollowed.combatamenities.index;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.hollowed.combatamenities.CombatAmenities;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public class CAKeyBindings {

    public static KeyMapping.Category CA = KeyMapping.Category.register(CombatAmenities.id("all"));

    public static KeyMapping backSlotBinding;
    public static KeyMapping selectBackSlotBinding;


    public static void initialize() {
        registerKeyBindings();
    }

    private static void registerKeyBindings() {
        backSlotBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.combatamenities.backslot",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_R,
                CA
        ));
        selectBackSlotBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.combatamenities.selectbackslot",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_G,
                CA
        ));
    }
}
