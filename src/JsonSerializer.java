import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public final class JsonSerializer {
    private JsonSerializer() {}

    public static String toJson(Object obj) {
        if (obj == null) return "null";

        Class<?> cls = obj.getClass();
        List<String> parts = new ArrayList<>();

        for (Field f : cls.getDeclaredFields()) {
            if (!f.isAnnotationPresent(JsonField.class)) continue;

            JsonField ann = f.getAnnotation(JsonField.class);
            String jsonName = escape(ann.name());

            try {
                f.setAccessible(true);
                Object value = f.get(obj);
                parts.add("\"" + jsonName + "\": " + formatValue(value));
            } catch (IllegalAccessException e) {
                parts.add("\"" + jsonName + "\": null");
            }
        }
        return "{" + String.join(", ", parts) + "}";
    }

    private static String formatValue(Object v) {
        if (v == null) return "null";
        if (v instanceof Number || v instanceof Boolean) return String.valueOf(v);
        if (v instanceof Character) return "\"" + escape(String.valueOf(v)) + "\"";
        if (v instanceof String) return "\"" + escape((String) v) + "\"";

        if (v.getClass().isArray()) {
            int len = Array.getLength(v);
            List<String> items = new ArrayList<>(len);
            for (int i = 0; i < len; i++) {
                items.add(formatValue(Array.get(v, i)));
            }
            return "[" + String.join(", ", items) + "]";
        }

        if (v instanceof Iterable<?>) {
            List<String> items = new ArrayList<>();
            for (Object item : (Iterable<?>) v) {
                items.add(formatValue(item));
            }
            return "[" + String.join(", ", items) + "]";
        }

        return "\"" + escape(String.valueOf(v)) + "\"";
    }

    private static String escape(String s) {
        return s
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }
}
