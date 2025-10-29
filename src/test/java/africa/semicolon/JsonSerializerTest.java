package africa.semicolon;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class JsonSerializerTest {
    @Test
    void testCanSerializeData(){
        Person person = new Person();
        person.setFirstName("Kelvin");
        person.setLastName("Ikigai");
        person.setAge(18);
        String json = JsonSerializer.serialize(person);
        String expected = "{\"firstName\":\"Kelvin\",\"lastName\":\"Ikigai\",\"age\":18}";

        assertEquals(expected, json);
    }

    @Test
    void testCanDeserializeData(){
        String json = "{\"firstName\":\"Kelvin\",\"lastName\":\"Ikigai\",\"age\":18}";
        Person person = JsonSerializer.deserialize(json);
        assertNotNull(person);
        assertEquals("Kelvin", person.getFirstName());
        assertEquals("Ikigai", person.getLastName());
        assertEquals(18, person.getAge());
    }
}