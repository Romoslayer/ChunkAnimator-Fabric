package lumien.chunkanimator.compat;

import net.minecraft.client.multiplayer.ClientLevel;

/**
 * Minecraft 26.3: the height the animation treats as the horizon (sea level, or the bottom of a flat world).
 */
public final class LevelHorizon {

    private LevelHorizon() {
    }

    public static double height(final ClientLevel level) {
        return level.getLevelData().getHorizonHeight(level);
    }

}
