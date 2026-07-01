import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PhoneBookTest {

    @Test
    void testAddFirstContact() {
        PhoneBook phoneBook = new PhoneBook();
        assertEquals(1, phoneBook.add("Alice", "123-456"));
    }

    @Test
    void testAddSecondContact() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Alice", "123-456");
        assertEquals(2, phoneBook.add("Bob", "789-012"));
    }

    @Test
    void testAddDuplicateName_ShouldNotAddAndReturnSameCount() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Alice", "123-456");
        assertEquals(1, phoneBook.add("Alice", "999-999")); // Номер другой, но имя такое же
    }
}