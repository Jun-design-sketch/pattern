package com.study.spring_practice.di.leavegrant.dynamic;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class LeaveGrantDynamicServiceTest {
    @Autowired
    LeaveGrantDynamicService leaveGrantDynamicService;

    @Test
    void leaveGrantCalculateTest() {
        assertThrows(
                IllegalArgumentException.class,
                () -> leaveGrantDynamicService.leaveGrantCalculate("PART_WORKER", -1)
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> leaveGrantDynamicService.leaveGrantCalculate("PART_WORKER", 0)
        );
        int part1 = leaveGrantDynamicService.leaveGrantCalculate("PART_WORKER", 1);
        assertEquals(5, part1);
        int part2 = leaveGrantDynamicService.leaveGrantCalculate("PART_WORKER", 2);
        assertEquals(5, part2);

        assertThrows(
                IllegalArgumentException.class,
                () -> leaveGrantDynamicService.leaveGrantCalculate("REGULAR_WORKER", -1)
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> leaveGrantDynamicService.leaveGrantCalculate("REGULAR_WORKER", 0)
        );
        int regular1 = leaveGrantDynamicService.leaveGrantCalculate("REGULAR_WORKER", 1);
        assertEquals(10, regular1);
        int regular2 = leaveGrantDynamicService.leaveGrantCalculate("REGULAR_WORKER", 2);
        assertEquals(11, regular2);
        int regular999 = leaveGrantDynamicService.leaveGrantCalculate("REGULAR_WORKER", 999);
        assertEquals(20, regular999);
    }
}
