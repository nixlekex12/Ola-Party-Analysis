package com.apm.insight.l;

import android.text.TextUtils;
import com.apm.insight.CrashType;
import com.apm.insight.entity.Header;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class s {
    public static void a(com.apm.insight.entity.a r0, Header r1, CrashType r2) {
        if (r0 == null) goto L5;
        a(r0.h(), r1, r2);
        return;
    }

    public static void a(JSONObject r7, Header r8, CrashType r9) {
        if (r7 == null) goto L22;
        if (r9 == null) goto L26;
        long r1 = r7.optLong("crash_time");
        String r3 = com.apm.insight.i.c().a();
        if (r1 > 0) goto L9;
        return;
    L9:
        if (TextUtils.isEmpty(r9.getName()) == true) goto L24;
        String r10 = "android__" + r3 + "_" + r1 + "_" + r9;     // Catch: JSONException -> L17
        if (r8 == null) goto L15;
        r7 = r8.f();     // Catch: JSONException -> L17
        if (r7 != null) goto L15;
        return;
    L15:
        r7.put("unique_key", r10);     // Catch: JSONException -> L17
        return;
    L17:
        e = move-exception;
        e.printStackTrace();
        return;
    L24:
        return;
    L26:
        return;
    }
}
