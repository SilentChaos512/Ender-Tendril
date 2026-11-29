package net.silentchaos512.endertendril.data;

import net.minecraft.data.DataGenerator;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import net.silentchaos512.endertendril.EnderTendrilMod;
import net.silentchaos512.endertendril.data.client.ModModelProvider;
import net.silentchaos512.endertendril.data.tag.ModBlockTagsProvider;
import net.silentchaos512.endertendril.data.tag.ModItemTagsProvider;
import net.silentchaos512.endertendril.loot.ChestInjectorLootModifier;

public final class DataGenerators {
    private DataGenerators() {}

    public static void gatherData(GatherDataEvent.Client event) {
        DataGenerator gen = event.getGenerator();
        var packOutput = gen.getPackOutput();
        var lookupProvider = event.getWorldLookupProvider();

        gen.addProvider(true, new ModBlockTagsProvider(event));
        gen.addProvider(true, new ModItemTagsProvider(event));

        gen.addProvider(true, new ModModelProvider(packOutput));

        gen.addProvider(true, new GlobalLootModifierProvider(packOutput, lookupProvider, EnderTendrilMod.MOD_ID) {
            @Override
            protected void start() {
                add("chest_loot_injector", new ChestInjectorLootModifier());
            }
        });
    }

    /**
     * Recipes, loot tables, and world generation are generated from registry bootstraps as of 26.3, instead of
     * standalone data providers.
     */
    public static void gatherRegistryEntries(GatherDataRegistryEntriesEvent event) {
        event.recipe(ModRecipesProvider::new);
        ModLootTables.gather(event);
        new ModWorldGenGenerator().gather(event);
    }
}
