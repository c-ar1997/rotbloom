package net.car.rotbloom.block.custom;

import com.mojang.serialization.MapCodec;
import net.car.rotbloom.block.custom.entity.ShaderTestEntity;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.Nullable;

public class ShaderTest extends BlockWithEntity {
    public static final MapCodec<ShaderTest> CODEC = createCodec(ShaderTest::new);
    public ShaderTest(Settings settings) {
        super(settings);
    }

    @Override
    protected MapCodec<? extends BlockWithEntity> getCodec() {
        return CODEC;
    }

    @Override
    public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new ShaderTestEntity(pos,state);
    }
}
