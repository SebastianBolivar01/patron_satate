package com.example.skill_system.service;

import com.example.skill_system.model.Skill;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class SkillService {
    private final Map<String, Skill> skills = new ConcurrentHashMap<>();

    public SkillService() {
        // Initialize some skills
        skills.put("fireball", new Skill("fireball", "Bola de Fuego", 1500, 5000));
        skills.put("teleport", new Skill("teleport", "Teletransporte", 500, 10000));
        skills.put("shield", new Skill("shield", "Escudo Divino", 0, 15000));
    }

    public Skill getSkill(String id) {
        return skills.get(id);
    }

    public Collection<Skill> getAllSkills() {
        return skills.values();
    }

    public void useSkill(String id) {
        Skill skill = skills.get(id);
        if (skill != null) {
            skill.use();
        }
    }

    public void toggleSkillStatus(String id) {
        Skill skill = skills.get(id);
        if (skill != null) {
            if ("DISABLED".equals(skill.getCurrentState().getName())) {
                skill.enable();
            } else {
                skill.disable();
            }
        }
    }

    @Scheduled(fixedRate = 100)
    public void updateSkills() {
        for (Skill skill : skills.values()) {
            skill.update();
        }
    }
}
