package com.applovin.impl.sdk.utils;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.applovin.impl.sdk.t;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class BundleUtils {
    public BundleUtils() {
    }

    public static boolean containsAtLeastOneKey(Set<String> r2, Bundle r3) {
        if (r2 != null) goto L5;
    L14:
        return false;
    L5:
        if (r2.isEmpty() == true) goto L14;
        Iterator<String> r4 = r2.iterator();
    L9:
        if (r4.hasNext() == false) goto L14;
        if (r3.containsKey(r4.next()) == false) goto L9;
        return true;
    }

    public static boolean getBoolean(String r1, Bundle r2) {
        return getBoolean(r1, false, r2);
    }

    public static boolean getBoolean(String r2, boolean r3, Bundle r4) {
        if (TextUtils.isEmpty(r2) == true) goto L33;
        if (r4 == null) goto L33;
        if (r4.containsKey(r2) == false) goto L33;
        Object r5 = r4.get(r2);
        if ((r5 instanceof Boolean) == false) goto L13;
        return ((Boolean) r5).booleanValue();
    L13:
        if ((r5 instanceof Number) == false) goto L19;
        if (((Number) r5).intValue() != 0) goto L17;
        return false;
    L17:
        return true;
    L19:
        if ((r5 instanceof String) == false) goto L33;
        String r6 = (String) r5;
        if (r6.equalsIgnoreCase("true") == false) goto L23;
    L32:
        return true;
    L23:
        if (r6.equalsIgnoreCase("1") == true) goto L32;
        if (r6.equalsIgnoreCase("false") == false) goto L28;
    L31:
        return false;
    L28:
        if (r6.equalsIgnoreCase("0") == true) goto L31;
        return r3;
    L33:
        return r3;
    }

    public static Bundle getBundle(String r1, Bundle r2) {
        return getBundle(r1, null, r2);
    }

    public static Bundle getBundle(String r1, Bundle r2, Bundle r3) {
        if (TextUtils.isEmpty(r1) == true) goto L10;
        if (r3 == null) goto L12;
        Bundle r4 = r3.getBundle(r1);
        if (r4 != null) goto L9;
        return r2;
    L9:
        return r4;
    L12:
        return r2;
    L10:
        return r2;
    }

    public static int getInt(String r1, int r2, Bundle r3) {
        if (TextUtils.isEmpty(r1) == true) goto L16;
        if (r3 == null) goto L16;
        if (r3.containsKey(r1) == false) goto L16;
        Object r4 = r3.get(r1);
        if ((r4 instanceof Number) == false) goto L13;
        return ((Number) r4).intValue();
    L13:
        if ((r4 instanceof String) == false) goto L16;
        return Integer.parseInt((String) r4);
    L16:
        return r2;
    }

    public static int getInt(String r1, Bundle r2) {
        return getInt(r1, 0, r2);
    }

    public static long getLong(String r1, long r2, Bundle r4) {
        if (TextUtils.isEmpty(r1) == true) goto L16;
        if (r4 == null) goto L16;
        if (r4.containsKey(r1) == false) goto L16;
        Object r3 = r4.get(r1);
        if ((r3 instanceof Number) == false) goto L13;
        return ((Number) r3).longValue();
    L13:
        if ((r3 instanceof String) == false) goto L16;
        return Long.parseLong((String) r3);
    L16:
        return r2;
    }

    public static long getLong(String r2, Bundle r3) {
        return getLong(r2, 0, r3);
    }

    public static String getString(String r1, Bundle r2) {
        return getString(r1, null, r2);
    }

    public static String getString(String r1, String r2, Bundle r3) {
        if (TextUtils.isEmpty(r1) == true) goto L14;
        if (r3 == null) goto L14;
        if (r3.containsKey(r1) == false) goto L14;
        Object r4 = r3.get(r1);
        if ((r4 instanceof String) == false) goto L13;
        return (String) r4;
    L13:
        return String.valueOf(r4);
    L14:
        return r2;
    }

    public static void put(String r3, @Nullable Object r4, Bundle r5) {
        if (r4 != null) goto L5;
        String r6 = "Skipped insertion into Bundle because value is null.";
    L79:
        t.h("AppLovinSdk", r6);
        return;
    L5:
        if ((r4 instanceof String) == false) goto L8;
        putString(r3, (String) r4, r5);
        return;
    L8:
        if ((r4 instanceof Boolean) == false) goto L11;
        putBoolean(r3, (Boolean) r4, r5);
        return;
    L11:
        if ((r4 instanceof Integer) == false) goto L14;
        putInt(r3, (Integer) r4, r5);
        return;
    L14:
        if ((r4 instanceof Long) == false) goto L17;
        putLong(r3, (Long) r4, r5);
        return;
    L17:
        if ((r4 instanceof Double) == false) goto L20;
        putDouble(r3, (Double) r4, r5);
        return;
    L20:
        if ((r4 instanceof Byte) == false) goto L23;
        putByte(r3, (Byte) r4, r5);
        return;
    L23:
        if ((r4 instanceof Character) == false) goto L26;
        putChar(r3, (Character) r4, r5);
        return;
    L26:
        if ((r4 instanceof Float) == false) goto L29;
        putFloat(r3, (Float) r4, r5);
        return;
    L29:
        if ((r4 instanceof Short) == false) goto L32;
        putShort(r3, (Short) r4, r5);
        return;
    L32:
        if ((r4 instanceof CharSequence) == false) goto L35;
        putCharSequence(r3, (CharSequence) r4, r5);
        return;
    L35:
        if ((r4 instanceof String[]) == false) goto L38;
        putStringArray(r3, (String[]) r4, r5);
        return;
    L38:
        if ((r4 instanceof boolean[]) == false) goto L41;
        putBooleanArray(r3, (boolean[]) r4, r5);
        return;
    L41:
        if ((r4 instanceof int[]) == false) goto L44;
        putIntArray(r3, (int[]) r4, r5);
        return;
    L44:
        if ((r4 instanceof long[]) == false) goto L47;
        putLongArray(r3, (long[]) r4, r5);
        return;
    L47:
        if ((r4 instanceof double[]) == false) goto L50;
        putDoubleArray(r3, (double[]) r4, r5);
        return;
    L50:
        if ((r4 instanceof byte[]) == false) goto L53;
        putByteArray(r3, (byte[]) r4, r5);
        return;
    L53:
        if ((r4 instanceof char[]) == false) goto L56;
        putCharArray(r3, (char[]) r4, r5);
        return;
    L56:
        if ((r4 instanceof float[]) == false) goto L59;
        putFloatArray(r3, (float[]) r4, r5);
        return;
    L59:
        if ((r4 instanceof short[]) == false) goto L62;
        putShortArray(r3, (short[]) r4, r5);
        return;
    L62:
        if ((r4 instanceof CharSequence[]) == false) goto L65;
        putCharSequenceArray(r3, (CharSequence[]) r4, r5);
        return;
    L65:
        if ((r4 instanceof ArrayList) == false) goto L77;
        ArrayList r1 = (ArrayList) r4;
        if (r1.size() <= 0) goto L77;
        if ((r1.get(0) instanceof String) == false) goto L72;
        putStringArrayList(r3, r1, r5);
        return;
    L72:
        if ((r1.get(0) instanceof Integer) == false) goto L75;
        putIntegerArrayList(r3, r1, r5);
        return;
    L75:
        if ((r1.get(0) instanceof CharSequence) == false) goto L103;
        putCharSequenceArrayList(r3, r1, r5);
        return;
    L103:
        return;
    L77:
        r6 = "Skipped insertion of " + r4 + " into Bundle";
        goto L79
    }

    public static void putBoolean(String r0, @Nullable Boolean r1, Bundle r2) {
        if (r1 == null) goto L5;
        r2.putBoolean(r0, r1.booleanValue());
        return;
    }

    public static void putBooleanArray(String r0, @Nullable boolean[] r1, Bundle r2) {
        if (r1 == null) goto L5;
        r2.putBooleanArray(r0, r1);
        return;
    }

    public static void putByte(String r0, @Nullable Byte r1, Bundle r2) {
        if (r1 == null) goto L5;
        r2.putByte(r0, r1.byteValue());
        return;
    }

    public static void putByteArray(String r0, @Nullable byte[] r1, Bundle r2) {
        if (r1 == null) goto L5;
        r2.putByteArray(r0, r1);
        return;
    }

    public static void putChar(String r0, @Nullable Character r1, Bundle r2) {
        if (r1 == null) goto L5;
        r2.putChar(r0, r1.charValue());
        return;
    }

    public static void putCharArray(String r0, @Nullable char[] r1, Bundle r2) {
        if (r1 == null) goto L5;
        r2.putCharArray(r0, r1);
        return;
    }

    public static void putCharSequence(String r0, @Nullable CharSequence r1, Bundle r2) {
        if (r1 == null) goto L5;
        r2.putCharSequence(r0, r1);
        return;
    }

    public static void putCharSequenceArray(String r0, @Nullable CharSequence[] r1, Bundle r2) {
        if (r1 == null) goto L5;
        r2.putCharSequenceArray(r0, r1);
        return;
    }

    public static void putCharSequenceArrayList(String r0, @Nullable ArrayList<CharSequence> r1, Bundle r2) {
        if (r1 == null) goto L5;
        r2.putCharSequenceArrayList(r0, r1);
        return;
    }

    public static void putDouble(String r2, @Nullable Double r3, Bundle r4) {
        if (r3 == null) goto L5;
        r4.putDouble(r2, r3.doubleValue());
        return;
    }

    public static void putDoubleArray(String r0, @Nullable double[] r1, Bundle r2) {
        if (r1 == null) goto L5;
        r2.putDoubleArray(r0, r1);
        return;
    }

    public static void putFloat(String r0, @Nullable Float r1, Bundle r2) {
        if (r1 == null) goto L5;
        r2.putFloat(r0, r1.floatValue());
        return;
    }

    public static void putFloatArray(String r0, @Nullable float[] r1, Bundle r2) {
        if (r1 == null) goto L5;
        r2.putFloatArray(r0, r1);
        return;
    }

    public static void putInt(String r0, @Nullable Integer r1, Bundle r2) {
        if (r1 == null) goto L5;
        r2.putInt(r0, r1.intValue());
        return;
    }

    public static void putIntArray(String r0, @Nullable int[] r1, Bundle r2) {
        if (r1 == null) goto L5;
        r2.putIntArray(r0, r1);
        return;
    }

    public static void putIntegerArrayList(String r0, @Nullable ArrayList<Integer> r1, Bundle r2) {
        if (r1 == null) goto L5;
        r2.putIntegerArrayList(r0, r1);
        return;
    }

    public static void putLong(String r2, @Nullable Long r3, Bundle r4) {
        if (r3 == null) goto L5;
        r4.putLong(r2, r3.longValue());
        return;
    }

    public static void putLongArray(String r0, @Nullable long[] r1, Bundle r2) {
        if (r1 == null) goto L5;
        r2.putLongArray(r0, r1);
        return;
    }

    public static void putShort(String r0, @Nullable Short r1, Bundle r2) {
        if (r1 == null) goto L5;
        r2.putShort(r0, r1.shortValue());
        return;
    }

    public static void putShortArray(String r0, @Nullable short[] r1, Bundle r2) {
        if (r1 == null) goto L5;
        r2.putShortArray(r0, r1);
        return;
    }

    public static void putString(String r0, @Nullable String r1, Bundle r2) {
        if (r1 == null) goto L5;
        r2.putString(r0, r1);
        return;
    }

    public static void putStringArray(String r0, @Nullable String[] r1, Bundle r2) {
        if (r1 == null) goto L5;
        r2.putStringArray(r0, r1);
        return;
    }

    public static void putStringArrayList(String r0, @Nullable ArrayList<String> r1, Bundle r2) {
        if (r1 == null) goto L5;
        r2.putStringArrayList(r0, r1);
        return;
    }

    public static void putStringIfValid(String r1, @Nullable String r2, Bundle r3) {
        if (AppLovinSdkUtils.isValidString(r2) == false) goto L6;
        r3.putString(r1, r2);
        return;
    }

    public static JSONObject toJSONObject(Bundle r7) {
        if (r7 == null) goto L4;
        JSONObject r0 = new JSONObject();
        Iterator<String> r1 = r7.keySet().iterator();     // Catch: JSONException -> L33
    L7:
        if (r1.hasNext() == false) goto L35;
        String r2 = r1.next();     // Catch: JSONException -> L33
        Object r3 = r7.get(r2);     // Catch: JSONException -> L33
        if (r3 == null) goto L7;
        if ((r3 instanceof Bundle) == true) goto L14;
        if ((r3 instanceof Collection) == true) goto L21;
        if ((r3 instanceof Parcelable[]) == true) goto L21;
    L15:
        r0.put(r2, r3);     // Catch: JSONException -> L33
    L21:
        if ((r3 instanceof Collection) == false) goto L23;
        Collection r4 = (Collection) r3;     // Catch: JSONException -> L33
    L24:
        JSONArray r5 = new JSONArray();     // Catch: JSONException -> L33
        Iterator r6 = r4.iterator();     // Catch: JSONException -> L33
    L26:
        if (r6.hasNext() == false) goto L31;
        Object r8 = r6.next();     // Catch: JSONException -> L33
        if ((r8 instanceof Bundle) == false) goto L30;
        r8 = toJSONObject((Bundle) r8);     // Catch: JSONException -> L33
    L30:
        r5.put(r8);     // Catch: JSONException -> L33
        goto L26
    L31:
        r0.put(r2, r5);     // Catch: JSONException -> L33
        goto L7
    L23:
        r4 = Arrays.asList((Parcelable[]) r3);     // Catch: JSONException -> L33
        goto L24
    L14:
        r3 = toJSONObject((Bundle) r3);     // Catch: JSONException -> L33
    L35:
        return r0;
    L33:
        e = move-exception;
        t.c("AppLovinSdk", "Failed to convert Bundle to JSONObject", e);
        goto L35
    L4:
        return new JSONObject();
    }

    public static Map<String, Object> toMap(Bundle r7) {
        if (r7 == null) goto L4;
        HashMap r0 = new HashMap(r7.size());
        Iterator<String> r1 = r7.keySet().iterator();
    L7:
        if (r1.hasNext() == false) goto L30;
        String r2 = r1.next();
        Object r3 = r7.get(r2);
        if (r3 == null) goto L7;
        if ((r3 instanceof Bundle) == true) goto L13;
        boolean r4 = r3 instanceof Collection;
        if (r4 == true) goto L19;
        if ((r3 instanceof Parcelable[]) == true) goto L19;
    L14:
        r0.put(r2, r3);
    L19:
        if (r4 == false) goto L21;
        Collection r5 = (Collection) r3;
    L22:
        ArrayList r6 = new ArrayList();
        Iterator r8 = r5.iterator();
    L24:
        if (r8.hasNext() == false) goto L29;
        Object r9 = r8.next();
        if ((r9 instanceof Bundle) == false) goto L28;
        r9 = toMap((Bundle) r9);
    L28:
        r6.add(r9);
        goto L24
    L29:
        r0.put(r2, r6);
        goto L7
    L21:
        r5 = Arrays.asList((Parcelable[]) r3);
        goto L22
    L13:
        r3 = toMap((Bundle) r3);
        goto L14
    L30:
        return r0;
    L4:
        return new HashMap();
    }

    public static Map<String, String> toStringMap(Bundle r4) {
        if (r4 == null) goto L4;
        HashMap r0 = new HashMap(r4.size());
        Iterator<String> r1 = r4.keySet().iterator();
    L7:
        if (r1.hasNext() == false) goto L9;
        String r2 = r1.next();
        r0.put(r2, String.valueOf(r4.get(r2)));
        goto L7
    L9:
        return r0;
    L4:
        return new HashMap(0);
    }
}
