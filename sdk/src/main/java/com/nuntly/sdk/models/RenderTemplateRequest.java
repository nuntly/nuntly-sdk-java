package com.nuntly.sdk.models;

import com.google.gson.annotations.JsonAdapter;
import com.nuntly.sdk.ExplicitNullTypeAdapterFactory;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 *
 *
 * <pre>{@code
 * var response = nuntly.templates().render("tpl_01kabn43yqyxn2bx4ve84mczd3", RenderTemplateRequest.builder()
 *     .subject("Verify your email address")
 *     .html("<h1>Welcome</h1><p>Thank you for signing up! Please verify your email address.</p>")
 *     .text("Thank you for signing up! Please verify your email address.")
 *     .build());
 * }</pre>
 *
 * @param text The plain-text body.
 * @param variables Variables the content may reference. More than 20 are listed as refusals; more
 *     than 100 make the request malformed.
 * @param sample Made-up values to render the content with. Never stored.
 */
public record RenderTemplateRequest(
    String subject,
    String html,
    Optional<String> text,
    List<VariableDeclaration> variables,
    Optional<Sample> sample) {

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private String subject;
    private String html;
    private String text;
    private List<VariableDeclaration> variables;
    private RenderTemplateRequest.Sample sample;

    public Builder subject(String subject) {
      this.subject = subject;
      return this;
    }

    public Builder html(String html) {
      this.html = html;
      return this;
    }

    /** The plain-text body. */
    public Builder text(String text) {
      this.text = text;
      return this;
    }

    /**
     * Variables the content may reference. More than 20 are listed as refusals; more than 100 make
     * the request malformed.
     */
    public Builder variables(List<VariableDeclaration> variables) {
      this.variables = variables;
      return this;
    }

    /** Made-up values to render the content with. Never stored. */
    public Builder sample(RenderTemplateRequest.Sample sample) {
      this.sample = sample;
      return this;
    }

    public RenderTemplateRequest build() {
      return new RenderTemplateRequest(
          subject, html, Optional.ofNullable(text), variables, Optional.ofNullable(sample));
    }
  }

  /**
   * @param variables Sample values keyed by declared variable name. Null means no sample for that
   *     name.
   * @param contact Sample contact property values keyed by property name, `email` for the recipient
   *     address. Read for a broadcast template only. Null means no sample for that name.
   */
  public record Sample(
      @JsonAdapter(ExplicitNullTypeAdapterFactory.MapNullValues.class)
          Map<String, Object> variables,
      @JsonAdapter(ExplicitNullTypeAdapterFactory.MapNullValues.class)
          Map<String, Object> contact) {

    public static Builder builder() {
      return new Builder();
    }

    public static final class Builder {
      private Map<String, Object> variables;
      private Map<String, Object> contact;

      /** Sample values keyed by declared variable name. Null means no sample for that name. */
      public Builder variables(Map<String, Object> variables) {
        this.variables = variables;
        return this;
      }

      /**
       * Sample contact property values keyed by property name, `email` for the recipient address.
       * Read for a broadcast template only. Null means no sample for that name.
       */
      public Builder contact(Map<String, Object> contact) {
        this.contact = contact;
        return this;
      }

      public RenderTemplateRequest.Sample build() {
        return new RenderTemplateRequest.Sample(variables, contact);
      }
    }
  }
}
