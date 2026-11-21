package lab3;

import agh.po.lab3.CodingBat;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.assertEquals;

public class CodingBatTest {

    @Test
    public void close10() {
        CodingBat cb = new CodingBat(); //tworzymy obiekt aby uruchomic metode
        assertEquals(8, cb.close10(8,13)); //przypadki
        assertEquals(0, cb.close10(9,9));
        assertEquals(7, cb.close10(1,7));
    }

    @Test
    public void makes10() {
        CodingBat cb = new CodingBat();
        assertEquals(false, cb.makes10(1,8));
        assertEquals(false, cb.makes10(9,9));
        assertEquals(true, cb.makes10(10,1));
    }

    @Test
    public void only14() {
        CodingBat cb = new CodingBat();
        assertEquals(false, cb.only14(new int[]{1, 4, 2, 4}));
        assertEquals(true, cb.only14(new int[]{1, 4, 4}));
        assertEquals(true, cb.only14(new int[]{1, 1}));
    }

    @Test
    public void seeColor() {
        CodingBat cb = new CodingBat();
        assertEquals("red", cb.seeColor("redfg"));
        assertEquals("blue", cb.seeColor("blueee"));
        assertEquals("", cb.seeColor("df"));
    }

    @Test
    public void map1Test() {
        CodingBat cb = new CodingBat();

        Map<String, String> m1 = new HashMap<>();
        m1.put("a", "candy");
        m1.put("b", "dirt");
        Map<String, String> expected1 = new HashMap<>();
        expected1.put("a", "");
        expected1.put("b", "candy");
        assertEquals(expected1, cb.mapBully(m1));

        Map<String, String> m2 = new HashMap<>();
        m2.put("a", "aaa");
        m2.put("c", "meh");
        Map<String, String> expected2 = new HashMap<>();
        expected2.put("a", "aaa");
        expected2.put("b", "aaa");
        assertEquals(expected2, cb.mapShare(m2));

        Map<String, String> m3 = new HashMap<>();
        m3.put("a", "Hi");
        m3.put("b", "There");
        Map<String, String> expected3 = new HashMap<>();
        expected3.put("a", "Hi");
        expected3.put("b", "There");
        expected3.put("ab", "HiThere");
        assertEquals(expected3, cb.mapAB(m3));
    }

    @Test
    public void map2Test() {
        CodingBat cb = new CodingBat();

        Map<String, Integer> expectedWords = new HashMap<>();
        expectedWords.put("a", 2);
        expectedWords.put("b", 2);
        expectedWords.put("c", 1);
        assertEquals(expectedWords, cb.wordCount(new String[]{"a", "b", "a", "c", "b"}));

        Map<String, String> m1 = new HashMap<>();
        m1.put("a", "aaa");
        m1.put("b", "aaa");
        m1.put("c", "cake");
        Map<String, String> expected1 = new HashMap<>();
        expected1.put("c", "cake");
        assertEquals(expected1, cb.mapAB2(m1));

        Map<String, String> m2 = new HashMap<>();
        m2.put("a", "aaa");
        m2.put("b", "bbb");
        assertEquals(m2, cb.mapAB2(m2));
    }
}