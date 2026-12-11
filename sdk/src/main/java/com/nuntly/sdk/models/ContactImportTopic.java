package com.nuntly.sdk.models;

/**
 * @param id The id of a topic.
 * @param state The subscribe/unsubscribe state.
 */
public record ContactImportTopic(String id, TopicMembershipState state) {

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private String id;
    private TopicMembershipState state;

    /** The id of a topic. */
    public Builder id(String id) {
      this.id = id;
      return this;
    }

    /** The subscribe/unsubscribe state. */
    public Builder state(TopicMembershipState state) {
      this.state = state;
      return this;
    }

    public ContactImportTopic build() {
      return new ContactImportTopic(id, state);
    }
  }
}
