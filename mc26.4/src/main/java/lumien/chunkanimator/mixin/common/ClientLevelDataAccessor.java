package lumien.chunkanimator.mixin.common;

import net.minecraft.client.multiplayer.ClientLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * Minecraft 26.4: whether the client's world is a superflat one, for {@link lumien.chunkanimator.compat.LevelHorizon}.
 */
@Mixin(ClientLevel.ClientLevelData.class)
public interface ClientLevelDataAccessor {

    @Accessor("isFlat")
    boolean chunkanimator$isFlat();

}
