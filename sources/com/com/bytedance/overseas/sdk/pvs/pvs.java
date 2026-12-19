package com.com.bytedance.overseas.sdk.pvs;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.icD.kj;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class pvs extends icD {
    public pvs(Context r1, cR r2, String r3) {
        super(r1, r2, r3);
    }

    private static void pvs(cR r2, Map<String, Object> r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (r2 != null) goto L7;
    L13:
        r3.put("can_query_install", 0);
        return;
    L7:
        if (r2.xyK() != 0) goto L13;
        if (r2.Jd() == true) goto L11;
        boolean r4 = true;
    L12:
        r3.put("auto_click", Boolean.valueOf(r4));
        goto L13
    L11:
        r4 = false;
        goto L12
    }

    public static boolean pvs(cR r3, String r4, Context r5, String r6, Map<String, Object> r7) {
        if (r3 != null) goto L5;
    L22:
        if (TextUtils.isEmpty(r4) == true) goto L20;
        Intent r8 = jlb.pvs(r5, r4);     // Catch: Throwable -> L21
        if (r8 != null) goto L12;
        return false;
    L12:
        r8.putExtra("START_ONLY_FOR_ANDROID", true);     // Catch: Throwable -> L21
        if ((r5 instanceof Activity) == true) goto L15;
        r8.addFlags(268435456);     // Catch: Throwable -> L21
    L15:
        r5.startActivity(r8);     // Catch: Throwable -> L21
        if (r7 != null) goto L18;
        r7 = new HashMap();     // Catch: Throwable -> L21
    L18:
        pvs(r3, r7);     // Catch: Throwable -> L21
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r3, r6, "click_open", r7);     // Catch: Throwable -> L21
        return true;
    L20:
        return false;
    L5:
        if (r3.EFw() != 0) goto L22;
        return false;
    }

    public static boolean pvs(String r5, Context r6, String r7, cR r8, Map<String, Object> r9) {
        Intent r1 = null;
    L19:
        th = th;
    L20:
        JSONObject r10 = new JSONObject();
        r10.put("exception", th.getMessage());     // Catch: Exception -> L27
        if (r1 == null) goto L24;
        r10.put(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, r1.toString());     // Catch: Exception -> L27
    L24:
        r10.put("can_query_install", 0);     // Catch: Exception -> L27
    L25:
        com.bytedance.sdk.openadsdk.core.Jd.pvs(r8, r7, -4, r10);
    L26:
        return false;
    L4:
        if (TextUtils.isEmpty(r5) == true) goto L17;
        Uri r2 = Uri.parse(r5);     // Catch: Throwable -> L19
        Intent r3 = new Intent("android.intent.action.VIEW");     // Catch: Throwable -> L19
        r3.setData(r2);     // Catch: Throwable -> L14
        if ((r6 instanceof Activity) == true) goto L9;
        r3.addFlags(268435456);     // Catch: Throwable -> L14
    L9:
        if (r9 != null) goto L11;
        r9 = new HashMap();     // Catch: Throwable -> L14
    L11:
        pvs(r8, r9);     // Catch: Throwable -> L14
        r9.put(RemoteMessageConst.Notification.URL, r5);     // Catch: Throwable -> L14
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r8, r7, "open_url_app", r9);     // Catch: Throwable -> L14
        r6.startActivity(r3);     // Catch: Throwable -> L14
        kj.pvs().pvs(r9).pvs(r8, r7);     // Catch: Throwable -> L14
        com.bytedance.sdk.openadsdk.icD.vG.pvs("dp_start_act_success", r8, r7, r9);     // Catch: Throwable -> L14
        return true;
    L14:
        th = th;
        r1 = r3;
        goto L20
    L17:
        com.bytedance.sdk.openadsdk.core.Jd.pvs(r8, r7, -2, null);     // Catch: Throwable -> L19
        goto L26
    }

    @Override // com.com.bytedance.overseas.sdk.pvs.icD
    public boolean icD() {
        com.bytedance.sdk.openadsdk.core.Jd.pvs(this.icD, this.vG, 1, null);
        if (this.icD.Zm() == null) goto L21;
        HashMap r0 = new HashMap();
        cR r3 = this.icD;
        if (r3 == null) goto L14;
        if (r3.xyK() != 0) goto L14;
        if (this.yiw < 11) goto L11;
        boolean r4 = true;
    L12:
        r0.put("dpl_probability_jump", Boolean.valueOf(r4));
        goto L14
    L11:
        r4 = false;
    L14:
        if (pvs(this.icD.Zm().pvs(), vG(), this.vG, this.icD, r0) == false) goto L17;
        return true;
    L17:
        if (this.Jd == true) goto L19;
    L20:
        this.Jd = true;
        pvs(this.icD, r0);
        com.bytedance.sdk.openadsdk.icD.vG.pvs(this.icD, this.vG, "open_fallback_url", r0);
    L22:
        return false;
    L19:
        if (this.sUS.get() == false) goto L22;
    L21:
        com.bytedance.sdk.openadsdk.core.Jd.pvs(this.icD, this.vG, -1, null);
        goto L22
    }

    @Override // com.com.bytedance.overseas.sdk.pvs.icD, com.com.bytedance.overseas.sdk.pvs.vG
    public boolean pvs() {
        boolean r1 = false;
        if (this.pvs != null) goto L5;
        return false;
    L5:
        HashMap r0 = null;
        cR r2 = this.icD;
        if (r2 == null) goto L14;
        if (r2.xyK() != 0) goto L14;
        r0 = new HashMap();
        if (this.yiw < 11) goto L12;
        r1 = true;
    L12:
        r0.put("dpl_probability_jump", Boolean.valueOf(r1));
    L14:
        return pvs(this.icD, this.pvs.vG(), vG(), this.vG, r0);
    }
}
