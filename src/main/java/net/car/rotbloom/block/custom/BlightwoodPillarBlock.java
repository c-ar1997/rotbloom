package net.car.rotbloom.block.custom;

import net.car.rotbloom.block.ModBlocks;
import net.car.rotbloom.item.ModItems;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.PillarBlock;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.ItemActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import net.minecraft.world.WorldEvents;
import net.minecraft.world.event.GameEvent;

public class BlightwoodPillarBlock extends PillarBlock {
    public BlightwoodPillarBlock(Settings settings) {
        super(settings);
    }

    @Override
    protected ItemActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (stack.isIn(ItemTags.AXES)){
            if (!player.getOffHandStack().isOf(Items.SHIELD)){
                if (state.getBlock().equals(ModBlocks.BLIGHTWOOD)){
                    world.setBlockState(pos, ModBlocks.STRIPPED_BLIGHTWOOD.getDefaultState()
                                    .with(PillarBlock.AXIS, state.get(PillarBlock.AXIS)),
                            Block.NOTIFY_ALL_AND_REDRAW);
                    world.playSound(player, pos, SoundEvents.ITEM_AXE_STRIP, SoundCategory.BLOCKS, 1.0F, 1.0F);
                    world.emitGameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Emitter.of(player, ModBlocks.STRIPPED_BLIGHTWOOD.getDefaultState()));
                    if (player instanceof ServerPlayerEntity) {
                        Criteria.ITEM_USED_ON_BLOCK.trigger((ServerPlayerEntity)player, pos, stack);
                    }
                    for (int i = 0; i < 4; i++){
                        player.dropItem(ModItems.BLIGHTBARK);
                    }
                    stack.damage(1, player, LivingEntity.getSlotForHand(player.getActiveHand()));
                    return ItemActionResult.success(world.isClient);
                }
                if (state.getBlock().equals(ModBlocks.BLIGHTWOOD_LOG)){
                    world.playSound(player, pos, SoundEvents.ITEM_AXE_STRIP, SoundCategory.BLOCKS, 1.0F, 1.0F);
                    world.setBlockState(pos, ModBlocks.STRIPPED_BLIGHTWOOD_LOG.getDefaultState()
                            .with(PillarBlock.AXIS, state.get(PillarBlock.AXIS)),
                            Block.NOTIFY_ALL_AND_REDRAW);
                    world.emitGameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Emitter.of(player, ModBlocks.STRIPPED_BLIGHTWOOD_LOG.getDefaultState()));
                    if (player instanceof ServerPlayerEntity) {
                        Criteria.ITEM_USED_ON_BLOCK.trigger((ServerPlayerEntity)player, pos, stack);
                    }
                    for (int i = 0; i < 4; i++){
                        player.dropItem(ModItems.BLIGHTBARK);
                    }
                    stack.damage(1, player, LivingEntity.getSlotForHand(player.getActiveHand()));
                    return ItemActionResult.success(world.isClient);
                }
            }
        }
        return super.onUseWithItem(stack, state, world, pos, player, hand, hit);
    }
}
