package com.jwebmp.plugins.angular.material.select;

import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MatSelectRenderingTest {
    @Test
    void rendersTheMaterialSelectInputsAndBinding() {
        var select = new MatSelect<>("warehouse");
        assertSame(select, select.setPlaceHolder("Choose warehouse").setRequired(true).bind("warehouse"));
        var option = new MatOption("North");
        option.setValue("'north'");
        select.add(option);

        String markup = select.toString(true);
        assertTrue(markup.contains("<mat-select"));
        assertTrue(markup.contains("placeholder=\"Choose warehouse\""), markup);
        assertFalse(markup.contains("placeHolder="), markup);
        assertTrue(markup.contains("name=\"warehouse\""), markup);
        assertTrue(markup.contains("required=\"true\""), markup);
        assertTrue(markup.contains("[(value)]=\"warehouse\""), markup);
        assertTrue(markup.contains("<mat-option [value]=\"'north'\">North</mat-option>"), markup);
        assertEquals(markup, select.toString(true));
    }

    @Test
    void leavesUnconfiguredInputsUnsetAndSuppliesTheModuleImport() {
        String markup = new MatSelect<>().toString(true);
        assertFalse(markup.contains("placeholder="), markup);
        assertFalse(markup.contains("name="), markup);
        assertFalse(markup.contains("required="), markup);
        assertTrue(Arrays.stream(MatSelect.class.getAnnotationsByType(NgImportReference.class))
                .anyMatch(annotation -> "MatSelectModule".equals(annotation.value())
                        && "@angular/material/select".equals(annotation.reference())));
        assertTrue(Arrays.stream(MatSelect.class.getAnnotationsByType(NgImportModule.class))
                .anyMatch(annotation -> "MatSelectModule".equals(annotation.value())));
    }
}
