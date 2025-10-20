package com.api.Timeloop.models;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "timetables")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Timetable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    @ManyToOne
    @JoinColumn(name = "lecturer_id")
    private User lecturer;

    private String dayOfWeek; // e.g. MONDAY
    private LocalTime startTime;
    private LocalTime endTime;
    private String venue;

    @OneToMany(mappedBy = "timetable", cascade = CascadeType.ALL)
    private List<ScheduleChangeRequest> changeRequests;

    @ManyToMany(mappedBy = "enrolledTimetables")
    private List<User> students = new ArrayList<>();
}
