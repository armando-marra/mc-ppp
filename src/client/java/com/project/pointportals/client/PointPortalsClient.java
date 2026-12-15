package com.project.pointportals.client;

import com.project.pointportals.PointPortals;
import com.project.pointportals.block.entity.TeleporterBlockEntity;
import com.project.pointportals.cartography.PortalMapDetails;
import com.project.pointportals.client.render.TeleporterRenderer;
import com.project.pointportals.client.render.TeleporterRenderState;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.inventory.BookViewScreen;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Registry;

public class PointPortalsClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		PortalGuide.initialize();
		Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, PointPortals.id("teleporter"),
			(BlockEntityRendererProvider<TeleporterBlockEntity, TeleporterRenderState>) TeleporterRenderer::new);
		ClientPlayNetworking.registerGlobalReceiver(PortalMapDetails.TYPE, (details, context) ->
			context.client().gui.setScreen(new BookViewScreen(new BookViewScreen.BookAccess(details.pages()))));
	}
}
