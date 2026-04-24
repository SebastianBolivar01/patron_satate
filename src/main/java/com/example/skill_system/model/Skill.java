package com.example.skill_system.model;

import com.example.skill_system.state.SkillState;
import com.example.skill_system.state.ReadyState;

public class Skill {
    private String id;
    private String name;
    private SkillState currentState;
    private long castingTime; // milliseconds
    private long cooldownTime; // milliseconds
    private long timeRemaining; // for casting or cooldown progress
    private long lastUpdate;

    public Skill(String id, String name, long castingTime, long cooldownTime) {
        this.id = id;
        this.name = name;
        this.castingTime = castingTime;
        this.cooldownTime = cooldownTime;
        this.currentState = new ReadyState();
    }

    public void use() {
        currentState.use(this);
    }

    public void enable() {
        currentState.enable(this);
    }

    public void disable() {
        currentState.disable(this);
    }

    public void update() {
        currentState.update(this);
    }

    public void setState(SkillState state) {
        this.currentState = state;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public SkillState getCurrentState() { return currentState; }
    public long getCastingTime() { return castingTime; }
    public long getCooldownTime() { return cooldownTime; }
    public long getTimeRemaining() { return timeRemaining; }
    public void setTimeRemaining(long timeRemaining) { this.timeRemaining = timeRemaining; }
    public long getLastUpdate() { return lastUpdate; }
    public void setLastUpdate(long lastUpdate) { this.lastUpdate = lastUpdate; }
}
