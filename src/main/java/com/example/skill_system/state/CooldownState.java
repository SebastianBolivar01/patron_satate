package com.example.skill_system.state;

import com.example.skill_system.model.Skill;

public class CooldownState implements SkillState {
    @Override
    public void use(Skill context) {
        System.out.println("Skill on cooldown.");
    }

    @Override
    public void enable(Skill context) {
        // Already enabled
    }

    @Override
    public void disable(Skill context) {
        System.out.println("Skill disabled during cooldown.");
        context.setState(new DisabledState(this));
    }

    @Override
    public void update(Skill context) {
        long now = System.currentTimeMillis();
        long delta = now - context.getLastUpdate();
        context.setTimeRemaining(context.getTimeRemaining() - delta);
        context.setLastUpdate(now);

        if (context.getTimeRemaining() <= 0) {
            System.out.println("Cooldown finished, skill ready.");
            context.setTimeRemaining(0);
            context.setState(new ReadyState());
        }
    }

    @Override
    public String getName() {
        return "COOLDOWN";
    }
}
