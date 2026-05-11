package com.ux.edu.prompt.strategies;

import com.ux.edu.prompt.core.PromptBuilder;

public class ZeroShotStrategy implements PromptStrategy{

    @Override
    public String definirEstructuraPrompt(PromptBuilder promptBuilder) {
        return "";
    }
}