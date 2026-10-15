package com.example.heroquesttracker.repository;

import com.example.heroquesttracker.model.Hero;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HeroRepository extends JpaRepository<Hero, String> {}
