package com.google.android.gms.ads.internal.util;

import android.os.Bundle;
import android.util.JsonReader;
import android.util.JsonToken;
import android.util.JsonWriter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.ads.zzfgy;
import java.io.IOException;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbw {
    public static final zzbv zza = null;

    static {
        zza = new zzbu();
    }

    @Nullable
    public static Bundle zza(JSONObject r10) {
        if (r10 != null) goto L5;
        return null;
    L5:
        Iterator<String> r1 = r10.keys();
        Bundle r2 = new Bundle();
    L7:
        if (r1.hasNext() == false) goto L78;
        String r3 = r1.next();
        Object r4 = r10.opt(r3);
        if (r4 == null) goto L7;
        if ((r4 instanceof Boolean) == true) goto L12;
        if ((r4 instanceof Double) == true) goto L15;
        if ((r4 instanceof Integer) == true) goto L18;
        if ((r4 instanceof Long) == true) goto L21;
        if ((r4 instanceof String) == true) goto L24;
        if ((r4 instanceof JSONArray) == true) goto L27;
        if ((r4 instanceof JSONObject) == false) goto L75;
        r2.putBundle(r3, zza((JSONObject) r4));
        goto L7
    L75:
        String r5 = String.valueOf(r3);
        String r6 = "Unsupported type for key:";
    L76:
        String r7 = r6.concat(r5);
    L77:
        com.google.android.gms.ads.internal.util.client.zzm.zzj(r7);
        goto L7
    L27:
        JSONArray r8 = (JSONArray) r4;
        if (r8.length() == 0) goto L7;
        int r9 = r8.length();
        int r11 = 0;
        Object r12 = null;
        int r13 = 0;
    L30:
        if (r12 != null) goto L37;
        if (r13 >= r9) goto L37;
        if (r8.isNull(r13) == true) goto L35;
        r12 = r8.opt(r13);
    L36:
        r13 = r13 + 1;
        goto L30
    L35:
        r12 = null;
    L37:
        if (r12 == null) goto L38;
        if ((r12 instanceof JSONObject) == false) goto L50;
        Bundle[] r14 = new Bundle[r9];
    L42:
        if (r11 >= r9) goto L48;
        if (r8.isNull(r11) == true) goto L46;
        Bundle r15 = zza(r8.optJSONObject(r11));
    L47:
        r14[r11] = r15;
        r11 = r11 + 1;
        goto L42
    L46:
        r15 = null;
        goto L47
    L48:
        r2.putParcelableArray(r3, r14);
        goto L7
    L50:
        if ((r12 instanceof Number) == false) goto L56;
        double[] r16 = new double[r8.length()];
    L52:
        if (r11 >= r9) goto L54;
        r16[r11] = r8.optDouble(r11);
        r11 = r11 + 1;
        goto L52
    L54:
        r2.putDoubleArray(r3, r16);
        goto L7
    L56:
        if ((r12 instanceof CharSequence) == false) goto L66;
        String[] r17 = new String[r9];
    L58:
        if (r11 >= r9) goto L64;
        if (r8.isNull(r11) == true) goto L62;
        String r18 = r8.optString(r11);
    L63:
        r17[r11] = r18;
        r11 = r11 + 1;
        goto L58
    L62:
        r18 = null;
        goto L63
    L64:
        r2.putStringArray(r3, r17);
        goto L7
    L66:
        if ((r12 instanceof Boolean) == false) goto L71;
        boolean[] r19 = new boolean[r9];
    L68:
        if (r11 >= r9) goto L70;
        r19[r11] = r8.optBoolean(r11);
        r11 = r11 + 1;
        goto L68
    L70:
        r2.putBooleanArray(r3, r19);
        goto L7
    L71:
        r7 = String.format("JSONArray with unsupported type %s for key:%s", new Object[]{r12.getClass().getCanonicalName(), r3});
        goto L77
    L38:
        r5 = String.valueOf(r3);
        r6 = "Expected JSONArray with at least 1 non-null element for key:";
        goto L76
    L24:
        r2.putString(r3, (String) r4);
        goto L7
    L21:
        r2.putLong(r3, ((Long) r4).longValue());
        goto L7
    L18:
        r2.putInt(r3, ((Integer) r4).intValue());
        goto L7
    L15:
        r2.putDouble(r3, ((Double) r4).doubleValue());
        goto L7
    L12:
        r2.putBoolean(r3, ((Boolean) r4).booleanValue());
        goto L7
    L78:
        return r2;
    }

    public static String zzb(String r1, JSONObject r2, String... r3) {
        JSONObject r4 = zzn(r2, r3);
        if (r4 != null) goto L6;
        return "";
    L6:
        return r4.optString(r3[0], "");
    }

    @NonNull
    public static List zzc(@Nullable JSONArray r2, @Nullable List r3) throws JSONException {
        if (r3 != null) goto L4;
        r3 = new ArrayList();
    L4:
        if (r2 == null) goto L9;
        int r0 = 0;
    L7:
        if (r0 >= r2.length()) goto L9;
        r3.add(r2.getString(r0));
        r0 = r0 + 1;
    L9:
        return r3;
    }

    public static List zzd(JsonReader r2) throws IllegalStateException, IOException {
        ArrayList r0 = new ArrayList();
        r2.beginArray();
    L4:
        if (r2.hasNext() == false) goto L6;
        r0.add(r2.nextString());
        goto L4
    L6:
        r2.endArray();
        return r0;
    }

    public static Map zze(JsonReader r5) throws IOException, IllegalStateException {
        HashMap r0 = new HashMap();
        r5.beginObject();
    L4:
        if (r5.hasNext() == false) goto L10;
        String r1 = r5.nextName();
        HashMap r2 = new HashMap();
        r5.beginObject();
    L7:
        if (r5.hasNext() == false) goto L9;
        r2.put(r5.nextName(), r5.nextString());
        goto L7
    L9:
        r5.endObject();
        r0.put(r1, r2);
        goto L4
    L10:
        r5.endObject();
        return r0;
    }

    public static JSONArray zzf(JsonReader r3) throws IllegalStateException, IOException, JSONException {
        JSONArray r0 = new JSONArray();
        r3.beginArray();
    L4:
        if (r3.hasNext() == false) goto L23;
        JsonToken r1 = r3.peek();
        if (JsonToken.BEGIN_ARRAY.equals(r1) == true) goto L7;
        if (JsonToken.BEGIN_OBJECT.equals(r1) == true) goto L11;
        if (JsonToken.BOOLEAN.equals(r1) == false) goto L16;
        r0.put(r3.nextBoolean());
        goto L4
    L16:
        if (JsonToken.NUMBER.equals(r1) == false) goto L19;
        r0.put(r3.nextDouble());
        goto L4
    L19:
        if (JsonToken.STRING.equals(r1) == false) goto L22;
        Object r2 = r3.nextString();
    L8:
        r0.put(r2);
        goto L4
    L22:
        throw new IllegalStateException("unexpected json token: ".concat(String.valueOf(r1)));
    L11:
        r2 = zzi(r3);
        goto L8
    L7:
        r2 = zzf(r3);
        goto L8
    L23:
        r3.endArray();
        return r0;
    }

    public static JSONObject zzg(JSONObject r1, String r2) throws JSONException {
        return r1.getJSONObject(r2);
    L4:
        JSONObject r0 = new JSONObject();
        r1.put(r2, r0);
        return r0;
    }

    @Nullable
    public static JSONObject zzh(JSONObject r1, String... r2) {
        JSONObject r3 = zzn(r1, r2);
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.optJSONObject(r2[1]);
    }

    public static JSONObject zzi(JsonReader r4) throws IllegalStateException, IOException, JSONException {
        JSONObject r0 = new JSONObject();
        r4.beginObject();
    L4:
        if (r4.hasNext() == false) goto L23;
        String r1 = r4.nextName();
        JsonToken r2 = r4.peek();
        if (JsonToken.BEGIN_ARRAY.equals(r2) == true) goto L7;
        if (JsonToken.BEGIN_OBJECT.equals(r2) == true) goto L11;
        if (JsonToken.BOOLEAN.equals(r2) == false) goto L16;
        r0.put(r1, r4.nextBoolean());
        goto L4
    L16:
        if (JsonToken.NUMBER.equals(r2) == false) goto L19;
        r0.put(r1, r4.nextDouble());
        goto L4
    L19:
        if (JsonToken.STRING.equals(r2) == false) goto L22;
        Object r3 = r4.nextString();
    L8:
        r0.put(r1, r3);
        goto L4
    L22:
        throw new IllegalStateException("unexpected json token: ".concat(String.valueOf(r2)));
    L11:
        r3 = zzi(r4);
        goto L8
    L7:
        r3 = zzf(r4);
        goto L8
    L23:
        r4.endObject();
        return r0;
    }

    public static void zzj(JsonWriter r3, JSONArray r4) throws IOException {
        r3.beginArray();     // Catch: JSONException -> L25
        int r0 = 0;
    L4:
        if (r0 >= r4.length()) goto L23;
        Object r1 = r4.get(r0);     // Catch: JSONException -> L25
        if ((r1 instanceof String) == false) goto L9;
        r3.value((String) r1);     // Catch: JSONException -> L25
    L20:
        r0 = r0 + 1;     // Catch: JSONException -> L25
        goto L4
    L9:
        if ((r1 instanceof Number) == false) goto L12;
        r3.value((Number) r1);     // Catch: JSONException -> L25
        goto L20
    L12:
        if ((r1 instanceof Boolean) == false) goto L15;
        r3.value(((Boolean) r1).booleanValue());     // Catch: JSONException -> L25
        goto L20
    L15:
        if ((r1 instanceof JSONObject) == false) goto L18;
        zzk(r3, (JSONObject) r1);     // Catch: JSONException -> L25
        goto L20
    L18:
        if ((r1 instanceof JSONArray) == false) goto L22;
        zzj(r3, (JSONArray) r1);     // Catch: JSONException -> L25
        goto L20
    L22:
        throw new JSONException("unable to write field: " + String.valueOf(r1));     // Catch: JSONException -> L25
    L23:
        r3.endArray();     // Catch: JSONException -> L25
        return;
    L25:
        e = move-exception;
        throw new IOException(e);
    }

    public static void zzk(JsonWriter r4, JSONObject r5) throws IOException {
        r4.beginObject();     // Catch: JSONException -> L24
        Iterator<String> r0 = r5.keys();     // Catch: JSONException -> L24
    L4:
        if (r0.hasNext() == false) goto L22;
        String r1 = r0.next();     // Catch: JSONException -> L24
        Object r2 = r5.get(r1);     // Catch: JSONException -> L24
        if ((r2 instanceof String) == true) goto L7;
        if ((r2 instanceof Number) == true) goto L10;
        if ((r2 instanceof Boolean) == true) goto L13;
        if ((r2 instanceof JSONObject) == true) goto L16;
        if ((r2 instanceof JSONArray) == false) goto L21;
        zzj(r4.name(r1), (JSONArray) r2);     // Catch: JSONException -> L24
        goto L4
    L21:
        throw new JSONException("unable to write field: " + String.valueOf(r2));     // Catch: JSONException -> L24
    L16:
        zzk(r4.name(r1), (JSONObject) r2);     // Catch: JSONException -> L24
        goto L4
    L13:
        r4.name(r1).value(((Boolean) r2).booleanValue());     // Catch: JSONException -> L24
        goto L4
    L10:
        r4.name(r1).value((Number) r2);     // Catch: JSONException -> L24
        goto L4
    L7:
        r4.name(r1).value((String) r2);     // Catch: JSONException -> L24
        goto L4
    L22:
        r4.endObject();     // Catch: JSONException -> L24
        return;
    L24:
        e = move-exception;
        throw new IOException(e);
    }

    public static boolean zzl(boolean r1, JSONObject r2, String... r3) {
        JSONObject r4 = zzn(r2, r3);
        if (r4 != null) goto L6;
        return false;
    L6:
        return r4.optBoolean(r3[r3.length - 1], false);
    }

    public static String zzm(zzfgy r3) {
        if (r3 == null) goto L14;
        StringWriter r1 = new StringWriter();
        JsonWriter r2 = new JsonWriter(r1);     // Catch: IOException -> L8
        zzo(r2, r3);     // Catch: IOException -> L8
        r2.close();     // Catch: IOException -> L8
        return r1.toString();
    L8:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error when writing JSON.", e);
        return null;
    L14:
        return null;
    }

    @Nullable
    private static JSONObject zzn(JSONObject r3, String[] r4) {
        int r1 = 0;
    L4:
        if (r1 >= (r4.length - 1)) goto L9;
        if (r3 == null) goto L6;
        r1 = 1;
        r3 = r3.optJSONObject(r4[0]);
        goto L4
    L6:
        return null;
    L9:
        return r3;
    }

    private static void zzo(JsonWriter r3, Object r4) throws IOException {
        if (r4 != null) goto L6;
        r3.nullValue();
        return;
    L6:
        if ((r4 instanceof Number) == false) goto L10;
        r3.value((Number) r4);
        return;
    L10:
        if ((r4 instanceof Boolean) == false) goto L14;
        r3.value(((Boolean) r4).booleanValue());
        return;
    L14:
        if ((r4 instanceof String) == false) goto L18;
        r3.value((String) r4);
        return;
    L18:
        if ((r4 instanceof zzfgy) == false) goto L22;
        zzk(r3, ((zzfgy) r4).zzd);
        return;
    L22:
        if ((r4 instanceof Map) == false) goto L32;
        r3.beginObject();
        Iterator r5 = ((Map) r4).entrySet().iterator();
    L25:
        if (r5.hasNext() == false) goto L29;
        Map.Entry r0 = (Map.Entry) r5.next();
        Object r1 = r0.getKey();
        if ((r1 instanceof String) == false) goto L25;
        Object r2 = r0.getValue();
        zzo(r3.name((String) r1), r2);
        goto L25
    L29:
        r3.endObject();
        return;
    L32:
        if ((r4 instanceof List) == false) goto L39;
        r3.beginArray();
        Iterator r6 = ((List) r4).iterator();
    L35:
        if (r6.hasNext() == false) goto L37;
        zzo(r3, r6.next());
        goto L35
    L37:
        r3.endArray();
        return;
    L39:
        r3.nullValue();
    }
}
