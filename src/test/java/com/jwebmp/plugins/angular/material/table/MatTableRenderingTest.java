package com.jwebmp.plugins.angular.material.table;

import com.jwebmp.core.base.html.TableCell;
import com.jwebmp.core.base.html.TableHeader;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MatTableRenderingTest {

    private static String norm(String markup) {
        return markup.replace("\r", "").replaceAll("\\s*\n\\s*", "").replaceAll(" id=\"[^\"]*\"", "");
    }

    private static MatTableColumn column(String def, String header, String cell, boolean sort) {
        MatTableColumn column = new MatTableColumn();
        column.setColumnDef(def).setSort(sort);
        column.setHeader(new TableHeader<>().setText(header));
        column.setCell(new TableCell<>().setText(cell));
        return column;
    }

    @Test
    void aColumnRendersAnNgContainerWithHeaderAndCellDefinitions() {
        assertEquals(
                "<ng-container matColumnDef=\"name\"><th *matHeaderCellDef mat-header-cell>Name</th>"
                        + "<td *matCellDef=\"let element\" mat-cell>cell</td></ng-container>",
                norm(column("name", "Name", "cell", false).toString(true)));
    }

    @Test
    void aSortableColumnMarksItsHeaderForSorting() {
        String markup = norm(column("name", "Name", "cell", true).toString(true));

        assertTrue(markup.contains("<th *matHeaderCellDef mat-header-cell mat-sort-header>Name</th>"), markup);
    }

    @Test
    void aTableBoundToADataSourceRendersColumnsHeaderRowAndRowDefinition() {
        MatTable<?> table = new MatTable<>();
        assertSame(table, table.setDataSource("orders"));
        table.addColumn(column("id", "Id", "1", false)).addColumn(column("total", "Total", "9", false));

        String markup = norm(table.toString(true));

        assertTrue(markup.startsWith("<table *ngIf=\"dataSource\" [dataSource]=\"dataSource\" mat-table>"), markup);
        assertTrue(markup.contains("<ng-container matColumnDef=\"id\">"), markup);
        assertTrue(markup.contains("<ng-container matColumnDef=\"total\">"), markup);
        assertTrue(markup.contains("<tr *matHeaderRowDef=\"displayedColumns\" mat-header-row></tr>"), markup);
        assertTrue(markup.contains("<tr *matRowDef=\"let row; columns: displayedColumns;"), markup);
        assertTrue(markup.indexOf("matColumnDef=\"id\"") < markup.indexOf("matColumnDef=\"total\""), "column order is kept");
        assertTrue(markup.indexOf("matColumnDef=\"total\"") < markup.indexOf("mat-header-row"), "rows come after the columns");
        assertFalse(markup.contains("matSort"), markup);
    }

    @Test
    void aSortableColumnTurnsOnMatSortForTheWholeTable() {
        MatTable<?> table = new MatTable<>();
        table.setDataSource("orders").addColumn(column("id", "Id", "1", true));

        String markup = norm(table.toString(true));

        assertTrue(markup.contains(" matSort"), markup);
        assertTrue(table.isSortEnabled());
    }

    @Test
    void addColumnTracksTheDisplayedColumnOrderAsATypeScriptField() {
        MatTable<?> table = new MatTable<>();
        table.setDataSource("orders").addColumn(column("id", "Id", "1", false)).addColumn(column("total", "Total", "9", false));

        List<String> fields = table.fields();

        assertTrue(fields.stream().anyMatch(f -> f.startsWith("displayedColumns: string[] = ") && f.contains("\"id\"") && f.contains("\"total\"")),
                fields.toString());
        assertTrue(fields.contains(" dataSource?: MatTableDataSource<any>;"), fields.toString());
        assertEquals(List.of("id", "total"), table.getColumnOrder());
    }

    @Test
    void theConstructorCreatesTheMaterialDataSourceFromTheNamedField() {
        MatTable<?> table = new MatTable<>();
        table.setDataSource("orders");

        List<String> body = table.constructorBody();

        assertTrue(body.contains("this.dataSource = new MatTableDataSource(this.orders);"), body.toString());
        assertTrue(body.stream().noneMatch(b -> b.contains("paginator")), "pagination is opt-in");
        assertTrue(body.stream().noneMatch(b -> b.contains("this.sort")), "sorting is opt-in");
    }

    @Test
    void sortingAndPaginationAreWiredIntoTheDataSourceOnlyWhenEnabled() {
        MatTable<?> table = new MatTable<>();
        table.setDataSource("orders").setSortEnabled(true).setPaginateEnabled(true);

        String body = String.join("\n", table.constructorBody());

        assertTrue(body.contains("this.dataSource.sort = this.sort!;"), body);
        assertTrue(body.contains("this.dataSource.paginator = this.paginator();"), body);
    }

    @Test
    void aTableWithoutADataSourceDoesNotGenerateADataSourceThatReferencesThisNull() {
        // regression: the constructor used to emit "new MatTableDataSource(this.null)"
        MatTable<?> table = new MatTable<>();

        assertTrue(table.constructorBody().stream().noneMatch(b -> b.contains("null")), table.constructorBody().toString());
        assertTrue(table.fields().stream().noneMatch(f -> f.contains("MatTableDataSource")), table.fields().toString());
        assertFalse(norm(table.toString(true)).contains("[dataSource]"));
    }

    @Test
    void thePaginatorRendersItsOptionsAsAnAngularBinding() {
        MatTablePaginator<?> paginator = new MatTablePaginator<>();
        assertSame(paginator, paginator.setPageSizeOptions(List.of(5, 10, 25)).setShowFirstLastButtons(true));

        assertEquals(
                "<mat-paginator [pageSizeOptions]=\"[5,10,25]\" showFirstLastButtons></mat-paginator>",
                norm(paginator.toString(true)));
    }

    @Test
    void thePaginatorOmitsTheFirstLastButtonsDirectiveWhenItIsFalseBecauseAngularReadsTheBareAttributeAsTrue() {
        // regression: false used to render the bare attribute as well
        assertEquals("<mat-paginator></mat-paginator>", norm(new MatTablePaginator<>().setShowFirstLastButtons(false).toString(true)));
        assertEquals("<mat-paginator></mat-paginator>", norm(new MatTablePaginator<>().toString(true)));
    }

    @Test
    void theHeaderAndRowDefinitionsReferenceTheDisplayedColumnsField() {
        assertEquals("<tr *matHeaderRowDef=\"displayedColumns\" mat-header-row></tr>", norm(new MatTableHeaderRow().toString(true)));
        assertTrue(norm(new MatTableRow().toString(true)).contains("columns: displayedColumns;"));
    }
}
