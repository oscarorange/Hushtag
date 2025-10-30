package io.github.oscarorange.hushtag;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.minecraft.world.entity.LivingEntity;

public class Hushtag implements ModInitializer {
	public static final String MOD_ID = "hushtag";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Hello Fabric world!");

		ServerEntityEvents.ENTITY_LOAD.register((entity, world) -> {
			if (!(entity instanceof LivingEntity living))
				return;

			if (living.isSilent())
				return;

			if (!living.hasCustomName())
				return;

			String name = living.getCustomName().getString();

			if (!name.equalsIgnoreCase("hush"))
				return;

			living.setSilent(true);
			LOGGER.debug("Hushed {} named {}", living.getType().toString(), name);
		});
	}
}