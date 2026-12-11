package com.nuntly.sdk.models;

/**
 * @param id The id of the API key or user. Kept after it is deleted.
 */
public record ContactImportInitiator(ContactImportInitiatorType type, String id) {}
