package com.applovin.impl.sdk.utils;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.applovin.impl.sdk.t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class JsonUtils {
    public JsonUtils() {
    }

    private static Object a(Object r1) {
        if (r1 != JSONObject.NULL) goto L7;
        return null;
    L7:
        if ((r1 instanceof JSONObject) == false) goto L11;
        return toStringObjectMap((JSONObject) r1);
    L11:
        if ((r1 instanceof JSONArray) == true) goto L13;
        return r1;
    L13:
        return toList((JSONArray) r1);
    }

    private static List a(JSONArray r2, List r3) {
        if (r2 != null) goto L4;
        return r3;
    L4:
        ArrayList r4 = new ArrayList(r2.length());
        int r0 = 0;
    L6:
        if (r0 >= r2.length()) goto L8;
        r4.add(a(r2.get(r0)));
        r0 = r0 + 1;
        goto L6
    L8:
        return r4;
    }

    public static boolean containsCaseInsensitiveString(String r4, JSONArray r5) {
        int r1 = 0;
    L14:
        if (r1 >= r5.length()) goto L12;
        Object r2 = r5.get(r1);     // Catch: JSONException -> L13
        if ((r2 instanceof String) == false) goto L11;
        if (((String) r2).equalsIgnoreCase(r4) == false) goto L11;
        return true;
    L11:
        r1 = r1 + 1;
    L12:
        return false;
    }

    public static boolean containsJSONObjectContainingInt(JSONArray r3, int r4, String r5) {
        if (r3 != null) goto L5;
    L17:
        return false;
    L5:
        if (r3.length() == 0) goto L17;
        int r1 = 0;
    L9:
        if (r1 >= r3.length()) goto L17;
        JSONObject r2 = r3.optJSONObject(r1);
        if (r2 == null) goto L16;
        if (r2.optInt(r5) != r4) goto L16;
        return true;
    L16:
        r1 = r1 + 1;
        goto L9
    }

    public static JSONArray deepCopy(JSONArray r4) {
        JSONArray r0 = new JSONArray();
        int r1 = 0;
    L4:
        if (r1 >= r4.length()) goto L15;
        Object r2 = r4.get(r1);     // Catch: JSONException -> L13
        if ((r2 instanceof JSONObject) == false) goto L10;
        r2 = deepCopy((JSONObject) r2);     // Catch: JSONException -> L13
    L8:
        r0.put(r1, r2);     // Catch: JSONException -> L13
    L14:
        r1 = r1 + 1;
        goto L4
    L10:
        if ((r2 instanceof JSONArray) == false) goto L8;
        r2 = deepCopy((JSONArray) r2);     // Catch: JSONException -> L13
    L13:
        t.l("JsonUtils", "Failed to copy over item at index " + r1 + " to JSONArray deep copy");
        goto L14
    L15:
        return r0;
    }

    public static JSONObject deepCopy(JSONObject r5) {
        JSONObject r0 = new JSONObject();
        Iterator<String> r1 = r5.keys();
    L4:
        if (r1.hasNext() == false) goto L15;
        String r2 = r1.next();
        Object r3 = r5.get(r2);     // Catch: JSONException -> L14
        if ((r3 instanceof JSONObject) == false) goto L11;
        r3 = deepCopy((JSONObject) r3);     // Catch: JSONException -> L14
    L9:
        r0.put(r2, r3);     // Catch: JSONException -> L14
        goto L4
    L11:
        if ((r3 instanceof JSONArray) == false) goto L9;
        r3 = deepCopy((JSONArray) r3);     // Catch: JSONException -> L14
    L14:
        t.l("JsonUtils", "Failed to copy over item for key '" + r2 + "' to JSONObject deep copy");
        goto L4
    L15:
        return r0;
    }

    public static JSONObject deserialize(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L10;
        return null;
    L10:
        return new JSONObject(r4);
    L7:
        th = move-exception;
        t.b("JsonUtils", "Failed to deserialize into JSON: " + r4, th);
        return null;
    }

    public static Boolean getBoolean(JSONObject r2, String r3, Boolean r4) {
        if (r2 != null) goto L4;
        return r4;
    L4:
        if (r2.has(r3) == false) goto L22;
        return Boolean.valueOf(r2.getBoolean(r3));
    L7:
        boolean r0 = true;
        if (r4 != null) goto L10;
    L12:
        int r5 = 0;
    L14:
        if (getInt(r2, r3, r5) > 0) goto L18;
        r0 = false;
    L18:
        return Boolean.valueOf(r0);
    L10:
        if (r4.booleanValue() == false) goto L12;
        r5 = 1;
        goto L14
    L22:
        return r4;
    }

    public static double getDouble(JSONObject r2, String r3, double r4) {
        if (r2 != null) goto L4;
        return r4;
    L4:
        if (r2.has(r3) == false) goto L13;
        return r2.getDouble(r3);
    L7:
        e = move-exception;
        t.b("JsonUtils", "Failed to retrieve double property for key = " + r3, e);
        return r4;
    L13:
        return r4;
    }

    public static float getFloat(JSONObject r3, String r4, float r5) {
        if (r3 != null) goto L4;
        return r5;
    L4:
        if (r3.has(r4) == false) goto L17;
        double r6 = r3.getDouble(r4);     // Catch: JSONException -> L11
        if ((-3.4028234663852886E38d) < r6) goto L9;
        return r5;
    L9:
        if (r6 < 3.4028234663852886E38d) goto L20;
        return r5;
    L20:
        return (float) r6;
    L11:
        e = move-exception;
        t.b("JsonUtils", "Failed to retrieve float property for key = " + r4, e);
        return r5;
    L17:
        return r5;
    }

    @Nullable
    public static Float getFloat(JSONObject r4, String r5, @Nullable Float r6) {
        if (r4 != null) goto L4;
        return r6;
    L4:
        if (r4.has(r5) == false) goto L17;
        double r0 = r4.getDouble(r5);     // Catch: JSONException -> L11
        if ((-3.4028234663852886E38d) < r0) goto L8;
        return r6;
    L8:
        if (r0 >= 3.4028234663852886E38d) goto L19;
        return Float.valueOf((float) r0);
    L19:
        return r6;
    L11:
        e = move-exception;
        t.b("JsonUtils", "Failed to retrieve float property for key = " + r5, e);
        return r6;
    L17:
        return r6;
    }

    public static int getInt(JSONObject r2, String r3, int r4) {
        if (r2 != null) goto L4;
        return r4;
    L4:
        if (r2.has(r3) == false) goto L13;
        return r2.getInt(r3);
    L7:
        e = move-exception;
        t.b("JsonUtils", "Failed to retrieve int property for key = " + r3, e);
        return r4;
    L13:
        return r4;
    }

    @Nullable
    public static Integer getInteger(@Nullable JSONObject r2, String r3, @Nullable Integer r4) {
        if (r2 != null) goto L4;
        return r4;
    L4:
        if (r2.has(r3) == false) goto L13;
        return Integer.valueOf(r2.getInt(r3));
    L7:
        e = move-exception;
        t.b("JsonUtils", "Failed to retrieve int property for key = " + r3, e);
        return r4;
    L13:
        return r4;
    }

    public static List<Integer> getIntegerList(JSONObject r1, String r2, List<Integer> r3) {
        JSONArray r4 = getJSONArray(r1, r2, null);
        if (r4 != null) goto L5;
        return r3;
    L5:
        return toIntegerList(r4);
    }

    public static JSONArray getJSONArray(Object r1) {
        if (r1 == null) goto L4;
        JSONArray r0 = new JSONArray();
        r0.put(r1);
        return r0;
    L4:
        return new JSONArray();
    }

    public static JSONArray getJSONArray(JSONObject r2, String r3, JSONArray r4) {
        if (r2 != null) goto L4;
        return r4;
    L4:
        if (r2.has(r3) == false) goto L13;
        return r2.getJSONArray(r3);
    L7:
        e = move-exception;
        t.b("JsonUtils", "Failed to retrieve JSON array for key = " + r3, e);
        return r4;
    L13:
        return r4;
    }

    public static JSONObject getJSONObject(JSONArray r2, int r3, JSONObject r4) {
        if (r2 != null) goto L4;
        return r4;
    L4:
        if (r3 >= r2.length()) goto L13;
        return r2.getJSONObject(r3);
    L7:
        e = move-exception;
        t.b("JsonUtils", "Failed to retrieve JSON object from array for index = " + r3, e);
        return r4;
    L13:
        return r4;
    }

    @Nullable
    public static JSONObject getJSONObject(JSONObject r1, String r2) {
        return getJSONObject(r1, r2, null);
    }

    @Nullable
    public static JSONObject getJSONObject(JSONObject r2, String r3, @Nullable JSONObject r4) {
        if (r2 != null) goto L4;
        return r4;
    L4:
        if (r2.has(r3) == false) goto L13;
        return r2.getJSONObject(r3);
    L7:
        e = move-exception;
        t.b("JsonUtils", "Failed to retrieve JSON property for key = " + r3, e);
        return r4;
    L13:
        return r4;
    }

    public static List getList(JSONObject r1, String r2, List r3) {
        JSONArray r4 = getJSONArray(r1, r2, null);     // Catch: JSONException -> L7
        if (r4 == null) goto L10;
        return toList(r4);
    L10:
        return r3;
    L11:
        return r3;
    }

    public static long getLong(JSONObject r2, String r3, long r4) {
        if (r2 != null) goto L4;
        return r4;
    L4:
        if (r2.has(r3) == false) goto L13;
        return r2.getLong(r3);
    L7:
        e = move-exception;
        t.b("JsonUtils", "Failed to retrieve long property for key = " + r3, e);
        return r4;
    L13:
        return r4;
    }

    public static Object getObject(JSONObject r2, String r3, Object r4) {
        if (r2 != null) goto L4;
        return r4;
    L4:
        if (r2.has(r3) == false) goto L14;
        Object r5 = r2.get(r3);     // Catch: JSONException -> L8
        if (r5 != null) goto L16;
        return r4;
    L16:
        return r5;
    L8:
        e = move-exception;
        t.b("JsonUtils", "Failed to retrieve Object for key = " + r3, e);
        return r4;
    L14:
        return r4;
    }

    public static Object getObjectAtIndex(JSONArray r2, int r3, Object r4) {
        if (r2 != null) goto L4;
        return r4;
    L4:
        if (r2.length() <= r3) goto L13;
        return r2.get(r3);
    L7:
        e = move-exception;
        t.b("JsonUtils", "Failed to retrieve object at index " + r3 + " for JSON array", e);
        return r4;
    L13:
        return r4;
    }

    public static String getString(JSONObject r2, String r3, String r4) {
        if (r2 == null) goto L12;
    L7:
        e = move-exception;
        t.b("JsonUtils", "Failed to retrieve string property for key = " + r3, e);
        return r4;
    L4:
        if (r2.has(r3) == false) goto L13;
        return r2.getString(r3);
    L13:
        return r4;
    L12:
        return r4;
    }

    public static List<String> getStringList(JSONObject r1, String r2, List<String> r3) {
        JSONArray r4 = getJSONArray(r1, r2, null);
        if (r4 != null) goto L5;
        return r3;
    L5:
        return toStringList(r4);
    }

    public static JSONObject jsonObjectFromJsonString(String r3, JSONObject r4) {
        return new JSONObject(r3);
    L4:
        e = move-exception;
        t.b("JsonUtils", "Failed to convert JSON string '" + r3 + "' to JSONObject", e);
        return r4;
    }

    public static String maybeConvertToIndentedString(String r1, int r2) {
        if (TextUtils.isEmpty(r1) == false) goto L8;
        return r1;
    L8:
        return new JSONObject(r1).toString(r2);
    L10:
        return r1;
    }

    public static String maybeConvertToIndentedString(JSONObject r1) {
        if (r1 != null) goto L10;
        return null;
    L10:
        return r1.toString(4);
    L9:
        return r1.toString();
    }

    public static <T> List<T> optList(JSONArray r0, List<T> r1) {
        return a(r0, r1);
    L4:
        return r1;
    }

    public static void putAll(JSONObject r2, Map<String, ?> r3) {
        if (r2 == null) goto L11;
        if (r3 == null) goto L17;
        Iterator<Map.Entry<String, ?>> r4 = r3.entrySet().iterator();
    L7:
        if (r4.hasNext() == false) goto L18;
        Map.Entry<String, ?> r0 = r4.next();
        String r1 = r0.getKey();
        Object r5 = r0.getValue();
        if (r5 == null) goto L7;
        putObject(r2, r1, r5);
        goto L7
    L18:
        return;
    L17:
        return;
    }

    public static void putAll(JSONObject r3, JSONObject r4) {
        if (r3 == null) goto L11;
        if (r4 == null) goto L17;
        Iterator<String> r0 = r4.keys();
    L7:
        if (r0.hasNext() == false) goto L18;
        String r1 = r0.next();
        Object r2 = getObject(r4, r1, null);
        if (r2 == null) goto L7;
        putObject(r3, r1, r2);
        goto L7
    L18:
        return;
    L17:
        return;
    }

    public static void putBoolean(JSONObject r1, String r2, boolean r3) {
        if (r1 == null) goto L10;
        r1.put(r2, r3);     // Catch: JSONException -> L5
        return;
    L5:
        e = move-exception;
        t.b("JsonUtils", "Failed to put boolean property for key = " + r2, e);
        return;
    }

    public static void putBooleanIfValid(JSONObject r1, String r2, Boolean r3) {
        if (StringUtils.isValidString(r2) == false) goto L7;
        if (r3 == null) goto L8;
        putBoolean(r1, r2, r3.booleanValue());
        return;
    L8:
        return;
    }

    public static void putDouble(JSONObject r0, String r1, double r2) {
        if (r0 == null) goto L10;
        r0.put(r1, r2);     // Catch: JSONException -> L5
        return;
    L5:
        e = move-exception;
        t.b("JsonUtils", "Failed to put double property for key = " + r1, e);
        return;
    }

    public static void putInt(JSONObject r1, String r2, int r3) {
        if (r1 == null) goto L10;
        r1.put(r2, r3);     // Catch: JSONException -> L5
        return;
    L5:
        e = move-exception;
        t.b("JsonUtils", "Failed to put int property for key = " + r2, e);
        return;
    }

    public static void putJSONObject(JSONObject r1, String r2, JSONObject r3) {
        if (r1 == null) goto L10;
        r1.put(r2, r3);     // Catch: JSONException -> L5
        return;
    L5:
        e = move-exception;
        t.b("JsonUtils", "Failed to put JSON property for key = " + r2, e);
        return;
    }

    public static void putJSONObjectIfValid(JSONObject r1, String r2, JSONObject r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.length() == 0) goto L9;
        putJSONObject(r1, r2, r3);
        return;
    }

    public static void putJsonArray(JSONObject r1, String r2, JSONArray r3) {
        if (r1 == null) goto L10;
        r1.put(r2, r3);     // Catch: JSONException -> L5
        return;
    L5:
        e = move-exception;
        t.b("JsonUtils", "Failed to put JSONArray property for key = " + r2, e);
        return;
    }

    public static void putJsonArrayIfValid(JSONObject r1, String r2, JSONArray r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.length() == 0) goto L9;
        putJsonArray(r1, r2, r3);
        return;
    }

    public static void putLong(JSONObject r0, String r1, long r2) {
        if (r0 == null) goto L10;
        r0.put(r1, r2);     // Catch: JSONException -> L5
        return;
    L5:
        e = move-exception;
        t.b("JsonUtils", "Failed to put long property for key = " + r1, e);
        return;
    }

    public static void putObject(JSONObject r1, String r2, Object r3) {
        if (r1 == null) goto L10;
        r1.put(r2, r3);     // Catch: JSONException -> L5
        return;
    L5:
        e = move-exception;
        t.b("JsonUtils", "Failed to put Object property for key = " + r2, e);
        return;
    }

    public static void putString(JSONObject r1, String r2, String r3) {
        if (r1 == null) goto L10;
        r1.put(r2, r3);     // Catch: JSONException -> L5
        return;
    L5:
        e = move-exception;
        t.b("JsonUtils", "Failed to put String property for key = " + r2, e);
        return;
    }

    public static void putStringIfValid(JSONArray r1, String r2) {
        if (StringUtils.isValidString(r2) == false) goto L6;
        r1.put(r2);
        return;
    }

    public static void putStringIfValid(JSONObject r1, String r2, String r3) {
        if (StringUtils.isValidString(r2) == true) goto L5;
        return;
    L5:
        if (StringUtils.isValidString(r3) == false) goto L9;
        putString(r1, r2, r3);
        return;
    }

    public static void removeObjectsForKeys(JSONObject r3, String[] r4) {
        int r0 = r4.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        r3.remove(r4[r1]);
        r1 = r1 + 1;
        goto L3
    }

    public static JSONObject shallowCopy(JSONObject r5) {
        JSONObject r0 = new JSONObject();
        Iterator<String> r1 = r5.keys();
    L4:
        if (r1.hasNext() == false) goto L9;
        String r2 = r1.next();
        r0.put(r2, r5.get(r2));     // Catch: JSONException -> L8
    L8:
        t.l("JsonUtils", "Failed to copy over item for key '" + r2 + "' to JSONObject copy");
        goto L4
    L9:
        return r0;
    }

    public static Bundle toBundle(Object r1) {
        if ((r1 instanceof JSONObject) == false) goto L6;
        JSONObject r2 = (JSONObject) r1;
    L12:
        return toBundle(r2);
    L6:
        if ((r1 instanceof String) == true) goto L14;
    L10:
        r2 = null;
        goto L12
    L14:
        r2 = new JSONObject((String) r1);     // Catch: JSONException -> L13
        goto L12
    }

    public static Bundle toBundle(JSONObject r8) {
        if (r8 == null) goto L45;
        if (r8.length() == 0) goto L45;
        Bundle r0 = new Bundle();
        Iterator<String> r1 = r8.keys();
    L8:
        if (r1.hasNext() == false) goto L43;
        String r2 = r1.next();
        if (r8.isNull(r2) == true) goto L11;
        Object r3 = r8.opt(r2);
        if ((r3 instanceof JSONObject) == true) goto L14;
        if ((r3 instanceof JSONArray) == true) goto L17;
        if ((r3 instanceof Boolean) == true) goto L30;
        if ((r3 instanceof String) == true) goto L33;
        if ((r3 instanceof Integer) == true) goto L36;
        if ((r3 instanceof Long) == true) goto L39;
        if ((r3 instanceof Double) == false) goto L8;
        r0.putDouble(r2, ((Double) r3).doubleValue());
        goto L8
    L39:
        r0.putLong(r2, ((Long) r3).longValue());
        goto L8
    L36:
        r0.putInt(r2, ((Integer) r3).intValue());
        goto L8
    L33:
        r0.putString(r2, (String) r3);
        goto L8
    L30:
        r0.putBoolean(r2, ((Boolean) r3).booleanValue());
        goto L8
    L17:
        JSONArray r4 = (JSONArray) r3;
        int r6 = 0;
        if (r4.length() == 0) goto L19;
        if ((getObjectAtIndex(r4, 0, null) instanceof String) == true) goto L22;
        r0.putParcelableArrayList(r2, toBundle(r4));
        goto L8
    L22:
        ArrayList<String> r5 = new ArrayList(r4.length());
    L24:
        if (r6 >= r4.length()) goto L26;
        r5.add((String) getObjectAtIndex(r4, r6, null));
        r6 = r6 + 1;
        goto L24
    L26:
        r0.putStringArrayList(r2, r5);
        goto L8
    L19:
        r0.putStringArrayList(r2, new ArrayList(0));
        goto L8
    L14:
        r0.putBundle(r2, toBundle((JSONObject) r3));
        goto L8
    L11:
        r0.putString(r2, null);
        goto L8
    L43:
        return r0;
    L45:
        return new Bundle();
    }

    public static ArrayList<Bundle> toBundle(JSONArray r3) {
        if (r3 == null) goto L12;
        if (r3.length() == 0) goto L12;
        ArrayList<Bundle> r0 = new ArrayList(r3.length());
        int r1 = 0;
    L8:
        if (r1 >= r3.length()) goto L10;
        r0.add(toBundle(r3.optJSONObject(r1)));
        r1 = r1 + 1;
        goto L8
    L10:
        return r0;
    L12:
        return new ArrayList();
    }

    public static List<Integer> toIntegerList(JSONArray r3) {
        ArrayList r0 = new ArrayList();
        int r1 = 0;
    L4:
        if (r1 >= r3.length()) goto L7;
        r0.add((Integer) r3.get(r1));     // Catch: Throwable -> L8
    L6:
        r1 = r1 + 1;
        goto L4
    L7:
        return r0;
    }

    public static <T> List<T> toList(JSONArray r1) throws JSONException {
        return a(r1, new ArrayList());
    }

    public static List<String> toStringList(JSONArray r3) {
        ArrayList r0 = new ArrayList();
        int r1 = 0;
    L4:
        if (r1 >= r3.length()) goto L7;
        r0.add((String) r3.get(r1));     // Catch: Throwable -> L8
    L6:
        r1 = r1 + 1;
        goto L4
    L7:
        return r0;
    }

    public static Map<String, String> toStringMap(JSONObject r4) throws JSONException {
        HashMap r0 = new HashMap();
        Iterator<String> r1 = r4.keys();
    L4:
        if (r1.hasNext() == false) goto L6;
        String r2 = r1.next();
        r0.put(r2, a(r4.get(r2)).toString());
        goto L4
    L6:
        return r0;
    }

    public static Map<String, Object> toStringObjectMap(String r3) {
        return toStringObjectMap(new JSONObject(r3));
    L4:
        e = move-exception;
        t.b("JsonUtils", "Failed to convert json string '" + r3 + "' to map", e);
        return new HashMap();
    }

    public static Map<String, Object> toStringObjectMap(JSONObject r4) throws JSONException {
        HashMap r0 = new HashMap();
        Iterator<String> r1 = r4.keys();
    L4:
        if (r1.hasNext() == false) goto L6;
        String r2 = r1.next();
        r0.put(r2, a(r4.get(r2)));
        goto L4
    L6:
        return r0;
    }

    public static Map<String, String> tryToStringMap(JSONObject r4) {
        HashMap r0 = new HashMap();
        Iterator<String> r1 = r4.keys();
    L4:
        if (r1.hasNext() == false) goto L13;
        String r2 = r1.next();
        Object r3 = a(r4.get(r2));     // Catch: Throwable -> L12
        if (r3 == null) goto L9;
        String r5 = r3.toString();     // Catch: Throwable -> L12
    L10:
        r0.put(r2, r5);     // Catch: Throwable -> L12
        goto L4
    L9:
        r5 = null;
        goto L10
    L13:
        return r0;
    }

    public static boolean valueExists(JSONArray r3, Object r4) {
        if (r3 == null) goto L14;
        if (r4 == null) goto L14;
        int r1 = 0;
    L8:
        if (r1 >= r3.length()) goto L14;
        if (r4.equals(getObjectAtIndex(r3, r1, null)) == true) goto L11;
        r1 = r1 + 1;
        goto L8
    L11:
        return true;
    L14:
        return false;
    }

    public static boolean valueExists(JSONObject r0, String r1) {
        if (r0 != null) goto L4;
    L6:
        return false;
    L4:
        if (r0.has(r1) == false) goto L6;
        return true;
    }
}
