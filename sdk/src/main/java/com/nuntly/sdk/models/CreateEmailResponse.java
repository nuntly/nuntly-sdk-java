package com.nuntly.sdk.models;

/**
 * @param id The id of the email
 * @param status The status of the email. See https://nuntly.com/docs/guides/email-status for how it
 *     is derived when an email has several recipients.
 */
public record CreateEmailResponse(String id, EmailStatus status) {}
