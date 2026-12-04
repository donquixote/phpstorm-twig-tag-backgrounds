package io.github.donquixote.twigtagbackgrounds;

import com.intellij.codeInsight.daemon.impl.HighlightInfoType;
import com.intellij.lang.ASTNode;
import com.intellij.lang.annotation.AnnotationHolder;
import com.intellij.lang.annotation.Annotator;
import com.intellij.openapi.editor.colors.TextAttributesKey;
import com.intellij.openapi.project.DumbAware;
import com.intellij.psi.PsiElement;
import com.intellij.psi.tree.IElementType;
import com.jetbrains.twig.TwigTokenTypes;
import com.jetbrains.twig.elements.TwigElementTypes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Gives every {% %}, {{ }} and {# #} of a Twig file the background from the color scheme.
 * <p>
 * Registered for the Twig language, so it sees the Twig PSI tree of a template (not the HTML one).
 * <p>
 * Layer: the daemon picks a highlighter's layer from the annotation's severity ({@code UpdateHighlightersUtil.getLayer}).
 * {@link HighlightInfoType#HIGHLIGHTED_REFERENCE_SEVERITY} gives 1999: above {@code HighlighterLayer.SYNTAX} (1000),
 * so a background from the Twig / template color settings does not hide ours, and below {@code CARET_ROW} (2000), so
 * the caret line color still shows on tags. {@code INFORMATION} would give {@code ADDITIONAL_SYNTAX} (3000), which
 * would cover the caret line.
 */
public final class TwigTagBackgroundsAnnotator implements Annotator, DumbAware {

    @Override
    public void annotate(@NotNull PsiElement element, @NotNull AnnotationHolder holder) {
        TextAttributesKey key = keyFor(element);
        if (key != null && element.getTextLength() > 0) {
            holder.newSilentAnnotation(HighlightInfoType.HIGHLIGHTED_REFERENCE_SEVERITY)
                    .range(element)
                    .textAttributes(key)
                    .create();
        }
    }

    private static @Nullable TextAttributesKey keyFor(@NotNull PsiElement element) {
        ASTNode node = element.getNode();
        if (node == null) {
            return null;
        }
        IElementType type = node.getElementType();
        if (type == TwigElementTypes.PRINT_BLOCK) {
            return TwigTagBackgroundsColors.PRINT;
        }
        if (type == TwigElementTypes.COMMENT_BLOCK) {
            return TwigTagBackgroundsColors.COMMENT;
        }
        // A tag is a composite element whose first token is "{%" (block statements like IF_STATEMENT start with
        // their opening tag element instead, so they don't match).
        ASTNode first = node.getFirstChildNode();
        if (first != null && first.getElementType() == TwigTokenTypes.STATEMENT_BLOCK_START) {
            return TwigTagBackgroundsColors.STATEMENT;
        }
        return null;
    }
}
