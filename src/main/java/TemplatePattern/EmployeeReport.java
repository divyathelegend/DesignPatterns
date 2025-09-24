package TemplatePattern;

public class EmployeeReport extends ReportTemplate{
    @Override
    protected void gatherData() {
        System.out.println("Gathering employee data from the HR database.");
    }

    @Override
    protected void processData() {
        System.out.println("Processing employee data to calculate salaries, bonuses, and performance metrics.");
    }
}
