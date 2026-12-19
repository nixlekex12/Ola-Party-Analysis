package com.bytedance.sdk.openadsdk.yiw;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class pvs implements vG {
    private final icD icD;
    private final cR pvs;
    private final Map<String, com.com.bytedance.overseas.sdk.pvs.vG> vG;

    private pvs(icD r2, cR r3) {
        this.vG = new HashMap();
        this.icD = r2;
        this.pvs = r3;
    }

    private cR pvs(JSONObject r6, String r7) {
        String r0 = null;
        if (r6 != null) goto L5;
        return null;
    L5:
        cR r1 = cR.vG();
        r1.vG(r6);
        if (TextUtils.isEmpty(r7) == true) goto L9;
        r1.uc(r7);
    L9:
        if (this.pvs != null) goto L12;
        return r1;
    L12:
        if (r1.Ca() == null) goto L15;
        r0 = r1.Ca().pvs();
    L15:
        if (TextUtils.isEmpty(r0) == true) goto L17;
        com.bytedance.sdk.openadsdk.core.model.vG r8 = this.pvs.Ca();
        if (r8 != null) goto L21;
    L24:
        JSONObject r9 = new JSONObject();
        if (r8 != null) goto L40;
        String r3 = "null";
    L29:
        r9.put("lu", r3);     // Catch: JSONException -> L31
        r9.put("ju", r0);     // Catch: JSONException -> L31
    L32:
        cR r2 = this.pvs;
        com.bytedance.sdk.openadsdk.core.Jd.pvs(r2, jlb.pvs(r2), -5, r9);
        if (r8 != null) goto L35;
    L39:
        return r1;
    L35:
        if (r0.contains("play.google.com/store") == false) goto L39;
        if (r0.contains("referrer") == true) goto L39;
        r1.Ca().pvs(r8.pvs());
        goto L39
    L40:
        r3 = r8.pvs();     // Catch: JSONException -> L31
        goto L29
    L21:
        if (r0.equals(r8.pvs()) == false) goto L24;
        return this.pvs;
    L17:
        return this.pvs;
    }

    public static pvs pvs(icD r1, cR r2) {
        return new pvs(r1, r2);
    }

    private com.com.bytedance.overseas.sdk.pvs.vG pvs(@NonNull Context r1, @NonNull cR r2, @NonNull JSONObject r3, @NonNull String r4, boolean r5) {
        com.com.bytedance.overseas.sdk.pvs.vG r6 = com.com.bytedance.overseas.sdk.pvs.Jd.pvs(r1, r2, r4);
        r6.pvs(true);
        return r6;
    }

    private void pvs(Context r8, cR r9, JSONObject r10, int r11, boolean r12) {
        if (r8 == null) goto L18;
        if (r9 != null) goto L5;
        return;
    L5:
        if (r9.Ca() == null) goto L20;
        if (r10 != null) goto L8;
        return;
    L8:
        if (this.icD != null) goto L11;
        return;
    L11:
        if (this.vG.get(r9.Ca().pvs()) == null) goto L13;
        return;
    L13:
        String r5 = jlb.icD(r11);
        if (TextUtils.isEmpty(r5) == false) goto L16;
        return;
    L16:
        com.com.bytedance.overseas.sdk.pvs.vG r13 = pvs(r8, r9, r10, r5, r12);
        this.vG.put(r9.Ca().pvs(), r13);
        return;
    L20:
        return;
    }

    private void pvs(cR r3, JSONObject r4) {
        if (this.icD == null) goto L18;
        if (r3 != null) goto L6;
        return;
    L6:
        if (r3.Ca() == null) goto L21;
        String r5 = r3.Ca().pvs();
        if (this.vG.containsKey(r5) == false) goto L20;
        this.vG.remove(r5);
        JSONObject r6 = new JSONObject();     // Catch: JSONException -> L13
        r6.put(CrashHianalyticsData.MESSAGE, "success");     // Catch: JSONException -> L13
        r6.put("status", "unsubscribed");     // Catch: JSONException -> L13
        r6.put("appad", r4);     // Catch: JSONException -> L13
        this.icD.pvs("app_ad_event", r6);     // Catch: JSONException -> L13
        return;
    L13:
        e = move-exception;
        Ju.pvs("JsAppAdDownloadManager", e.getMessage());
        return;
    L20:
        return;
    L21:
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.yiw.vG
    public void pvs() {
        this.vG.clear();
    }

    @Override // com.bytedance.sdk.openadsdk.yiw.vG
    public void pvs(Context r1, JSONObject r2, String r3) {
        if (r1 == null) goto L8;
        cR r4 = this.pvs;
        if (r4 == null) goto L9;
        com.com.bytedance.overseas.sdk.pvs.Jd.pvs(r1, r4, r3).Jd();
        return;
    L9:
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.yiw.vG
    public void pvs(Context r8, JSONObject r9, String r10, int r11, boolean r12) {
        if (r8 == null) goto L9;
        if (r9 == null) goto L11;
        JSONObject r4 = r9.optJSONObject(RemoteMessageConst.DATA);
        if (r4 == null) goto L10;
        pvs(r8, pvs(r4, r10), r4, r11, r12);
        return;
    L10:
        return;
    L11:
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.yiw.vG
    public void pvs(JSONObject r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        JSONObject r3 = r2.optJSONObject(RemoteMessageConst.DATA);
        if (r3 == null) goto L8;
        pvs(pvs(r3, null), r3);
        return;
    }
}
