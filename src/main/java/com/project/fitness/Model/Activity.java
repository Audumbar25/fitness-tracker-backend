package com.project.fitness.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.project.fitness.Enums.ActivityType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Activity {
    // Primary key of the entity.
    // Automatically generates a unique UUID value for each record.
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    /*
     * @ManyToOne
     * -------------
     * This annotation defines a MANY → ONE relationship.
     * It means:
     * - Many Activity records can be associated with one User.
     * - Each Activity belongs to exactly one User.
     * - The foreign key will be stored in the Activity table.
     *
     * @JoinColumn
     * ------------
     * This annotation tells Hibernate how to create and manage
     * the foreign key column in the database.
     *
     * name = "user_id"
     * - Creates a column named "user_id" in the activity table.
     * - This column stores the ID of the associated User.
     *
     * nullable = false
     * - Ensures that every Activity must be linked to a User.
     * - The database will not allow an Activity without a User.
     *
     * foreignKey = @ForeignKey(name = "fk_activity_user")
     * - Gives a readable name to the foreign key constraint.
     * - Enforces referential integrity between activity.user_id
     *   and user.id at the database level.
     * - Used only by the database, not in Java code.
     *
     * @JsonIgnore
     * ------------
     * Prevents this field from being included when converting
     * Activity objects to JSON.
     * - Avoids infinite recursion (Activity → User → Activity).
     * - Keeps API responses clean and safe.
     *
     * private User user;
     * ------------------
     * Represents the User who performed this Activity.
     * - Hibernate uses this field to automatically map
     *   activity.user_id → user.id.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id",nullable = false,foreignKey = @ForeignKey(name = "fk_activity_user"))
    @JsonIgnore
    private User user;


    // Stores the activity type as a readable string (e.g., RUNNING, CYCLING).
    // Prevents issues if enum order changes in the future.
    @Enumerated(EnumType.STRING)
    private ActivityType type;

    // Persists this field as a JSON column in the database.
    // Allows storing structured data (objects/maps) directly as JSON.
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "json")
    private Map<String, Object> additionalMetrics;

    @OneToMany(mappedBy = "activity", cascade = CascadeType.ALL,orphanRemoval = true)
    @JsonIgnore
    private List<Recommendation> recommendations = new ArrayList<>();

    private Integer caloriesBurned;
    private Integer duration;
    private LocalDateTime startTime;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
