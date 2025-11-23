package com.macroforge.ingestionpipeline.controller;

import org.springframework.web.bind.annotation.*;
import com.macroforge.ingestionpipeline.client.CoreapiClient;
@RestController
@RequestMapping("/ingestionpipeline")
public class IngestionpipelineController {
    private final CoreapiClient coreapiClient;
    public IngestionpipelineController(CoreapiClient coreapiClient) {
        this.coreapiClient = coreapiClient;
    }

    @GetMapping("/{id}")
    public String getIngestionpipeline(@PathVariable String id) {
        String coreapiData = coreapiClient.fetchCoreapi(id);        return "ingestion-pipeline data for ID: " + id;
    }
}
