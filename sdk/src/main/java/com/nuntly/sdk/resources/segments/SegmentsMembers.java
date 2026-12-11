package com.nuntly.sdk.resources.segments;

import com.nuntly.sdk.*;
import com.nuntly.sdk.models.*;
import java.util.*;

public final class SegmentsMembers extends Resource {

  public SegmentsMembers(NuntlyClient client) {
    super(client);
  }

  /**
   * Lists the contacts in a segment, most recently added first. These are the contacts a broadcast
   * sent to this segment will reach.
   */
  public CursorPage<SegmentMembersResponseItem> list(
      String segmentId, SegmentsMembersListParams params) {
    return list(segmentId, params, RequestOptions.none());
  }

  public CursorPage<SegmentMembersResponseItem> list(
      String segmentId, SegmentsMembersListParams params, RequestOptions opts) {
    var query = new HashMap<String, Object>();
    params.cursor().ifPresent(v -> query.put("cursor", v));
    params.limit().ifPresent(v -> query.put("limit", v));
    return client.list(
        "/segments/" + pathParam("segmentId", segmentId) + "/members",
        SegmentMembersResponseItem.class,
        query,
        opts);
  }

  public CursorPage<SegmentMembersResponseItem> list(String segmentId) {
    return list(segmentId, SegmentsMembersListParams.builder().build());
  }

  public CursorPage<SegmentMembersResponseItem> list(String segmentId, RequestOptions opts) {
    return list(segmentId, SegmentsMembersListParams.builder().build(), opts);
  }
}
