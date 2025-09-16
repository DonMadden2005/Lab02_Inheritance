import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PersonTest {

    @Test
    void testConstructorAndGetters() {
        Person p = new Person("Alice", "Brown", "P001", "Ms.", 1990);
        assertEquals("Alice", p.getFirstName());
        assertEquals("Brown", p.getLastName());
        assertEquals("P001", p.getID());
        assertEquals("Ms.", p.getTitle());
        assertEquals(1990, p.getYOB());
    }

    @Test
    void testToCSV() {
        Person p = new Person("Alice", "Brown", "P001", "Ms.", 1990);
        assertEquals("Alice,Brown,P001,Ms.,1990", p.toCSV());
    }

    @Test
    void testToXML() {
        Person p = new Person("Alice", "Brown", "P001", "Ms.", 1990);
        String xml = p.toXML();
        assertTrue(xml.contains("<Person>"));
        assertTrue(xml.contains("<FirstName>Alice</FirstName>"));
    }

    @Test
    void testToJSON() {
        Person p = new Person("Alice", "Brown", "P001", "Ms.", 1990);
        String json = p.toJSON();
        assertTrue(json.contains("\"FirstName\": \"Alice\""));
        assertTrue(json.contains("\"YOB\": 1990"));
    }
}
