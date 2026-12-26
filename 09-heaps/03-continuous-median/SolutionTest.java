import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        MedianFinder mf = new MedianFinder();
        mf.addNum(1);
        mf.addNum(2);
        assertEquals(1.5, mf.findMedian());
        mf.addNum(3);
        assertEquals(2.0, mf.findMedian());
    }

    @Test
    void ejemplo2() {
        MedianFinder mf = new MedianFinder();
        List<Double> res = new ArrayList<>();
        for (int num : new int[]{5, 15, 1, 3}) {
            mf.addNum(num);
            res.add(mf.findMedian());
        }
        assertEquals(List.of(5.0, 10.0, 5.0, 4.0), res);
    }
}
