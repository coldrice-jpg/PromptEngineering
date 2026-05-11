package com.ux.edu.prompt.strategies;


import com.ux.edu.prompt.core.PromptBuilder;

public interface PromptStrategy {

    public String definirEstructuraPrompt(PromptBuilder promptBuilder);
}
