package com.example.skill_system.state;

import com.example.skill_system.model.Skill;

public class ReadyState implements SkillState {
    @Override
    public void use(Skill context) {
        System.out.println("Casting skill: " + context.getName());
        context.setTimeRemaining(context.getCastingTime());
        context.setLastUpdate(System.currentTimeMillis());
        context.setState(new CastingState());
    }

    @Override
    public void enable(Skill context) {
        // Already enabled
    }

    @Override
    public void disable(Skill context) {
        System.out.println("Skill disabled: " + context.getName());
        context.setState(new DisabledState(this));
    }

    @Override
    public void update(Skill context) {
        // Nothing to update in ReadyState
    }

    @Override
    public String getName() {
        return "READY";
    }
}
