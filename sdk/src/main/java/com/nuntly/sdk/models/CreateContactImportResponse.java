package com.nuntly.sdk.models;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * @param id The id of the contact import.
 * @param status The lifecycle state of the import.
 * @param failureReason Why the import failed.
 * @param onConflict What to do with a row whose address matches an existing contact: update it
 *     (upsert) or leave it unchanged (skip).
 * @param format The file format.
 * @param declaredFileSize The size of the file you will upload, in bytes, at most 20971520. The
 *     upload accepts no larger file.
 * @param columnMapping Maps a header of the file to its target. Headers are compared after removing
 *     surrounding whitespace, letter case significant. Exactly one header maps to the email.
 *     Unmapped columns are ignored.
 * @param file The received file. Null until processing starts.
 * @param unresolvedReferences Requested segments, topics or properties that no longer existed while
 *     the import was processed. They were skipped.
 * @param initiator Who created the import.
 * @param consentConfirmedAt When consent for the imported contacts was confirmed.
 * @param processingStartedAt When processing started.
 * @param finishedAt When the import reached its final state.
 * @param createdAt Date at which the object was created (ISO 8601 format)
 * @param updatedAt Date at which the object was updated (ISO 8601 format)
 * @param uploadUrl Where to post the file, as a multipart form.
 * @param uploadFormFields Form fields to post before the file, unchanged. The file must be the last
 *     field.
 * @param expiresAt After this time the upload is refused.
 */
public record CreateContactImportResponse(
    String id,
    ContactImportStatus status,
    Optional<ContactImportFailureReason> failureReason,
    ContactImportOnConflict onConflict,
    String format,
    Optional<Long> declaredFileSize,
    Map<String, ContactImportColumnTarget> columnMapping,
    List<ContactImportSegment> segments,
    List<ContactImportTopic> topics,
    Optional<ContactImportFile> file,
    ContactImportRows rows,
    List<ContactImportUnresolvedReference> unresolvedReferences,
    ContactImportInitiator initiator,
    Optional<String> consentConfirmedAt,
    Optional<String> processingStartedAt,
    Optional<String> finishedAt,
    String createdAt,
    String updatedAt,
    String uploadUrl,
    Map<String, String> uploadFormFields,
    String expiresAt) {}
