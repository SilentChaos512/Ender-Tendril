package net.silentchaos512.endertendril.data;

import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider.SubProviderEntry;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.predicates.MatchBlock;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.neoforged.neoforge.data.event.DatapackRegistryGatherer;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.silentchaos512.endertendril.block.FloweringEnderTendrilBlock;
import net.silentchaos512.endertendril.setup.ModBlocks;
import net.silentchaos512.endertendril.setup.ModItems;

import java.util.Collections;
import java.util.stream.Collectors;

/**
 * Loot tables are a reloadable datapack registry as of 26.3, so they are gathered in
 * {@link net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent} instead of being a standalone provider.
 */
public final class ModLootTables {
    private ModLootTables() {}

    public static DatapackRegistryGatherer gather(DatapackRegistryGatherer gatherer) {
        return gatherer.lootTable(new SubProviderEntry(Blocks::new, LootContextParamSets.BLOCK));
    }

    private static final class Blocks extends BlockLootSubProvider {
        public Blocks(LootTableSubProvider.Context output) {
            super(Collections.emptySet(), FeatureFlags.REGISTRY.allFlags(), output);
        }

        @Override
        protected void generate() {
            dropOther(ModBlocks.INVERTED_ENDER_TENDRIL.get(), ModItems.ENDER_TENDRIL_SEED.get());
            dropOther(ModBlocks.ENDER_TENDRIL.get(), ModItems.ENDER_TENDRIL_SEED.get());
            add(ModBlocks.ENDER_TENDRIL_PLANT.get(), LootTable.lootTable());

            LootItemCondition.Builder floweringTendrilMature = MatchBlock.blockMatches(
                    this.blocks,
                    ModBlocks.FLOWERING_ENDER_TENDRIL.get(),
                    StatePropertiesPredicate.Builder.properties()
                            .hasProperty(FloweringEnderTendrilBlock.AGE, ModBlocks.FLOWERING_ENDER_TENDRIL.get().getMaxAge())
            );
            add(ModBlocks.FLOWERING_ENDER_TENDRIL.get(), LootTable.lootTable()
                    .withPool(LootPool.lootPool()
                            .setRolls(ContextIntProviders.exactly(1))
                            .when(floweringTendrilMature)
                            .add(LootItem.lootTableItem(ModItems.TENDRIL_PEARL.get()))
                    )
                    .withPool(LootPool.lootPool()
                            .setRolls(ContextIntProviders.exactly(1))
                            .when(floweringTendrilMature)
                            .add(LootItem.lootTableItem(ModItems.ENDER_TENDRIL_SEED.get())
                                    .setWeight(1)
                                    .when(LootItemRandomChanceCondition.randomChance(0.1f))
                            )
                    )
            );
        }

        @Override
        protected Iterable<Block> getKnownBlocks() {
            return ModBlocks.BLOCKS.getEntries().stream()
                    .map(DeferredHolder::get)
                    .collect(Collectors.toList());
        }
    }
}
