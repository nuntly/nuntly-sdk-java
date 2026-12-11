package com.nuntly.sdk.models;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.nuntly.sdk.OpenEnumTypeAdapterFactory;

@JsonAdapter(OpenEnumTypeAdapterFactory.class)
public enum ContactImportStatus {
  @SerializedName("awaiting_upload")
  AWAITING_UPLOAD("awaiting_upload"),
  @SerializedName("processing")
  PROCESSING("processing"),
  @SerializedName("completed")
  COMPLETED("completed"),
  @SerializedName("failed")
  FAILED("failed"),
  @SerializedName("expired")
  EXPIRED("expired"),
  @SerializedName("canceled")
  CANCELED("canceled"),
  /** A value this SDK version does not know yet; {@link #value()} returns null. */
  UNKNOWN(null);

  private final String value;

  ContactImportStatus(String value) {
    this.value = value;
  }

  public String value() {
    return value;
  }

  public static ContactImportStatus fromValue(String value) {
    for (var e : values()) if (e != UNKNOWN && e.value.equals(value)) return e;
    return UNKNOWN;
  }
}
