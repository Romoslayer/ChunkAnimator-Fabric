package lumien.chunkanimator.compat;

import com.mojang.brigadier.suggestion.SuggestionProvider;

import java.util.List;
import java.util.Locale;

/**
 * Minecraft 26.2: tab-completion for the {@code /chunkanimator} command's fixed values.
 */
public final class CommandSuggestions {

    private CommandSuggestions() {
    }

    public static <S> SuggestionProvider<S> of(final List<String> values) {
        return (context, builder) -> {
            final String remaining = builder.getRemaining().toUpperCase(Locale.ROOT);
            values.stream().filter(value -> value.startsWith(remaining)).forEach(builder::suggest);
            return builder.buildFuture();
        };
    }

}
