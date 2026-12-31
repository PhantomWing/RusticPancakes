package com.phantomwing.rusticpancakes.neoforge.datagen;

import com.phantomwing.rusticpancakes.RusticPancakes;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.advancements.AdvancementProvider;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import java.util.List;

/**
 * Every provider, client and server alike: the {@code clientData} run fires {@link GatherDataEvent.Client}, whose
 * environment is a full client, so the server data generates beside the models.
 */
@EventBusSubscriber(modid = RusticPancakes.MOD_ID)
public class DataGenerators {
    // Recipes, loot tables, advancements and world data are datapack registries, gathered in an event of their own.
    @SubscribeEvent
    public static void gatherRegistries(GatherDataRegistryEntriesEvent event) {
        // Only the namespaces listed are written: minecraft's too, for what the mod overrides of vanilla's.
        event.gatherFor(RusticPancakes.MOD_ID, "minecraft")
                .add(ModRecipeProvider.create())
                .add(Registries.LOOT_TABLE, ModLootTableProvider.create())
                .add(Registries.ADVANCEMENT, new AdvancementProvider(List.of(ModAdvancements::new)));
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        event.addProvider(ModModelProvider::new);

        event.addProvider(ModBlockTagsProvider::new);
        event.addProvider(ModItemTagsProvider::new);
    }
}
