package com.jwebmp.plugins.angular.material.dialog;

import com.google.common.base.Strings;
import com.jwebmp.core.base.angular.client.annotations.constructors.NgConstructorParameter;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.angular.client.annotations.structures.NgMethod;
import com.jwebmp.core.base.angular.client.services.interfaces.AnnotationUtils;
import com.jwebmp.core.base.angular.client.services.interfaces.INgComponent;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.core.base.html.H1;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import lombok.Getter;

import java.util.List;
import java.util.Set;

import static com.jwebmp.core.base.angular.client.services.interfaces.AnnotationUtils.getTsFilename;

@Getter
@NgConstructorParameter("public dialogRef: MatDialogRef<any>")
@NgConstructorParameter("@Inject(MAT_DIALOG_DATA) public data: any")
@NgConstructorParameter(value = "public dialog:MatDialog", onParent = true)
@NgImportReference(value = "Inject", reference = "@angular/core")
@NgImportReference(value = "MatDialog", reference = "@angular/material/dialog")
@NgImportReference(value = "MatDialog", reference = "@angular/material/dialog", onParent = true)
@NgImportReference(value = "MatDialogModule", reference = "@angular/material/dialog")
@NgImportReference(value = "MatDialogRef", reference = "@angular/material/dialog")
@NgImportReference(value = "MAT_DIALOG_DATA", reference = "@angular/material/dialog")
@NgMethod("""
            closeDialog(returnedData : any)
                {
                    this.dialogRef.close(returnedData);
                }
        """)
@NgImportReference(value = "MatDialogTitle", reference = "@angular/material/dialog")
@NgImportReference(value = "MatDialogContent", reference = "@angular/material/dialog")
@NgImportModule("MatDialogModule")
@NgImportModule("MatDialogTitle")
public class MatDialog<J extends MatDialog<J>> extends DivSimple<J> implements INgComponent<J> {
    private H1<?> title;
    private MatDialogHeader header;
    private MatDialogContent content;
    private MatDialogActions footer;

    @Override
    protected void init() {
        if (title != null) {
            title.addAttribute("mat-dialog-title", "");
            add(title);
        }
        if (header != null) {
            add(header);
        }
        if (content != null) {
            add(content);
        }
        if (footer != null) {
            add(footer);
        }
        super.init();
    }

    public MatDialogHeader getHeader() {
        if (header == null) {
            header = new MatDialogHeader();
        }
        return header;
    }

    public MatDialogContent getContent() {
        if (content == null) {
            content = new MatDialogContent();
        }
        return content;
    }

    public MatDialogActions getFooter() {
        if (footer == null) {
            footer = new MatDialogActions();
        }
        return footer;
    }

    /**
     * Sets the title heading, rendered with the {@code mat-dialog-title} directive.
     *
     * @param title the heading, or null to use none
     * @return this dialog
     */
    @SuppressWarnings("unchecked")
    public J setTitle(H1<?> title) {
        this.title = title;
        return (J) this;
    }

    /**
     * Sets the header section rendered after the title.
     *
     * @param header the header, or null to use none
     * @return this dialog
     */
    @SuppressWarnings("unchecked")
    public J setHeader(MatDialogHeader header) {
        this.header = header;
        return (J) this;
    }

    /**
     * Sets the content section, rendered with the {@code mat-dialog-content} directive.
     *
     * @param content the content, or null to use none
     * @return this dialog
     */
    @SuppressWarnings("unchecked")
    public J setContent(MatDialogContent content) {
        this.content = content;
        return (J) this;
    }

    /**
     * Sets the actions section, rendered with the {@code mat-dialog-actions} directive.
     *
     * @param footer the actions, or null to use none
     * @return this dialog
     */
    @SuppressWarnings("unchecked")
    public J setFooter(MatDialogActions footer) {
        this.footer = footer;
        return (J) this;
    }

    public H1<?> getTitle() {
        if (title == null) {
            title = new H1<>();
        }
        return title;
    }

    @Override
    public Boolean standaloneOverride() {
        return true;
    }

    private static final String openMethodString = """
                openDialog(data :any,values:any): void {
                    this.dialog.open(%s, {
                      width: '%s',
                      height: '%s',
                      data : {
                            data : %s,
                            values : values
                       }
                    })%s;
                  }
            """;

    public String renderOpenMethod(
            IComponentHierarchyBase<?, ?> component,
            String width,
            String height,
            String dataBinding,
            String performWithResult) {

        // without a result handler the method only opens the dialog
        String assign = Strings.isNullOrEmpty(performWithResult)
                ? ""
                : String.format(assignResultString, performWithResult);
        String format = String.format(
                openMethodString,
                getTsFilename(getClass()),
                width,
                height,
                Strings.isNullOrEmpty(dataBinding) ? "{}" : dataBinding,
                assign);
        if (component != null) {
            component.addConfiguration(
                    AnnotationUtils.getNgImportReference("MatDialogModule", "@angular/material/dialog"));
            component.addConfiguration(AnnotationUtils.getNgImportModule("MatDialogModule"));
            component.addConfiguration(
                    AnnotationUtils.getNgConstructorParameter("public dialog:MatDialog", false, true, true));
            component.addConfiguration(AnnotationUtils.getNgMethod(format, false, true));
        }
        return format;
    }

    private static final String assignResultString = """
                .afterClosed().subscribe(result => {
                         console.log('The dialog was closed');
                         if (result !== undefined) {
                           %s
                         }
                       })
            """;
}
