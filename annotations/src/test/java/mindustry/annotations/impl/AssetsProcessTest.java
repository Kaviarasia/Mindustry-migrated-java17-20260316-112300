```java
package mindustry.annotations.impl;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AssetsProcessTest {

    @Test
    public void testCapitalize() {
        AssetsProcess process = new AssetsProcess();
        assertEquals("HelloWorld", process.capitalize("hello_world"));
        assertEquals("HelloWorld", process.capitalize("hello-world"));
        assertEquals("Hello", process.capitalize("hello"));
        assertEquals("HelloWorldTest", process.capitalize("hello_world_test"));
    }

    @Test
    public void testCapitalizeEmpty() {
        AssetsProcess process = new AssetsProcess();
        assertEquals("", process.capitalize(""));
    }

    @Test
    public void testCapitalizeSingleCharacter() {
        AssetsProcess process = new AssetsProcess();
        assertEquals("A", process.capitalize("a"));
    }

    @Test
    public void testCapitalizeAlreadyCapitalized() {
        AssetsProcess process = new AssetsProcess();
        assertEquals("HelloWorld", process.capitalize("HelloWorld"));
    }
}
```