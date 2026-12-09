package com.jwebmp.plugins.angular.material.accordion;

import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class MatAccordionRenderingTest {

    private static String norm(String markup) {
        return markup.replace("\r", "").replaceAll("\\s*\n\\s*", "");
    }

    private static MatAccordionPanel panel(String title, String body) {
        MatAccordionPanel panel = new MatAccordionPanel();
        MatAccordionHeader header = new MatAccordionHeader();
        header.add(new MatAccordionHeaderTitle().setText(title));
        panel.add(header);
        panel.add(new MatAccordionContent().setText(body));
        return panel;
    }

    @Test
    void anAccordionNestsPanelsWithHeaderTitleAndContent() {
        MatAccordion accordion = new MatAccordion();
        accordion.add(panel("Shipping", "Ships in 2 days"));

        assertEquals(
                "<mat-accordion><mat-expansion-panel><mat-expansion-panel-header><mat-panel-title>Shipping</mat-panel-title>"
                        + "</mat-expansion-panel-header><div>Ships in 2 days</div></mat-expansion-panel></mat-accordion>",
                norm(accordion.toString(true)));
    }

    @Test
    void accordionOptionsAreRenderedAsAttributesAndTheEnumsUseTheirAngularNames() {
        MatAccordion accordion = new MatAccordion();
        assertSame(accordion, accordion.setMulti(true).setHideToggle(false)
                .setDisplayMode(MatAccordionDisplayMode.$default).setTogglePosition(MatAccordionTogglePosition.before));

        assertEquals(
                "<mat-accordion displayMode=\"default\" hideToggle=\"false\" multi=\"true\" togglePosition=\"before\"></mat-accordion>",
                norm(accordion.toString(true)));
        assertEquals("<mat-accordion displayMode=\"flat\"></mat-accordion>",
                norm(new MatAccordion().setDisplayMode(MatAccordionDisplayMode.flat).toString(true)));
    }

    @Test
    void anUnconfiguredAccordionRendersNoOptionAttributes() {
        assertEquals("<mat-accordion></mat-accordion>", norm(new MatAccordion().toString(true)));
    }

    @Test
    void aPanelRendersItsBooleanDirectivesOnlyWhenTheyAreTrue() {
        MatAccordionPanel on = new MatAccordionPanel();
        on.setDisabled(true).setExpanded(true).setHideToggle(true).setTogglePosition(MatAccordionTogglePosition.after);
        assertEquals("<mat-expansion-panel disabled expanded hideToggle togglePosition=\"after\"></mat-expansion-panel>",
                norm(on.toString(true)));
    }

    @Test
    void aPanelSetToFalseDoesNotRenderTheBareAttributeThatAngularReadsAsTrue() {
        // regression: false used to render the attribute anyway, which Angular treats as true
        MatAccordionPanel off = new MatAccordionPanel();
        off.setDisabled(false).setExpanded(false).setHideToggle(false);

        assertEquals("<mat-expansion-panel></mat-expansion-panel>", norm(off.toString(true)));
    }

    @Test
    void theExpansionStateExpandsThePanelUnlessTheBooleanSaysOtherwise() {
        assertEquals("<mat-expansion-panel expanded></mat-expansion-panel>",
                norm(new MatAccordionPanel().setExpansionState(MatAccordionExpansionState.expanded).toString(true)));
        assertEquals("<mat-expansion-panel></mat-expansion-panel>",
                norm(new MatAccordionPanel().setExpansionState(MatAccordionExpansionState.collapsed).toString(true)));
        assertEquals("<mat-expansion-panel></mat-expansion-panel>",
                norm(new MatAccordionPanel().setExpansionState(MatAccordionExpansionState.expanded).setExpanded(false).toString(true)));
    }

    @Test
    void anActionRowAndDescriptionRenderTheirMaterialTags() {
        MatAccordionPanel panel = panel("t", "b");
        panel.add(new MatAccordionActionRow().setText("Save"));
        MatAccordionHeader header = new MatAccordionHeader();
        header.add(new MatAccordionHeaderDescription().setText("details"));

        assertTrue(norm(panel.toString(true)).endsWith("<mat-action-row>Save</mat-action-row></mat-expansion-panel>"));
        assertEquals("<mat-expansion-panel-header><mat-panel-description>details</mat-panel-description></mat-expansion-panel-header>",
                norm(header.toString(true)));
    }

    @Test
    void enumsRenderTheNameWithoutTheJavaKeywordEscape() {
        assertEquals("default", MatAccordionDisplayMode.$default.toString());
        assertEquals("flat", MatAccordionDisplayMode.flat.toString());
        assertEquals("before", MatAccordionTogglePosition.before.toString());
        assertEquals("collapsed", MatAccordionExpansionState.collapsed.toString());
    }

    @Test
    void theAccordionAndPanelContributeTheExpansionModule() {
        for (Class<?> type : new Class<?>[]{MatAccordion.class, MatAccordionPanel.class}) {
            assertTrue(Arrays.stream(type.getAnnotationsByType(NgImportModule.class))
                    .anyMatch(a -> a.value().equals("MatExpansionModule")), type.getSimpleName());
        }
    }
}
