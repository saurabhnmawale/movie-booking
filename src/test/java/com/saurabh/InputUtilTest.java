package com.saurabh;

import junit.framework.TestCase;
import com.saurabh.InputUtil;
import java.util.List;
import java.util.Arrays;

public class InputUtilTest extends TestCase {

    public void testParseSeats() {
        List<String> seats = InputUtil.parseSeats("B1, B4,A2 ,  ");
        assertEquals(Arrays.asList("B1", "B4", "A2"), seats);
    }
}

