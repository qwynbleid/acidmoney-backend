package org.acidsoft.acidmoneybackend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "daily_user_activities", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"userId", "activityDate"})
})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DailyUserActivity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userId;
    private LocalDate activityDate;

    public DailyUserActivity(String userId, LocalDate activityDate) {
        this.userId = userId;
        this.activityDate = activityDate;
    }
}
