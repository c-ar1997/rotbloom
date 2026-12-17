package net.car.rotbloom.item.custom;

import net.car.rotbloom.components.ModCCA;
import net.car.rotbloom.components.ModComponents;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.stat.Stats;
import net.minecraft.text.Text;
import net.minecraft.util.UseAction;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class MarshmallowStickItem extends Item {
    public MarshmallowStickItem(Settings settings) {
        super(settings);
    }

    @Override
    public boolean canMine(BlockState state, World world, BlockPos pos, PlayerEntity miner) {
        return false;
    }

    @Override
    public void inventoryTick(ItemStack stack, World world, Entity entity, int slot, boolean selected) {
        if (entity instanceof PlayerEntity plr){
            boolean main = plr.getMainHandStack().getItem() == this;
            boolean off = plr.getOffHandStack().getItem() == this;
            if (!main && !off) return;
            HitResult ray = plr.raycast(plr.getBlockInteractionRange(), MinecraftClient.getInstance().getRenderTime(),false);
            if (ModCCA.HOLDING_KEY.get(plr).getHolding()){
                if (ray.getType().equals(HitResult.Type.BLOCK)){
                    if (world.getBlockState(((BlockHitResult) ray).getBlockPos()).isIn(BlockTags.CAMPFIRES)){
                        if (stack.get(ModComponents.COOK_TICKS).intValue() < 152) {
                            stack.set(ModComponents.COOK_TICKS,stack.get(ModComponents.COOK_TICKS).intValue() + 1);
                        }
                    }
                }
            }
        }
    }

    @Override
    public String getTranslationKey(ItemStack stack) {
        return "item.rotbloom.marshmallow_stick." + CookState.getCookState(stack.get(ModComponents.COOK_TICKS).intValue()).name;
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        tooltip.add(Text.translatable("item.rotbloom.marshmallow_stick.tooltip." + CookState.getCookState(stack.get(ModComponents.COOK_TICKS).intValue()).name));
        super.appendTooltip(stack, context, tooltip, type);
    }

    @Override
    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
        var itemStack = new AtomicReference<>(stack);
            if (user instanceof ServerPlayerEntity plr){
                if (CookState.getCookState(stack.get(ModComponents.COOK_TICKS).intValue()) == CookState.RAW){
                    plr.getHungerManager().add(1,0.25f);
                } else if (CookState.getCookState(stack.get(ModComponents.COOK_TICKS).intValue()) == CookState.TOASTED) {
                    plr.getHungerManager().add(2,1f);
                } else if (CookState.getCookState(stack.get(ModComponents.COOK_TICKS).intValue()) == CookState.COOKED) {
                    plr.getHungerManager().add(6,5f);
                } else if (CookState.getCookState(stack.get(ModComponents.COOK_TICKS).intValue()) == CookState.PERFECT) {
                    plr.getHungerManager().add(10,10f);
                }
                plr.incrementStat(Stats.USED.getOrCreateStat(stack.getItem()));
                Criteria.CONSUME_ITEM.trigger(plr,stack);

            }
            if (CookState.getCookState(stack.get(ModComponents.COOK_TICKS).intValue()) == CookState.BURNT) {
                user.setStatusEffect(new StatusEffectInstance(StatusEffects.WITHER,20,0),user);
            }
            if (user instanceof PlayerEntity != user.isInCreativeMode()){
                user.setStackInHand(user.getActiveHand(),new ItemStack(Items.STICK));
            }
            user.emitGameEvent(GameEvent.EAT);
        return itemStack.get();
    }

    @Override
    public UseAction getUseAction(ItemStack stack) {
        return UseAction.EAT;
    }

    public enum CookState {
        RAW(0,"raw"),
        TOASTED(50, "toasted"),
        COOKED(100, "cooked"),
        PERFECT(150, "perfect"),
        BURNT(151, "burnt");

        public final int cookTicks;
        public final String name;

        CookState(int cookTicks, String name){
            this.cookTicks = cookTicks;
            this.name = name;
        }

        public static CookState getCookState(int roastTicks){
            if (roastTicks <= TOASTED.cookTicks) {
                return RAW;
            } else if (roastTicks <= COOKED.cookTicks) {
                return TOASTED;
            } else if (roastTicks <= PERFECT.cookTicks) {
                return COOKED;
            } else if (roastTicks <= BURNT.cookTicks) {
                return PERFECT;
            } else {
                return BURNT;
            }
        }
    }
}
