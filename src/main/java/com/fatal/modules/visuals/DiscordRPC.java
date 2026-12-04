package com.fatal.modules.visuals;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class DiscordRPC extends Module {
    public DiscordRPC() { super("Discord RPC", "Exibe status do FATAL CLIENTE no Discord", Category.VISUALS); }
    @Override public void onTick(MinecraftClient mc) {}
}