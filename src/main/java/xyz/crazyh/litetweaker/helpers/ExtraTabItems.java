package xyz.crazyh.litetweaker.helpers;

import com.google.common.collect.ImmutableList;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

import java.util.List;


public class ExtraTabItems {
    public static final List<ItemStack> DECORATIONS = ImmutableList.of(
            new ItemStack(Blocks.DRAGON_EGG),
            new ItemStack(Blocks.GRASS_PATH),
            new ItemStack(Blocks.FARMLAND),
            new ItemStack(Blocks.RED_MUSHROOM_BLOCK),
            new ItemStack(Blocks.BROWN_MUSHROOM_BLOCK)
    );

    public static final List<ItemStack> REDSTONE = ImmutableList.of(
            new ItemStack(Blocks.SLIME_BLOCK),
            new ItemStack(Blocks.COMMAND_BLOCK),
            new ItemStack(Blocks.REPEATING_COMMAND_BLOCK),
            new ItemStack(Blocks.CHAIN_COMMAND_BLOCK),
            new ItemStack(Blocks.BARRIER),
            new ItemStack(Blocks.STRUCTURE_VOID),
            new ItemStack(Blocks.STRUCTURE_BLOCK),
            new ItemStack(Blocks.MOB_SPAWNER)
    );
    public static final List<ItemStack> TRANSPORTATION = ImmutableList.of(
            new ItemStack(Items.COMMAND_BLOCK_MINECART),
            flightFirework(1),
            flightFirework(2),
            flightFirework(3)
    );
    public static final List<ItemStack> MISC = ImmutableList.of(
            new ItemStack(Items.KNOWLEDGE_BOOK)
    );

    public static ItemStack flightFirework(int flightTime) {
        ItemStack stack = new ItemStack(Items.FIREWORKS);
        stack.getOrCreateSubCompound("Fireworks").setByte("Flight", (byte) flightTime);
        return stack;
    }
}
