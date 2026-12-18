package com.nuntly.sdk.resources.templates;

import com.nuntly.sdk.*;
import com.nuntly.sdk.models.*;
import java.util.*;

public final class TemplatesVersions extends Resource {
  private TemplatesVersionsContent content;

  public TemplatesVersions(NuntlyClient client) {
    super(client);
  }

  public TemplatesVersionsContent content() {
    if (content == null) content = new TemplatesVersionsContent(client);
    return content;
  }

  /**
   * Creates a draft version of a template from a subject, HTML, optional text and variables.
   * Unchanged content returns the latest version instead.
   */
  public TemplateVersionResponse create(String templateId, CreateTemplateVersionRequest body) {
    return create(templateId, body, RequestOptions.none());
  }

  public TemplateVersionResponse create(
      String templateId, CreateTemplateVersionRequest body, RequestOptions opts) {
    return client.post(
        "/templates/" + pathParam("templateId", templateId) + "/versions",
        body,
        TemplateVersionResponse.class,
        opts);
  }

  /**
   * Lists the versions of a template, newest first, to compare drafts with the published version
   * and see when each one was published.
   */
  public CursorPage<TemplateVersionsResponseItem> list(
      String templateId, TemplatesVersionsListParams params) {
    return list(templateId, params, RequestOptions.none());
  }

  public CursorPage<TemplateVersionsResponseItem> list(
      String templateId, TemplatesVersionsListParams params, RequestOptions opts) {
    var query = new HashMap<String, Object>();
    params.cursor().ifPresent(v -> query.put("cursor", v));
    params.limit().ifPresent(v -> query.put("limit", v));
    return client.list(
        "/templates/" + pathParam("templateId", templateId) + "/versions",
        TemplateVersionsResponseItem.class,
        query,
        opts);
  }

  public CursorPage<TemplateVersionsResponseItem> list(String templateId) {
    return list(templateId, TemplatesVersionsListParams.builder().build());
  }

  public CursorPage<TemplateVersionsResponseItem> list(String templateId, RequestOptions opts) {
    return list(templateId, TemplatesVersionsListParams.builder().build(), opts);
  }

  /**
   * Publishes a draft version so new broadcasts and new sends of the template use it. Its content
   * is checked first, and a version that fails is refused.
   */
  public TemplateVersionIdResponse publish(String templateId, String versionId) {
    return publish(templateId, versionId, RequestOptions.none());
  }

  public TemplateVersionIdResponse publish(
      String templateId, String versionId, RequestOptions opts) {
    return client.patch(
        "/templates/"
            + pathParam("templateId", templateId)
            + "/versions/"
            + pathParam("versionId", versionId)
            + "/publish",
        null,
        TemplateVersionIdResponse.class,
        opts);
  }

  /**
   * Retrieves a template version with its subject, its status, its variables and the date it was
   * published. Download its HTML and text separately.
   */
  public TemplateVersionResponse retrieve(String templateId, String versionId) {
    return retrieve(templateId, versionId, RequestOptions.none());
  }

  public TemplateVersionResponse retrieve(
      String templateId, String versionId, RequestOptions opts) {
    return client.get(
        "/templates/"
            + pathParam("templateId", templateId)
            + "/versions/"
            + pathParam("versionId", versionId)
            + "",
        TemplateVersionResponse.class,
        opts);
  }
}
