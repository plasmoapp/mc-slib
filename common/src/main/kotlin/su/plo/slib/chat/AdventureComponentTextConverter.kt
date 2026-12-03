package su.plo.slib.chat

import com.google.common.collect.Lists
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.event.ClickEvent
import net.kyori.adventure.text.event.HoverEvent
import net.kyori.adventure.text.format.NamedTextColor
import net.kyori.adventure.text.format.Style
import net.kyori.adventure.text.format.TextDecoration
import net.kyori.adventure.text.serializer.gson.GsonComponentSerializer
import net.kyori.adventure.text.serializer.json.JSONOptions
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer
import net.kyori.adventure.translation.GlobalTranslator
import net.kyori.adventure.translation.Translator
import su.plo.slib.api.chat.component.McTextComponent
import su.plo.slib.api.chat.component.McTranslatableText
import su.plo.slib.api.chat.converter.ServerTextConverter
import su.plo.slib.api.chat.style.McTextClickEvent
import su.plo.slib.api.chat.style.McTextHoverEvent
import su.plo.slib.api.chat.style.McTextStyle

class AdventureComponentTextConverter : ServerTextConverter<Component> {

    private val gsonComponentSerializer =
        GsonComponentSerializer.gson()
            .toBuilder()
            .editOptions { it.values(JSONOptions.compatibility()) }
            .build()

    override fun convertToJson(language: String, text: McTextComponent): String {
        val translatedComponent = convert(language, text)

        return convertToJson(translatedComponent)
    }

    override fun convert(language: String, text: McTextComponent): Component {
        val component = convert(text)

        return GlobalTranslator.render(component, Translator.parseLocale(language)!!)
    }

    override fun convertToJson(text: Component) =
        gsonComponentSerializer.serialize(text)

    override fun convertFromJson(json: String) =
        gsonComponentSerializer.deserialize(json)

    override fun convertToPlainText(text: Component): String =
        PlainTextComponentSerializer.plainText().serialize(text)

    override fun convert(text: McTextComponent): Component {
        var component =
            if (text is McTranslatableText) convertTranslatable(text)
            else Component.text(text.toString())

        // apply styles
        component = component.style(getStyles(text))

        // apply click event
        component = applyClickEvent(component, text.clickEvent)

        // apply hover event
        component = applyHoverEvent(component, text.hoverEvent)

        // add siblings
        text.siblings.forEach {
            component = component.append(convert(it))
        }

        return component
    }

    private fun convertTranslatable(text: McTranslatableText): Component {
        val args: MutableList<Component> = Lists.newArrayList()

        for (i in 0 until text.args.size) {
            val arg = text.args[i]
            if (arg is McTextComponent) {
                args.add(convert(arg))
            } else {
                args.add(Component.text(arg.toString()))
            }
        }

        return Component.translatable(text.key, args)
    }

    private fun applyClickEvent(
        component: Component,
        clickEvent: McTextClickEvent?
    ): Component {
        if (clickEvent == null) return component

        val adventure = when (clickEvent.action) {
            McTextClickEvent.Action.OPEN_URL -> ClickEvent.openUrl(clickEvent.value)
            McTextClickEvent.Action.OPEN_FILE -> ClickEvent.openFile(clickEvent.value)
            McTextClickEvent.Action.RUN_COMMAND -> ClickEvent.runCommand(clickEvent.value)
            McTextClickEvent.Action.SUGGEST_COMMAND -> ClickEvent.suggestCommand(clickEvent.value)
            McTextClickEvent.Action.CHANGE_PAGE -> ClickEvent.changePage(clickEvent.value)
            McTextClickEvent.Action.COPY_TO_CLIPBOARD -> ClickEvent.copyToClipboard(clickEvent.value)
        }

        return component.clickEvent(adventure)
    }

    private fun applyHoverEvent(
        component: Component,
        hoverEvent: McTextHoverEvent?
    ): Component {
        if (hoverEvent == null) return component

        // todo: waytoodank
        return if (hoverEvent.action === McTextHoverEvent.Action.SHOW_TEXT) {
            component.hoverEvent(HoverEvent.showText(convert(hoverEvent.value as McTextComponent)))
        } else component
    }

    private fun getStyles(text: McTextComponent): Style {
        val builder = Style.style()
        text.styles.forEach { convertStyle(builder, it) }
        return builder.build()
    }

    private fun convertStyle(builder: Style.Builder, style: McTextStyle): Style.Builder {
        if (style.type === McTextStyle.Type.COLOR) {
            builder.color(NamedTextColor.NAMES.value(style.name.lowercase()))
        } else if (style.type === McTextStyle.Type.DECORATION) {
            builder.decoration(style.toDecoration(), true)
        }
        return builder
    }

    private fun McTextStyle.toDecoration(): TextDecoration =
        when (this) {
            McTextStyle.OBFUSCATED -> TextDecoration.OBFUSCATED
            McTextStyle.BOLD -> TextDecoration.BOLD
            McTextStyle.STRIKETHROUGH -> TextDecoration.STRIKETHROUGH
            McTextStyle.UNDERLINE -> TextDecoration.UNDERLINED
            McTextStyle.ITALIC -> TextDecoration.ITALIC
            else -> throw IllegalArgumentException("$name is not a decoration")
        }
}
