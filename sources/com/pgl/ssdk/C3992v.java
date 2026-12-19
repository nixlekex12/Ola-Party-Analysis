package com.pgl.ssdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import com.pgl.ssdk.ces.out.DungeonFlag;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.pgl.ssdk.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C3992v {
    private static Context a;

    /* JADX INFO: renamed from: com.pgl.ssdk.v$a */
    static class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            w.b(C3992v.b());
            com.pgl.ssdk.ces.a.meta(226, C3992v.b(), null);
            C3987p.a(C3992v.b());
        }
    }

    @DungeonFlag
    public static String a(Context r9) {
        JSONObject r2 = new JSONObject();     // Catch: Throwable -> L52
        r2.put("status", 0);     // Catch: Throwable -> L52
        r2.put("envcode", ((Long) com.pgl.ssdk.ces.a.meta(154, r9, null)).longValue());     // Catch: Throwable -> L52
        r2.put("bootcount", r.a(r9));     // Catch: Throwable -> L52
        Object r3 = com.pgl.ssdk.ces.a.meta(155, r9, null);     // Catch: Throwable -> L52
        if ((r3 instanceof Boolean) == false) goto L7;
        boolean r4 = ((Boolean) r3).booleanValue();     // Catch: Throwable -> L52
    L8:
        r2.put("usb_debug", r4);     // Catch: Throwable -> L52
        JSONArray[] r5 = r.b(r9);     // Catch: Throwable -> L52
        if (r5 != null) goto L11;
    L16:
        int r6 = C3990t.b;     // Catch: Throwable -> L52
        if (r6 != (-1)) goto L25;
        SharedPreferences r7 = L.a(b());     // Catch: Throwable -> L52
        if (r7 == null) goto L24;
        r6 = r7.getInt("camera_count", -1);     // Catch: Throwable -> L52
        if (r6 == (-1)) goto L24;
        C3990t.b = r6;     // Catch: Throwable -> L52
    L24:
        AbstractC3974c.a(new RunnableC3989s());     // Catch: Throwable -> L52
        r6 = -1;
    L25:
        r2.put("camera_count", r6);     // Catch: Throwable -> L52
        if (C3990t.a != (-1)) goto L32;
        TelephonyManager r8 = (TelephonyManager) r9.getSystemService("phone");     // Catch: Throwable -> L52
        if (r8 == null) goto L32;
        C3990t.a = r8.getSimState();     // Catch: Throwable -> L52
    L32:
        r2.put("sim", C3990t.a);     // Catch: Throwable -> L52
        r2.put("virtual_display", w.a(r9));     // Catch: Throwable -> L52
        r2.put("acbs", C3987p.c(r9));     // Catch: Throwable -> L52
        Object r10 = com.pgl.ssdk.ces.a.meta(156, r9, null);     // Catch: Throwable -> L52
        if ((r10 instanceof Boolean) == false) goto L42;
        boolean r11 = ((Boolean) r10).booleanValue();     // Catch: Throwable -> L52
    L43:
        r2.put("bl_unlock", r11);     // Catch: Throwable -> L52
        r2.put("easyclick", C3987p.a());     // Catch: Throwable -> L52
        C3991u.g();     // Catch: Throwable -> L52
        C3991u.a(r2);     // Catch: Throwable -> L52
        String r12 = C3988q.d();     // Catch: Throwable -> L52
        r2.put("romtype", r.c());     // Catch: Throwable -> L52
        if (TextUtils.isEmpty(r12) == true) goto L50;
        r2.put("sign", r12);     // Catch: Throwable -> L52
    L50:
        return (String) com.pgl.ssdk.ces.a.meta(227, r9, r2.toString());
    L42:
        r11 = false;
        goto L43
    L11:
        r2.put("sdata", r5[0]);     // Catch: Throwable -> L52
        r2.put("sdmta", r5[1]);     // Catch: Throwable -> L52
        r2.put("curtime", System.currentTimeMillis() / 1000);     // Catch: Throwable -> L52
        goto L16
    L7:
        r4 = false;
    L52:
        th = move-exception;
        JSONObject r13 = new JSONObject();
        r13.put("status", 3);     // Catch: Throwable -> L62
        r13.put("exception", th.toString());     // Catch: Throwable -> L62
        r13.put("stacktrace", Arrays.toString(th.getStackTrace()));     // Catch: Throwable -> L62
        r13.put("cause", String.valueOf(th.getCause()));     // Catch: Throwable -> L62
        return Base64.encodeToString(r13.toString().getBytes("UTF-8"), 0);
    L62:
        return "eyJzdGF0dXMiOjN9";
    }

    @DungeonFlag
    public static void a() {
        AbstractC3974c.a(new a());
    }

    public static Context b() {
        return a;
    }

    public static void b(Context r0) {
        a = r0;
    }

    public static String c() {
        String r0 = a(a);
        a();
        return r0;
    }
}
