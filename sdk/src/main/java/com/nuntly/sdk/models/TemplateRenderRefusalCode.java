package com.nuntly.sdk.models;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.nuntly.sdk.OpenEnumTypeAdapterFactory;

@JsonAdapter(OpenEnumTypeAdapterFactory.class)
public enum TemplateRenderRefusalCode {
  @SerializedName("template_version_variable_limit_reached")
  TEMPLATE_VERSION_VARIABLE_LIMIT_REACHED("template_version_variable_limit_reached"),
  @SerializedName("template_version_variable_name_invalid")
  TEMPLATE_VERSION_VARIABLE_NAME_INVALID("template_version_variable_name_invalid"),
  @SerializedName("template_version_variable_duplicate")
  TEMPLATE_VERSION_VARIABLE_DUPLICATE("template_version_variable_duplicate"),
  @SerializedName("template_version_variable_default_type_mismatch")
  TEMPLATE_VERSION_VARIABLE_DEFAULT_TYPE_MISMATCH(
      "template_version_variable_default_type_mismatch"),
  @SerializedName("template_version_variable_default_too_large")
  TEMPLATE_VERSION_VARIABLE_DEFAULT_TOO_LARGE("template_version_variable_default_too_large"),
  @SerializedName("template_version_subject_empty")
  TEMPLATE_VERSION_SUBJECT_EMPTY("template_version_subject_empty"),
  @SerializedName("template_version_html_empty")
  TEMPLATE_VERSION_HTML_EMPTY("template_version_html_empty"),
  @SerializedName("template_version_placeholder_unsupported")
  TEMPLATE_VERSION_PLACEHOLDER_UNSUPPORTED("template_version_placeholder_unsupported"),
  @SerializedName("template_version_unsubscribe_placeholder_missing")
  TEMPLATE_VERSION_UNSUBSCRIBE_PLACEHOLDER_MISSING(
      "template_version_unsubscribe_placeholder_missing"),
  @SerializedName("template_version_too_large")
  TEMPLATE_VERSION_TOO_LARGE("template_version_too_large"),
  @SerializedName("template_version_too_many_properties")
  TEMPLATE_VERSION_TOO_MANY_PROPERTIES("template_version_too_many_properties"),
  @SerializedName("template_version_undeclared_variable")
  TEMPLATE_VERSION_UNDECLARED_VARIABLE("template_version_undeclared_variable"),
  @SerializedName("template_version_undefined_property")
  TEMPLATE_VERSION_UNDEFINED_PROPERTY("template_version_undefined_property"),
  @SerializedName("template_version_rendered_too_large")
  TEMPLATE_VERSION_RENDERED_TOO_LARGE("template_version_rendered_too_large"),
  /** A value this SDK version does not know yet; {@link #value()} returns null. */
  UNKNOWN(null);

  private final String value;

  TemplateRenderRefusalCode(String value) {
    this.value = value;
  }

  public String value() {
    return value;
  }

  public static TemplateRenderRefusalCode fromValue(String value) {
    for (var e : values()) if (e != UNKNOWN && e.value.equals(value)) return e;
    return UNKNOWN;
  }
}
