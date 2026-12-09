package net.car.rotbloom.block.custom;

import com.mojang.serialization.MapCodec;
import net.car.rotbloom.block.ModBlocks;
import net.car.rotbloom.block.custom.entity.RitualBlockEntity;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class RitualBlock extends BlockWithEntity implements BlockEntityProvider, BlockEntityTicker {
    public RitualBlock(Settings settings) {super(settings);}
    public static final MapCodec<RitualBlock> CODEC = createCodec(RitualBlock::new);

    @Override
    protected MapCodec<? extends BlockWithEntity> getCodec() {
        return CODEC;
    }

    @Override
    public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new RitualBlockEntity(pos,state);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
        return this::tick;
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (world.getBlockEntity(pos) instanceof RitualBlockEntity ritual){
            world.playSound(player,pos, SoundEvents.BLOCK_RESPAWN_ANCHOR_SET_SPAWN, SoundCategory.BLOCKS);
            ritual.isActive = true;
        }
        return super.onUse(state, world, pos, player, hit);
    }

    @Override
    public void tick(World world, BlockPos pos, BlockState state, BlockEntity blockEntity) {
        if(world.getTime() % 80L == 0L){
            if (world.getBlockEntity(pos) instanceof RitualBlockEntity ritualBlock){
                ritualBlock.isActive = world.getBlockState(pos.add(2, 0, 0)).isIn(BlockTags.CANDLES) && world.getBlockState(pos.add(2, 0, 0)).get(AbstractCandleBlock.LIT) &&
                        world.getBlockState(pos.add(-2, 0, 0)).isIn(BlockTags.CANDLES) && world.getBlockState(pos.add(-2, 0, 0)).get(AbstractCandleBlock.LIT) &&
                        world.getBlockState(pos.add(0, 0, -2)).isIn(BlockTags.CANDLES) && world.getBlockState(pos.add(0, 0, -2)).get(AbstractCandleBlock.LIT) &&
                        world.getBlockState(pos.add(0, 0, 2)).isIn(BlockTags.CANDLES) && world.getBlockState(pos.add(0, 0, 2)).get(AbstractCandleBlock.LIT);

            }

        }
    }
}
