package com.project.fitness.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private String password;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    /*
     * @OneToMany
     * -----------
     * This annotation defines a ONE → MANY relationship.
     * It means:
     * - One User can be associated with many Activity records.
     * - Each Activity belongs to exactly one User.
     *
     * mappedBy = "user"
     * -----------------
     * Indicates that this side is NOT the owning side of the relationship.
     * - The relationship is owned by the "user" field in the Activity entity.
     * - Prevents Hibernate from creating an extra join table.
     * - Hibernate will look at Activity.user to manage the foreign key.
     *
     * cascade = CascadeType.ALL
     * -------------------------
     * Enables cascading of all operations from User to Activity.
     * This means:
     * - Saving a User saves all its Activities.
     * - Updating a User updates all its Activities.
     * - Deleting a User deletes all its Activities.
     *
     * orphanRemoval = true
     * --------------------
     * Automatically removes Activities that are no longer
     * associated with this User.
     * - If an Activity is removed from the activities list,
     *   it will also be deleted from the database.
     *
     * @JsonIgnore
     * ------------
     * Prevents the activities list from being included when
     * converting a User object to JSON.
     * - Avoids infinite recursion (User → Activity → User).
     * - Keeps API responses clean and lightweight.
     *
     * private List<Activity> activities
     * ---------------------------------
     * Holds all Activities performed by this User.
     * - Initialized to avoid NullPointerException.
     * - Managed automatically by Hibernate.
     */
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Activity> activities = new ArrayList<>();


    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL,orphanRemoval = true)
    @JsonIgnore
    private List<Recommendation> recommendations = new ArrayList<>();
}
