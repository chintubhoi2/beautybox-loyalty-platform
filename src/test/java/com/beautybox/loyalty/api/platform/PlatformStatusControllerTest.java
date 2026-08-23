package com.beautybox.loyalty.api.platform;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class PlatformStatusControllerTest {

    private final PlatformStatusController controller = new PlatformStatusController();

    @Test
    void shouldReturnPlatformStatus() {
        PlatformStatusResponse response = controller.getStatus();

        assertThat(response.service()).isEqualTo("loyalty-platform");
        assertThat(response.status()).isEqualTo("OK");
    }
}