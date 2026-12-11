package com.nuntly.sdk.resources;

import com.nuntly.sdk.*;
import com.nuntly.sdk.models.*;
import com.nuntly.sdk.resources.contacts.*;
import java.util.*;

public final class Contacts extends Resource {
  private ContactsImports imports;
  private ContactsSegments segments;
  private ContactsTopics topics;

  public Contacts(NuntlyClient client) {
    super(client);
  }

  public ContactsImports imports() {
    if (imports == null) imports = new ContactsImports(client);
    return imports;
  }

  public ContactsSegments segments() {
    if (segments == null) segments = new ContactsSegments(client);
    return segments;
  }

  public ContactsTopics topics() {
    if (topics == null) topics = new ContactsTopics(client);
    return topics;
  }

  /**
   * Adds a contact to your audience from an email address, with optional property values to
   * personalize your broadcasts. Each address is unique.
   */
  public ContactResponse create(CreateContactRequest body) {
    return create(body, RequestOptions.none());
  }

  public ContactResponse create(CreateContactRequest body, RequestOptions opts) {
    return client.post("/contacts", body, ContactResponse.class, opts);
  }

  /**
   * Removes a contact from your audience for good. Past broadcasts keep its address in their
   * recipient list until your retention window ends.
   */
  public IdResponse delete(String contactId) {
    return delete(contactId, RequestOptions.none());
  }

  public IdResponse delete(String contactId, RequestOptions opts) {
    return client.delete(
        "/contacts/" + pathParam("contactId", contactId) + "", IdResponse.class, opts);
  }

  /**
   * Lists the contacts of your organization, newest first, with their email address and dates.
   * Retrieve a contact to read its property values.
   */
  public CursorPage<ContactsResponseItem> list(ContactsListParams params) {
    return list(params, RequestOptions.none());
  }

  public CursorPage<ContactsResponseItem> list(ContactsListParams params, RequestOptions opts) {
    var query = new HashMap<String, Object>();
    params.cursor().ifPresent(v -> query.put("cursor", v));
    params.limit().ifPresent(v -> query.put("limit", v));
    return client.list("/contacts", ContactsResponseItem.class, query, opts);
  }

  public CursorPage<ContactsResponseItem> list() {
    return list(ContactsListParams.builder().build());
  }

  public CursorPage<ContactsResponseItem> list(RequestOptions opts) {
    return list(ContactsListParams.builder().build(), opts);
  }

  /**
   * Retrieves a contact with its email address, the dates it was added and last changed, and the
   * property values used to personalize your broadcasts.
   */
  public ContactResponse retrieve(String contactId) {
    return retrieve(contactId, RequestOptions.none());
  }

  public ContactResponse retrieve(String contactId, RequestOptions opts) {
    return client.get(
        "/contacts/" + pathParam("contactId", contactId) + "", ContactResponse.class, opts);
  }

  /**
   * Changes the property values of a contact, or removes one with a null value. The email address
   * of a contact cannot change after it is added.
   */
  public IdResponse update(String contactId, UpdateContactRequest body) {
    return update(contactId, body, RequestOptions.none());
  }

  public IdResponse update(String contactId, UpdateContactRequest body, RequestOptions opts) {
    return client.patch(
        "/contacts/" + pathParam("contactId", contactId) + "", body, IdResponse.class, opts);
  }
}
