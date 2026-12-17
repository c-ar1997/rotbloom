package net.car.rotbloom.components;

import net.minecraft.util.math.BlockPos;
import org.ladysnake.cca.api.v3.component.Component;

public interface LastPosComponentInterface extends Component {
    void setPos(BlockPos pos);
    BlockPos getPos();
    void sync();
}
