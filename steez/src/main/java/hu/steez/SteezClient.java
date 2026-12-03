package hu.steez;
import hu.steez.gui.ClickGuiScreen; import hu.steez.module.*; import hu.steez.net.SteezUsers;
import hu.steez.module.Module;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.*;
import net.minecraft.client.MinecraftClient; import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil; import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;
public class SteezClient implements ClientModInitializer {
  static KeyBinding openGui; int tick;
  @Override public void onInitializeClient(){
    ModuleManager.init();
    openGui=KeyBindingHelper.registerKeyBinding(new KeyBinding("key.steezclient.gui",InputUtil.Type.KEYSYM,GLFW.GLFW_KEY_RIGHT_SHIFT,KeyBinding.Category.MISC));
    HudElementRegistry.addLast(Identifier.of("steezclient","hud"),(ctx,tc)->{
      var mc=MinecraftClient.getInstance(); for(Module m:ModuleManager.MODULES) m.render(ctx,mc.textRenderer);});
    ClientTickEvents.END_CLIENT_TICK.register(mc->{
      while(openGui.wasPressed()) mc.setScreen(new ClickGuiScreen());
      if(mc.player!=null){ if(tick++%1200==0){ SteezUsers.register(mc.player.getUuid()); } if(tick%600==0) SteezUsers.refresh(); }
    });
  }
}
