package com.appsflyer.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class AFa1tSDK {
    public String AFInAppEventParameterName;
    public String AFInAppEventType;

    @Nullable
    public AFd1tSDK AFKeystoreWrapper;
    String valueOf;
    private byte[] values;

    public AFa1tSDK() {
    }

    public AFa1tSDK(String r1, byte[] r2, String r3, AFd1tSDK r4) {
        this.AFInAppEventParameterName = r1;
        this.values = r2;
        this.valueOf = r3;
        this.AFKeystoreWrapper = r4;
    }

    public AFa1tSDK(char[] r8) {
        Scanner r0 = new Scanner(new String(r8));
        int r9 = 0;
        int r1 = 0;
    L4:
        if (r0.hasNextLine() == false) goto L29;
        String r2 = r0.nextLine();
        if (r2.startsWith("url=") == true) goto L7;
        if (r2.startsWith("version=") == true) goto L10;
        if (r2.startsWith("data=") == true) goto L15;
        if (r2.startsWith("type=") == false) goto L4;
        String r3 = r2.substring(5).trim();
        this.AFKeystoreWrapper = AFd1tSDK.valueOf(r3);     // Catch: Exception -> L27
    L27:
        e = move-exception;
        AFLogger.afErrorLog("CACHE: Unknown task type: ".concat(String.valueOf(r3)), e);
        goto L4
    L15:
        String r4 = r2.substring(5).trim();
        if (r9 <= 4) goto L18;
    L20:
        byte[] r5 = Base64.decode(r4, 2);
    L21:
        this.values = r5;
        goto L4
    L18:
        if (r1 >= 11) goto L20;
        r5 = r4.getBytes(Charset.defaultCharset());
        goto L21
    L10:
        this.valueOf = r2.substring(8).trim();
        Matcher r6 = Pattern.compile("^(0|[1-9]\\d*)\\.(0|[1-9]\\d*)\\.(0|[1-9]\\d*)(?:-((?:0|[1-9]\\d*|\\d*[a-zA-Z-][0-9a-zA-Z-]*)(?:\\.(?:0|[1-9]\\d*|\\d*[a-zA-Z-][0-9a-zA-Z-]*))*))?(?:\\+([0-9a-zA-Z-]+(?:\\.[0-9a-zA-Z-]+)*))?$").matcher(this.valueOf);
        if (r6.matches() == false) goto L4;
        r9 = Integer.parseInt(r6.group(1));
        r1 = Integer.parseInt(r6.group(2));
        goto L4
    L7:
        this.AFInAppEventParameterName = r2.substring(4).trim();
        goto L4
    L29:
        r0.close();
    }

    public static Map<String, Object> AFInAppEventParameterName(@NonNull JSONObject r5) throws JSONException {
        HashMap r0 = new HashMap();
        Iterator<String> r1 = r5.keys();
    L4:
        if (r1.hasNext() == false) goto L12;
        String r2 = r1.next();
        Object r3 = r5.get(r2);
        if ((r3 instanceof JSONArray) == false) goto L9;
        r3 = values((JSONArray) r3);
    L11:
        r0.put(r2, r3);
        goto L4
    L9:
        if ((r3 instanceof JSONObject) == false) goto L11;
        r3 = AFInAppEventParameterName((JSONObject) r3);
        goto L11
    L12:
        return r0;
    }

    public static JSONObject AFInAppEventParameterName(Map<String, ?> r3) {
        JSONObject r0 = new JSONObject();
        Iterator<Map.Entry<String, ?>> r4 = r3.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        Map.Entry<String, ?> r1 = r4.next();
        Object r2 = values(r1.getValue());
        r0.put(r1.getKey(), r2);     // Catch: JSONException -> L8
        goto L4
    L9:
        return r0;
    }

    static AFe1nSDK AFInAppEventType(Context r1) {
        if ((r1 instanceof Activity) == false) goto L6;
        return AFe1nSDK.valueOf;
    L6:
        if ((r1 instanceof Application) == false) goto L9;
        return AFe1nSDK.AFInAppEventType;
    L9:
        return AFe1nSDK.AFInAppEventParameterName;
    }

    @Nullable
    public static JSONObject AFKeystoreWrapper(@Nullable String r2) {
        if (r2 != null) goto L8;
        return null;
    L8:
        return new JSONObject(r2);
    L7:
        return null;
    }

    private static Object values(Object r4) {
        if (r4 != null) goto L6;
        return JSONObject.NULL;
    L6:
        if ((r4 instanceof JSONArray) == false) goto L8;
        return r4;
    L8:
        if ((r4 instanceof JSONObject) == false) goto L11;
        return r4;
    L11:
        if (r4.equals(JSONObject.NULL) == false) goto L53;
        return r4;
    L53:
        if ((r4 instanceof Collection) == false) goto L21;
        JSONArray r0 = new JSONArray();     // Catch: Exception -> L51
        Iterator r5 = ((Collection) r4).iterator();     // Catch: Exception -> L51
    L17:
        if (r5.hasNext() == false) goto L19;
        r0.put(values(r5.next()));     // Catch: Exception -> L51
        goto L17
    L19:
        return r0;
    L21:
        if (r4.getClass().isArray() == false) goto L27;
        int r1 = Array.getLength(r4);     // Catch: Exception -> L51
        JSONArray r2 = new JSONArray();     // Catch: Exception -> L51
        int r3 = 0;
    L23:
        if (r3 >= r1) goto L25;
        r2.put(values(Array.get(r4, r3)));     // Catch: Exception -> L51
        r3 = r3 + 1;     // Catch: Exception -> L51
        goto L23
    L25:
        return r2;
    L27:
        if ((r4 instanceof Map) == false) goto L31;
        return AFInAppEventParameterName((Map) r4);
    L31:
        if ((r4 instanceof Boolean) == false) goto L33;
        return r4;
    L33:
        if ((r4 instanceof Byte) == false) goto L35;
        return r4;
    L35:
        if ((r4 instanceof Character) == false) goto L37;
        return r4;
    L37:
        if ((r4 instanceof Double) == false) goto L39;
        return r4;
    L39:
        if ((r4 instanceof Float) == false) goto L41;
        return r4;
    L41:
        if ((r4 instanceof Integer) == false) goto L43;
        return r4;
    L43:
        if ((r4 instanceof Long) == false) goto L45;
        return r4;
    L45:
        if ((r4 instanceof Short) == false) goto L47;
        return r4;
    L47:
        if ((r4 instanceof String) == false) goto L50;
        return r4;
    L50:
        return r4.toString();
    L52:
        return JSONObject.NULL;
    }

    private static List<Object> values(JSONArray r4) throws JSONException {
        ArrayList r0 = new ArrayList();
        int r1 = 0;
    L4:
        if (r1 >= r4.length()) goto L12;
        Object r2 = r4.get(r1);
        if ((r2 instanceof JSONArray) == false) goto L9;
        r2 = values((JSONArray) r2);
    L11:
        r0.add(r2);
        r1 = r1 + 1;
        goto L4
    L9:
        if ((r2 instanceof JSONObject) == false) goto L11;
        r2 = AFInAppEventParameterName((JSONObject) r2);
        goto L11
    L12:
        return r0;
    }

    public final byte[] AFInAppEventType() {
        return this.values;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L40:
        return false;
    L8:
        if (AFa1tSDK.class != r5.getClass()) goto L40;
        AFa1tSDK r6 = (AFa1tSDK) r5;
        String r2 = this.valueOf;
        if (r2 == null) goto L16;
        if (r2.equals(r6.valueOf) == true) goto L19;
    L17:
        return false;
    L19:
        if (Arrays.equals(this.values, r6.values) == true) goto L21;
        return false;
    L21:
        String r3 = this.AFInAppEventParameterName;
        if (r3 == null) goto L27;
        if (r3.equals(r6.AFInAppEventParameterName) == false) goto L28;
    L29:
        String r4 = this.AFInAppEventType;
        if (r4 == null) goto L35;
        if (r4.equals(r6.AFInAppEventType) == true) goto L38;
    L36:
        return false;
    L38:
        if (this.AFKeystoreWrapper != r6.AFKeystoreWrapper) goto L40;
        return true;
    L35:
        if (r6.AFInAppEventType == null) goto L38;
    L28:
        return false;
    L27:
        if (r6.AFInAppEventParameterName == null) goto L29;
    L16:
        if (r6.valueOf == null) goto L19;
        goto L17
    }

    public final int hashCode() {
        String r0 = this.valueOf;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        int r3 = ((r2 * 31) + Arrays.hashCode(this.values)) * 31;
        String r4 = this.AFInAppEventParameterName;
        if (r4 == null) goto L9;
        int r5 = r4.hashCode();
    L10:
        int r6 = (r3 + r5) * 31;
        String r7 = this.AFInAppEventType;
        if (r7 == null) goto L13;
        int r8 = r7.hashCode();
    L14:
        int r9 = (r6 + r8) * 31;
        AFd1tSDK r10 = this.AFKeystoreWrapper;
        if (r10 == null) goto L18;
        r1 = r10.hashCode();
    L18:
        return r9 + r1;
    L13:
        r8 = 0;
        goto L14
    L9:
        r5 = 0;
        goto L10
    L5:
        r2 = 0;
        goto L6
    }
}
