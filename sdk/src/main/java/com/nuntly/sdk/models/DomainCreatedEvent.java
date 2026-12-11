package com.nuntly.sdk.models;

public record DomainCreatedEvent(String id, String createdAt, String type, DomainEventData data)
    implements WebhookEvent {}
