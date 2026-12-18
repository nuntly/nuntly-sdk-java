package com.nuntly.sdk.resources;

import com.nuntly.sdk.*;
import com.nuntly.sdk.models.*;
import com.nuntly.sdk.resources.templates.*;
import java.util.*;

public final class Templates extends Resource {
  private TemplatesVersions versions;

  public Templates(NuntlyClient client) {
    super(client);
  }

  public TemplatesVersions versions() {
    if (versions == null) versions = new TemplatesVersions(client);
    return versions;
  }

  /**
   * Creates a template for a broadcast or a transactional email, with a name and an optional alias.
   * Write its content as versions, then publish one.
   */
  public TemplateResponse create(CreateTemplateRequest body) {
    return create(body, RequestOptions.none());
  }

  public TemplateResponse create(CreateTemplateRequest body, RequestOptions opts) {
    return client.post("/templates", body, TemplateResponse.class, opts);
  }

  /**
   * Deletes a template and all its versions. Refused once any broadcast, sent ones included, uses
   * the template or one of its versions.
   */
  public IdResponse delete(String templateId) {
    return delete(templateId, RequestOptions.none());
  }

  public IdResponse delete(String templateId, RequestOptions opts) {
    return client.delete(
        "/templates/" + pathParam("templateId", templateId) + "", IdResponse.class, opts);
  }

  /**
   * Lists the templates of your organization, newest first, with their name, type, alias and
   * whether a version has been published yet.
   */
  public CursorPage<TemplatesResponseItem> list(TemplatesListParams params) {
    return list(params, RequestOptions.none());
  }

  public CursorPage<TemplatesResponseItem> list(TemplatesListParams params, RequestOptions opts) {
    var query = new HashMap<String, Object>();
    params.cursor().ifPresent(v -> query.put("cursor", v));
    params.limit().ifPresent(v -> query.put("limit", v));
    return client.list("/templates", TemplatesResponseItem.class, query, opts);
  }

  public CursorPage<TemplatesResponseItem> list() {
    return list(TemplatesListParams.builder().build());
  }

  public CursorPage<TemplatesResponseItem> list(RequestOptions opts) {
    return list(TemplatesListParams.builder().build(), opts);
  }

  /**
   * Renders content for a template with sample values, without storing it, and lists every refusal
   * a version with that content would get. Use made-up sample values.
   */
  public RenderTemplateResponse render(String templateId, RenderTemplateRequest body) {
    return render(templateId, body, RequestOptions.none());
  }

  public RenderTemplateResponse render(
      String templateId, RenderTemplateRequest body, RequestOptions opts) {
    return client.post(
        "/templates/" + pathParam("templateId", templateId) + "/render",
        body,
        RenderTemplateResponse.class,
        opts);
  }

  /**
   * Retrieves a template with its name, its type, broadcast or transactional, its optional alias,
   * and whether a version has been published yet.
   */
  public TemplateResponse retrieve(String templateId) {
    return retrieve(templateId, RequestOptions.none());
  }

  public TemplateResponse retrieve(String templateId, RequestOptions opts) {
    return client.get(
        "/templates/" + pathParam("templateId", templateId) + "", TemplateResponse.class, opts);
  }

  /**
   * Renames a template, or sets, changes or removes the alias you use to send it. An alias already
   * used by another template is refused.
   */
  public IdResponse update(String templateId, UpdateTemplateRequest body) {
    return update(templateId, body, RequestOptions.none());
  }

  public IdResponse update(String templateId, UpdateTemplateRequest body, RequestOptions opts) {
    return client.patch(
        "/templates/" + pathParam("templateId", templateId) + "", body, IdResponse.class, opts);
  }
}
