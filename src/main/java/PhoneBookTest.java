import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PhoneBookTest {

    @Test
    public void testAddFirstContact() {
        PhoneBook phoneBook = new PhoneBook();
        assertEquals(1, phoneBook.add("Alice", "123-456"));
    }

    @Test
    public void testAddSecondContact() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Alice", "123-456");
        assertEquals(2, phoneBook.add("Bob", "789-012"));
    }

    @Test
    public void testAddDuplicateName_ShouldNotAddAndReturnSameCount() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Alice", "123-456");
        assertEquals(1, phoneBook.add("Alice", "999-999")); // Номер другой, но имя такое же
    }
    @Test
    void testFindByNumber_WhenNumberExists() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Alice", "123-456");
        assertEquals("Alice", phoneBook.findByNumber("123-456"));
    }

    @Test
    void testFindByNumber_WhenNumberDoesNotExist() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Alice", "123-456");
        assertNull(phoneBook.findByNumber("789-012"));
    }
    @Test
    void testFindByName() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Alice", "123-456");
        phoneBook.add("Bob", "789-012");
        assertEquals("123-456", phoneBook.findByName("Alice"));
        assertEquals("789-012", phoneBook.findByName("Bob"));
        assertNull(phoneBook.findByName("Charlie"));
    }
    @Test
    void testPrintAllNames_EmptyBook() {
        PhoneBook phoneBook = new PhoneBook();
        assertTrue(phoneBook.printAllNames().isEmpty());
    }

    @Test
    void testPrintAllNames_SortedAlphabetically() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Bob", "789-012");
        phoneBook.add("Alice", "123-456");
        phoneBook.add("Charlie", "345-678");
        List<String> expectedNames = List.of("Alice", "Bob", "Charlie");
        assertEquals(expectedNames, phoneBook.printAllNames());
    }
}
