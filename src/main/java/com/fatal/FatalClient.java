package com.fatal;

import com.fatal.gui.FatalHUD;
import com.fatal.modules.*;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;

public class FatalClient implements ClientModInitializer {
    public static KillAura killAura;
    public static Aimbot aimbot;
    public static Fly fly;
    public static BoatFly boatFly;
    public static AutoMace autoMace;
    public static FreeCam freeCam;
    public static XRay xray;
    public static ButterflyKnifeViewModel bkViewModel;
    public static Wings wings;
    public static PlayerAura playerAura;
    public static WorldTheme worldTheme;
    public static FatalHUD hud;
    public static boolean guiVisible = true;

    @Override
    public void onInitializeClient() {
        killAura    = new KillAura();
        aimbot      = new Aimbot();
        fly         = new Fly();
        boatFly     = new BoatFly();
        autoMace    = new AutoMace();
        freeCam     = new FreeCam();
        xray        = new XRay();
        bkViewModel = new ButterflyKnifeViewModel();
        wings       = new Wings();
        playerAura  = new PlayerAura();
        worldTheme  = new WorldTheme();
        hud         = new FatalHUD();

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;
            killAura.tick(client);
            aimbot.tick(client);
            fly.tick(client);
            boatFly.tick(client);
            autoMace.tick(client);
            freeCam.tick(client);
            xray.tick(client);
            playerAura.tick(client);
        });

        HudRenderCallback.EVENT.register((matrices, tickDelta) -> {
            if (guiVisible) hud.render(matrices);
        });
    }
}
