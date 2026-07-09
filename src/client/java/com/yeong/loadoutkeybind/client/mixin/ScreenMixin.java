package com.yeong.loadoutkeybind.client.mixin;

import com.yeong.loadoutkeybind.client.LoadoutKeybindClient;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Screen.class)
public class ScreenMixin {
	@Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
	private void loadoutKeybind$keyPressed(KeyEvent event, CallbackInfoReturnable<Boolean> cir) {
		if (LoadoutKeybindClient.handleLoadoutsScreenKey(event.key())) {
			cir.setReturnValue(true);
		}
	}
}
