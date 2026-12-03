package hu.steez.mixin;
import hu.steez.net.SteezUsers;
import net.minecraft.client.gui.hud.PlayerListHud; import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.*; import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin; import org.spongepowered.asm.mixin.injection.*; import org.spongepowered.asm.mixin.injection.callback.*;
@Mixin(PlayerListHud.class)
public class PlayerListHudMixin {
  @Inject(method="getPlayerName",at=@At("RETURN"),cancellable=true)
  private void steez$logo(PlayerListEntry e,CallbackInfoReturnable<Text> cir){
    if(!SteezUsers.isSteez(e.getProfile().id())) return;
    // Ha a Style.withFont(Identifier) nem fordul 1.21.11-en, használd a StyleSpriteSource.Font változatot.
    MutableText logo=Text.literal("\ue000 ").setStyle(Style.EMPTY.withFont(new StyleSpriteSource.Font(Identifier.of("steezclient","logo"))));
    cir.setReturnValue(logo.append(cir.getReturnValue()));
  }
}
