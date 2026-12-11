package com.nuntly.sdk.models;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonSyntaxException;
import com.google.gson.annotations.JsonAdapter;
import java.lang.reflect.Type;

/** One of the records nested in this interface, chosen by its {@code type}. */
@JsonAdapter(ContactImportUnresolvedReference.Deserializer.class)
public sealed interface ContactImportUnresolvedReference {
  public record Segment(String id) implements ContactImportUnresolvedReference {}

  public record Topic(String id) implements ContactImportUnresolvedReference {}

  /**
   * @param name The property name as requested.
   */
  public record Property(String name) implements ContactImportUnresolvedReference {}

  /** A {@code type} this SDK version does not know yet. */
  record Unknown(String type) implements ContactImportUnresolvedReference {}

  final class Deserializer implements JsonDeserializer<ContactImportUnresolvedReference> {
    @Override
    public ContactImportUnresolvedReference deserialize(
        JsonElement json, Type type, JsonDeserializationContext context) {
      if (!json.isJsonObject()) {
        throw new JsonSyntaxException("ContactImportUnresolvedReference is not an object");
      }
      var discriminator = json.getAsJsonObject().get("type");
      if (discriminator == null || !discriminator.isJsonPrimitive()) {
        throw new JsonSyntaxException("ContactImportUnresolvedReference without a type");
      }
      var value = discriminator.getAsString();
      return switch (value) {
        case "segment" -> context.deserialize(json, Segment.class);
        case "topic" -> context.deserialize(json, Topic.class);
        case "property" -> context.deserialize(json, Property.class);
        default -> new Unknown(value);
      };
    }
  }
}
