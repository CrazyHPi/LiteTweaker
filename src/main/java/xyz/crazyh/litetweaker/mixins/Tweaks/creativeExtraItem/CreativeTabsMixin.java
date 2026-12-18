package xyz.crazyh.litetweaker.mixins.Tweaks.creativeExtraItem;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.crazyh.litetweaker.config.TweaksToggle;
import xyz.crazyh.litetweaker.helpers.ExtraTabItems;

@Mixin(CreativeTabs.class)
public abstract class CreativeTabsMixin {
    @Inject(method = "displayAllRelevantItems", at = @At("RETURN"))
    private void addExtraItems(NonNullList<ItemStack> nonNullList, CallbackInfo ci) {
        if (TweaksToggle.CREATIVE_EXTRA_ITEM.getBooleanValue()) {
            if ((Object) this == CreativeTabs.DECORATIONS) {
                nonNullList.addAll(ExtraTabItems.DECORATIONS);
                return;
            }

            if ((Object) this == CreativeTabs.REDSTONE) {
                nonNullList.addAll(ExtraTabItems.REDSTONE);
                return;
            }


            if ((Object) this == CreativeTabs.TRANSPORTATION) {
                nonNullList.addAll(ExtraTabItems.TRANSPORTATION);
                return;
            }

            if ((Object) this == CreativeTabs.MISC) {
                nonNullList.addAll(ExtraTabItems.MISC);
                return;
            }
        }
    }
}
