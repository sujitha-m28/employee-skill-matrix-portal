package com.skillmatrix.employee_skill_matrix.service;

import com.skillmatrix.employee_skill_matrix.entity.Settings;
import com.skillmatrix.employee_skill_matrix.repository.SettingsRepository;
import org.springframework.stereotype.Service;

@Service
public class SettingsService {

    private final SettingsRepository settingsRepository;

    public SettingsService(SettingsRepository settingsRepository) {
        this.settingsRepository = settingsRepository;
    }

    public Settings saveSettings(Settings settings) {
        return settingsRepository.save(settings);
    }

    public Settings getSettings() {
        return settingsRepository.findAll()
                .stream()
                .findFirst()
                .orElse(null);
    }

    public Settings updateSettings(Long id, Settings settings) {

        Settings existing = settingsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Settings not found"));

        existing.setOrganizationName(settings.getOrganizationName());
        existing.setTimeZone(settings.getTimeZone());
        existing.setTheme(settings.getTheme());
        existing.setAiRecommendations(settings.isAiRecommendations());
        existing.setSkillGapAlerts(settings.isSkillGapAlerts());
        existing.setAutoAssignLearningPaths(settings.isAutoAssignLearningPaths());
        existing.setSlackNotifications(settings.isSlackNotifications());

        return settingsRepository.save(existing);
    }
}