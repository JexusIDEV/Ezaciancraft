package com.gabid.ezaciancraft.api.lib.network;

import net.minecraft.entity.player.EntityPlayer;

import com.gabid.ezaciancraft.CoreMod;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import cpw.mods.fml.relauncher.Side;

/// api Base packet, used for creating a modular way of client or server ones
public abstract class EzacianBasePacket<REQ extends IMessage> implements IMessage, IMessageHandler<REQ, REQ> {

    /// @apiNote determines what kind of packet might be applied from the registry and what type the player side to use
    @Override
    public REQ onMessage(REQ message, MessageContext ctx) {
        if (ctx.side == Side.SERVER) {
            this.handleServerSidePacket(message, ctx.getServerHandler().playerEntity);
        } else {
            this.handleClientSidePacket(message, CoreMod.proxy.getClientPlayer());
        }
        return null;
    }

    /// @apiNote handles the packet logic-data from server to clients
    public abstract void handleClientSidePacket(REQ message, EntityPlayer player);

    /// @apiNote handles the packet logic-data from one client to server or other clients
    public abstract void handleServerSidePacket(REQ message, EntityPlayer player);

}
