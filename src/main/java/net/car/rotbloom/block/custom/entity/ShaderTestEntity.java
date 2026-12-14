package net.car.rotbloom.block.custom.entity;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.util.math.BlockPos;

public class ShaderTestEntity extends BlockEntity {
    public ShaderTestEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.SHADER_TEST_ENTITY, pos, state);
    }
}
