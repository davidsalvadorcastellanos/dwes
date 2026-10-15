package com.example.heroquesttracker.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "quests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Quest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title", length = 50)
    private String title;

    @Column(name = "solved")
    private Boolean solved;

    @Column(name = "experience")
    private Float experienceQuest;

    @ManyToOne
    @JoinColumn(name = "hero_id")
    private Hero hero;
}
