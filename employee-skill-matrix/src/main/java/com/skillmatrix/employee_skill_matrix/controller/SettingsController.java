package com.skillmatrix.employee_skill_matrix.controller;

import com.skillmatrix.employee_skill_matrix.entity.Settings;
import com.skillmatrix.employee_skill_matrix.service.SettingsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/settings")
@CrossOrigin(origins = "*")
public class SettingsController {

    private final SettingsService settingsService;

    public SettingsController(SettingsService settingsService) {
        this.settingsService = settingsService;
    }

    @PostMapping
    public Settings saveSettings(@RequestBody Settings settings) {
        return settingsService.saveSettings(settings);
    }

    @GetMapping
    public Settings getSettings() {
        return settingsService.getSettings();
    }

    @PutMapping("/{id}")
    public Settings updateSettings(@PathVariable Long id, @RequestBody Settings settings) {
        return settingsService.updateSettings(id, settings);
    }
}