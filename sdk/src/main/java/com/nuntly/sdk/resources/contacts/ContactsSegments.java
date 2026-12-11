package com.nuntly.sdk.resources.contacts;

import com.nuntly.sdk.*;
import com.nuntly.sdk.models.*;
import java.util.*;

public final class ContactsSegments extends Resource {

  public ContactsSegments(NuntlyClient client) {
    super(client);
  }

  /**
   * Adds a contact to a segment so the broadcasts sent to that segment reach it. Adding a contact
   * that is already a member changes nothing.
   */
  public ContactSegmentMembershipResponse add(String contactId, String segmentId) {
    return add(contactId, segmentId, RequestOptions.none());
  }

  public ContactSegmentMembershipResponse add(
      String contactId, String segmentId, RequestOptions opts) {
    return client.post(
        "/contacts/"
            + pathParam("contactId", contactId)
            + "/segments/"
            + pathParam("segmentId", segmentId)
            + "",
        null,
        ContactSegmentMembershipResponse.class,
        opts);
  }

  /**
   * Lists every segment a contact belongs to, with the date it was added to each one, to see which
   * segment broadcasts can reach the contact.
   */
  public List<ContactSegmentsResponseItem> list(String contactId) {
    return list(contactId, RequestOptions.none());
  }

  public List<ContactSegmentsResponseItem> list(String contactId, RequestOptions opts) {
    return List.of(
        client.get(
            "/contacts/" + pathParam("contactId", contactId) + "/segments",
            ContactSegmentsResponseItem[].class,
            opts));
  }

  /**
   * Removes a contact from a segment, so the broadcasts sent to that segment no longer reach it.
   * The contact and the segment are both kept.
   */
  public ContactSegmentMembershipIdResponse remove(String contactId, String segmentId) {
    return remove(contactId, segmentId, RequestOptions.none());
  }

  public ContactSegmentMembershipIdResponse remove(
      String contactId, String segmentId, RequestOptions opts) {
    return client.delete(
        "/contacts/"
            + pathParam("contactId", contactId)
            + "/segments/"
            + pathParam("segmentId", segmentId)
            + "",
        ContactSegmentMembershipIdResponse.class,
        opts);
  }

  /**
   * Checks whether a contact belongs to a segment. Returns the date the contact was added, or a not
   * found error when it is not a member.
   */
  public ContactSegmentMembershipResponse retrieve(String contactId, String segmentId) {
    return retrieve(contactId, segmentId, RequestOptions.none());
  }

  public ContactSegmentMembershipResponse retrieve(
      String contactId, String segmentId, RequestOptions opts) {
    return client.get(
        "/contacts/"
            + pathParam("contactId", contactId)
            + "/segments/"
            + pathParam("segmentId", segmentId)
            + "",
        ContactSegmentMembershipResponse.class,
        opts);
  }
}
