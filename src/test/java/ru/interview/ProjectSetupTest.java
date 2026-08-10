package ru.interview;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ProjectSetupTest {

    @Test
    void testJunitConfiguration() {
        assertThat(2 + 2).isEqualTo(4);
    }
}
