package com.nuntly.sdk.resources.templates;

import com.nuntly.sdk.*;
import com.nuntly.sdk.models.*;
import java.util.*;

public final class TemplatesVersionsContent extends Resource {

  public TemplatesVersionsContent(NuntlyClient client) {
    super(client);
  }

  /**
   * Gives temporary links to download the HTML and text content of a template version, with the
   * time each link expires or why it is missing.
   */
  public TemplateVersionContentResponse retrieve(String templateId, String versionId) {
    return retrieve(templateId, versionId, RequestOptions.none());
  }

  public TemplateVersionContentResponse retrieve(
      String templateId, String versionId, RequestOptions opts) {
    return client.get(
        "/templates/"
            + pathParam("templateId", templateId)
            + "/versions/"
            + pathParam("versionId", versionId)
            + "/content",
        TemplateVersionContentResponse.class,
        opts);
  }
}
