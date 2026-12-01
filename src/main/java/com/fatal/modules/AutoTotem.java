package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
public class AutoTotem{
    public boolean enabled=false;
    public void tick(MinecraftClient mc){
        if(!enabled||mc.player==null)return;
        var inv=mc.player.getInventory();
        if(mc.player.getOffHandStack().getItem()!=Items.TOTEM_OF_UNDYING){
            for(int i=0;i<inv.size();i++){
                if(inv.getStack(i).getItem()==Items.TOTEM_OF_UNDYING){
                    var tmp=inv.getStack(i).copy();
                    inv.setStack(i,mc.player.getOffHandStack().copy());
                    mc.player.getInventory().offHand.set(0,tmp);
                    break;
                }
            }
        }
    }
}
