package com.nuntly.sdk.models;

public record DomainDeletedEvent(String id, String createdAt, String type, DomainEventData data)
    implements WebhookEvent {}
