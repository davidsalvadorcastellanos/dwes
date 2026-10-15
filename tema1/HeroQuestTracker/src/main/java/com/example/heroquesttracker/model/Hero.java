package com.example.heroquesttracker.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "heroes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Hero {
    @Id
    private String name;

    @Column(name = "class", length = 50)
    private String className;

    @Column(name = "nivel")
    private Integer nivel;

    @Column(name = "experience")
    private Float experienceHero;

    @OneToMany(mappedBy = "hero")
    private List<Quest> quests = new ArrayList<>();

    public void addExperience (Float experience) {
        if(experienceHero >= 10) {
            experienceHero = 0f;
            nivel += 1;
        } else {
            experienceHero += experience;
        }
    }

    public Hero(String name, String className, Integer nivel, Float experienceHero) {
        this.name = name;
        this.className = className;
        this.nivel = nivel;
        this.experienceHero = experienceHero;
    }
}
