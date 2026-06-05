package com.opspilot.finops.api;

import com.opspilot.finops.application.FinopsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/finops")
public class FinopsController {

    private final FinopsService finopsService;

    public FinopsController(FinopsService finopsService) {
        this.finopsService = finopsService;
    }

    @GetMapping("/summary")
    public FinopsSummaryResponse summary() {
        return finopsService.summary();
    }
}
