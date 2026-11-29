package net.silentchaos512.endertendril.data.tag;

import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.silentchaos512.endertendril.EnderTendrilMod;
import net.silentchaos512.endertendril.setup.ModBlocks;
import net.silentchaos512.endertendril.setup.ModTags;

public class ModBlockTagsProvider extends BlockTagsProvider {
    public ModBlockTagsProvider(GatherDataEvent event) {
        super(event.getGenerator().getPackOutput(), event.getLookupProvider(), EnderTendrilMod.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ModTags.Blocks.ENDER_TENDRILS)
                .add(ModBlocks.ENDER_TENDRIL.getKey())
                .add(ModBlocks.ENDER_TENDRIL_PLANT.getKey())
                .add(ModBlocks.FLOWERING_ENDER_TENDRIL.getKey());

        tag(BlockTags.CLIMBABLE)
            .addTag(ModTags.Blocks.ENDER_TENDRILS);
    }
}
