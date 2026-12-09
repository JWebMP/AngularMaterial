package com.jwebmp.plugins.angular.material.dialog;

import com.jwebmp.core.base.angular.client.annotations.structures.NgMethod;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.core.base.html.H1;
import com.jwebmp.plugins.angular.material.MatButton;
import com.jwebmp.plugins.angular.material.MatIcon;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class MatDialogRenderingTest {

    private static String norm(String markup) {
        return markup.replace("\r", "").replaceAll("\\s*\n\\s*", "").replaceAll(" id=\"[^\"]*\"", "");
    }

    static class OrderDialog extends MatDialog<OrderDialog> {}

    @Test
    void aDialogRendersTitleContentAndActionsWithTheMaterialDirectives() {
        OrderDialog dialog = new OrderDialog();
        dialog.getTitle().setText("Confirm order");
        dialog.getContent().setText("Place the order?");
        dialog.getFooter().add(new MatButton<>().setText("Yes"));

        assertEquals(
                "<div><h1 mat-dialog-title>Confirm order</h1><div mat-dialog-content>Place the order?</div>"
                        + "<div mat-dialog-actions><button mat-button>Yes</button></div></div>",
                norm(dialog.toString(true)));
    }

    @Test
    void aSectionThatWasNeverRequestedIsNotRendered() {
        OrderDialog dialog = new OrderDialog();
        dialog.getContent().setText("only content");

        assertEquals("<div><div mat-dialog-content>only content</div></div>", norm(dialog.toString(true)));
        assertEquals("<div></div>", norm(new OrderDialog().toString(true)));
    }

    @Test
    void theSectionsCanBeReplacedWithExplicitInstancesThroughFluentSetters() {
        OrderDialog dialog = new OrderDialog();
        MatDialogContent content = new MatDialogContent();
        content.setText("custom");
        H1<?> title = new H1<>();
        title.setText("custom title");

        assertSame(dialog, dialog.setContent(content).setTitle(title).setFooter(new MatDialogActions()).setHeader(new MatDialogHeader()));
        assertSame(content, dialog.getContent());
        assertSame(title, dialog.getTitle());
        assertTrue(norm(dialog.toString(true)).contains("<h1 mat-dialog-title>custom title</h1>"));
    }

    @Test
    void theHeaderShowsTheIconBeforeTheTitle() {
        MatDialogHeader header = new MatDialogHeader();
        header.setIcon(new MatIcon<>().setIcon("warning")).setTitle(new H1<>().setText("Careful"));

        assertEquals(
                "<div class=\"dialog-header\"><mat-icon>warning</mat-icon><h1>Careful</h1></div>",
                norm(header.toString(true)));
        assertEquals("<div class=\"dialog-header\"></div>", norm(new MatDialogHeader().toString(true)));
    }

    @Test
    void theOpenMethodOpensTheDialogClassWithTheRequestedSizeAndDataBinding() {
        DivSimple<?> host = new DivSimple<>();

        String method = new OrderDialog().renderOpenMethod(host, "400px", "300px", "this.order", null);

        assertTrue(method.contains("openDialog(data :any,values:any): void {"), method);
        assertTrue(method.contains("this.dialog.open("), method);
        assertTrue(method.contains("width: '400px'"), method);
        assertTrue(method.contains("height: '300px'"), method);
        assertTrue(method.contains("data : this.order"), method);
        assertFalse(method.contains("afterClosed"), "no result handler was requested: " + method);
        assertFalse(method.contains("null"), method);
    }

    @Test
    void aResultHandlerSubscribesToTheClosedEventAndRunsOnlyWhenAResultWasReturned() {
        String method = new OrderDialog().renderOpenMethod(new DivSimple<>(), "1px", "2px", "", "this.saved = result;");

        assertTrue(method.contains(".afterClosed().subscribe(result => {"), method);
        assertTrue(method.contains("if (result !== undefined) {"), method);
        assertTrue(method.contains("this.saved = result;"), method);
        assertTrue(method.contains("data : {}"), "an empty binding falls back to an empty object: " + method);
    }

    @Test
    void theOpenMethodRegistersItselfOnTheHostComponentTogetherWithTheDialogModuleImport() {
        DivSimple<?> host = new DivSimple<>();

        new OrderDialog().renderOpenMethod(host, "1px", "2px", "{}", null);

        assertFalse(host.getConfigurations(NgMethod.class, false).isEmpty(), "the open method is added to the host");
        assertFalse(host.getConfigurations(NgImportModule.class, false).isEmpty(), "MatDialogModule is imported on the host");
    }

    @Test
    void theOpenMethodCanBeRenderedWithoutAHostComponent() {
        // a null host must be tolerated: the method text is still produced
        String method = assertDoesNotThrow(() -> new OrderDialog().renderOpenMethod(null, "1px", "2px", "{}", null));

        assertTrue(method.contains("this.dialog.open("));
    }

    @Test
    void theDialogContributesTheDialogModule() {
        assertTrue(Arrays.stream(MatDialog.class.getAnnotationsByType(NgImportModule.class))
                .anyMatch(a -> a.value().equals("MatDialogModule")));
    }
}
