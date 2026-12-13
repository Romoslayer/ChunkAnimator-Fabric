package lumien.chunkanimator.compat;

import lumien.chunkanimator.mixin.common.ClientLevelDataAccessor;
import net.minecraft.client.multiplayer.ClientLevel;

/**
 * Minecraft 26.4: the height the animation treats as the horizon (sea level, or the bottom of a flat world).
 * 26.4 removed {@code ClientLevelData.getHorizonHeight}, so this repeats what it did.
 */
public final class LevelHorizon {

    private LevelHorizon() {
    }

    public static double height(final ClientLevel level) {
        return ((ClientLevelDataAccessor) level.getLevelData()).chunkanimator$isFlat() ? level.getMinY() : 63.0;
    }

}
