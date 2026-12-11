package com.nuntly.sdk.models;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 *
 *
 * <pre>{@code
 * var response = nuntly.contacts().imports().create(CreateContactImportRequest.builder()
 *     .columnMapping(java.util.Map.of("E-mail", new ContactImportColumnTarget.Email(), "Plan", ContactImportColumnTarget.Property.builder().name("plan").build()))
 *     .build());
 * }</pre>
 *
 * @param onConflict What to do with a row whose address matches an existing contact: update it
 *     (upsert) or leave it unchanged (skip). Defaults to upsert.
 * @param format The file format. Defaults to csv.
 * @param declaredFileSize The size of the file you will upload, in bytes, at most 20971520. The
 *     upload accepts no larger file.
 * @param columnMapping Maps a header of the file to its target. Headers are compared after removing
 *     surrounding whitespace, letter case significant. Exactly one header maps to the email.
 *     Unmapped columns are ignored.
 * @param segments Segments every imported contact is added to, at most 25. Duplicates are
 *     collapsed.
 * @param topics Topic states applied to every imported contact, at most 25. Identical entries are
 *     collapsed; a topic listed with two states is refused.
 */
public record CreateContactImportRequest(
    Optional<ContactImportOnConflict> onConflict,
    Optional<String> format,
    Optional<Long> declaredFileSize,
    Map<String, ContactImportColumnTarget> columnMapping,
    List<ContactImportSegment> segments,
    List<ContactImportTopic> topics) {

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ContactImportOnConflict onConflict;
    private String format;
    private Long declaredFileSize;
    private Map<String, ContactImportColumnTarget> columnMapping;
    private List<ContactImportSegment> segments;
    private List<ContactImportTopic> topics;

    /**
     * What to do with a row whose address matches an existing contact: update it (upsert) or leave
     * it unchanged (skip). Defaults to upsert.
     */
    public Builder onConflict(ContactImportOnConflict onConflict) {
      this.onConflict = onConflict;
      return this;
    }

    /** The file format. Defaults to csv. */
    public Builder format(String format) {
      this.format = format;
      return this;
    }

    /**
     * The size of the file you will upload, in bytes, at most 20971520. The upload accepts no
     * larger file.
     */
    public Builder declaredFileSize(Long declaredFileSize) {
      this.declaredFileSize = declaredFileSize;
      return this;
    }

    /**
     * Maps a header of the file to its target. Headers are compared after removing surrounding
     * whitespace, letter case significant. Exactly one header maps to the email. Unmapped columns
     * are ignored.
     */
    public Builder columnMapping(Map<String, ContactImportColumnTarget> columnMapping) {
      this.columnMapping = columnMapping;
      return this;
    }

    /** Segments every imported contact is added to, at most 25. Duplicates are collapsed. */
    public Builder segments(List<ContactImportSegment> segments) {
      this.segments = segments;
      return this;
    }

    /**
     * Topic states applied to every imported contact, at most 25. Identical entries are collapsed;
     * a topic listed with two states is refused.
     */
    public Builder topics(List<ContactImportTopic> topics) {
      this.topics = topics;
      return this;
    }

    public CreateContactImportRequest build() {
      return new CreateContactImportRequest(
          Optional.ofNullable(onConflict),
          Optional.ofNullable(format),
          Optional.ofNullable(declaredFileSize),
          columnMapping,
          segments,
          topics);
    }
  }
}
