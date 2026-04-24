package com.example.skill_system.state;

import com.example.skill_system.model.Skill;

public interface SkillState {
    void use(Skill context);
    void enable(Skill context);
    void disable(Skill context);
    void update(Skill context);
    String getName();
}
