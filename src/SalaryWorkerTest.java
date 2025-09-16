import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SalaryWorkerTest {

    @Test
    void testCalculateWeeklyPay() {
        SalaryWorker sw = new SalaryWorker("Dana", "Miller", "S001", "Dr.", 1975, 0, 52000.0);
        assertEquals(1000.0, sw.calculateWeeklyPay(40), 0.01);  // 52000 / 52
        assertEquals(1000.0, sw.calculateWeeklyPay(50), 0.01);  // hours ignored
    }

    @Test
    void testToCSV() {
        SalaryWorker sw = new SalaryWorker("Dana", "Miller", "S001", "Dr.", 1975, 0, 52000.0);
        assertTrue(sw.toCSV().contains("52000.0"));
    }

    @Test
    void testToXML() {
        SalaryWorker sw = new SalaryWorker("Dana", "Miller", "S001", "Dr.", 1975, 0, 52000.0);
        String xml = sw.toXML();
        assertTrue(xml.contains("<SalaryWorker>"));
        assertTrue(xml.contains("<AnnualSalary>52000.0</AnnualSalary>"));
    }

    @Test
    void testToJSON() {
        SalaryWorker sw = new SalaryWorker("Dana", "Miller", "S001", "Dr.", 1975, 0, 52000.0);
        String json = sw.toJSON();
        assertTrue(json.contains("\"AnnualSalary\": 52000.0"));
    }
}
