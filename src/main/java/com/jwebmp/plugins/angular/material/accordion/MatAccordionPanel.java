package com.jwebmp.plugins.angular.material.accordion;

import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.angular.client.services.interfaces.INgComponent;
import com.jwebmp.core.base.html.Div;
import com.jwebmp.core.base.html.attributes.NoAttributes;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.plugins.angular.material.accordion.interfaces.MatAccordionChildren;
import com.jwebmp.plugins.angular.material.accordion.interfaces.MatAccordionPanelChildren;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.Set;

@Getter
@Setter
@Accessors(chain = true)
@NgImportReference(value = "MatExpansionModule", reference = "@angular/material/expansion")
@NgImportModule("MatExpansionModule")
public class MatAccordionPanel
        extends Div<MatAccordionPanelChildren, NoAttributes, GlobalFeatures, GlobalEvents, MatAccordionPanel>
        implements INgComponent<MatAccordionPanel>, MatAccordionChildren {
    private MatAccordionExpansionState expansionState;

    private Boolean disabled;
    private Boolean expanded;
    private Boolean hideToggle;
    private MatAccordionTogglePosition togglePosition;

    public MatAccordionPanel() {
        setTag("mat-expansion-panel");
    }

    @Override
    protected void init() {
        // these are boolean attributes: their presence means true, so false has to omit them
        if (Boolean.TRUE.equals(disabled)) {
            addAttribute("disabled", "");
        }
        if (Boolean.TRUE.equals(expanded) || (expanded == null && expansionState == MatAccordionExpansionState.expanded)) {
            addAttribute("expanded", "");
        }
        if (Boolean.TRUE.equals(hideToggle)) {
            addAttribute("hideToggle", "");
        }
        if (togglePosition != null) {
            addAttribute("togglePosition", togglePosition.toString());
        }

        super.init();
    }
}
