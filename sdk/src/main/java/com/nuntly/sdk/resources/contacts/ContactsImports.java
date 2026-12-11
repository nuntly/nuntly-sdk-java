package com.nuntly.sdk.resources.contacts;

import com.nuntly.sdk.*;
import com.nuntly.sdk.models.*;
import java.util.*;

public final class ContactsImports extends Resource {

  public ContactsImports(NuntlyClient client) {
    super(client);
  }

  /**
   * Starts a contact import from a CSV file and returns where to upload it. Post the upload form
   * fields, then the file of up to 20 MB, before the link expires.
   */
  public CreateContactImportResponse create(CreateContactImportRequest body) {
    return create(body, IdempotentRequestOptions.none());
  }

  public CreateContactImportResponse create(
      CreateContactImportRequest body, IdempotentRequestOptions opts) {
    return postIdempotent("/contacts/imports", body, CreateContactImportResponse.class, opts);
  }

  /**
   * Lists your contact imports, most recent first, with the status, the file and how many rows were
   * added, updated, skipped or failed in each.
   */
  public CursorPage<ContactImportsResponseItem> list(ContactsImportsListParams params) {
    return list(params, RequestOptions.none());
  }

  public CursorPage<ContactImportsResponseItem> list(
      ContactsImportsListParams params, RequestOptions opts) {
    var query = new HashMap<String, Object>();
    params.cursor().ifPresent(v -> query.put("cursor", v));
    params.limit().ifPresent(v -> query.put("limit", v));
    return client.list("/contacts/imports", ContactImportsResponseItem.class, query, opts);
  }

  public CursorPage<ContactImportsResponseItem> list() {
    return list(ContactsImportsListParams.builder().build());
  }

  public CursorPage<ContactImportsResponseItem> list(RequestOptions opts) {
    return list(ContactsImportsListParams.builder().build(), opts);
  }

  /**
   * Retrieves a contact import to follow its progress: its status, its file, and how many rows were
   * added, updated, skipped or failed.
   */
  public ContactImportResponse retrieve(String importId) {
    return retrieve(importId, RequestOptions.none());
  }

  public ContactImportResponse retrieve(String importId, RequestOptions opts) {
    return client.get(
        "/contacts/imports/" + pathParam("importId", importId) + "",
        ContactImportResponse.class,
        opts);
  }
}
