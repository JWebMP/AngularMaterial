package com.jwebmp.plugins.angular.material.forms;

import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.plugins.angular.material.MatIcon;
import com.jwebmp.plugins.angular.material.checkbox.MatCheckbox;
import com.jwebmp.plugins.angular.material.checkbox.MatCheckboxLabelPosition;
import com.jwebmp.plugins.angular.material.formfield.MatFormField;
import com.jwebmp.plugins.angular.material.formfield.MatHint;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.*;

class MatFormFieldRenderingTest {

    private static String norm(String markup) {
        // component ids are generated and differ per instance
        return markup.replace("\r", "").replaceAll("\\s*\n\\s*", "").replaceAll(" id=\"[^\"]*\"", "");
    }

    @Test
    void aFormFieldWrapsLabelInputAndHintInThatOrderWithTheFillAppearance() {
        MatFormField<?> field = new MatFormField<>();
        field.setLabel("Email").setInput(new MatInput<>()).setHint("We never share it");

        assertEquals(
                "<mat-form-field appearance=\"fill\"><mat-label>Email</mat-label><input matInput/>"
                        + "<mat-hint>We never share it</mat-hint></mat-form-field>",
                norm(field.toString(true)));
    }

    @Test
    void theOutlineFlagSwitchesTheAppearance() {
        MatFormField<?> field = new MatFormField<>();

        assertTrue(norm(field.setOutline(true).toString(true)).startsWith("<mat-form-field appearance=\"outline\">"));
        assertTrue(norm(new MatFormField<>().setOutline(false).toString(true)).startsWith("<mat-form-field appearance=\"fill\">"));
    }

    @Test
    void suffixesAreMarkedWithMatSuffixAndPlacedAfterTheInputButBeforeTheHint() {
        MatFormField<?> field = new MatFormField<>();
        field.setInput(new MatInput<>()).setHint(new MatHint().setText("hint")).addSuffix(new MatIcon<>().setIcon("search"));

        String markup = norm(field.toString(true));

        assertTrue(markup.contains("<mat-icon matSuffix>search</mat-icon>"), markup);
        assertTrue(markup.indexOf("<input") < markup.indexOf("<mat-icon"), markup);
        assertTrue(markup.indexOf("<mat-icon") < markup.indexOf("<mat-hint>"), markup);
    }

    @Test
    void aLabelObjectCanReplaceTheTextLabel() {
        MatFormField<?> field = new MatFormField<>();
        field.setLabel("first").setLabel(new MatLabel("second"));

        String markup = norm(field.toString(true));

        assertTrue(markup.contains("<mat-label>second</mat-label>"), markup);
        assertFalse(markup.contains("first"), markup);
    }

    @Test
    void settersReturnTheFormFieldForChainingAndTheGettersExposeWhatWasSet() {
        MatFormField<?> field = new MatFormField<>();
        MatInput<?> input = new MatInput<>();

        assertSame(field, field.setInput(input));
        assertSame(field, field.setSuffixes(List.of()));
        assertSame(input, field.getInput());
        assertNull(field.getLabel());
        assertNull(field.getHint());
        assertFalse(field.isOutline());
    }

    @Test
    void aFormFieldWithNothingInsideStillRendersTheFieldShell() {
        assertEquals("<mat-form-field appearance=\"fill\"></mat-form-field>", norm(new MatFormField<>().toString(true)));
    }

    @Test
    void theFormFieldContributesTheModulesTheTemplateNeeds() {
        List<String> modules = Arrays.stream(MatFormField.class.getAnnotationsByType(NgImportModule.class))
                .map(NgImportModule::value)
                .toList();

        assertTrue(modules.containsAll(List.of("MatFormField", "MatLabel", "MatInput", "FormsModule")), modules.toString());
    }

    @Test
    void aMatInputIsAnInputWithTheMatInputDirective() {
        assertEquals("<input matInput/>", norm(new MatInput<>().toString(true)));
    }

    @Test
    void aNativeControlReplacesTheMatInputDirectiveInsteadOfAddingToIt() {
        // regression: the removal used the wrong attribute name so both directives were rendered
        String markup = norm(new MatInputNative().toString(true));

        assertEquals("<input matNativeControl/>", markup);
        assertFalse(markup.contains("matInput"), markup);
    }

    @Test
    void aLabelRendersItsText() {
        assertEquals("<mat-label>Name</mat-label>", norm(new MatLabel("Name").toString(true)));
        assertEquals("<mat-label></mat-label>", norm(new MatLabel().toString(true)));
    }

    @Test
    void aCheckboxRendersEveryConfiguredOptionAsAnAttribute() {
        MatCheckbox<?> checkbox = new MatCheckbox<>();
        assertSame(checkbox, checkbox.setChecked(true).setColor("primary").setDisableRipple(true).setIndeterminate(false)
                .setLabelPosition(MatCheckboxLabelPosition.Before).setName("agree").setRequired(true).setValue("yes"));

        assertEquals(
                "<mat-checkbox checked=\"true\" color=\"primary\" disableRipple=\"true\" indeterminate=\"false\" labelPosition=\"before\""
                        + " name=\"agree\" required=\"true\" value=\"yes\"></mat-checkbox>",
                norm(checkbox.toString(true)));
    }

    @Test
    void aCheckboxBindsItsCheckedStateToTheModelVariable() {
        MatCheckbox<?> checkbox = new MatCheckbox<>();
        checkbox.bind("accepted");

        assertTrue(norm(checkbox.toString(true)).contains("[checked]=\"accepted\""));
    }

    @Test
    void anUnconfiguredCheckboxRendersAPlainMaterialCheckbox() {
        assertEquals("<mat-checkbox></mat-checkbox>", norm(new MatCheckbox<>().toString(true)));
        assertEquals("before", MatCheckboxLabelPosition.Before.toString());
        assertEquals("after", MatCheckboxLabelPosition.After.toString());
    }

    @Test
    void aCheckboxCanBeUsedAsTheFormFieldInput() {
        MatFormField<?> field = new MatFormField<>();
        field.setInput(new MatCheckbox<>().setName("terms"));

        assertTrue(Pattern.compile("<mat-form-field appearance=\"fill\"><mat-checkbox name=\"terms\"></mat-checkbox>")
                .matcher(norm(field.toString(true))).find());
    }
}
