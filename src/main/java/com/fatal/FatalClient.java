package com.fatal;

import com.fatal.gui.FatalGUI;
import com.fatal.module.ModuleManager;

// === COMBAT ===
import com.fatal.modules.combat.*;
// === MOVEMENT ===
import com.fatal.modules.movement.*;
// === VISUALS ===
import com.fatal.modules.visuals.*;
// === UTILITY ===
import com.fatal.modules.utility.*;
// === MACROS ===
import com.fatal.modules.macros.*;
// === EXPLOIT ===
import com.fatal.modules.exploit.*;
// === DONUT ===
import com.fatal.modules.donut.*;
// === INTERNALS ===
import com.fatal.modules.internals.*;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class FatalClient implements ClientModInitializer {

    public static FatalClient INSTANCE;
    public static KeyBinding MENU_KEY;
    public FatalGUI gui;

    @Override
    public void onInitializeClient() {
        INSTANCE = this;

        // ── keybind ─────────────────────────────────────────────────────
        MENU_KEY = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.fatal.menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.fatal"
        ));

        gui = new FatalGUI();

        // ── register modules ────────────────────────────────────────────
        // Combat
        ModuleManager.register(new KillAura());
        ModuleManager.register(new Aimbot());
        ModuleManager.register(new Criticals());
        ModuleManager.register(new Reach());
        ModuleManager.register(new AutoMace());
        ModuleManager.register(new PlayerAura());
        ModuleManager.register(new ComboHelper());

        // Movement
        ModuleManager.register(new Fly());
        ModuleManager.register(new BoatFly());
        ModuleManager.register(new Speed());
        ModuleManager.register(new Sprint());
        ModuleManager.register(new BunnyHop());
        ModuleManager.register(new NoFall());
        ModuleManager.register(new AntiVoid());
        ModuleManager.register(new Jesus());
        ModuleManager.register(new Spider());
        ModuleManager.register(new HighJump());
        ModuleManager.register(new AutoWalk());
        ModuleManager.register(new FastStairs());
        ModuleManager.register(new GUIWalk());
        ModuleManager.register(new JumpReset());
        ModuleManager.register(new MoveFix());
        ModuleManager.register(new InvMove());

        // Visuals
        ModuleManager.register(new FreeCam());
        ModuleManager.register(new FullBright());
        ModuleManager.register(new ChestESP());
        ModuleManager.register(new Nametags());
        ModuleManager.register(new Tracers());
        ModuleManager.register(new XRay());
        ModuleManager.register(new AimVisualizer());
        ModuleManager.register(new ArrayList());
        ModuleManager.register(new Ambience());
        ModuleManager.register(new Companion());
        ModuleManager.register(new DiscordRPC());
        ModuleManager.register(new HologramESP());
        ModuleManager.register(new FpsBoost());

        // Utility
        ModuleManager.register(new AutoTotem());
        ModuleManager.register(new Velocity());
        ModuleManager.register(new AntiKB());
        ModuleManager.register(new Scaffold());
        ModuleManager.register(new Wings());
        ModuleManager.register(new ButterflyKnifeViewModel());
        ModuleManager.register(new AntiTrap());
        ModuleManager.register(new AttributeMine());
        ModuleManager.register(new AutoElytra());
        ModuleManager.register(new AutoTool());
        ModuleManager.register(new BlockBruteforcer());
        ModuleManager.register(new ElytraSwap());

        // Macros
        ModuleManager.register(new AntiAfk());
        ModuleManager.register(new AutoArmor());
        ModuleManager.register(new AutoFarm());
        ModuleManager.register(new ChestStealer());

        // Exploit
        ModuleManager.register(new AxTradeDupe());
        ModuleManager.register(new BaseFinder());
        ModuleManager.register(new BundleDupeV3());
        ModuleManager.register(new CMILibDupe());
        ModuleManager.register(new CrossbowMachineGun());
        ModuleManager.register(new ForceOPBook());
        ModuleManager.register(new FreeBoatRide());

        // Donut (cosmetic/fun)
        ModuleManager.register(new WorldTheme());

        // Internals
        ModuleManager.register(new SelfDestruct());

        // ── tick event ──────────────────────────────────────────────────
        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            // open GUI
            if (MENU_KEY.wasPressed()) {
                if (mc.currentScreen == null) {
                    mc.setScreen(gui = new FatalGUI());
                } else if (mc.currentScreen instanceof FatalGUI) {
                    mc.setScreen(null);
                }
            }
            // tick modules
            if (mc.player != null && mc.world != null) {
                ModuleManager.tickAll(mc);
            }
        });
    }
}
