package lumien.chunkanimator.compat;

import com.mojang.brigadier.suggestion.SuggestionProvider;
import net.minecraft.commands.suggestions.SuggestLiteralString;

import java.util.List;

/**
 * Minecraft 26.4: tab-completion for the {@code /chunkanimator} command's fixed values. 26.4 only accepts
 * its own suggestion types in command trees (NeoForge disconnects on login when merging a plain lambda
 * into the server's command tree), so this uses the built-in literal-string suggestion.
 */
public final class CommandSuggestions {

    private CommandSuggestions() {
    }

    public static <S> SuggestionProvider<S> of(final List<String> values) {
        return new SuggestLiteralString(values).toBrigadier();
    }

}
