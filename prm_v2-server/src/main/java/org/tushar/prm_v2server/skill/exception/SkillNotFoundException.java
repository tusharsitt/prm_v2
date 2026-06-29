package org.tushar.prm_v2server.skill.exception;

public class SkillNotFoundException extends RuntimeException {
    public SkillNotFoundException(Long skillId) {
        super("No skill found with id '" + skillId + "'");
    }
}
