package com.nuntly.sdk.resources;

import com.nuntly.sdk.*;
import com.nuntly.sdk.models.*;
import java.util.*;

public final class ContactProperties extends Resource {

  public ContactProperties(NuntlyClient client) {
    super(client);
  }

  /**
   * Creates a contact property, such as a plan or a first name, to store on your contacts and use
   * in your templates. Its name and type are final.
   */
  public ContactPropertyResponse create(CreateContactPropertyRequest body) {
    return create(body, RequestOptions.none());
  }

  public ContactPropertyResponse create(CreateContactPropertyRequest body, RequestOptions opts) {
    return client.post("/contact-properties", body, ContactPropertyResponse.class, opts);
  }

  /**
   * Deletes a contact property you no longer use. Refused while a contact still has a value for it,
   * so clear those values from your contacts first.
   */
  public IdResponse delete(String contactPropertyId) {
    return delete(contactPropertyId, RequestOptions.none());
  }

  public IdResponse delete(String contactPropertyId, RequestOptions opts) {
    return client.delete(
        "/contact-properties/" + pathParam("contactPropertyId", contactPropertyId) + "",
        IdResponse.class,
        opts);
  }

  /**
   * Lists the contact properties of your organization: the fields you store on each contact to
   * personalize your broadcasts, newest first.
   */
  public CursorPage<ContactPropertiesResponseItem> list(ContactPropertiesListParams params) {
    return list(params, RequestOptions.none());
  }

  public CursorPage<ContactPropertiesResponseItem> list(
      ContactPropertiesListParams params, RequestOptions opts) {
    var query = new HashMap<String, Object>();
    params.cursor().ifPresent(v -> query.put("cursor", v));
    params.limit().ifPresent(v -> query.put("limit", v));
    return client.list("/contact-properties", ContactPropertiesResponseItem.class, query, opts);
  }

  public CursorPage<ContactPropertiesResponseItem> list() {
    return list(ContactPropertiesListParams.builder().build());
  }

  public CursorPage<ContactPropertiesResponseItem> list(RequestOptions opts) {
    return list(ContactPropertiesListParams.builder().build(), opts);
  }

  /**
   * Retrieves a contact property with its name, its type, its description and the default value
   * that new contacts get when they do not set it.
   */
  public ContactPropertyResponse retrieve(String contactPropertyId) {
    return retrieve(contactPropertyId, RequestOptions.none());
  }

  public ContactPropertyResponse retrieve(String contactPropertyId, RequestOptions opts) {
    return client.get(
        "/contact-properties/" + pathParam("contactPropertyId", contactPropertyId) + "",
        ContactPropertyResponse.class,
        opts);
  }

  /**
   * Changes the description or the default value of a contact property. Its name and its type are
   * set when you create it and cannot change.
   */
  public IdResponse update(String contactPropertyId, UpdateContactPropertyRequest body) {
    return update(contactPropertyId, body, RequestOptions.none());
  }

  public IdResponse update(
      String contactPropertyId, UpdateContactPropertyRequest body, RequestOptions opts) {
    return client.patch(
        "/contact-properties/" + pathParam("contactPropertyId", contactPropertyId) + "",
        body,
        IdResponse.class,
        opts);
  }
}
