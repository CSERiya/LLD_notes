package practice;

import java.util.*;

class DataProvider {
    private List<String> reportEntries;

    public DataProvider() {
        this.reportEntries = new ArrayList<>();

        reportEntries.add("Monthly Sales Report");
        reportEntries.add("Employee Attendance");
        reportEntries.add("Sales Forecast");
    }

    public List<String> loadData() {
        return reportEntries;
    }

    public boolean validateData() {
        return !reportEntries.isEmpty();
    }

    public List<String> filterData(String criteria) {
        List<String> filteredEntries = new ArrayList<>();

        for (String entry : reportEntries) {
            if (entry.toLowerCase().contains(criteria.toLowerCase())) {
                filteredEntries.add(entry);
            }
        }
        return filteredEntries;
    }
}

class ReportFormatter {

    public String formatData(List<String> data) {
        StringBuilder formattedContent = new StringBuilder();

        for (String entry : data) {
            formattedContent.append(entry).append("\n");
        }
        return formattedContent.toString();
    }

    public String applyStyles(String content) {
        String styledContent = "====================\n"
                + "REPORT\n" + "====================\n" + content + "====================";

        return styledContent;
    }
}

class ReportRenderer {
    public void render(String formattedContent) {
        System.out.println(formattedContent);
    }
}

class ReportService {
    private DataProvider dataProvider;
    private ReportFormatter reportFormatter;
    private ReportRenderer reportRenderer;

    public ReportService(DataProvider dataProvider, ReportFormatter reportFormatter, ReportRenderer reportRenderer) {
        this.dataProvider = dataProvider;
        this.reportFormatter = reportFormatter;
        this.reportRenderer = reportRenderer;
    }

    public void generateReport() {
        List<String> reportData = dataProvider.loadData();

        if (!dataProvider.validateData()) {
            System.out.println("No report data available");
            return;
        }

        List<String> filteredEntries = dataProvider.filterData("sales");
        String formattedContent = reportFormatter.formatData(filteredEntries);
        String styledContent = reportFormatter.applyStyles(formattedContent);

        reportRenderer.render(styledContent);
    }
}

public class ReportGenerationRefactor {
    public static void main(String[] args) {
        DataProvider dataProvider = new DataProvider();
        ReportFormatter reportFormatter = new ReportFormatter();
        ReportRenderer reportRenderer = new ReportRenderer();

        ReportService service = new ReportService(dataProvider, reportFormatter, reportRenderer);

        service.generateReport();
    }
}
