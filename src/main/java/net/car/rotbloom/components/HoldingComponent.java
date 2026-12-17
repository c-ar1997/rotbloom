package net.car.rotbloom.components;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import org.ladysnake.cca.api.v3.component.sync.AutoSyncedComponent;

public class HoldingComponent implements AutoSyncedComponent, HoldingComponentInterface {
    boolean holding = false;
    @Override
    public void setHolding(boolean bl) {
        this.holding = bl;
    }

    @Override
    public boolean getHolding() {
        return this.holding;
    }

    @Override
    public void sync() {
        ModCCA.HOLDING_KEY.sync(this.holding);
    }

    @Override
    public void readFromNbt(NbtCompound tag, RegistryWrapper.WrapperLookup registryLookup) {
        this.holding = tag.getBoolean("holding");
    }

    @Override
    public void writeToNbt(NbtCompound tag, RegistryWrapper.WrapperLookup registryLookup) {
        tag.putBoolean("holding", this.holding);
    }
}
