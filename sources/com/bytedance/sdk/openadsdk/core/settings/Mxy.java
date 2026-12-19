package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Mxy {
    public static final Mxy pvs = null;
    private final HashMap<String, pvs> icD;

    public static class pvs {
        public int Jd;
        public String NB;
        public String icD;
        public final String pvs;
        public int vG;

        public pvs(JSONObject r3) {
            this.pvs = r3.optString("name");
            this.icD = r3.optString(HiAnalyticsConstant.BI_KEY_APP_ID);
            this.vG = r3.optInt("init_thread", 2);
            this.Jd = r3.optInt("request_after_init", 2);
            this.NB = r3.optString("class_name");
        }
    }

    static {
        pvs = new Mxy("");
    }

    public Mxy(String r5) {
        this.icD = new HashMap();
        if (TextUtils.isEmpty(r5) == false) goto L16;
        return;
    L16:
        JSONArray r0 = new JSONArray(r5);     // Catch: JSONException -> L13
        int r6 = 0;
    L7:
        if (r6 >= r0.length()) goto L12;
        JSONObject r1 = r0.optJSONObject(r6);     // Catch: JSONException -> L13
        if (r1 == null) goto L11;
        pvs r2 = new pvs(r1);     // Catch: JSONException -> L13
        this.icD.put(r2.pvs, r2);     // Catch: JSONException -> L13
    L11:
        r6 = r6 + 1;
        goto L7
    L12:
        return;
    L13:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("MediationInitConfigs", e.getMessage());
    }
}
