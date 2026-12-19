package com.huawei.hms.framework.network.grs.g.j;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.huawei.hms.framework.network.grs.g.k.d;
import com.huawei.hms.framework.network.grs.h.c;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private static final String a = "a";
    private static d b;

    public static synchronized d a(Context r6) {
        monitor-enter(a.class);
        d r1 = b;     // Catch: Throwable -> L29
        if (r1 == null) goto L8;
        monitor-exit(a.class);
        return r1;
    L8:
        String r7 = c.a(GrsApp.getInstance().getBrand("/") + "grs_sdk_server_config.json", r6);     // Catch: Throwable -> L29
        ArrayList r2 = null;
        if (TextUtils.isEmpty(r7) == false) goto L32;
        monitor-exit(a.class);
        return null;
    L32:
        JSONObject r8 = new JSONObject(r7).getJSONObject("grs_server");     // Catch: JSONException -> L24 Throwable -> L29
        JSONArray r3 = r8.getJSONArray("grs_base_url");     // Catch: JSONException -> L24 Throwable -> L29
        if (r3 != null) goto L17;
    L22:
        d r4 = new d();     // Catch: JSONException -> L24 Throwable -> L29
        b = r4;     // Catch: JSONException -> L24 Throwable -> L29
        r4.a(r2);     // Catch: JSONException -> L24 Throwable -> L29
        b.b(r8.getString("grs_query_endpoint_1.0"));     // Catch: JSONException -> L24 Throwable -> L29
        b.a(r8.getString("grs_query_endpoint_2.0"));     // Catch: JSONException -> L24 Throwable -> L29
        b.a(r8.getInt("grs_query_timeout"));     // Catch: JSONException -> L24 Throwable -> L29
    L26:
        d r9 = b;     // Catch: Throwable -> L29
        monitor-exit(a.class);
        return r9;
    L17:
        if (r3.length() <= 0) goto L22;
        r2 = new ArrayList();     // Catch: JSONException -> L24 Throwable -> L29
        int r5 = 0;
    L20:
        if (r5 >= r3.length()) goto L22;
        r2.add(r3.get(r5).toString());     // Catch: JSONException -> L24 Throwable -> L29
        r5 = r5 + 1;     // Catch: JSONException -> L24 Throwable -> L29
    L24:
        e = move-exception;
        Logger.w(a, "getGrsServerBean catch JSONException: %s", new Object[]{StringUtils.anonymizeMessage(e.getMessage())});     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        throw th;
    }
}
