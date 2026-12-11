package com.nuntly.sdk.models;

/**
 * @param id The id of a segment.
 */
public record ContactImportSegment(String id) {

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private String id;

    /** The id of a segment. */
    public Builder id(String id) {
      this.id = id;
      return this;
    }

    public ContactImportSegment build() {
      return new ContactImportSegment(id);
    }
  }
}
