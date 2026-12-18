package com.nuntly.sdk.models;

import java.util.Optional;

/**
 * @param code The refusal code.
 * @param title A short, human-readable summary of the refusal.
 * @param part The part of the content the refusal applies to.
 * @param token The construct as written in the content.
 * @param name The variable or contact property name the refusal applies to.
 * @param limit The limit the content exceeds.
 */
public record TemplateRenderRefusal(
    TemplateRenderRefusalCode code,
    String title,
    Optional<TemplateRenderRefusalPart> part,
    Optional<String> token,
    Optional<String> name,
    Optional<Long> limit) {}
