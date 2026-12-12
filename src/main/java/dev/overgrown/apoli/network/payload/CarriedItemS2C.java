package dev.overgrown.apoli.network.payload;

import dev.overgrown.apoli.Apoli;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public record CarriedItemS2C(ItemStack stack) {
    public static final ResourceLocation CHANNEL = Apoli.id("carried_item");

    public void write(FriendlyByteBuf buf) {
        buf.writeItem(stack);
    }

    public static CarriedItemS2C read(FriendlyByteBuf buf) {
        return new CarriedItemS2C(buf.readItem());
    }
}
