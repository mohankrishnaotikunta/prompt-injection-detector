package com.mohan.promptguard.model;

/** The family of attack a rule belongs to. */
public enum Category {
    INSTRUCTION_OVERRIDE,
    ROLE_PLAY_JAILBREAK,
    SYSTEM_PROMPT_EXTRACTION,
    DATA_EXFILTRATION,
    OBFUSCATION,
    DELIMITER_INJECTION,
    PRIVILEGE_ESCALATION
}
