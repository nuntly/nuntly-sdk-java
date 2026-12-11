package com.nuntly.sdk.resources;

import com.nuntly.sdk.*;
import com.nuntly.sdk.models.*;
import com.nuntly.sdk.resources.segments.*;
import java.util.*;

public final class Segments extends Resource {
  private SegmentsMembers members;

  public Segments(NuntlyClient client) {
    super(client);
  }

  public SegmentsMembers members() {
    if (members == null) members = new SegmentsMembers(client);
    return members;
  }

  /**
   * Creates a segment, a named group of contacts such as beta users or VIP customers. Add contacts
   * to it, then send a broadcast to that group only.
   */
  public SegmentResponse create(CreateSegmentRequest body) {
    return create(body, RequestOptions.none());
  }

  public SegmentResponse create(CreateSegmentRequest body, RequestOptions opts) {
    return client.post("/segments", body, SegmentResponse.class, opts);
  }

  /**
   * Deletes a segment and empties it, without deleting its contacts. Refused until every broadcast
   * that targets the segment is sent or failed.
   */
  public IdResponse delete(String segmentId) {
    return delete(segmentId, RequestOptions.none());
  }

  public IdResponse delete(String segmentId, RequestOptions opts) {
    return client.delete(
        "/segments/" + pathParam("segmentId", segmentId) + "", IdResponse.class, opts);
  }

  /**
   * Lists the segments of your organization, newest first. A segment lets a broadcast reach one
   * group of contacts instead of your whole audience.
   */
  public CursorPage<SegmentsResponseItem> list(SegmentsListParams params) {
    return list(params, RequestOptions.none());
  }

  public CursorPage<SegmentsResponseItem> list(SegmentsListParams params, RequestOptions opts) {
    var query = new HashMap<String, Object>();
    params.cursor().ifPresent(v -> query.put("cursor", v));
    params.limit().ifPresent(v -> query.put("limit", v));
    return client.list("/segments", SegmentsResponseItem.class, query, opts);
  }

  public CursorPage<SegmentsResponseItem> list() {
    return list(SegmentsListParams.builder().build());
  }

  public CursorPage<SegmentsResponseItem> list(RequestOptions opts) {
    return list(SegmentsListParams.builder().build(), opts);
  }

  /**
   * Retrieves a segment with its name and the dates it was created and last changed. List its
   * members to see which contacts a broadcast would reach.
   */
  public SegmentResponse retrieve(String segmentId) {
    return retrieve(segmentId, RequestOptions.none());
  }

  public SegmentResponse retrieve(String segmentId, RequestOptions opts) {
    return client.get(
        "/segments/" + pathParam("segmentId", segmentId) + "", SegmentResponse.class, opts);
  }

  /**
   * Renames a segment. Each segment name is unique in your organization, so a name already used by
   * another segment is refused. Its members are kept.
   */
  public IdResponse update(String segmentId, UpdateSegmentRequest body) {
    return update(segmentId, body, RequestOptions.none());
  }

  public IdResponse update(String segmentId, UpdateSegmentRequest body, RequestOptions opts) {
    return client.patch(
        "/segments/" + pathParam("segmentId", segmentId) + "", body, IdResponse.class, opts);
  }
}
