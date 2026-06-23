package org.acidsoft.acidmoneybackend.repository;

import org.acidsoft.acidmoneybackend.model.DailyUserActivity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface DailyUserActivityRepository extends JpaRepository<DailyUserActivity, Long> {

    @Query("SELECT COUNT(d.userId) FROM DailyUserActivity d WHERE d.activityDate = :date")
    long countUniqueUsersByDate(@Param("date") LocalDate date);

    @Query("SELECT COUNT(DISTINCT d.userId) FROM DailyUserActivity d WHERE d.activityDate BETWEEN :startDate AND :endDate")
    long countUniqueUsersBetweenDates(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
}
