package com.jwebmp.plugins.angular.material.select;

import com.jwebmp.plugins.angular.material.autocomplete.MatAutoComplete;
import com.jwebmp.plugins.angular.material.chips.MatChipGrid;
import com.jwebmp.plugins.angular.material.chips.MatChipRow;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MatSelectOptionsTest {

    private static String norm(String markup) {
        return markup.replace("\r", "").replaceAll("\\s*\n\\s*", "").replaceAll(" id=\"[^\"]*\"", "");
    }

    @Test
    void everySelectOptionIsRenderedWithItsStringifiedBooleanOrText() {
        MatSelect<?> select = new MatSelect<>("size");
        assertSame(select, select.setDisableOptionCentering(true).setDisableRipple(false).setDisabled(true)
                .setHideSingleSelectionIndicator(true).setMultiple(true).setPanelWidth("auto").setFocused(false)
                .setPlaceHolder("Pick").setRequired(true));

        assertEquals(
                "<mat-select disableOptionCentering=\"true\" disableRipple=\"false\" disabled=\"true\" focused=\"false\""
                        + " hideSingleSelectionIndicator=\"true\" multiple=\"true\" name=\"size\" panelWidth=\"auto\" placeholder=\"Pick\""
                        + " required=\"true\"></mat-select>",
                norm(select.toString(true)));
    }

    @Test
    void bindingUsesTwoWayValueBindingAndTheOptionsKeepTheirOrder() {
        MatSelect<?> select = new MatSelect<>();
        select.bind("chosen");
        select.add(new MatOption("Small").setValue("'s'"));
        select.add(new MatOption("Large").setValue("'l'"));

        String markup = norm(select.toString(true));

        assertTrue(markup.startsWith("<mat-select [(value)]=\"chosen\">"), markup);
        assertTrue(markup.indexOf("Small") < markup.indexOf("Large"), markup);
    }

    @Test
    void anOptionWithoutAValueRendersNoValueBinding() {
        assertEquals("<mat-option>Plain</mat-option>", norm(new MatOption("Plain").toString(true)));
        assertEquals("<mat-option [value]=\"1\">One</mat-option>", norm(new MatOption("One").setValue("1").toString(true)));
        assertFalse(norm(new MatOption("Empty").setValue("").toString(true)).contains("[value]"));
    }

    @Test
    void anOptionRepeaterRendersTheNgForOfItsTemplateOption() {
        MatOptionNgFor<?> repeater = new MatOptionNgFor<>();
        repeater.setVariableName("size").setList("sizes");
        repeater.add(new MatOption().setValue("size"));

        String markup = norm(repeater.toString(true));

        assertTrue(markup.contains("@for"), markup);
        assertTrue(markup.contains("size of sizes"), markup);
        assertTrue(markup.contains("<mat-option [value]=\"size\"></mat-option>"), markup);
    }

    @Test
    void anAutocompleteWithoutADataProviderStillRendersInsteadOfFailing() {
        // regression: init() dereferenced the data provider before checking whether there was one
        String markup = assertDoesNotThrow(() -> norm(new MatAutoComplete("people").toString(true)));

        assertEquals("<mat-autocomplete #people name=\"people\"></mat-autocomplete>", markup);
    }

    @Test
    void anUnnamedAutocompleteDoesNotRenderAHashNullReference() {
        String markup = norm(new MatAutoComplete().toString(true));

        assertFalse(markup.contains("#null"), markup);
        assertFalse(markup.contains("@for"), "no options are generated without a data provider: " + markup);
        assertTrue(markup.startsWith("<mat-autocomplete"), markup);
    }

    @Test
    void theChipGridRepeatsTheChipRowTemplateOverTheSelectedSignal() {
        MatChipGrid grid = new MatChipGrid();
        grid.setVariableName("person");

        String markup = norm(grid.toString(true));

        assertTrue(markup.startsWith("<mat-chip-grid #matChipGrid"), markup);
        assertTrue(markup.contains("person of selected()"), markup);
        assertTrue(markup.contains("<mat-chip-row></mat-chip-row>"), markup);
        assertSame(grid, grid.setRowTemplate(new MatChipRow()));
    }
}
