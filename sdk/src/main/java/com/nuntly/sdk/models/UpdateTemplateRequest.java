package com.nuntly.sdk.models;

import com.nuntly.sdk.JsonNullable;
import java.util.Optional;

/**
 *
 *
 * <pre>{@code
 * var response = nuntly.templates().update("tpl_01kabn43yqyxn2bx4ve84mczd3", UpdateTemplateRequest.builder()
 *     .name("Welcome email")
 *     .build());
 * }</pre>
 *
 * @param name A name for the template, shown only to your team.
 * @param alias Set to null to remove the alias.
 */
public record UpdateTemplateRequest(Optional<String> name, JsonNullable<String> alias) {

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private String name;
    private JsonNullable<String> alias = JsonNullable.absent();

    /** A name for the template, shown only to your team. */
    public Builder name(String name) {
      this.name = name;
      return this;
    }

    /** Sets {@code alias}; {@code null} leaves it unset. Use {@link #clearAlias()} to send null. */
    public Builder alias(String alias) {
      this.alias = JsonNullable.ofNullable(alias);
      return this;
    }

    /** Sends {@code alias} as null. Set to null to remove the alias. */
    public Builder clearAlias() {
      this.alias = JsonNullable.ofNull();
      return this;
    }

    public UpdateTemplateRequest build() {
      return new UpdateTemplateRequest(Optional.ofNullable(name), alias);
    }
  }
}
