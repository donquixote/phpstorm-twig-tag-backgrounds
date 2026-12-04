package io.github.donquixote.twigtagbackgrounds;

import com.intellij.openapi.editor.colors.TextAttributesKey;

/**
 * Color keys, editable in Settings | Editor | Color Scheme | Twig Tag Backgrounds.
 * Defaults for the Default and Darcula schemes are in {@code colorSchemes/*.xml}.
 */
public final class TwigTagBackgroundsColors {

    /** Every {% ... %}. Pale background by default. */
    public static final TextAttributesKey STATEMENT =
            TextAttributesKey.createTextAttributesKey("TWIG_TAG_BACKGROUNDS_STATEMENT");

    /** Every {{ ... }}. No background by default. */
    public static final TextAttributesKey PRINT =
            TextAttributesKey.createTextAttributesKey("TWIG_TAG_BACKGROUNDS_PRINT");

    /** Every {# ... #}. No background by default. */
    public static final TextAttributesKey COMMENT =
            TextAttributesKey.createTextAttributesKey("TWIG_TAG_BACKGROUNDS_COMMENT");

    private TwigTagBackgroundsColors() {
    }
}
