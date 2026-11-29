import com.guicedee.client.services.config.IGuiceScanModuleInclusions;
import com.jwebmp.plugins.angular.material.implementations.AngularMaterialScanModule;

module com.jwebmp.plugins.angular.material {
    exports com.jwebmp.plugins.angular.material;
    exports com.jwebmp.plugins.angular.material.dialog;
    exports com.jwebmp.plugins.angular.material.formfield;
    exports com.jwebmp.plugins.angular.material.forms;
    exports com.jwebmp.plugins.angular.material.table;
    exports com.jwebmp.plugins.angular.material.accordion;
    exports com.jwebmp.plugins.angular.material.accordion.interfaces;
    exports com.jwebmp.plugins.angular.material.select;
    exports com.jwebmp.plugins.angular.material.checkbox;
    exports com.jwebmp.plugins.angular.material.chips;
    exports com.jwebmp.plugins.angular.material.autocomplete;

    requires com.jwebmp.core;
    requires static lombok;
    requires com.jwebmp.client;
    requires com.jwebmp.core.angular;
    requires com.guicedee.client;

    provides IGuiceScanModuleInclusions with
            AngularMaterialScanModule;
    // provides IPageConfigurator with AngularMaterialPageConfigurator;

    opens com.jwebmp.plugins.angular.material to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind;
    opens com.jwebmp.plugins.angular.material.implementations to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind;
    opens com.jwebmp.plugins.angular.material.dialog to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind;
    opens com.jwebmp.plugins.angular.material.formfield to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind;
    opens com.jwebmp.plugins.angular.material.forms to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind;
    opens com.jwebmp.plugins.angular.material.table to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind;
    opens com.jwebmp.plugins.angular.material.accordion to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind;
    opens com.jwebmp.plugins.angular.material.select to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind;
    opens com.jwebmp.plugins.angular.material.checkbox to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind;
    opens com.jwebmp.plugins.angular.material.chips to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind;
    opens com.jwebmp.plugins.angular.material.autocomplete to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind;
}
