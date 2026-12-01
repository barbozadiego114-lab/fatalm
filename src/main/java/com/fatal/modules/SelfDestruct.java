package com.fatal.modules;
import com.fatal.FatalClient;
import net.fabricmc.loader.api.FabricLoader;
import java.io.IOException;
import java.nio.file.*;
public class SelfDestruct{
    public static void execute(){
        FatalClient.guiVisible=false;
        FatalClient.killAura.enabled=false;
        FatalClient.aimbot.enabled=false;
        FatalClient.fly.enabled=false;
        FatalClient.boatFly.enabled=false;
        FatalClient.autoMace.enabled=false;
        FatalClient.freeCam.enabled=false;
        FatalClient.wings.enabled=false;
        FatalClient.playerAura.enabled=false;
        FatalClient.worldTheme.enabled=false;
        Path m=FabricLoader.getInstance().getGameDir().resolve("mods");
        try(var s=Files.list(m)){
            s.filter(p->p.getFileName().toString().startsWith("fatal"))
             .forEach(p->{try{Files.deleteIfExists(p);}catch(IOException i){}});
        }catch(IOException i){}
    }
}
