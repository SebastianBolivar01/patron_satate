package com.example.skill_system.controller;

import com.example.skill_system.model.Skill;
import com.example.skill_system.service.SkillService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@RestController
@RequestMapping("/api/skills")
@CrossOrigin("*")
public class SkillController {
    private final SkillService skillService;
    private final List<SseEmitter> emitters = new CopyOnWriteArrayList<>();

    public SkillController(SkillService skillService) {
        this.skillService = skillService;
    }

    @GetMapping
    public Collection<SkillMapper> getSkills() {
        Collection<Skill> skills = skillService.getAllSkills();
        List<SkillMapper> mappers = new ArrayList<>();
        for (Skill s : skills) {
            mappers.add(new SkillMapper(s));
        }
        return mappers;
    }

    @PostMapping("/{id}/use")
    public void useSkill(@PathVariable String id) {
        skillService.useSkill(id);
    }

    @PostMapping("/{id}/toggle")
    public void toggleSkill(@PathVariable String id) {
        skillService.toggleSkillStatus(id);
    }

    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter streamSkills() {
        SseEmitter emitter = new SseEmitter(Long.MAX_VALUE);
        this.emitters.add(emitter);

        emitter.onCompletion(() -> this.emitters.remove(emitter));
        emitter.onTimeout(() -> this.emitters.remove(emitter));

        return emitter;
    }

    @org.springframework.scheduling.annotation.Scheduled(fixedRate = 100)
    public void pushUpdates() {
        if (emitters.isEmpty()) return;

        Collection<Skill> skills = skillService.getAllSkills();
        List<SkillMapper> data = new ArrayList<>();
        for (Skill s : skills) {
            data.add(new SkillMapper(s));
        }

        List<SseEmitter> deadEmitters = new ArrayList<>();
        emitters.forEach(emitter -> {
            try {
                emitter.send(data);
            } catch (IOException e) {
                deadEmitters.add(emitter);
            }
        });
        emitters.removeAll(deadEmitters);
    }

    // Helper class to avoid circular references/recursion in JSON if any
    public static class SkillMapper {
        public String id;
        public String name;
        public String state;
        public long timeRemaining;
        public long castingTime;
        public long cooldownTime;

        public SkillMapper(Skill skill) {
            this.id = skill.getId();
            this.name = skill.getName();
            this.state = skill.getCurrentState().getName();
            this.timeRemaining = skill.getTimeRemaining();
            this.castingTime = skill.getCastingTime();
            this.cooldownTime = skill.getCooldownTime();
        }
    }
}
