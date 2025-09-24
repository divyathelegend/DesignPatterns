package TemplatePattern;

public class InventoryReport extends ReportTemplate{

    @Override
    protected void gatherData() {
        System.out.println("Gathering inventory data from the database.");
    }

    @Override
    protected void processData() {
        System.out.println("Processing inventory data to calculate stock levels and reorder points.");
    }
}
