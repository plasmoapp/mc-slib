package su.plo.slib.command.brigadier

import com.mojang.brigadier.suggestion.IntegerSuggestion
import com.mojang.brigadier.suggestion.Suggestion
import com.mojang.brigadier.suggestion.Suggestions
import su.plo.slib.api.command.brigadier.McBrigadierSource
import su.plo.slib.api.command.brigadier.McTextMessage
import su.plo.slib.chat.MessageTextConverter
import java.util.concurrent.CompletableFuture

fun CompletableFuture<Suggestions>.localizedFor(source: McBrigadierSource): CompletableFuture<Suggestions> =
    thenApply { it.localizedFor(source) }

private fun Suggestions.localizedFor(source: McBrigadierSource): Suggestions {
    if (list.none { it.tooltip is McTextMessage }) return this
    val converter = MessageTextConverter.converterOrNull() ?: return this
    val language = source.source.language

    return Suggestions(range, list.map { it.localizedWith(converter, language) })
}

private fun Suggestion.localizedWith(converter: MessageTextConverter, language: String): Suggestion {
    val message = tooltip as? McTextMessage ?: return this
    val tooltip = converter.convert(language, message.component)

    return if (this is IntegerSuggestion) {
        IntegerSuggestion(range, value, tooltip)
    } else {
        Suggestion(range, text, tooltip)
    }
}
