
package com.erasm.erasm.service;

import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.erasm.erasm.entity.Employee;
import com.erasm.erasm.entity.Skill;
import com.erasm.erasm.exception.SkillNotFoundException;
import com.erasm.erasm.repository.SkillRepository;

@Service
public class SkillService {

    private final SkillRepository skillRepository;
    private final AuditLogService auditLogService;

    public SkillService(SkillRepository skillRepository,
                        AuditLogService auditLogService) {

        this.skillRepository = skillRepository;
        this.auditLogService = auditLogService;
    }

    // ================= CREATE =================

    public Skill createSkill(Skill skill) {

        Skill savedSkill = skillRepository.save(skill);

        auditLogService.saveLog(
                "CREATE",
                "SYSTEM",
                "Skill"
        );

        return savedSkill;
    }

    // ================= READ =================

    public List<Skill> getAllSkills() {
        return skillRepository.findAll();
    }

    public Skill getSkillById(Long id) {
        return skillRepository.findById(id)
                .orElseThrow(() -> new SkillNotFoundException("Skill not found"));
    }

    // ================= UPDATE =================

    public Skill updateSkill(Long id, Skill updatedSkill) {

        Skill skill = skillRepository.findById(id)
                .orElseThrow(() -> new SkillNotFoundException("Skill not found"));

        skill.setSkillName(updatedSkill.getSkillName());
        skill.setCategory(updatedSkill.getCategory());
        skill.setDescription(updatedSkill.getDescription());

        Skill savedSkill = skillRepository.save(skill);

        auditLogService.saveLog(
                "UPDATE",
                "SYSTEM",
                "Skill"
        );

        return savedSkill;
    }

    // ================= DELETE =================

    public void deleteSkill(Long id) {

        Skill skill = skillRepository.findById(id)
                .orElseThrow(() -> new SkillNotFoundException("Skill not found"));

        skillRepository.delete(skill);

        auditLogService.saveLog(
                "DELETE",
                "SYSTEM",
                "Skill"
        );
    }

    // ================= EMPLOYEES WITH SKILL =================

    public Set<Employee> getEmployeesBySkill(Long skillId) {

        Skill skill = skillRepository.findById(skillId)
                .orElseThrow(() -> new SkillNotFoundException("Skill not found"));

        return skill.getEmployees();
    }
}

