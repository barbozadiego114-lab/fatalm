package com.fatal;
import com.fatal.gui.FatalHUD;
import com.fatal.modules.*;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
public class FatalClient implements ClientModInitializer {
    public static KillAura killAura; public static Aimbot aimbot;
    public static Fly fly; public static BoatFly boatFly;
    public static AutoMace autoMace; public static FreeCam freeCam;
    public static Wings wings; public static PlayerAura playerAura;
    public static WorldTheme worldTheme; public static AntiKB antiKB;
    public static Criticals criticals; public static NoFall noFall;
    public static Sprint sprint; public static Spider spider;
    public static AutoArmor autoArmor; public static AutoTotem autoTotem;
    public static ChestESP chestESP; public static Nametags nametags;
    public static AutoFarm autoFarm; public static ChestStealer chestStealer;
    public static XRay xray; public static Velocity velocity;
    public static Speed speed; public static Jesus jesus;
    public static HighJump highJump; public static AntiVoid antiVoid;
    public static BunnyHop bunnyHop; public static FullBright fullBright;
    public static AntiAfk antiAfk; public static Scaffold scaffold;
    public static Tracers tracers; public static Reach reach;
    public static FpsBoost fpsBoost; public static InvMove invMove;
    public static AutoAnchor autoAnchor; public static HoverTotem hoverTotem;
    public static TriggerBot triggerBot; public static OverTick overTick;
    public static BackTrack backTrack; public static HitSwap hitSwap;
    public static FatalHUD hud; public static boolean guiVisible = true;

    @Override public void onInitializeClient() {
        killAura=new KillAura(); aimbot=new Aimbot(); fly=new Fly();
        boatFly=new BoatFly(); autoMace=new AutoMace(); freeCam=new FreeCam();
        wings=new Wings(); playerAura=new PlayerAura(); worldTheme=new WorldTheme();
        antiKB=new AntiKB(); criticals=new Criticals(); noFall=new NoFall();
        sprint=new Sprint(); spider=new Spider(); autoArmor=new AutoArmor();
        autoTotem=new AutoTotem(); chestESP=new ChestESP(); nametags=new Nametags();
        autoFarm=new AutoFarm(); chestStealer=new ChestStealer(); xray=new XRay();
        velocity=new Velocity(); speed=new Speed(); jesus=new Jesus();
        highJump=new HighJump(); antiVoid=new AntiVoid(); bunnyHop=new BunnyHop();
        fullBright=new FullBright(); antiAfk=new AntiAfk();
        scaffold=new Scaffold(); tracers=new Tracers(); reach=new Reach();
        fpsBoost=new FpsBoost(); invMove=new InvMove();
        autoAnchor=new AutoAnchor(); hoverTotem=new HoverTotem();
        triggerBot=new TriggerBot(); overTick=new OverTick();
        backTrack=new BackTrack(); hitSwap=new HitSwap();
        hud=new FatalHUD();
        ClientTickEvents.END_CLIENT_TICK.register(c -> {
            if (c.player == null) return;
            killAura.tick(c); aimbot.tick(c); fly.tick(c); boatFly.tick(c);
            autoMace.tick(c); freeCam.tick(c); wings.tick(c); playerAura.tick(c);
            antiKB.tick(c); criticals.tick(c); noFall.tick(c); sprint.tick(c);
            spider.tick(c); autoArmor.tick(c); autoTotem.tick(c); hoverTotem.tick(c);
            chestESP.tick(c); nametags.tick(c); autoFarm.tick(c);
            chestStealer.tick(c); velocity.tick(c); speed.tick(c);
            jesus.tick(c); highJump.tick(c); antiVoid.tick(c);
            bunnyHop.tick(c); fullBright.tick(c); antiAfk.tick(c);
            reach.tick(c); fpsBoost.tick(c); triggerBot.tick(c);
            overTick.tick(c); hitSwap.tick(c); autoAnchor.tick(c);
        });
        HudRenderCallback.EVENT.register((m,t) -> { if (guiVisible) hud.render(m); });
    }
}
