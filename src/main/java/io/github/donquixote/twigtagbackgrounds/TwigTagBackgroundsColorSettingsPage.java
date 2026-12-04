package io.github.donquixote.twigtagbackgrounds;

import com.intellij.openapi.editor.colors.TextAttributesKey;
import com.intellij.openapi.fileTypes.PlainSyntaxHighlighter;
import com.intellij.openapi.fileTypes.SyntaxHighlighter;
import com.intellij.openapi.options.colors.AttributesDescriptor;
import com.intellij.openapi.options.colors.ColorDescriptor;
import com.intellij.openapi.options.colors.ColorSettingsPage;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.Icon;
import java.util.Map;

/** Settings | Editor | Color Scheme | Twig Tag Backgrounds. */
public final class TwigTagBackgroundsColorSettingsPage implements ColorSettingsPage {

    @Override
    public @Nullable Icon getIcon() {
        return null;
    }

    @Override
    public @NotNull SyntaxHighlighter getHighlighter() {
        return new PlainSyntaxHighlighter();
    }

    @Override
    public @NotNull String getDemoText() {
        return """
                <comment>{# Greeting #}</comment>
                <ul>
                <stmt>{% for user in users %}</stmt>
                  <li>
                  <stmt>{% if user.active %}</stmt>
                    Hello <print>{{ user.name }}</print>!
                  <stmt>{% else %}</stmt>
                    <stmt>{% include 'login.html.twig' %}</stmt>
                  <stmt>{% endif %}</stmt>
                  </li>
                <stmt>{% endfor %}</stmt>
                </ul>
                """;
    }

    @Override
    public @Nullable Map<String, TextAttributesKey> getAdditionalHighlightingTagToDescriptorMap() {
        return Map.of(
                "stmt", TwigTagBackgroundsColors.STATEMENT,
                "print", TwigTagBackgroundsColors.PRINT,
                "comment", TwigTagBackgroundsColors.COMMENT);
    }

    @Override
    public AttributesDescriptor @NotNull [] getAttributeDescriptors() {
        return new AttributesDescriptor[]{
                new AttributesDescriptor("{% %} statements", TwigTagBackgroundsColors.STATEMENT),
                new AttributesDescriptor("{{ }} prints", TwigTagBackgroundsColors.PRINT),
                new AttributesDescriptor("{# #} comments", TwigTagBackgroundsColors.COMMENT),
        };
    }

    @Override
    public ColorDescriptor @NotNull [] getColorDescriptors() {
        return ColorDescriptor.EMPTY_ARRAY;
    }

    @Override
    public @NotNull String getDisplayName() {
        return "Twig Tag Backgrounds";
    }
}
