package com.yy.base.utils;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.text.TextUtils;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class i {
    private static final HashMap<String, Integer> a = null;

    static {
        HashMap<String, Integer> r0 = new HashMap();
        a = r0;
        r0.put("black", -16777216);
        r0.put("darkgray", -12303292);
        r0.put("gray", -7829368);
        r0.put("lightgray", -3355444);
        r0.put("white", -1);
        r0.put("red", -65536);
        r0.put("green", -16711936);
        r0.put("blue", -16776961);
        r0.put("yellow", -256);
        r0.put("cyan", -16711681);
        r0.put("magenta", -65281);
        r0.put("aqua", -16711681);
        r0.put("fuchsia", -65281);
        r0.put("darkgrey", -12303292);
        r0.put("grey", -7829368);
        r0.put("lightgrey", -3355444);
        r0.put("lime", -16711936);
        r0.put("maroon", -8388608);
        r0.put("navy", -16777088);
        r0.put("olive", -8355840);
        r0.put("purple", -8388480);
        r0.put("silver", -4144960);
        r0.put("teal", -16744320);
    }

    public static int a(int r1, int r2) {
        return (r1 & 16777215) | (((int) (((r2 / 100.0f) * 255.0f) + 0.5f)) << 24);
    }

    public static String b(String r3) {
        if (r.e(r3) == true) goto L13;
        String r4 = r3.trim();
        if (r4.startsWith("##") == false) goto L9;
        return r4.replace("##", "#");
    L9:
        if (r4.startsWith("#") == false) goto L12;
        return r4;
    L12:
        return "#" + r4;
    L13:
        return "";
    }

    public static int c(String r1) {
        return d(r1, "#f3f3f3");
    }

    @SuppressLint({"colorParseUsage"})
    public static int d(String r10, String r11) {
        if (TextUtils.isEmpty(r10) == true) goto L18;
        if (TextUtils.isEmpty(r10.trim()) == true) goto L18;
        String r4 = r10.trim();     // Catch: Exception -> L12
        if (r4.startsWith("#") == true) goto L10;
        r4 = "#" + r4;     // Catch: Exception -> L12
        com.yy.base.a.c("ColorUtils", "getCardBgColor", new Object[]{new IllegalArgumentException("color invalid: " + r10)});     // Catch: Exception -> L12
    L10:
        return Color.parseColor(r4);
    L12:
        e = move-exception;
        com.yy.base.a.c("ColorUtils", "getCardBgColor %s", new Object[]{e, JSONObject.quote(r10)});
        if (r10.startsWith("##") == false) goto L18;
        return d(r10.replace("##", "#"), r11);
    L18:
        return Color.parseColor(r11);
    }

    public static int e(String r1) {
        return f(r1, 0);
    }

    @SuppressLint({"colorParseUsage"})
    public static int f(String r2, int r3) {
        if (r.e(r2) == false) goto L5;
        return r3;
    L5:
        if (r.e(r2.trim()) == false) goto L7;
        return r3;
    L7:
        if ("#".equals(r2.trim()) == true) goto L18;
        return Color.parseColor(r2.trim());
    L11:
        e = move-exception;
        com.yy.base.a.d("ColorUtils", e);
        return r3;
    L18:
        return r3;
    }
}
