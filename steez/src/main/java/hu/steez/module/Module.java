package hu.steez.module;
import net.minecraft.client.gui.DrawContext;
public abstract class Module {
  public final String name; public boolean enabled; public int x, y;
  protected Module(String name, int x, int y, boolean on){this.name=name;this.x=x;this.y=y;this.enabled=on;}
  public void toggle(){enabled=!enabled;}
  public abstract String text();
  public void render(DrawContext c, net.minecraft.client.font.TextRenderer tr){
    if(!enabled) return; c.drawTextWithShadow(tr, text(), x, y, 0xFFFFFFFF);
  }
}
