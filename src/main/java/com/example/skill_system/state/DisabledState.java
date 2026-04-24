package com.example.skill_system.state;

import com.example.skill_system.model.Skill;

public class DisabledState implements SkillState {
    private SkillState previousState;

    public DisabledState(SkillState previousState) {
        this.previousState = previousState;
    }

    @Override
    public void use(Skill context) {
        System.out.println("Skill is disabled.");
    }

    @Override
    public void enable(Skill context) {
        System.out.println("Skill enabled.");
        // We can return to previous state or just Ready. 
        // If it was on cooldown, we should resume cooldown.
        context.setLastUpdate(System.currentTimeMillis());
        context.setState(previousState);
    }

    @Override
    public void disable(Skill context) {
        // Already disabled
    }

    @Override
    public void update(Skill context) {
        // No progression while disabled
    }

    @Override
    public String getName() {
        return "DISABLED";
    }
}
