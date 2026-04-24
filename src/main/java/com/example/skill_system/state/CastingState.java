package com.example.skill_system.state;

import com.example.skill_system.model.Skill;

public class CastingState implements SkillState {
    @Override
    public void use(Skill context) {
        System.out.println("Cannot use skill, already casting.");
    }

    @Override
    public void enable(Skill context) {
        // Already enabled
    }

    @Override
    public void disable(Skill context) {
        System.out.println("Skill disabled during casting.");
        context.setState(new DisabledState(this));
    }

    @Override
    public void update(Skill context) {
        long now = System.currentTimeMillis();
        long delta = now - context.getLastUpdate();
        context.setTimeRemaining(context.getTimeRemaining() - delta);
        context.setLastUpdate(now);

        if (context.getTimeRemaining() <= 0) {
            System.out.println("Casting finished, starting cooldown.");
            context.setTimeRemaining(context.getCooldownTime());
            context.setState(new CooldownState());
        }
    }

    @Override
    public String getName() {
        return "CASTING";
    }
}
