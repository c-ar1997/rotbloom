package net.car.rotbloom.components;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.math.BlockPos;
import org.ladysnake.cca.api.v3.component.sync.AutoSyncedComponent;

import java.util.Arrays;

public class LastPosComponent implements LastPosComponentInterface, AutoSyncedComponent {
    int[] pos = {0,0,0};

    @Override
    public void setPos(BlockPos pos) {
        this.pos = new int[]{pos.getX(), pos.getY(), pos.getZ()};
    }

    @Override
    public BlockPos getPos() {
        return new BlockPos(this.pos[0],this.pos[1],this.pos[2]);
    }

    @Override
    public void sync() {
        ModCCA.LAST_POS_KEY.sync(this.pos);
    }

    @Override
    public void readFromNbt(NbtCompound tag, RegistryWrapper.WrapperLookup registryLookup) {
        this.pos = tag.getIntArray("last_pos");
    }

    @Override
    public void writeToNbt(NbtCompound tag, RegistryWrapper.WrapperLookup registryLookup) {
        tag.putIntArray("last_pos",this.pos);
    }
}
