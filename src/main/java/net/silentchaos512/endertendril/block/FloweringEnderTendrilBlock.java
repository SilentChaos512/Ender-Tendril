package net.silentchaos512.endertendril.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.GrowingPlantBodyBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.neoforged.neoforge.common.CommonHooks;
import net.silentchaos512.endertendril.EnderTendrilConfig;

public class FloweringEnderTendrilBlock extends EnderTendrilBlock {
    public static final IntegerProperty AGE = BlockStateProperties.AGE_15;
    public static final double GROWTH_CHANCE = 0.04;

    public FloweringEnderTendrilBlock(Properties builder) {
        super(builder);
        registerDefaultState(defaultBlockState().setValue(AGE, 0));
    }

    private double getGrowthChance() {
        return GROWTH_CHANCE * EnderTendrilConfig.COMMON.tendrilGrowthSpeedMultiplier.get();
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(AGE);
    }

    public int getAge(BlockState state) {
        return state.getValue(AGE);
    }

    public int getMaxAge() {
        return 15;
    }

    public boolean isMaxAge(BlockState state) {
        return getAge(state) >= getMaxAge();
    }

    public BlockState withAge(int age) {
        return this.defaultBlockState().setValue(AGE, age);
    }

    @Override
    public boolean isRandomlyTicking(BlockState state) {
        return !isMaxAge(state);
    }

    @Override
    public void randomTick(BlockState state, ServerLevel worldIn, BlockPos pos, RandomSource random) {
        if (!worldIn.isAreaLoaded(pos, 1)) return;

        int i = this.getAge(state);
        if (i < this.getMaxAge()) {
            if (CommonHooks.canCropGrow(worldIn, pos, state, random.nextDouble() < getGrowthChance())) {
                worldIn.setBlock(pos, this.withAge(i + 1), 2);
                CommonHooks.fireCropGrowPost(worldIn, pos, state);
            }
        }
    }
}
