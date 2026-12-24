package com.gabid.ezaciancraft.proxy;

import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.util.MovingObjectPosition;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraftforge.common.MinecraftForge;

import com.gabid.ezaciancraft.api.common.blocks.tileentity.EzacianCustomJarFillableTE;
import com.gabid.ezaciancraft.api.common.blocks.tileentity.EzacianCustomReservoirTE;
import com.gabid.ezaciancraft.api.registry.EzacianCraftBlocks;
import com.gabid.ezaciancraft.api.registry.EzacianCraftItems;
import com.gabid.ezaciancraft.api.registry.EzacianCraftTypeRenders;
import com.gabid.ezaciancraft.client.event.EzacianCraftKeybinds;
import com.gabid.ezaciancraft.client.event.GUIClientEvents;
import com.gabid.ezaciancraft.client.event.RenderEvents;
import com.gabid.ezaciancraft.client.gui.ScreenTubePressureValve;
import com.gabid.ezaciancraft.client.renderer.blocks.BlockTransparentTubeRenderer;
import com.gabid.ezaciancraft.client.renderer.items.VoidStaffOfPrimalReconstructorRenderer;
import com.gabid.ezaciancraft.client.renderer.items.blocks.AlchemicalMixerBlockRender;
import com.gabid.ezaciancraft.client.renderer.items.blocks.EzacianCustomItemJarFilledRenderer;
import com.gabid.ezaciancraft.client.renderer.items.blocks.EzacianCustomItemReservoirRenderer;
import com.gabid.ezaciancraft.client.renderer.items.blocks.TubePressureValveItemBlockRender;
import com.gabid.ezaciancraft.client.renderer.items.blocks.WirelessEssentiaInterfaceBlockRender;
import com.gabid.ezaciancraft.client.renderer.tiles.AdvancedEssentiaStorageTER;
import com.gabid.ezaciancraft.client.renderer.tiles.AlchemicalMixerTileEntityRenderer;
import com.gabid.ezaciancraft.client.renderer.tiles.AspectedCropBlockTileEntityRenderer;
import com.gabid.ezaciancraft.client.renderer.tiles.ExtendedArcaneWorkbenchTileEntityRenderer;
import com.gabid.ezaciancraft.client.renderer.tiles.EzacianCustomJarFillableTER;
import com.gabid.ezaciancraft.client.renderer.tiles.EzacianCustomReservoirTileEntityRenderer;
import com.gabid.ezaciancraft.client.renderer.tiles.TransparentTubeTileEntityRenderer;
import com.gabid.ezaciancraft.client.renderer.tiles.TubePressureValveTER;
import com.gabid.ezaciancraft.client.renderer.tiles.WirelessEssentiaInterfaceTileEntityRenderer;
import com.gabid.ezaciancraft.common.blocks.tileentity.TileEntityAdvancedEssentiaStorage;
import com.gabid.ezaciancraft.common.blocks.tileentity.TileEntityAlchemicalMixer;
import com.gabid.ezaciancraft.common.blocks.tileentity.TileEntityExtendedArcaneWorkbench;
import com.gabid.ezaciancraft.common.blocks.tileentity.TileEntityTransparentTube;
import com.gabid.ezaciancraft.common.blocks.tileentity.TileEntityTubePressureValve;
import com.gabid.ezaciancraft.common.blocks.tileentity.TileEntityWirelessEssentiaInterfaceInput;
import com.gabid.ezaciancraft.common.blocks.tileentity.TileEntityWirelessEssentiaInterfaceOutput;
import com.gabid.ezaciancraft.common.blocks.vegetal.TileEntityAspectCrop;
import com.gabid.ezaciancraft.common.event.EzacianCraftPlayerEvents;

import cpw.mods.fml.client.registry.ClientRegistry;
import cpw.mods.fml.client.registry.RenderingRegistry;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;

public class EzacianClientProxy extends EzacianCommonProxy {

    @Override
    public void preInit(FMLPreInitializationEvent event) {
        RenderEvents renderEvents = new RenderEvents();
        MinecraftForge.EVENT_BUS.register(renderEvents);
    }

    @Override
    public void init(FMLInitializationEvent event) {
        EzacianCraftKeybinds.registerKeybinds();
        GUIClientEvents guiClientEvents = new GUIClientEvents();
        MinecraftForge.EVENT_BUS.register(guiClientEvents);
        EzacianCraftPlayerEvents playerEvents = new EzacianCraftPlayerEvents();
        MinecraftForge.EVENT_BUS.register(playerEvents);
    }

    @Override
    public void postInit(FMLPostInitializationEvent event) {

    }

    @Override
    public EntityPlayer getClientPlayer() {
        return Minecraft.getMinecraft().thePlayer;
    }

    @Override
    public void openTubePressureValveGui(TileEntityTubePressureValve valve) {
        Minecraft.getMinecraft()
            .displayGuiScreen(new ScreenTubePressureValve(valve));
    }

    @Override
    public void sendBlockDiggingPacket(int x, int y, int z) {
        Minecraft mc = Minecraft.getMinecraft();
        MovingObjectPosition hit = mc.objectMouseOver;
        mc.getNetHandler()
            .addToSendQueue(new C07PacketPlayerDigging(2, x, y, z, hit == null ? 0 : hit.sideHit));
    }

    public void registerDisplayClientStuff() {
        this.registerCustomItemRenders();
        this.registerCustomEntityRenders();
        this.registerBlockRenderer();
        this.registerTileEntitiesRenders();
        this.registerEventRenders();
    }

    private void registerCustomItemRenders() {
        MinecraftForgeClient.registerItemRenderer(
            Item.getItemFromBlock(EzacianCraftBlocks.alchemicalMixer),
            new AlchemicalMixerBlockRender());
        MinecraftForgeClient.registerItemRenderer(
            Item.getItemFromBlock(EzacianCraftBlocks.wirelessEssentiaInterface),
            new WirelessEssentiaInterfaceBlockRender());

        MinecraftForgeClient
            .registerItemRenderer(EzacianCraftItems.itemFilledJarCrystalyium, new EzacianCustomItemJarFilledRenderer());
        MinecraftForgeClient.registerItemRenderer(
            EzacianCraftItems.itemFilledJarShadowVoidMetal,
            new EzacianCustomItemJarFilledRenderer());
        MinecraftForgeClient
            .registerItemRenderer(EzacianCraftItems.itemFilledJarMagicAlloy, new EzacianCustomItemJarFilledRenderer());

        MinecraftForgeClient.registerItemRenderer(
            EzacianCraftItems.voidStaffOfPrimalReconstructor,
            new VoidStaffOfPrimalReconstructorRenderer());

        MinecraftForgeClient.registerItemRenderer(
            Item.getItemFromBlock(EzacianCraftBlocks.tubePressureValve),
            new TubePressureValveItemBlockRender());
    }

    private void registerCustomEntityRenders() {

    }

    private void registerBlockRenderer() {
        int customReservoirRenderId = RenderingRegistry.getNextAvailableRenderId();
        EzacianCraftTypeRenders.CUSTOM_RESERVOIR_RENDER_ID = customReservoirRenderId;
        RenderingRegistry.registerBlockHandler(new EzacianCustomItemReservoirRenderer(customReservoirRenderId));

        int transparentTubeRenderId = RenderingRegistry.getNextAvailableRenderId();
        EzacianCraftTypeRenders.TRANSPARENT_TUBE_RENDER_ID = transparentTubeRenderId;
        RenderingRegistry.registerBlockHandler(new BlockTransparentTubeRenderer(transparentTubeRenderId));
    }

    private void registerTileEntitiesRenders() {
        ClientRegistry
            .bindTileEntitySpecialRenderer(TileEntityAlchemicalMixer.class, new AlchemicalMixerTileEntityRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer(
            TileEntityExtendedArcaneWorkbench.class,
            new ExtendedArcaneWorkbenchTileEntityRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer(
            TileEntityWirelessEssentiaInterfaceOutput.class,
            new WirelessEssentiaInterfaceTileEntityRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer(
            TileEntityWirelessEssentiaInterfaceInput.class,
            new WirelessEssentiaInterfaceTileEntityRenderer());
        ClientRegistry
            .bindTileEntitySpecialRenderer(TileEntityAdvancedEssentiaStorage.class, new AdvancedEssentiaStorageTER());
        ClientRegistry
            .bindTileEntitySpecialRenderer(EzacianCustomJarFillableTE.class, new EzacianCustomJarFillableTER());
        ClientRegistry.bindTileEntitySpecialRenderer(
            EzacianCustomReservoirTE.class,
            new EzacianCustomReservoirTileEntityRenderer());
        ClientRegistry
            .bindTileEntitySpecialRenderer(TileEntityAspectCrop.class, new AspectedCropBlockTileEntityRenderer());
        ClientRegistry
            .bindTileEntitySpecialRenderer(TileEntityTransparentTube.class, new TransparentTubeTileEntityRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityTubePressureValve.class, new TubePressureValveTER());
    }

    private void registerEventRenders() {
        MinecraftForge.EVENT_BUS.register(EzacianCraftBlocks.transparentTube);
        MinecraftForge.EVENT_BUS.register(EzacianCraftBlocks.upgradedBufferTube);
        MinecraftForge.EVENT_BUS.register(EzacianCraftBlocks.tubePressureValve);
    }
}
