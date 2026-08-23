package com.beautybox.loyalty.api.platform;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/platform")
public class PlatformStatusController {

    @GetMapping("/status")
    public PlatformStatusResponse getStatus() {
        return new PlatformStatusResponse(
                "loyalty-platform",
                HttpStatus.OK.getReasonPhrase());
    }
}
