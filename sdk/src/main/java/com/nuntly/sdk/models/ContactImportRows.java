package com.nuntly.sdk.models;

import java.util.Optional;

/**
 * @param total The number of data rows. Null until the file structure is checked.
 * @param created Rows that created a contact.
 * @param updated Rows that updated an existing contact.
 * @param skipped Rows left unchanged because the contact exists and onConflict is skip.
 * @param failed Rows that wrote nothing.
 */
public record ContactImportRows(
    Optional<Long> total, long created, long updated, long skipped, long failed) {}
