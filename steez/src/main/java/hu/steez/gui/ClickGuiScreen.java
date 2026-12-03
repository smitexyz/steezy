package hu.steez.gui;
import hu.steez.module.Module;
import net.minecraft.client.gui.DrawContext; import net.minecraft.client.gui.Click; import net.minecraft.text.Text;
import net.minecraft.client.gui.screen.Screen;
public class ClickGuiScreen extends Screen {
  public ClickGuiScreen(){super(Text.literal("Steez Client"));}
  @Override public void render(DrawContext c,int mx,int my,float d){
    c.fill(0,0,width,height,0x88000000);
    int x=width/2-80,y=height/2-ModuleManager.MODULES.size()*11-10;
    c.fill(x-6,y-6,x+166,y+ModuleManager.MODULES.size()*22+8,0xCC15151F);
    c.drawTextWithShadow(textRenderer,"Steez Client",x,y,0xFF7850FF); y+=14;
    for(Module m:ModuleManager.MODULES){
      c.fill(x,y,x+160,y+18,m.enabled?0xFF5A3CD8:0xFF2A2A38);
      c.drawTextWithShadow(textRenderer,m.name,x+6,y+5,0xFFFFFFFF); y+=22;
    }
  }
  @Override public boolean mouseClicked(Click click,boolean dbl){
    int x=width/2-80,y=height/2-ModuleManager.MODULES.size()*11+4;
    for(Module m:ModuleManager.MODULES){
      if(click.x()>=x&&click.x()<=x+160&&click.y()>=y&&click.y()<=y+18){m.toggle();return true;} y+=22;}
    return super.mouseClicked(click,dbl);
  }
}
