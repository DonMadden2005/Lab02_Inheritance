import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class WorkerTest {

    @Test
    void testCalculateWeeklyPayNoOvertime() {
        Worker w = new Worker("Bob", "Smith", "W001", "Mr.", 1985, 20.0);
        assertEquals(800.0, w.calculateWeeklyPay(40), 0.01);
    }

    @Test
    void testCalculateWeeklyPayWithOvertime() {
        Worker w = new Worker("Bob", "Smith", "W001", "Mr.", 1985, 20.0);
        // 40 * 20 = 800, plus 10 * 20 * 1.5 = 300
        assertEquals(1100.0, w.calculateWeeklyPay(50), 0.01);
    }

    @Test
    void testToCSV() {
        Worker w = new Worker("Bob", "Smith", "W001", "Mr.", 1985, 20.0);
        assertTrue(w.toCSV().contains("20.0"));
    }

    @Test
    void testToXML() {
        Worker w = new Worker("Bob", "Smith", "W001", "Mr.", 1985, 20.0);
        String xml = w.toXML();
        assertTrue(xml.contains("<Worker>"));
        assertTrue(xml.contains("<HourlyPayRate>20.0</HourlyPayRate>"));
    }

    @Test
    void testToJSON() {
        Worker w = new Worker("Bob", "Smith", "W001", "Mr.", 1985, 20.0);
        String json = w.toJSON();
        assertTrue(json.contains("\"HourlyPayRate\": 20.0"));
    }
}
