package com.nuntly.sdk.resources.webhooks;

import com.nuntly.sdk.*;
import com.nuntly.sdk.models.*;
import java.util.*;

public final class WebhooksEventsDeliveries extends Resource {

  public WebhooksEventsDeliveries(NuntlyClient client) {
    super(client);
  }

  /**
   * Lists the delivery attempts of a webhook event to an endpoint, with the status, code (HTTP
   * status or a reason such as `dns_error`) and response of each.
   */
  public List<WebhookEventDeliveriesResponseItem> list(String id, String eventId) {
    return list(id, eventId, RequestOptions.none());
  }

  public List<WebhookEventDeliveriesResponseItem> list(
      String id, String eventId, RequestOptions opts) {
    return List.of(
        client.get(
            "/webhooks/"
                + pathParam("id", id)
                + "/events/"
                + pathParam("eventId", eventId)
                + "/deliveries",
            WebhookEventDeliveriesResponseItem[].class,
            opts));
  }
}
