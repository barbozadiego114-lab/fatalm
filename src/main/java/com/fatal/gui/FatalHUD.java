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
    private boolean menuKeyWasDown=false;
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

        // panic key
        if(GLFW.glfwGetKey(h,PANIC_KEY)==GLFW.GLFW_PRESS&&now-lastPanic>500){
            lastPanic=now;SelfDestruct.execute();return;
        }

        // toggle menu — detecta borda de pressão
        boolean menuDown=GLFW.glfwGetKey(h,MENU_KEY)==GLFW.GLFW_PRESS;
        if(menuDown&&!menuKeyWasDown&&now-lastToggle>300){
            FatalClient.guiVisible=!FatalClient.guiVisible;
            lastToggle=now;
        }
        menuKeyWasDown=menuDown;

        if(!FatalClient.guiVisible)return;

        double[] m=mp(mc);double mx=m[0],my=m[1];
        boolean lmb=GLFW.glfwGetMouseButton(h,GLFW.GLFW_MOUSE_BUTTON_LEFT)==GLFW.GLFW_PRESS&&now-lastClick>200;

        int px=4,py=4,cw=85,ch=13,panelH=CATS.length*ch+22;
        ctx.fill(px,py,px+cw,py+panelH,0xEE200000);
        ctx.drawText(mc.textRenderer,"§c§lFATAL §8CLIENT",px+4,py+4,0xFFFF3333,false);
        py+=16;
        for(int i=0;i<CATS.length;i++){
            boolean sel=i==selectedCat;
            ctx.fill(px,py,px+cw,py+ch,sel?0xFFAA0000:0xAA330000);
            if(sel)ctx.fill(px,py,px+2,py+ch,0xFFFF5555);
            ctx.drawText(mc.textRenderer,(sel?"§f":"§8")+CATS[i],px+7,py+2,0xFFFFFFFF,false);
            if(lmb&&mx>=px&&mx<px+cw&&my>=py&&my<py+ch){selectedCat=i;lastClick=now;}
            py+=ch;
        }

        int rx=px+cw+2,ry=4,rw=145;
        ctx.fill(rx,ry,rx+rw,ry+280,0xEE150000);
        ctx.drawText(mc.textRenderer,"§c"+CATS[selectedCat],rx+5,ry+3,0xFFFF5555,false);
        ry+=14;

        switch(selectedCat){
            case 0->{
                ry=r(ctx,mc,"Fly",rx,ry,mx,my,lmb,now,()->FatalClient.fly.enabled^=true,FatalClient.fly.enabled,rw);
                ry=r(ctx,mc,"Boat Fly",rx,ry,mx,my,lmb,now,()->FatalClient.boatFly.enabled^=true,FatalClient.boatFly.enabled,rw);
                ry=r(ctx,mc,"Speed",rx,ry,mx,my,lmb,now,()->FatalClient.speed.enabled^=true,FatalClient.speed.enabled,rw);
                ry=r(ctx,mc,"Sprint",rx,ry,mx,my,lmb,now,()->FatalClient.sprint.enabled^=true,FatalClient.sprint.enabled,rw);
                ry=r(ctx,mc,"No Fall",rx,ry,mx,my,lmb,now,()->FatalClient.noFall.enabled^=true,FatalClient.noFall.enabled,rw);
                ry=r(ctx,mc,"Spider",rx,ry,mx,my,lmb,now,()->FatalClient.spider.enabled^=true,FatalClient.spider.enabled,rw);
                ry=r(ctx,mc,"High Jump",rx,ry,mx,my,lmb,now,()->FatalClient.highJump.enabled^=true,FatalClient.highJump.enabled,rw);
                ry=r(ctx,mc,"Bunny Hop",rx,ry,mx,my,lmb,now,()->FatalClient.bunnyHop.enabled^=true,FatalClient.bunnyHop.enabled,rw);
                ry=r(ctx,mc,"Jesus",rx,ry,mx,my,lmb,now,()->FatalClient.jesus.enabled^=true,FatalClient.jesus.enabled,rw);
                ry=r(ctx,mc,"Anti Void",rx,ry,mx,my,lmb,now,()->FatalClient.antiVoid.enabled^=true,FatalClient.antiVoid.enabled,rw);
            }
            case 1->{
                ry=r(ctx,mc,"Kill Aura",rx,ry,mx,my,lmb,now,()->FatalClient.killAura.enabled^=true,FatalClient.killAura.enabled,rw);
                ry=r(ctx,mc,"Aimbot",rx,ry,mx,my,lmb,now,()->FatalClient.aimbot.enabled^=true,FatalClient.aimbot.enabled,rw);
                ry=r(ctx,mc,"Reach",rx,ry,mx,my,lmb,now,()->FatalClient.reach.enabled^=true,FatalClient.reach.enabled,rw);
                ry=r(ctx,mc,"Auto Mace",rx,ry,mx,my,lmb,now,()->FatalClient.autoMace.enabled^=true,FatalClient.autoMace.enabled,rw);
                ry=r(ctx,mc,"Velocity",rx,ry,mx,my,lmb,now,()->FatalClient.velocity.enabled^=true,FatalClient.velocity.enabled,rw);
                ry=r(ctx,mc,"Criticals",rx,ry,mx,my,lmb,now,()->FatalClient.criticals.enabled^=true,FatalClient.criticals.enabled,rw);
                ry=r(ctx,mc,"Anti KB",rx,ry,mx,my,lmb,now,()->FatalClient.antiKB.enabled^=true,FatalClient.antiKB.enabled,rw);
            }
            case 2->{
                ry=r(ctx,mc,"FreeCam",rx,ry,mx,my,lmb,now,()->FatalClient.freeCam.enabled^=true,FatalClient.freeCam.enabled,rw);
                ry=r(ctx,mc,"Auto Totem",rx,ry,mx,my,lmb,now,()->FatalClient.autoTotem.enabled^=true,FatalClient.autoTotem.enabled,rw);
                ry=r(ctx,mc,"Anti AFK",rx,ry,mx,my,lmb,now,()->FatalClient.antiAfk.enabled^=true,FatalClient.antiAfk.enabled,rw);
            }
            case 3->{
                ry=r(ctx,mc,"Full Bright",rx,ry,mx,my,lmb,now,()->FatalClient.fullBright.enabled^=true,FatalClient.fullBright.enabled,rw);
                ry=r(ctx,mc,"FPS Boost",rx,ry,mx,my,lmb,now,()->FatalClient.fpsBoost.enabled^=true,FatalClient.fpsBoost.enabled,rw);
                ry=r(ctx,mc,"Chest ESP",rx,ry,mx,my,lmb,now,()->FatalClient.chestESP.enabled^=true,FatalClient.chestESP.enabled,rw);
                ry=r(ctx,mc,"Nametags",rx,ry,mx,my,lmb,now,()->FatalClient.nametags.enabled^=true,FatalClient.nametags.enabled,rw);
                ry=r(ctx,mc,"XRay",rx,ry,mx,my,lmb,now,()->FatalClient.xray.enabled^=true,FatalClient.xray.enabled,rw);
            }
            case 4->{
                ry=r(ctx,mc,"Auto Farm",rx,ry,mx,my,lmb,now,()->FatalClient.autoFarm.enabled^=true,FatalClient.autoFarm.enabled,rw);
                ry=r(ctx,mc,"Chest Stealer",rx,ry,mx,my,lmb,now,()->FatalClient.chestStealer.enabled^=true,FatalClient.chestStealer.enabled,rw);
            }
            case 5->{
                ry=r(ctx,mc,"Aura §7["+FatalClient.playerAura.getThemeName()+"]",rx,ry,mx,my,lmb,now,
                    ()->{if(FatalClient.playerAura.enabled)FatalClient.playerAura.nextTheme();else FatalClient.playerAura.enabled=true;},FatalClient.playerAura.enabled,rw);
                ctx.fill(rx,ry,rx+rw,ry+12,0xAA550000);
                ctx.drawText(mc.textRenderer,"§c[DEL] §fSelf Destruct",rx+5,ry+2,0xFFFF4444,false);
            }
        }
    }

    private int r(DrawContext ctx,MinecraftClient mc,String n,int x,int y,double mx,double my,boolean lmb,long now,Runnable a,boolean on,int w){
        ctx.fill(x,y,x+w,y+12,on?0xCC660000:0xCC1a0000);
        if(on)ctx.fill(x,y,x+2,y+12,0xFFFF3333);
        ctx.drawText(mc.textRenderer,"§f"+n,x+6,y+2,on?0xFFFFFFFF:0xFF777777,false);
        ctx.drawText(mc.textRenderer,on?"§c●":"§7●",x+w-10,y+2,0xFFFFFFFF,false);
        if(lmb&&mx>=x&&mx<x+w&&my>=y&&my<y+12){a.run();lastClick=now;}
        return y+13;
    }
}
