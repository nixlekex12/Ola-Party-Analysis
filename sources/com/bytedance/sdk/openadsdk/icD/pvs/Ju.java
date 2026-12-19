package com.bytedance.sdk.openadsdk.icD.pvs;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Ju implements com.bytedance.sdk.openadsdk.Wyp.icD {
    private final boolean icD;
    private final com.bytedance.sdk.component.sUS.pvs.sUS.Jd pvs;

    public Ju(boolean r1, com.bytedance.sdk.component.sUS.pvs.sUS.Jd r2) {
        this.pvs = r2;
        this.icD = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.Wyp.icD
    @Nullable
    public com.bytedance.sdk.openadsdk.Wyp.pvs.vG getLogStats() throws Exception {
        if (this.pvs != null) goto L6;
        return null;
    L6:
        JSONObject r0 = new JSONObject();
        r0.put("success", this.icD);
        r0.put(RemoteMessageConst.Notification.URL, this.pvs.icD());
        int r1 = this.pvs.Jd();
        int r2 = 0;
        if (r1 > 0) goto L9;
        r1 = 0;
    L9:
        r0.put("retry_times", r1);
        r0.put("ad_id", this.pvs.sUS());
        r0.put("track_type", this.pvs.NB());
        if (this.icD == true) goto L12;
        int r3 = 4;
    L19:
        r0.put("upload_scene", r3);
        String r4 = this.pvs.yiw();
        if (TextUtils.isEmpty(r4) == true) goto L25;
        JSONArray r5 = new JSONArray();
        String[] r6 = r4.split(",");
        int r7 = r6.length;
        int r8 = 0;
    L22:
        if (r8 >= r7) goto L24;
        r5.put(r6[r8]);
        r8 = r8 + 1;
        goto L22
    L24:
        r0.put("error_code", r5);
    L25:
        String r9 = this.pvs.Mxy();
        if (TextUtils.isEmpty(r9) == true) goto L32;
        JSONArray r10 = new JSONArray();
        String[] r11 = r9.split(",");
        int r12 = r11.length;
    L28:
        if (r2 >= r12) goto L30;
        r10.put(r11[r2]);
        r2 = r2 + 1;
        goto L28
    L30:
        r0.put("error_msg", r10);
    L32:
        return com.bytedance.sdk.openadsdk.Wyp.pvs.Jd.icD().pvs("track_link_result").icD(r0.toString());
    L12:
        if (this.pvs.Wyp() == false) goto L15;
        r3 = 3;
        goto L19
    L15:
        if (this.pvs.Jd() > 0) goto L17;
        r3 = 1;
        goto L19
    L17:
        r3 = 2;
        goto L19
    }
}
