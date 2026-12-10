package com.koda.kodaticket.report.controllers;

import java.util.Map;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("api/v1/tickets/export")
@ConditionalOnProperty(prefix = "kodaticket.export", name = "enabled", havingValue = "true", matchIfMissing = false)
@Tag(name = "Report export", description = "Report status export API")
public class TicketExportController {

    @GetMapping("/status")
    public Map<String, Boolean> status() {
        return Map.of("enable", true);
    }

}
