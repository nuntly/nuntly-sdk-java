package com.nuntly.sdk.models;

import java.util.Optional;

/**
 * @param receivedAt When the file was received.
 * @param size The size of the received file, in bytes.
 * @param sha256 The SHA-256 of the file, in lowercase hexadecimal. Null until the whole file is
 *     read.
 */
public record ContactImportFile(String receivedAt, long size, Optional<String> sha256) {}
