package sit707_week5;

import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;

public class WeatherControllerTest {

    private static WeatherController wController;
    private static double[] hourlyTemperatures;
    private static int nHours;

    @BeforeClass
    public static void setUpBeforeClass() {
        System.out.println("=== setUpBeforeClass ===");

        // I create the controller only once before all tests.
        wController = WeatherController.getInstance();

        // I read all hourly temperatures once and store them locally.
        nHours = wController.getTotalHours();
        hourlyTemperatures = new double[nHours];

        for (int i = 0; i < nHours; i++) {
            hourlyTemperatures[i] = wController.getTemperatureForHour(i + 1);
        }
    }

    @AfterClass
    public static void tearDownAfterClass() {
        System.out.println("=== tearDownAfterClass ===");

        // I close the controller only once after all tests are finished.
        if (wController != null) {
            wController.close();
        }
    }

    @Test
    public void testStudentIdentity() {
        String studentId = "s223927982";
        Assert.assertNotNull("Student ID is null", studentId);
    }

    @Test
    public void testStudentName() {
        String studentName = "Ramneek Singh Bhangu";
        Assert.assertNotNull("Student name is null", studentName);
    }

    @Test
    public void testTemperatureMin() {
        System.out.println("+++ testTemperatureMin +++");

        double expectedMin = hourlyTemperatures[0];
        for (int i = 1; i < nHours; i++) {
            if (hourlyTemperatures[i] < expectedMin) {
                expectedMin = hourlyTemperatures[i];
            }
        }

        double actualMin = wController.getTemperatureMinFromCache();

        Assert.assertEquals(expectedMin, actualMin, 0.0001);
    }

    @Test
    public void testTemperatureMax() {
        System.out.println("+++ testTemperatureMax +++");

        double expectedMax = hourlyTemperatures[0];
        for (int i = 1; i < nHours; i++) {
            if (hourlyTemperatures[i] > expectedMax) {
                expectedMax = hourlyTemperatures[i];
            }
        }

        double actualMax = wController.getTemperatureMaxFromCache();

        Assert.assertEquals(expectedMax, actualMax, 0.0001);
    }

    @Test
    public void testTemperatureAverage() {
        System.out.println("+++ testTemperatureAverage +++");

        double sum = 0;
        for (int i = 0; i < nHours; i++) {
            sum += hourlyTemperatures[i];
        }
        double expectedAverage = sum / nHours;

        double actualAverage = wController.getTemperatureAverageFromCache();

        Assert.assertEquals(expectedAverage, actualAverage, 0.0001);
    }

    @Test
    public void testTemperaturePersist() {
        
    }
}