package org.acidsoft.acidmoneybackend.service;

import org.acidsoft.acidmoneybackend.model.DailyUserActivity;
import org.acidsoft.acidmoneybackend.repository.DailyUserActivityRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class ActiveUserService {

    private final DailyUserActivityRepository activityRepository;

    public ActiveUserService(DailyUserActivityRepository activityRepository) {
        this.activityRepository = activityRepository;
    }

    public void logActivity(String userId) {
        if (userId == null || userId.trim().isEmpty()) {
            return;
        }

        LocalDate today = LocalDate.now();
        DailyUserActivity activity = new DailyUserActivity(userId, today);
        try {
            activityRepository.save(activity);
        } catch (Exception e) {
            // Ignore duplicate constraint violations (user already active today)
        }
    }

    public long getDau(LocalDate date) {
        return activityRepository.countUniqueUsersByDate(date);
    }

    public long getMau(LocalDate endDate) {
        LocalDate startDate = endDate.minusDays(29);
        return activityRepository.countUniqueUsersBetweenDates(startDate, endDate);
    }
}
