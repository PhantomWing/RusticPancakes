package com.phantomwing.rusticpancakes.neoforge.datagen;

import com.phantomwing.rusticpancakes.RusticPancakes;
import com.phantomwing.rusticpancakes.item.ModItems;
import com.phantomwing.rusticpancakes.tags.CommonTags;
import com.phantomwing.rusticpancakes.tags.CompatibilityTags;
import com.phantomwing.rusticpancakes.tags.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {
    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, RusticPancakes.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        this.tag(ModTags.Items.CHERRY_BLOSSOM_INGREDIENTS).add(
                Items.PINK_PETALS,
                Items.CHERRY_LEAVES,
                Items.CHERRY_SAPLING
        );

        this.tag(ModTags.Items.ICE_INGREDIENTS).add(
                Items.SNOWBALL,
                Items.ICE,
                Items.PACKED_ICE,
                Items.BLUE_ICE
        );

        this.tag(CommonTags.FOODS_MILK).add(Items.MILK_BUCKET);
        this.tag(CommonTags.FOODS_PUMPKIN).add(Items.PUMPKIN);
        // Fabric API for 1.21.3 has no c:eggs, and a recipe naming a tag that doesn't exist doesn't load.
        this.tag(Tags.Items.EGGS).add(Items.EGG);

        // Syrup
        this.tag(ModTags.Items.SYRUP_INGREDIENTS).add(
                Items.APPLE
        ).addTag(Tags.Items.CROPS_BEETROOT);

        this.tag(ModTags.Items.SYRUP).add(
                ModItems.SYRUP.get()
        // Hearth and Harvest's syrup bottle works anywhere our syrup does.
        ).addOptional(ResourceLocation.fromNamespaceAndPath(CompatibilityTags.HEARTH_AND_HARVEST, "syrup_bottle"));

        copy(ModTags.Blocks.PANCAKES, ModTags.Items.PANCAKES);
    }
}
