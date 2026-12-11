package com.nuntly.sdk.models;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.nuntly.sdk.OpenEnumTypeAdapterFactory;

@JsonAdapter(OpenEnumTypeAdapterFactory.class)
public enum ContactImportInitiatorType {
  @SerializedName("api_key")
  API_KEY("api_key"),
  @SerializedName("user")
  USER("user"),
  @SerializedName("connected_app")
  CONNECTED_APP("connected_app"),
  /** A value this SDK version does not know yet; {@link #value()} returns null. */
  UNKNOWN(null);

  private final String value;

  ContactImportInitiatorType(String value) {
    this.value = value;
  }

  public String value() {
    return value;
  }

  public static ContactImportInitiatorType fromValue(String value) {
    for (var e : values()) if (e != UNKNOWN && e.value.equals(value)) return e;
    return UNKNOWN;
  }
}
