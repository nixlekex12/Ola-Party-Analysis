package com.iab.omid.library.tradplus.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.tradplus.adsession.OutputDeviceStatus;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    private static WindowManager a;
    private static String[] b;
    static float c;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[OutputDeviceStatus.values().length];
            a = r0;
            r0[OutputDeviceStatus.NOT_DETECTED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L5
            return;
        }
    }

    private static class b {
        final float a;
        final float b;

        b(float r1, float r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    static {
        b = new String[]{"x", "y", "width", "height"};
        c = Resources.getSystem().getDisplayMetrics().density;
    }

    static float a(int r1) {
        return r1 / c;
    }

    private static b a(JSONObject r2) {
        float r0 = 0.0f;
        if (a == null) goto L5;
        Point r3 = new Point(0, 0);
        a.getDefaultDisplay().getRealSize(r3);
        r0 = a(r3.x);
        float r4 = a(r3.y);
    L7:
        return new b(r0, r4);
    L5:
        r4 = 0.0f;
        goto L7
    }

    public static JSONObject a(int r4, int r5, int r6, int r7) {
        JSONObject r0 = new JSONObject();
        r0.put("x", a(r4));     // Catch: JSONException -> L5
        r0.put("y", a(r5));     // Catch: JSONException -> L5
        r0.put("width", a(r6));     // Catch: JSONException -> L5
        r0.put("height", a(r7));     // Catch: JSONException -> L5
    L7:
        return r0;
    L5:
        e = move-exception;
        d.a("Error with creating viewStateObject", e);
        goto L7
    }

    public static void a(Context r1) {
        if (r1 == null) goto L5;
        c = r1.getResources().getDisplayMetrics().density;
        a = (WindowManager) r1.getSystemService("window");
        return;
    }

    public static void a(JSONObject r1, OutputDeviceStatus r2) {
        r1.put("noOutputDevice", a(r2));     // Catch: JSONException -> L5
        return;
    L5:
        e = move-exception;
        d.a("Error with setting output device status", e);
    }

    public static void a(JSONObject r3, com.iab.omid.library.tradplus.walking.a.C0549a r4) {
        com.iab.omid.library.tradplus.internal.e r0 = r4.a();
        JSONArray r1 = new JSONArray();
        Iterator<String> r5 = r4.b().iterator();
    L4:
        if (r5.hasNext() == false) goto L11;
        r1.put(r5.next());
        goto L4
    L11:
        r3.put("isFriendlyObstructionFor", r1);     // Catch: JSONException -> L8
        r3.put("friendlyObstructionClass", r0.d());     // Catch: JSONException -> L8
        r3.put("friendlyObstructionPurpose", r0.b());     // Catch: JSONException -> L8
        r3.put("friendlyObstructionReason", r0.a());     // Catch: JSONException -> L8
        return;
    L8:
        e = move-exception;
        d.a("Error with setting friendly obstruction", e);
    }

    public static void a(JSONObject r1, Boolean r2) {
        r1.put("hasWindowFocus", r2);     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        d.a("Error with setting has window focus", e);
    }

    public static void a(JSONObject r1, String r2) {
        r1.put("adSessionId", r2);     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        d.a("Error with setting ad session id", e);
    }

    public static void a(JSONObject r1, String r2, Object r3) {
        r1.put(r2, r3);     // Catch: Throwable -> L4 NullPointerException -> L6
        return;
    L4:
        e = move-exception;
        d.a("JSONException during JSONObject.put for name [" + r2 + "]", e);
    }

    public static void a(JSONObject r2, JSONObject r3) {
        JSONArray r1 = r2.optJSONArray("childViews");     // Catch: JSONException -> L8
        if (r1 != null) goto L6;
        r1 = new JSONArray();     // Catch: JSONException -> L8
        r2.put("childViews", r1);     // Catch: JSONException -> L8
    L6:
        r1.put(r3);     // Catch: JSONException -> L8
        return;
    L8:
        e = move-exception;
        e.printStackTrace();
    }

    private static boolean a(OutputDeviceStatus r1) {
        if (a.a[r1.ordinal()] == 1) goto L6;
        return false;
    L6:
        return true;
    }

    private static boolean a(JSONArray r2, JSONArray r3) {
        if (r2 != null) goto L7;
        if (r3 != null) goto L7;
        return true;
    L7:
        if (r2 == null) goto L15;
        if (r3 == null) goto L15;
        if (r2.length() == r3.length()) goto L16;
        return false;
    L16:
        return true;
    L15:
        return false;
    }

    public static void b(JSONObject r4) {
        b r0 = a(r4);
        r4.put("width", r0.a);     // Catch: JSONException -> L5
        r4.put("height", r0.b);     // Catch: JSONException -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }

    public static void b(JSONObject r1, String r2) {
        r1.put("notVisibleReason", r2);     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        d.a("Error with setting not visible reason", e);
    }

    private static boolean b(JSONObject r5, JSONObject r6) {
        JSONArray r7 = r5.optJSONArray("childViews");
        JSONArray r8 = r6.optJSONArray("childViews");
        if (r7 != null) goto L7;
        if (r8 != null) goto L7;
        return true;
    L7:
        if (a(r7, r8) == true) goto L9;
        return false;
    L9:
        int r1 = 0;
    L11:
        if (r1 >= r7.length()) goto L16;
        if (h(r7.optJSONObject(r1), r8.optJSONObject(r1)) == false) goto L14;
        r1 = r1 + 1;
        goto L11
    L14:
        return false;
    L16:
        return true;
    }

    private static boolean c(JSONObject r5, JSONObject r6) {
        JSONArray r7 = r5.optJSONArray("isFriendlyObstructionFor");
        JSONArray r8 = r6.optJSONArray("isFriendlyObstructionFor");
        if (r7 != null) goto L7;
        if (r8 != null) goto L7;
        return true;
    L7:
        if (a(r7, r8) == true) goto L9;
        return false;
    L9:
        int r1 = 0;
    L11:
        if (r1 >= r7.length()) goto L16;
        if (r7.optString(r1, "").equals(r8.optString(r1, "")) == false) goto L14;
        r1 = r1 + 1;
        goto L11
    L14:
        return false;
    L16:
        return true;
    }

    private static boolean d(JSONObject r1, JSONObject r2) {
        return Boolean.valueOf(r1.optBoolean("hasWindowFocus")).equals(Boolean.valueOf(r2.optBoolean("hasWindowFocus")));
    }

    private static boolean e(JSONObject r1, JSONObject r2) {
        return Boolean.valueOf(r1.optBoolean("noOutputDevice")).equals(Boolean.valueOf(r2.optBoolean("noOutputDevice")));
    }

    private static boolean f(JSONObject r9, JSONObject r10) {
        String[] r0 = b;
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L8;
        String r4 = r0[r3];
        if (r9.optDouble(r4) != r10.optDouble(r4)) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return false;
    L8:
        return true;
    }

    private static boolean g(JSONObject r2, JSONObject r3) {
        return r2.optString("adSessionId", "").equals(r3.optString("adSessionId", ""));
    }

    public static boolean h(@NonNull JSONObject r3, @Nullable JSONObject r4) {
        if (r3 != null) goto L7;
        if (r4 != null) goto L7;
        return true;
    L7:
        if (r3 == null) goto L25;
        if (r4 == null) goto L25;
        if (f(r3, r4) == true) goto L13;
    L23:
        return false;
    L13:
        if (g(r3, r4) == false) goto L23;
        if (e(r3, r4) == false) goto L23;
        if (d(r3, r4) == false) goto L23;
        if (c(r3, r4) == false) goto L23;
        if (b(r3, r4) == false) goto L23;
        return true;
    L25:
        return false;
    }
}
