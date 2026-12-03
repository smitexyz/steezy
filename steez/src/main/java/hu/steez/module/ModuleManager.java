package hu.steez.module;
import net.minecraft.client.MinecraftClient;
import java.time.LocalTime; import java.time.format.DateTimeFormatter; import java.util.*; import java.util.function.Supplier;
public class ModuleManager {
  public static final List<Module> MODULES = new ArrayList<>();
  static class Simple extends Module { final Supplier<String> s;
    Simple(String n,int x,int y,boolean on,Supplier<String> s){super(n,x,y,on);this.s=s;}
    public String text(){return s.get();} }
  public static void init(){
    MinecraftClient mc = MinecraftClient.getInstance();
    MODULES.add(new Simple("FPS",4,4,true,()->"FPS: "+mc.getCurrentFps()));
    MODULES.add(new Simple("Coordinates",4,16,true,()->mc.player==null?"":String.format("XYZ: %.1f %.1f %.1f",mc.player.getX(),mc.player.getY(),mc.player.getZ())));
    MODULES.add(new Simple("Clock",4,28,false,()->LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"))));
    MODULES.add(new Simple("Ping",4,40,false,()->{var e=mc.getNetworkHandler()==null||mc.player==null?null:mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());return e==null?"":"Ping: "+e.getLatency()+" ms";}));
    // TODO: CPS, Keystrokes, Armor status, Zoom, Fullbright, Toggle sprint, Motion blur...
  }
}
