package com.nuntly.sdk.models;

import java.util.List;
import java.util.Optional;

/**
 * @param subject The rendered subject. Absent when nothing was rendered or this part could not be
 *     rendered.
 * @param html The rendered HTML body. Absent when nothing was rendered or this part could not be
 *     rendered.
 * @param text The rendered plain-text body, present only when a text body was submitted. Absent
 *     when nothing was rendered or this part could not be rendered.
 * @param refusals Every refusal the content would get, in order, at most 100. Empty when the
 *     content passes every check.
 * @param refusalsTruncated True when the refusal list was cut at 100 entries.
 */
public record RenderTemplateResponse(
    Optional<String> subject,
    Optional<String> html,
    Optional<String> text,
    List<TemplateRenderRefusal> refusals,
    boolean refusalsTruncated) {}
