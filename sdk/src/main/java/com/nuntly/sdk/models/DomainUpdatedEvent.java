package com.nuntly.sdk.models;

public record DomainUpdatedEvent(String id, String createdAt, String type, DomainEventData data)
    implements WebhookEvent {}
