package com.applovin.impl.sdk.utils;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.applovin.impl.sdk.t;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CollectionUtils {
    public CollectionUtils() {
    }

    public static <T> boolean addObjectIfExists(@Nullable T r0, List<T> r1) {
        if (r0 != null) goto L4;
        return false;
    L4:
        return r1.add(r0);
    }

    public static List<String> explode(String r1) {
        return explode(r1, ",\\s*");
    }

    public static List<String> explode(String r1, String r2) {
        if (TextUtils.isEmpty(r1) == false) goto L7;
        return Collections.emptyList();
    L7:
        return Arrays.asList(r1.split(r2));
    }

    public static boolean getBoolean(Map<String, Object> r1, String r2) {
        return getBoolean(r1, r2, false);
    }

    public static boolean getBoolean(Map<String, Object> r1, String r2, boolean r3) {
        if (r1 != null) goto L4;
    L20:
        return r3;
    L4:
        if (r1.containsKey(r2) == false) goto L20;
        Object r4 = r1.get(r2);
        if ((r4 instanceof String) == false) goto L10;
        return Boolean.parseBoolean((String) r4);
    L10:
        if ((r4 instanceof Boolean) == false) goto L14;
        return ((Boolean) r4).booleanValue();
    L14:
        if ((r4 instanceof Number) == false) goto L20;
        if (((Number) r4).intValue() >= 1) goto L21;
        return false;
    L21:
        return true;
    }

    public static HashMap<String, String> hashMap(String r0, String r1) {
        return (HashMap) map(r0, r1);
    }

    public static String implode(Collection<String> r1, int r2) {
        return implode(r1, ",", r2);
    }

    public static String implode(Collection<String> r3, String r4, int r5) {
        if (r4 == null) goto L22;
        if (r3 != null) goto L5;
        return "";
    L5:
        if (r3.size() < 1) goto L25;
        StringBuilder r0 = new StringBuilder();
        int r1 = 0;
        Iterator<String> r6 = r3.iterator();
    L9:
        if (r6.hasNext() == false) goto L15;
        String r2 = r6.next();
        if (r1 >= r5) goto L15;
        r1 = r1 + 1;
        r0.append(r2);
        r0.append(r4);
    L15:
        if (r0.length() <= r4.length()) goto L18;
        r0.setLength(r0.length() - r4.length());
    L18:
        return r0.toString();
    L25:
        return "";
    L22:
        throw new IllegalArgumentException("No glue specified");
    }

    public static <E> boolean isEmpty(@Nullable Collection<E> r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.isEmpty() == true) goto L7;
        return false;
    }

    public static <K, V> boolean isEmpty(@Nullable Map<K, V> r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.isEmpty() == true) goto L7;
        return false;
    }

    public static <K, V> Map<K, V> map(K r2, V r3) {
        HashMap r0 = new HashMap(1);
        r0.put(r2, r3);
        return r0;
    }

    public static <K, V> Map<K, V> map(Map<K, V> r1) {
        if (r1 != null) goto L6;
        return new HashMap();
    L6:
        return new HashMap(r1);
    }

    public static void putBooleanIfValid(String r1, Boolean r2, Map r3) {
        if (StringUtils.isValidString(r1) == false) goto L7;
        if (r2 == null) goto L8;
        r3.put(r1, r2);
        return;
    L8:
        return;
    }

    public static void putDoubleIfValid(String r1, Double r2, Map r3) {
        if (StringUtils.isValidString(r1) == false) goto L7;
        if (r2 == null) goto L8;
        r3.put(r1, r2);
        return;
    L8:
        return;
    }

    public static void putFloatIfValid(String r1, Float r2, Map r3) {
        if (StringUtils.isValidString(r1) == false) goto L7;
        if (r2 == null) goto L8;
        r3.put(r1, r2);
        return;
    L8:
        return;
    }

    public static void putIntegerIfValid(String r1, Integer r2, Map r3) {
        if (StringUtils.isValidString(r1) == false) goto L7;
        if (r2 == null) goto L8;
        r3.put(r1, r2);
        return;
    L8:
        return;
    }

    public static void putJsonArrayIfValid(String r1, JSONArray r2, Map r3) {
        if (StringUtils.isValidString(r1) == false) goto L9;
        if (r2 != null) goto L6;
        return;
    L6:
        if (r2.length() <= 0) goto L11;
        r3.put(r1, r2);
        return;
    L11:
        return;
    }

    public static void putLongIfValid(String r1, Long r2, Map r3) {
        if (StringUtils.isValidString(r1) == false) goto L7;
        if (r2 == null) goto L8;
        r3.put(r1, r2);
        return;
    L8:
        return;
    }

    public static void putObjectToStringIfValid(String r0, Object r1, Map r2) {
        if (r1 != null) goto L4;
        return;
    L4:
        putStringIfValid(r0, r1.toString(), r2);
    }

    public static void putStringIfValid(String r1, String r2, Map r3) {
        if (StringUtils.isValidString(r1) == true) goto L5;
        return;
    L5:
        if (StringUtils.isValidString(r2) == false) goto L9;
        r3.put(r1, r2);
        return;
    }

    public static List<String> removeTrimmedEmptyStrings(List<String> r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        ArrayList r0 = new ArrayList();
        Iterator<String> r4 = r3.iterator();
    L7:
        if (r4.hasNext() == false) goto L11;
        String r1 = r4.next().trim();
        if (TextUtils.isEmpty(r1) == true) goto L7;
        r0.add(r1);
        goto L7
    L11:
        return r0;
    }

    public static <T> List<T> synchronizedList() {
        return synchronizedList(-1);
    }

    public static <T> List<T> synchronizedList(int r1) {
        if (r1 < 0) goto L6;
        return Collections.synchronizedList(new ArrayList(r1));
    L6:
        return Collections.synchronizedList(new ArrayList());
    }

    public static Bundle toBundle(Map<String, ?> r5) {
        if (r5 == null) goto L32;
        if (r5.size() == 0) goto L32;
        Bundle r0 = new Bundle();
        Iterator<String> r1 = r5.keySet().iterator();
    L8:
        if (r1.hasNext() == false) goto L30;
        String r2 = r1.next();
        Object r3 = r5.get(r2);
        if ((r3 instanceof Map) == true) goto L11;
        if ((r3 instanceof Boolean) == true) goto L14;
        if ((r3 instanceof String) == true) goto L17;
        if ((r3 instanceof Integer) == true) goto L20;
        if ((r3 instanceof Long) == true) goto L23;
        if ((r3 instanceof Double) == true) goto L26;
        if ((r3 instanceof Parcelable) == false) goto L8;
        r0.putParcelable(r2, (Parcelable) r3);
        goto L8
    L26:
        r0.putDouble(r2, ((Double) r3).doubleValue());
        goto L8
    L23:
        r0.putLong(r2, ((Long) r3).longValue());
        goto L8
    L20:
        r0.putInt(r2, ((Integer) r3).intValue());
        goto L8
    L17:
        r0.putString(r2, (String) r3);
        goto L8
    L14:
        r0.putBoolean(r2, ((Boolean) r3).booleanValue());
        goto L8
    L11:
        r0.putBundle(r2, toBundle((Map) r3));
        goto L8
    L30:
        return r0;
    L32:
        return new Bundle();
    }

    @Nullable
    public static JSONArray toJSONArray(String[] r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        JSONArray r0 = new JSONArray();
        int r1 = r4.length;
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L8;
        r0.put(r4[r2]);
        r2 = r2 + 1;
        goto L6
    L8:
        return r0;
    }

    public static JSONObject toJson(Map<String, ?> r3) throws JSONException {
        if (r3 == null) goto L4;
        JSONObject r0 = new JSONObject();
        Iterator<Map.Entry<String, ?>> r4 = r3.entrySet().iterator();
    L7:
        if (r4.hasNext() == false) goto L9;
        Map.Entry<String, ?> r1 = r4.next();
        r0.put(r1.getKey(), r1.getValue());
        goto L7
    L9:
        return r0;
    L4:
        return new JSONObject();
    }

    public static String toJsonString(Map<String, Object> r3, String r4) {
        return toJson(r3).toString();
    L4:
        e = move-exception;
        t.c("CollectionUtils", "Failed to convert map '" + r3 + "' to JSON string.", e);
        return r4;
    }
}
