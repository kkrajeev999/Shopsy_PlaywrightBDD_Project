package reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

    public final class ExtentReportManager {

        private static final Path REPORT_PATH =
                Path.of("reports", "Validation", "index.html");

        private static final ExtentReports EXTENT_REPORTS = createReport();

        private ExtentReportManager() {
        }

        private static ExtentReports createReport() {
            try {
                Files.createDirectories(REPORT_PATH.getParent());
            } catch (IOException e) {
                throw new IllegalStateException("Could not create Extent report directory", e);
            }

            ExtentSparkReporter reporter =
                    new ExtentSparkReporter(REPORT_PATH.toString());

            ExtentReports extentReports = new ExtentReports();
            extentReports.attachReporter(reporter);
            return extentReports;
        }

        public static ExtentReports getExtentReports() {
            return EXTENT_REPORTS;
        }
    }



