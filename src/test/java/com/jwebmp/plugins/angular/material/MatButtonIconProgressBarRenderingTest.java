package com.jwebmp.plugins.angular.material;

import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class MatButtonIconProgressBarRenderingTest {

    private static String norm(String markup) {
        return markup.replace("\r", "").replaceAll("\\s*\n\\s*", "");
    }

    @Test
    void aDefaultButtonIsAMaterialTextButtonAndSwitchesVariantsExclusively() {
        MatButton<?> button = new MatButton<>();
        assertEquals("<button mat-button></button>", norm(button.toString(true)));

        MatButton<?> returned = button.setRaised();
        assertSame(button, returned);
        String raised = norm(button.toString(true));
        assertEquals("<button mat-raised-button></button>", raised);
        assertFalse(raised.contains("mat-button"), "the previous variant attribute is removed");
    }

    @Test
    void everyVariantRendersItsOwnMaterialAttribute() {
        assertEquals("<button mat-flat-button></button>", norm(new MatButton<>().setFlat().toString(true)));
        assertEquals("<button mat-stroked-button></button>", norm(new MatButton<>().setStroked().toString(true)));
        assertEquals("<button mat-icon-button></button>", norm(new MatButton<>().setIcon().toString(true)));
        assertEquals("<button mat-fab></button>", norm(new MatButton<>().setFab().toString(true)));
        assertEquals("<button mat-mini-fab></button>", norm(new MatButton<>().setMiniFab().toString(true)));
    }

    @Test
    void aLinkButtonBecomesAnAnchorAndOnlyKeepsTheAttributesThatWereGiven() {
        assertEquals(
                "<a href=\"/home\" mat-button target=\"_blank\"></a>",
                norm(new MatButton<>().setAsLink("/home", "_blank").toString(true)));

        String withoutTarget = norm(new MatButton<>().setAsLink("/home", null).toString(true));
        assertEquals("<a href=\"/home\" mat-button></a>", withoutTarget);
        assertFalse(norm(new MatButton<>().setAsLink("", "").toString(true)).contains("href"));
    }

    @Test
    void anIconCanBeAddedToAButtonAndRendersItsLigatureName() {
        assertEquals(
                "<button mat-raised-button><mat-icon>home</mat-icon></button>",
                norm(new MatButton<>().setRaised().addIcon("home").toString(true)));
    }

    @Test
    void theIconRendersItsNameAsTheMaterialLigatureText() {
        MatIcon<?> icon = new MatIcon<>().setIcon("delete");
        assertEquals("delete", icon.getIcon());
        assertEquals("<mat-icon>delete</mat-icon>", norm(icon.toString(true)));
        assertEquals("<mat-icon></mat-icon>", norm(new MatIcon<>().toString(true)), "no icon set renders an empty icon");
    }

    @Test
    void buttonAndIconContributeTheirMaterialModuleImports() {
        for (Class<?> type : new Class<?>[]{MatButton.class, MatIcon.class, MatProgressBar.class}) {
            String module = type.getSimpleName() + "Module";
            assertTrue(Arrays.stream(type.getAnnotationsByType(NgImportModule.class)).anyMatch(a -> a.value().equals(module)),
                    type + " imports " + module);
            assertTrue(Arrays.stream(type.getAnnotationsByType(NgImportReference.class))
                            .anyMatch(a -> a.value().equals(module) && a.reference().startsWith("@angular/material/")),
                    type + " references " + module);
        }
    }

    @Test
    void aProgressBarRendersOnlyTheValuesThatAreSet() {
        assertEquals("<mat-progress-bar></mat-progress-bar>", norm(new MatProgressBar<>().toString(true)));
    }

    @Test
    void progressBarBindsValueBufferValueAndModeAndSetsTheColourAsAPlainAttribute() {
        MatProgressBar<?> bar = new MatProgressBar<>();
        assertSame(bar, bar.setMode("buffer").setValue("progress").setBufferValue("buffered").setColor("accent"));

        assertEquals(
                "<mat-progress-bar [bufferValue]=\"buffered\" [mode]=\"'buffer'\" [value]=\"progress\" color=\"accent\"></mat-progress-bar>",
                norm(bar.toString(true)));
    }

    @Test
    void theModeIsAlwaysAStringLiteralBindingNotAVariableReference() {
        String markup = norm(new MatProgressBar<>().setMode("indeterminate").toString(true));

        assertTrue(markup.contains("[mode]=\"'indeterminate'\""), markup);
    }

    @Test
    void aValueThatMerelyDiffersFromTheLiteralWordValueIsStillRendered() {
        // regression: the bar used to emit [value]/[bufferValue]/[color] only when the text was literally "value" etc.
        String markup = norm(new MatProgressBar<>().setValue("45").toString(true));

        assertTrue(markup.contains("[value]=\"45\""), markup);
    }

    @Test
    void theColouredBarsAreProgressBarsWithTheirStyleClass() {
        assertEquals("<mat-progress-bar class=\"error-progress-bar\"></mat-progress-bar>", norm(new MatProgressBarError().toString(true)));
        assertEquals("<mat-progress-bar class=\"primary-progress-bar\"></mat-progress-bar>", norm(new MatProgressBarPrimary().toString(true)));
        assertTrue(norm(new MatProgressBarSecondary().toString(true)).contains("secondary-progress-bar"));
        assertTrue(norm(new MatProgressBarTertiary().toString(true)).contains("tertiary-progress-bar"));
        // the subclasses keep the fluent self type
        MatProgressBarError error = new MatProgressBarError().setValue("10");
        assertEquals("10", error.getValue());
    }
}
