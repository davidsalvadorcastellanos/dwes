package com.example.heroquesttracker.repository;

import com.example.heroquesttracker.model.Quest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestRepository extends JpaRepository<Quest, Long> { }