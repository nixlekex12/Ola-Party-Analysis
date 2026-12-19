package com.google.android.gms.common.util;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public final class JsonUtils {
    private static final Pattern zza = null;
    private static final Pattern zzb = null;

    static {
        zza = Pattern.compile("\\\\.");
        zzb = Pattern.compile("[\\\\\"/\b\f\n\r\t]");
    }

    private JsonUtils() {
    }

    @KeepForSdk
    public static boolean areJsonValuesEquivalent(@Nullable Object r5, @Nullable Object r6) {
        if (r5 != null) goto L8;
        if (r6 != null) goto L8;
        return true;
    L8:
        if (r5 == null) goto L45;
        if (r6 == null) goto L45;
        if ((r5 instanceof JSONObject) == false) goto L29;
        if ((r6 instanceof JSONObject) == false) goto L29;
        JSONObject r7 = (JSONObject) r5;
        JSONObject r8 = (JSONObject) r6;
        if (r7.length() == r8.length()) goto L18;
        return false;
    L18:
        Iterator<String> r2 = r7.keys();
    L20:
        if (r2.hasNext() == false) goto L27;
        String r3 = r2.next();
        if (r8.has(r3) == false) goto L23;
        Preconditions.checkNotNull(r3);     // Catch: JSONException -> L46
        if (areJsonValuesEquivalent(r7.get(r3), r8.get(r3)) == true) goto L20;
    L26:
        return false;
    L23:
        return false;
    L27:
        return true;
    L29:
        if ((r5 instanceof JSONArray) == false) goto L44;
        if ((r6 instanceof JSONArray) == false) goto L44;
        JSONArray r9 = (JSONArray) r5;
        JSONArray r10 = (JSONArray) r6;
        if (r9.length() != r10.length()) goto L42;
        int r4 = 0;
    L36:
        if (r4 >= r9.length()) goto L41;
        if (areJsonValuesEquivalent(r9.get(r4), r10.get(r4)) == false) goto L40;
        r4 = r4 + 1;
    L40:
        return false;
    L41:
        return true;
    L42:
        return false;
    L44:
        return r5.equals(r6);
    L45:
        return false;
    }

    @Nullable
    @KeepForSdk
    public static String escapeString(@Nullable String r4) {
        if (TextUtils.isEmpty(r4) == true) goto L46;
        Matcher r0 = zzb.matcher(r4);
        StringBuffer r1 = null;
    L6:
        if (r0.find() == false) goto L30;
        if (r1 != null) goto L9;
        r1 = new StringBuffer();
    L9:
        char r2 = r0.group().charAt(0);
        if (r2 == '\f') goto L29;
        if (r2 == '\r') goto L28;
        if (r2 == '\"') goto L27;
        if (r2 == '/') goto L26;
        if (r2 == '\\') goto L25;
        switch(r2) {
            case 8: goto L23;
            case 9: goto L22;
            case 10: goto L21;
            default: goto L6;
        };
    L21:
        String r3 = "\\\\n";
    L24:
        r0.appendReplacement(r1, r3);
        goto L6
    L22:
        r3 = "\\\\t";
        goto L24
    L23:
        r3 = "\\\\b";
        goto L24
    L25:
        r3 = "\\\\\\\\";
        goto L24
    L26:
        r3 = "\\\\/";
        goto L24
    L27:
        r3 = "\\\\\\\"";
        goto L24
    L28:
        r3 = "\\\\r";
        goto L24
    L29:
        r3 = "\\\\f";
        goto L24
    L30:
        if (r1 == null) goto L47;
        r0.appendTail(r1);
        return r1.toString();
    L47:
        return r4;
    L46:
        return r4;
    }

    @NonNull
    @KeepForSdk
    public static String unescapeString(@NonNull String r4) {
        if (TextUtils.isEmpty(r4) == true) goto L50;
        String r5 = zzc.zza(r4);
        Matcher r0 = zza.matcher(r5);
        StringBuffer r1 = null;
    L6:
        if (r0.find() == false) goto L36;
        if (r1 != null) goto L9;
        r1 = new StringBuffer();
    L9:
        char r2 = r0.group().charAt(1);
        if (r2 != '\"') goto L12;
        String r3 = "\"";
    L35:
        r0.appendReplacement(r1, r3);
        goto L6
    L12:
        if (r2 != '/') goto L14;
        r3 = "/";
        goto L35
    L14:
        if (r2 != '\\') goto L16;
        r3 = "\\\\";
        goto L35
    L16:
        if (r2 != 'b') goto L18;
        r3 = "\b";
        goto L35
    L18:
        if (r2 != 'f') goto L20;
        r3 = "\f";
        goto L35
    L20:
        if (r2 != 'n') goto L22;
        r3 = "\n";
        goto L35
    L22:
        if (r2 != 'r') goto L24;
        r3 = "\r";
        goto L35
    L24:
        if (r2 != 't') goto L27;
        r3 = "\t";
        goto L35
    L27:
        throw new IllegalStateException("Found an escaped character that should never be.");
    L36:
        if (r1 != null) goto L38;
        return r5;
    L38:
        r0.appendTail(r1);
        return r1.toString();
    L50:
        return r4;
    }
}
