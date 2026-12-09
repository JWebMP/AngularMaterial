package com.jwebmp.plugins.angular.material;

import com.jwebmp.core.Page;
import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgStyleSheet;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.core.plugins.PluginInformation;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AngularMaterialPageConfiguratorTest {
    private static final Class<AngularMaterialPageConfigurator> TYPE = AngularMaterialPageConfigurator.class;

    @AfterEach
    void restoreSwitches() {
        AngularMaterialPageConfigurator.setEnabled(true);
        AngularMaterialPageConfigurator.setRequired(false);
    }

    private static TsDependency dependency(String name) {
        return Arrays.stream(TYPE.getAnnotationsByType(TsDependency.class))
                .filter(d -> d.value().equals(name))
                .findFirst()
                .orElseThrow(() -> new AssertionError("no @TsDependency for " + name));
    }

    @Test
    void materialAndCdkAreKeptOnTheSameExactVersionAndAnimationsFollowTheAngularMajor() {
        // @angular/material and @angular/cdk are released in lock step and must not drift apart
        assertEquals("22.3.2", dependency("@angular/material").version());
        assertEquals(dependency("@angular/material").version(), dependency("@angular/cdk").version());
        assertEquals("^22.0.0", dependency("@angular/animations").version());
    }

    @Test
    void theAdvertisedPluginVersionIsTheMaterialVersion() {
        assertEquals(dependency("@angular/material").version(), TYPE.getAnnotation(PluginInformation.class).pluginVersion());
        assertEquals("angular-material", TYPE.getAnnotation(PluginInformation.class).pluginUniqueName());
    }

    @Test
    void theFontsComeFromNpmPackagesAndNotFromAFontCdn() {
        assertEquals("^5.3.1", dependency("@fontsource/roboto").version());
        assertEquals("^1.13.14", dependency("material-icons").version());

        List<String> styles = Arrays.stream(TYPE.getAnnotationsByType(NgStyleSheet.class)).map(NgStyleSheet::value).toList();

        assertEquals(
                List.of(
                        "@angular/material/prebuilt-themes/azure-blue.css",
                        "@fontsource/roboto/300.css",
                        "@fontsource/roboto/400.css",
                        "@fontsource/roboto/500.css",
                        "material-icons/iconfont/material-icons.css"),
                styles);
        for (String style : styles) {
            assertFalse(style.contains("://") || style.contains("bower_components"), style);
            String packageName = style.startsWith("@") ? style.substring(0, style.indexOf('/', style.indexOf('/') + 1)) : style.substring(0, style.indexOf('/'));
            assertTrue(Arrays.stream(TYPE.getAnnotationsByType(TsDependency.class)).anyMatch(d -> packageName.startsWith(d.value())),
                    style + " must belong to a declared dependency");
        }
    }

    @Test
    void configuringAPageLeavesItsHeadFreeOfExternalFontLinks() {
        Page<?> page = new Page<>();

        assertSame(page, new AngularMaterialPageConfigurator().configure(page));
        assertFalse(page.toString(true).contains("fonts.googleapis.com"));
    }

    @Test
    void theSwitchesAreSharedAndRunTheConfiguratorLast() {
        AngularMaterialPageConfigurator configurator = new AngularMaterialPageConfigurator();
        assertTrue(configurator.enabled());
        assertFalse(AngularMaterialPageConfigurator.isRequired());

        AngularMaterialPageConfigurator.setEnabled(false);
        AngularMaterialPageConfigurator.setRequired(true);

        assertFalse(configurator.enabled());
        assertTrue(AngularMaterialPageConfigurator.isRequired());
        assertTrue(configurator.sortOrder() > Integer.MAX_VALUE - 1000, "configures after the other plugins");
    }
}
