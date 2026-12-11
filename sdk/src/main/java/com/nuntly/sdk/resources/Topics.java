package com.nuntly.sdk.resources;

import com.nuntly.sdk.*;
import com.nuntly.sdk.models.*;
import com.nuntly.sdk.resources.topics.*;
import java.util.*;

public final class Topics extends Resource {
  private TopicsMemberships memberships;

  public Topics(NuntlyClient client) {
    super(client);
  }

  public TopicsMemberships memberships() {
    if (memberships == null) memberships = new TopicsMemberships(client);
    return memberships;
  }

  /**
   * Creates a topic, such as a newsletter or product updates, that contacts can unsubscribe from
   * without leaving your other emails. All start subscribed.
   */
  public TopicResponse create(CreateTopicRequest body) {
    return create(body, RequestOptions.none());
  }

  public TopicResponse create(CreateTopicRequest body, RequestOptions opts) {
    return client.post("/topics", body, TopicResponse.class, opts);
  }

  /**
   * Deletes a topic. Refused while a contact is unsubscribed from it, or until every broadcast that
   * uses the topic is sent or failed.
   */
  public IdResponse delete(String topicId) {
    return delete(topicId, RequestOptions.none());
  }

  public IdResponse delete(String topicId, RequestOptions opts) {
    return client.delete("/topics/" + pathParam("topicId", topicId) + "", IdResponse.class, opts);
  }

  /**
   * Lists your topics, newest first. Topics let contacts unsubscribe from one kind of email, such
   * as a newsletter, and keep getting the others.
   */
  public CursorPage<TopicsResponseItem> list(TopicsListParams params) {
    return list(params, RequestOptions.none());
  }

  public CursorPage<TopicsResponseItem> list(TopicsListParams params, RequestOptions opts) {
    var query = new HashMap<String, Object>();
    params.cursor().ifPresent(v -> query.put("cursor", v));
    params.limit().ifPresent(v -> query.put("limit", v));
    return client.list("/topics", TopicsResponseItem.class, query, opts);
  }

  public CursorPage<TopicsResponseItem> list() {
    return list(TopicsListParams.builder().build());
  }

  public CursorPage<TopicsResponseItem> list(RequestOptions opts) {
    return list(TopicsListParams.builder().build(), opts);
  }

  /**
   * Retrieves a topic with its name and the dates it was created and last changed. List its
   * memberships to see who unsubscribed from it.
   */
  public TopicResponse retrieve(String topicId) {
    return retrieve(topicId, RequestOptions.none());
  }

  public TopicResponse retrieve(String topicId, RequestOptions opts) {
    return client.get("/topics/" + pathParam("topicId", topicId) + "", TopicResponse.class, opts);
  }

  /**
   * Renames a topic. Each topic name is unique in your organization, so a name already used by
   * another topic is refused. Subscriptions are kept.
   */
  public IdResponse update(String topicId, UpdateTopicRequest body) {
    return update(topicId, body, RequestOptions.none());
  }

  public IdResponse update(String topicId, UpdateTopicRequest body, RequestOptions opts) {
    return client.patch(
        "/topics/" + pathParam("topicId", topicId) + "", body, IdResponse.class, opts);
  }
}
