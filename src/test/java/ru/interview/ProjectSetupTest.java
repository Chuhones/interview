package ru.interview;


import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ProjectSetupTest {

    @Test
    void testAssertj() {
        assertThat(2 + 3).isNotEqualTo(4);
    }

    @Test
    void testJupiter() {
        assertEquals(4, 2 + 2);
    }
}
