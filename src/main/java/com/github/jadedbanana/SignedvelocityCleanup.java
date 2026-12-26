package com.github.jadedbanana;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.message.v1.ServerMessageEvents;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Set;

public class SignedvelocityCleanup implements ModInitializer {
	public static final String MOD_ID = "signedvelocity-cleanup";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("This mod will disable vanilla chat messages and login messages getting sent to players!");
		ServerMessageEvents.ALLOW_GAME_MESSAGE.register((server, message, overlay) -> {
					if (overlay || !(message.getContents() instanceof TranslatableContents contents))
						return true;
					return !Set.of("multiplayer.player.joined", "multiplayer.player.joined.renamed", "multiplayer.player.left").contains(contents.getKey());
		});
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
