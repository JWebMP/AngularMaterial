package com.jwebmp.plugins.angular.material.select;

import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.angular.client.services.interfaces.INgComponent;
import com.jwebmp.core.base.html.Div;
import com.jwebmp.core.base.html.attributes.NoAttributes;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.plugins.angular.material.formfield.MatFormFieldChildren;
import com.jwebmp.plugins.angular.material.forms.MatInputType;
import lombok.Getter;

import java.util.Set;

@NgImportReference(value = "MatSelectModule", reference = "@angular/material/select")
@Getter
@NgImportModule("MatSelectModule")
public class MatSelect<J extends MatSelect<J>>
        extends Div<MatSelectChildren, NoAttributes, GlobalFeatures, GlobalEvents, J>
        implements INgComponent<J>, MatFormFieldChildren, MatInputType {
    private Boolean disableOptionCentering;
    private Boolean disableRipple;
    private Boolean disabled;
    private String errorStateMatcher;
    private Boolean hideSingleSelectionIndicator;
    private Boolean multiple;
    private String panelWidth;
    private String placeHolder;
    private Boolean required;
    private Boolean focused;
    private String name;

    public MatSelect() {
        setTag("mat-select");
    }

    public MatSelect(String name) {
        this();
        setName(name);
    }

    /**
     * Sets the disable option centering.
     *
     * @param disableOptionCentering the disable option centering, or null to leave it unset
     * @return this instance
     */
    @SuppressWarnings("unchecked")
    public J setDisableOptionCentering(Boolean disableOptionCentering) {
        this.disableOptionCentering = disableOptionCentering;
        return (J) this;
    }

    /**
     * Sets the disable ripple.
     *
     * @param disableRipple the disable ripple, or null to leave it unset
     * @return this instance
     */
    @SuppressWarnings("unchecked")
    public J setDisableRipple(Boolean disableRipple) {
        this.disableRipple = disableRipple;
        return (J) this;
    }

    /**
     * Sets the disabled.
     *
     * @param disabled the disabled, or null to leave it unset
     * @return this instance
     */
    @SuppressWarnings("unchecked")
    public J setDisabled(Boolean disabled) {
        this.disabled = disabled;
        return (J) this;
    }

    /**
     * Sets the error state matcher.
     *
     * @param errorStateMatcher the error state matcher, or null to leave it unset
     * @return this instance
     */
    @SuppressWarnings("unchecked")
    public J setErrorStateMatcher(String errorStateMatcher) {
        this.errorStateMatcher = errorStateMatcher;
        return (J) this;
    }

    /**
     * Sets the hide single selection indicator.
     *
     * @param hideSingleSelectionIndicator the hide single selection indicator, or null to leave it unset
     * @return this instance
     */
    @SuppressWarnings("unchecked")
    public J setHideSingleSelectionIndicator(Boolean hideSingleSelectionIndicator) {
        this.hideSingleSelectionIndicator = hideSingleSelectionIndicator;
        return (J) this;
    }

    /**
     * Sets the multiple.
     *
     * @param multiple the multiple, or null to leave it unset
     * @return this instance
     */
    @SuppressWarnings("unchecked")
    public J setMultiple(Boolean multiple) {
        this.multiple = multiple;
        return (J) this;
    }

    /**
     * Sets the panel width.
     *
     * @param panelWidth the panel width, or null to leave it unset
     * @return this instance
     */
    @SuppressWarnings("unchecked")
    public J setPanelWidth(String panelWidth) {
        this.panelWidth = panelWidth;
        return (J) this;
    }

    /**
     * Sets the prompt displayed by Angular Material before an option is selected.
     *
     * @param placeHolder the prompt, or {@code null} to omit it from the generated template
     * @return this select component
     * @see <a href="https://material.angular.dev/components/select/api">Angular Material select API</a>
     */
    @SuppressWarnings("unchecked")
    public J setPlaceHolder(String placeHolder) {
        this.placeHolder = placeHolder;
        return (J) this;
    }

    /**
     * Sets the required.
     *
     * @param required the required, or null to leave it unset
     * @return this instance
     */
    @SuppressWarnings("unchecked")
    public J setRequired(Boolean required) {
        this.required = required;
        return (J) this;
    }

    /**
     * Sets the focused.
     *
     * @param focused the focused, or null to leave it unset
     * @return this instance
     */
    @SuppressWarnings("unchecked")
    public J setFocused(Boolean focused) {
        this.focused = focused;
        return (J) this;
    }

    /**
     * Sets the name used by the generated template when the select is a named Angular form control.
     *
     * @param name the name, or {@code null} to omit the name attribute
     * @return this select component
     */
    @SuppressWarnings("unchecked")
    public J setName(String name) {
        this.name = name;
        return (J) this;
    }

    /**
     * Returns the prompt configured for the generated Material select.
     *
     * @return the prompt, or {@code null} if none is configured
     */
    public String getPlaceHolder() {
        return placeHolder;
    }

    /**
     * Returns the name configured for the select in the generated template.
     *
     * @return the control name, or {@code null} if none is configured
     */
    @Override
    public String getName() {
        return name;
    }

    @Override
    protected void init() {
        if (disableOptionCentering != null) {
            addAttribute("disableOptionCentering", disableOptionCentering + "");
        }
        if (disableRipple != null) {
            addAttribute("disableRipple", disableRipple + "");
        }
        if (disabled != null) {
            addAttribute("disabled", disabled + "");
        }
        if (hideSingleSelectionIndicator != null) {
            addAttribute("hideSingleSelectionIndicator", hideSingleSelectionIndicator + "");
        }
        if (multiple != null) {
            addAttribute("multiple", multiple + "");
        }
        if (panelWidth != null) {
            addAttribute("panelWidth", panelWidth + "");
        }
        if (placeHolder != null) {
            addAttribute("placeholder", placeHolder);
        }
        if (name != null) {
            addAttribute("name", name);
        }
        if (required != null) {
            addAttribute("required", required + "");
        }
        if (focused != null) {
            addAttribute("focused", focused + "");
        }
        super.init();
    }

    @Override
    @SuppressWarnings("unchecked")
    public J bind(String variableName) {
        addAttribute("[(value)]", variableName);
        return (J) this;
    }

    @Override
    public Boolean standaloneOverride() {
        return true;
    }
}
