package com.nuntly.sdk.models;

import java.util.Optional;

/**
 * A single item from TemplatesResponse.
 *
 * @param id The id of the template.
 * @param name A name for the template, shown only to your team.
 * @param status The lifecycle state of the template.
 * @param type What the template is sent as.
 * @param alias A unique name within the organization, usable in place of the template id.
 * @param createdAt Date at which the object was created (ISO 8601 format)
 * @param updatedAt Date at which the object was updated (ISO 8601 format)
 */
public record TemplatesResponseItem(
    String id,
    String name,
    TemplateStatus status,
    TemplateType type,
    Optional<String> alias,
    String createdAt,
    String updatedAt) {}
