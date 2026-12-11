package com.nuntly.sdk.models;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.JsonSyntaxException;
import com.google.gson.annotations.JsonAdapter;
import java.lang.reflect.Type;

/** One of the records nested in this interface, chosen by its {@code type}. */
@JsonAdapter(ContactImportColumnTarget.Adapter.class)
public sealed interface ContactImportColumnTarget {
  public record Email() implements ContactImportColumnTarget {}

  public record Unsubscribed() implements ContactImportColumnTarget {}

  public record Property(String name) implements ContactImportColumnTarget {

    public static Builder builder() {
      return new Builder();
    }

    public static final class Builder {
      private String name;

      public Builder name(String name) {
        this.name = name;
        return this;
      }

      public ContactImportColumnTarget.Property build() {
        return new ContactImportColumnTarget.Property(name);
      }
    }
  }

  /** A {@code type} this SDK version does not know yet. */
  record Unknown(String type) implements ContactImportColumnTarget {}

  final class Adapter
      implements JsonSerializer<ContactImportColumnTarget>,
          JsonDeserializer<ContactImportColumnTarget> {
    @Override
    public JsonElement serialize(
        ContactImportColumnTarget src, Type type, JsonSerializationContext context) {
      var json = new JsonObject();
      var value =
          switch (src) {
            case Email variant -> "email";
            case Unsubscribed variant -> "unsubscribed";
            case Property variant -> "property";
            case Unknown unknown -> unknown.type();
          };
      json.addProperty("type", value);
      if (!(src instanceof Unknown)) {
        context
            .serialize(src, src.getClass())
            .getAsJsonObject()
            .entrySet()
            .forEach(e -> json.add(e.getKey(), e.getValue()));
      }
      return json;
    }

    @Override
    public ContactImportColumnTarget deserialize(
        JsonElement json, Type type, JsonDeserializationContext context) {
      if (!json.isJsonObject()) {
        throw new JsonSyntaxException("ContactImportColumnTarget is not an object");
      }
      var discriminator = json.getAsJsonObject().get("type");
      if (discriminator == null || !discriminator.isJsonPrimitive()) {
        throw new JsonSyntaxException("ContactImportColumnTarget without a type");
      }
      var value = discriminator.getAsString();
      return switch (value) {
        case "email" -> context.deserialize(json, Email.class);
        case "unsubscribed" -> context.deserialize(json, Unsubscribed.class);
        case "property" -> context.deserialize(json, Property.class);
        default -> new Unknown(value);
      };
    }
  }
}
