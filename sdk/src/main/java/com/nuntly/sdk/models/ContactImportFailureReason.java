package com.nuntly.sdk.models;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.nuntly.sdk.OpenEnumTypeAdapterFactory;

@JsonAdapter(OpenEnumTypeAdapterFactory.class)
public enum ContactImportFailureReason {
  @SerializedName("invalid_format")
  INVALID_FORMAT("invalid_format"),
  @SerializedName("file_too_large")
  FILE_TOO_LARGE("file_too_large"),
  @SerializedName("processing_timeout")
  PROCESSING_TIMEOUT("processing_timeout"),
  /** A value this SDK version does not know yet; {@link #value()} returns null. */
  UNKNOWN(null);

  private final String value;

  ContactImportFailureReason(String value) {
    this.value = value;
  }

  public String value() {
    return value;
  }

  public static ContactImportFailureReason fromValue(String value) {
    for (var e : values()) if (e != UNKNOWN && e.value.equals(value)) return e;
    return UNKNOWN;
  }
}
