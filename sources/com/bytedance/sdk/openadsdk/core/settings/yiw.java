package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class yiw {
    public static String icD;
    public static final yiw pvs = null;
    public boolean Jd;
    public boolean NB;
    public boolean sUS;
    public String vG;

    static {
        pvs = new yiw(null);
        icD = "";
    }

    public yiw(String r4) {
        this.vG = "https://sf19-static.i18n-pglstatp.com/obj/ad-pattern-sg/3p_monitor.9db44671.js";
        this.Jd = true;
        this.NB = true;
        this.sUS = true;
        JSONObject r5 = new JSONObject(r4).optJSONObject("performance_js");     // Catch: Exception -> L12
        String r0 = r5.optString(RemoteMessageConst.Notification.URL, "https://sf19-static.i18n-pglstatp.com/obj/ad-pattern-sg/3p_monitor.9db44671.js");     // Catch: Exception -> L12
        if (TextUtils.isEmpty(r0) == true) goto L6;
        this.vG = r0;     // Catch: Exception -> L12
    L6:
        JSONArray r6 = r5.optJSONArray("execute_time");     // Catch: Exception -> L12
        ArrayList r1 = new ArrayList();     // Catch: Exception -> L12
        int r2 = 0;
    L8:
        if (r2 >= r6.length()) goto L10;
        r1.add(r6.optString(r2));     // Catch: Exception -> L12
        r2 = r2 + 1;     // Catch: Exception -> L12
        goto L8
    L10:
        this.Jd = r1.contains("load_finish");     // Catch: Exception -> L12
        this.sUS = r1.contains("load_fail");     // Catch: Exception -> L12
        this.NB = r1.contains("load");     // Catch: Exception -> L12
        return;
    }
}
