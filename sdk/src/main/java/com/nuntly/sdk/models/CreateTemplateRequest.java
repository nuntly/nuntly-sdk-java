package com.nuntly.sdk.models;

import java.util.Optional;

/**
 *
 *
 * <pre>{@code
 * var response = nuntly.templates().create(CreateTemplateRequest.builder()
 *     .name("Welcome email")
 *     .build());
 * }</pre>
 *
 * @param name A name for the template, shown only to your team.
 * @param type What the template is sent as.
 * @param alias A unique name within the organization, usable in place of the template id.
 */
public record CreateTemplateRequest(
    String name, Optional<TemplateType> type, Optional<String> alias) {

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private String name;
    private TemplateType type;
    private String alias;

    /** A name for the template, shown only to your team. */
    public Builder name(String name) {
      this.name = name;
      return this;
    }

    /** What the template is sent as. */
    public Builder type(TemplateType type) {
      this.type = type;
      return this;
    }

    /** A unique name within the organization, usable in place of the template id. */
    public Builder alias(String alias) {
      this.alias = alias;
      return this;
    }

    public CreateTemplateRequest build() {
      return new CreateTemplateRequest(name, Optional.ofNullable(type), Optional.ofNullable(alias));
    }
  }
}
