```java
package mindustry.annotations.remote;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MethodEntryTest {

    @Test
    public void testHashCode() {
        MethodEntry entry1 = new MethodEntry("class1", "method1", "packet1", Loc.client, Variant.one, Loc.client, false, false, 1, null, null);
        MethodEntry entry2 = new MethodEntry("class2", "method1", "packet2", Loc.server, Variant.all, Loc.server, true, true, 2, null, null);
        assertEquals(entry1.hashCode(), entry2.hashCode());
    }

    @Test
    public void testEquals() {
        MethodEntry entry1 = new MethodEntry("class1", "method1", "packet1", Loc.client, Variant.one, Loc.client, false, false, 1, null, null);
        MethodEntry entry2 = new MethodEntry("class1", "method1", "packet1", Loc.client, Variant.one, Loc.client, false, false, 1, null, null);
        assertEquals(entry1, entry2);
    }

    @Test
    public void testNotEquals() {
        MethodEntry entry1 = new MethodEntry("class1", "method1", "packet1", Loc.client, Variant.one, Loc.client, false, false, 1, null, null);
        MethodEntry entry2 = new MethodEntry("class2", "method1", "packet1", Loc.client, Variant.one, Loc.client, false, false, 1, null, null);
        assertNotEquals(entry1, entry2);
    }

    @Test
    public void testToString() {
        MethodEntry entry = new MethodEntry("class1", "method1", "packet1", Loc.client, Variant.one, Loc.client, false, false, 1, null, null);
        assertNotNull(entry.toString());
    }
}
```