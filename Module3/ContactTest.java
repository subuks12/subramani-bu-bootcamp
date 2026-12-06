import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ContactTest {
    private Contact contact;

    @BeforeEach
    void setUp() {
        contact = new Contact("Ada Lovelace", "+1 617 555 0101");
    }

    @Test
    void constructorSetsName() {
        assertEquals("Ada Lovelace", contact.getName());
    }

    @Test
    void constructorSetsPhoneNumber() {
        assertEquals("+1 617 555 0101", contact.getPhoneNumber());
    }

    @Test
    void getNameReturnsContactName() {
        assertEquals("Ada Lovelace", contact.getName());
    }

    @Test
    void getPhoneNumberReturnsContactPhoneNumber() {
        assertEquals("+1 617 555 0101", contact.getPhoneNumber());
    }

    @Test
    void changingOneContactDoesNotChangeAnotherWithSameName() {
        Contact anotherContact = new Contact("Ada Lovelace", "555-0100");

        contact.setName("Augusta Ada King");

        assertEquals("Augusta Ada King", contact.getName());
        assertEquals("Ada Lovelace", anotherContact.getName());
    }

    @Test
    void toStringIncludesNameAndPhoneNumber() {
        String result = contact.toString();

        assertTrue(result.contains("Ada Lovelace"));
        assertTrue(result.contains("+1 617 555 0101"));
    }
}