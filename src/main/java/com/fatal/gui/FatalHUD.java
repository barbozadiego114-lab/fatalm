package com.fatal.gui;
import com.fatal.FatalClient;
import com.fatal.modules.SelfDestruct;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import org.lwjgl.glfw.GLFW;

public class FatalHUD {
    private static final int MENU_KEY  = GLFW.GLFW_KEY_RIGHT_SHIFT;
    private static final int PANIC_KEY = GLFW.GLFW_KEY_DELETE;
    private long lastToggle=0, lastClick=0, lastPanic=0;
    private int selectedCat=0;
    private final String[] CATS={"Movement","Combat","Player","Render","World","Misc"};

    private double[] mp(MinecraftClient mc){
        double[] x=new double[1],y=new double[1];
        GLFW.glfwGetCursorPos(mc.getWindow().getHandle(),x,y);
        int fw=mc.getWindow().getFramebufferWidth(),fh=mc.getWindow().getFramebufferHeight();
        int sw=mc.getWindow().getScaledWidth(),sh=mc.getWindow().getScaledHeight();
        return new double[]{fw>0?(x[0]/fw)*sw:x[0],fh>0?(y[0]/fh)*sh:y[0]};
    }

    public void render(DrawContext ctx){
        MinecraftClient mc=MinecraftClient.getInstance();
        if(mc.player==null)return;
        long now=System.currentTimeMillis();
        long h=mc.getWindow().getHandle();
        if(GLFW.glfwGetKey(h,PANIC_KEY)==GLFW.GLFW_PRESS&&now-lastPanic>500){lastPanic=now;SelfDestruct.execute();return;}
        if(GLFW.glfwGetKey(h,MENU_KEY)==GLFW.GLFW_PRESS&&now-lastToggle>300){lastToggle=now;FatalClient.guiVisible=!FatalClient.guiVisible;}
        if(!FatalClient.guiVisible)return;

        double[] m=mp(mc); double mx=m[0],my=m[1];
        boolean lmb=GLFW.glfwGetMouseButton(h,GLFW.GLFW_MOUSE_BUTTON_LEFT)==GLFW.GLFW_PRESS&&now-lastClick>200;

        // painel esquerdo — categorias
        int px=4,py=4,cw=90,ch=14,panelH=CATS.length*ch+30;
        ctx.fill(px,py,px+cw,py+panelH,0xEE1a0000);
        ctx.drawText(mc.textRenderer,"§c§lFATAL",px+5,py+4,0xFFFF3333,false);
        py+=18;
        for(int i=0;i<CATS.length;i++){
            boolean sel=i==selectedCat;
            ctx.fill(px,py,px+cw,py+ch,sel?0xFFCC0000:0xAA330000);
            if(sel)ctx.fill(px,py,px+2,py+ch,0xFFFF5555);
            ctx.drawText(mc.textRenderer,"§f"+CATS[i],px+8,py+3,sel?0xFFFFFFFF:0xFFAAAAAA,false);
            if(lmb&&mx>=px&&mx<px+cw&&my>=py&&my<py+ch){selectedCat=i;lastClick=now;}
            py+=ch;
        }

        // painel direito — módulos
        int mx2=px+cw+2,my2=4,mw=140;
        ctx.fill(mx2,my2,mx2+mw,my2+300,0xEE0d0000);
        ctx.drawText(mc.textRenderer,"§c"+CATS[selectedCat],mx2+5,my2+4,0xFFFF5555,false);
        my2+=16;

        switch(selectedCat){
            case 0->{ // Movement
                my2=row(ctx,mc,"Fly",         mx2,my2,mx,my,lmb,now,()->FatalClient.fly.enabled^=true,          FatalClient.fly.enabled,mw);
                my2=row(ctx,mc,"Boat Fly",    mx2,my2,mx,my,lmb,now,()->FatalClient.boatFly.enabled^=true,       FatalClient.boatFly.enabled,mw);
                my2=row(ctx,mc,"Speed",       mx2,my2,mx,my,lmb,now,()->FatalClient.speed.enabled^=true,         FatalClient.speed.enabled,mw);
                my2=row(ctx,mc,"Sprint",      mx2,my2,mx,my,lmb,now,()->FatalClient.sprint.enabled^=true,        FatalClient.sprint.enabled,mw);
                my2=row(ctx,mc,"No Fall",     mx2,my2,mx,my,lmb,now,()->FatalClient.noFall.enabled^=true,        FatalClient.noFall.enabled,mw);
                my2=row(ctx,mc,"Spider",      mx2,my2,mx,my,lmb,now,()->FatalClient.spider.enabled^=true,        FatalClient.spider.enabled,mw);
                my2=row(ctx,mc,"High Jump",   mx2,my2,mx,my,lmb,now,()->FatalClient.highJump.enabled^=true,      FatalClient.highJump.enabled,mw);
                my2=row(ctx,mc,"Bunny Hop",   mx2,my2,mx,my,lmb,now,()->FatalClient.bunnyHop.enabled^=true,      FatalClient.bunnyHop.enabled,mw);
                my2=row(ctx,mc,"Jesus",       mx2,my2,mx,my,lmb,now,()->FatalClient.jesus.enabled^=true,         FatalClient.jesus.enabled,mw);
                my2=row(ctx,mc,"Anti Void",   mx2,my2,mx,my,lmb,now,()->FatalClient.antiVoid.enabled^=true,      FatalClient.antiVoid.enabled,mw);
            }
            case 1->{ // Combat
                my2=row(ctx,mc,"Kill Aura",   mx2,my2,mx,my,lmb,now,()->FatalClient.killAura.enabled^=true,      FatalClient.killAura.enabled,mw);
                my2=row(ctx,mc,"Aimbot",      mx2,my2,mx,my,lmb,now,()->FatalClient.aimbot.enabled^=true,        FatalClient.aimbot.enabled,mw);
                my2=row(ctx,mc,"Auto Mace",   mx2,my2,mx,my,lmb,now,()->FatalClient.autoMace.enabled^=true,      FatalClient.autoMace.enabled,mw);
                my2=row(ctx,mc,"Velocity",    mx2,my2,mx,my,lmb,now,()->FatalClient.velocity.enabled^=true,      FatalClient.velocity.enabled,mw);
                my2=row(ctx,mc,"Criticals",   mx2,my2,mx,my,lmb,now,()->FatalClient.criticals.enabled^=true,     FatalClient.criticals.enabled,mw);
                my2=row(ctx,mc,"Anti KB",     mx2,my2,mx,my,lmb,now,()->FatalClient.antiKB.enabled^=true,        FatalClient.antiKB.enabled,mw);
                my2=row(ctx,mc,"Auto Armor",  mx2,my2,mx,my,lmb,now,()->FatalClient.autoArmor.enabled^=true,     FatalClient.autoArmor.enabled,mw);
            }
            case 2->{ // Player
                my2=row(ctx,mc,"FreeCam",     mx2,my2,mx,my,lmb,now,()->FatalClient.freeCam.enabled^=true,       FatalClient.freeCam.enabled,mw);
                my2=row(ctx,mc,"Asas",        mx2,my2,mx,my,lmb,now,()->FatalClient.wings.enabled^=true,         FatalClient.wings.enabled,mw);
                my2=row(ctx,mc,"Auto Totem",  mx2,my2,mx,my,lmb,now,()->FatalClient.autoTotem.enabled^=true,     FatalClient.autoTotem.enabled,mw);
                my2=row(ctx,mc,"Scaffold",    mx2,my2,mx,my,lmb,now,()->FatalClient.scaffold.enabled^=true,      FatalClient.scaffold.enabled,mw);
                my2=row(ctx,mc,"InvMove",     mx2,my2,mx,my,lmb,now,()->FatalClient.invMove.enabled^=true,       FatalClient.invMove.enabled,mw);
                my2=row(ctx,mc,"Anti AFK",    mx2,my2,mx,my,lmb,now,()->FatalClient.antiAfk.enabled^=true,       FatalClient.antiAfk.enabled,mw);
            }
            case 3->{ // Render
                my2=row(ctx,mc,"Full Bright", mx2,my2,mx,my,lmb,now,()->FatalClient.fullBright.enabled^=true,    FatalClient.fullBright.enabled,mw);
                my2=row(ctx,mc,"Tracers",     mx2,my2,mx,my,lmb,now,()->FatalClient.tracers.enabled^=true,       FatalClient.tracers.enabled,mw);
                my2=row(ctx,mc,"Chest ESP",   mx2,my2,mx,my,lmb,now,()->FatalClient.chestESP.enabled^=true,      FatalClient.chestESP.enabled,mw);
                my2=row(ctx,mc,"Nametags",    mx2,my2,mx,my,lmb,now,()->FatalClient.nametags.enabled^=true,      FatalClient.nametags.enabled,mw);
                my2=row(ctx,mc,"Tema §7["+FatalClient.worldTheme.getThemeName()+"]",mx2,my2,mx,my,lmb,now,
                    ()->{if(FatalClient.worldTheme.enabled)FatalClient.worldTheme.nextTheme();else FatalClient.worldTheme.enabled=true;},FatalClient.worldTheme.enabled,mw);
            }
            case 4->{ // World
                my2=row(ctx,mc,"XRay",        mx2,my2,mx,my,lmb,now,()->FatalClient.xray.enabled^=true,          FatalClient.xray.enabled,mw);
                my2=row(ctx,mc,"Auto Farm",   mx2,my2,mx,my,lmb,now,()->FatalClient.autoFarm.enabled^=true,      FatalClient.autoFarm.enabled,mw);
                my2=row(ctx,mc,"Chest Stealer",mx2,my2,mx,my,lmb,now,()->FatalClient.chestStealer.enabled^=true, FatalClient.chestStealer.enabled,mw);
            }
            case 5->{ // Misc
                my2=row(ctx,mc,"Aura §7["+FatalClient.playerAura.getThemeName()+"]",mx2,my2,mx,my,lmb,now,
                    ()->{if(FatalClient.playerAura.enabled)FatalClient.playerAura.nextTheme();else FatalClient.playerAura.enabled=true;},FatalClient.playerAura.enabled,mw);
                ctx.fill(mx2,my2,mx2+mw,my2+12,0xAAFF0000);
                ctx.drawText(mc.textRenderer,"§l[DEL] Self Destruct",mx2+4,my2+2,0xFFFF4444,false);
            }
        }
    }

    private int row(DrawContext ctx,MinecraftClient mc,String name,int x,int y,double mx,double my,boolean lmb,long now,Runnable a,boolean on,int w){
        ctx.fill(x,y,x+w,y+12,on?0xCC550000:0xCC1a0000);
        if(on)ctx.fill(x,y,x+2,y+12,0xFFFF3333);
        ctx.drawText(mc.textRenderer,"§f"+name,x+6,y+2,on?0xFFFFFFFF:0xFF888888,false);
        ctx.drawText(mc.textRenderer,on?"§c■":"§8■",x+w-10,y+2,0xFFFFFFFF,false);
        if(lmb&&mx>=x&&mx<x+w&&my>=y&&my<y+12){a.run();lastClick=now;}
        return y+13;
    }
}
