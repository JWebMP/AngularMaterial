package com.jwebmp.plugins.angular.material;

import com.google.common.base.Strings;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.angular.client.services.interfaces.INgComponent;
import com.jwebmp.core.base.html.DivSimple;
import lombok.Getter;

/**
 * An Angular Material progress bar, rendered as {@code <mat-progress-bar>}.
 * <p>
 * Every value is optional and only rendered when set. See the
 * <a href="https://material.angular.dev/components/progress-bar/api">Angular Material progress bar API</a>.
 *
 * @param <J> the self type, for fluent chaining
 */
@Getter
@NgImportReference(value = "MatProgressBarModule", reference = "@angular/material/progress-bar")
@NgImportModule("MatProgressBarModule")
public class MatProgressBar<J extends MatProgressBar<J>> extends DivSimple<J> implements INgComponent<J> {
    private String bufferValue;
    private String value;
    private String color;
    private String mode;

    /**
     * Creates a progress bar with the {@code mat-progress-bar} tag.
     */
    public MatProgressBar() {
        setTag("mat-progress-bar");
    }

    /**
     * Sets the Angular expression bound to the buffer amount, shown in {@code buffer} mode.
     *
     * @param bufferValue the expression rendered as {@code [bufferValue]="..."}, or null to omit it
     * @return this progress bar
     */
    @SuppressWarnings("unchecked")
    public J setBufferValue(String bufferValue) {
        this.bufferValue = bufferValue;
        return (J) this;
    }

    /**
     * Sets the Angular expression bound to the progress, between 0 and 100.
     *
     * @param value the expression rendered as {@code [value]="..."}, or null to omit it
     * @return this progress bar
     */
    @SuppressWarnings("unchecked")
    public J setValue(String value) {
        this.value = value;
        return (J) this;
    }

    /**
     * Sets the theme colour palette.
     *
     * @param color the palette name rendered as {@code color="..."} (for example {@code primary}, {@code accent} or
     *              {@code warn}), or null to omit it
     * @return this progress bar
     */
    @SuppressWarnings("unchecked")
    public J setColor(String color) {
        this.color = color;
        return (J) this;
    }

    /**
     * Sets the progress mode.
     *
     * @param mode {@code determinate}, {@code indeterminate}, {@code buffer} or {@code query}, rendered as a quoted
     *             string literal binding such as {@code [mode]="'buffer'"}; null omits it and leaves the Angular default (determinate)
     * @return this progress bar
     */
    @SuppressWarnings("unchecked")
    public J setMode(String mode) {
        this.mode = mode;
        return (J) this;
    }

    @Override
    protected void init() {
        if (!Strings.isNullOrEmpty(mode)) {
            addAttribute("[mode]", "'" + mode + "'");
        }
        if (!Strings.isNullOrEmpty(bufferValue)) {
            addAttribute("[bufferValue]", bufferValue);
        }
        if (!Strings.isNullOrEmpty(value)) {
            addAttribute("[value]", value);
        }
        if (!Strings.isNullOrEmpty(color)) {
            addAttribute("color", color);
        }
        super.init();
    }
}
