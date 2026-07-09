package com.yeong.loadoutkeybind;

import net.minecraft.resources.Identifier;

public final class LoadoutKeybind {
	public static final String MOD_ID = "loadout-keybind";

	private LoadoutKeybind() {
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
