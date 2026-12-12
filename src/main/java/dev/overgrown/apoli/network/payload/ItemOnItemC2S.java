package dev.overgrown.apoli.network.payload;

import dev.overgrown.apoli.Apoli;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public record ItemOnItemC2S(int slot, boolean primary, ItemStack carried) {
    public static final ResourceLocation CHANNEL = Apoli.id("item_on_item");

    public void write(FriendlyByteBuf buf) {
        buf.writeVarInt(slot);
        buf.writeBoolean(primary);
        buf.writeItem(carried);
    }

    public static ItemOnItemC2S read(FriendlyByteBuf buf) {
        return new ItemOnItemC2S(buf.readVarInt(), buf.readBoolean(), buf.readItem());
    }
}
