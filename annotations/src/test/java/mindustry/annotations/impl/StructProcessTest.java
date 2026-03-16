```java
package mindustry.annotations.impl;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StructProcessTest {

    @Test
    public void testVarSizeBoolean() {
        assertEquals(1, StructProcess.typeSize(TypeKind.BOOLEAN));
    }

    @Test
    public void testVarSizeByte() {
        assertEquals(8, StructProcess.typeSize(TypeKind.BYTE));
    }

    @Test
    public void testVarSizeShort() {
        assertEquals(16, StructProcess.typeSize(TypeKind.SHORT));
    }

    @Test
    public void testVarSizeFloat() {
        assertEquals(32, StructProcess.typeSize(TypeKind.FLOAT));
    }

    @Test
    public void testVarSizeChar() {
        assertEquals(32, StructProcess.typeSize(TypeKind.CHAR));
    }

    @Test
    public void testVarSizeInt() {
        assertEquals(32, StructProcess.typeSize(TypeKind.INT));
    }

    @Test
    public void testTypeForSizeByte() {
        assertEquals(byte.class, StructProcess.typeForSize(8));
    }

    @Test
    public void testTypeForSizeShort() {
        assertEquals(short.class, StructProcess.typeForSize(16));
    }

    @Test
    public void testTypeForSizeInt() {
        assertEquals(int.class, StructProcess.typeForSize(32));
    }

    @Test
    public void testTypeForSizeLong() {
        assertEquals(long.class, StructProcess.typeForSize(64));
    }

    @Test
    public void testBitStringOffsetSizeTotalSize() {
        String expected = "0b10000000L";
        assertEquals(expected, StructProcess.bitString(7, 1, 8));
    }

    @Test
    public void testBitStringSizeTotalSize() {
        String expected = "0b11111111L";
        assertEquals(expected, StructProcess.bitString(8, 8));
    }
}
```