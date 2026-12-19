package com.bytedance.sdk.component.adexpress.dynamic.Jd;

import com.bytedance.sdk.component.adexpress.icD.Ju;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class yiw implements so {
    private com.bytedance.sdk.component.adexpress.dynamic.NB.icD pvs;

    public yiw() {
    }

    private void icD(Ju r14) {
        JSONObject r0 = r14.vG();     // Catch: Exception -> L7
        JSONObject r2 = new JSONObject(r0.optString("template_Plugin"));     // Catch: Exception -> L7
        JSONObject r1 = r0.optJSONObject("creative");     // Catch: Exception -> L7
        com.bytedance.sdk.component.adexpress.dynamic.vG.so r15 = new sUS(r2, r1, r0.optJSONObject("AdSize"), new JSONObject(r0.optString("diff_template_Plugin"))).pvs(r14.icD(), r14.Wyp(), r1.optDouble("score_exact_i18n"), r1.optString("comment_num_i18n"), r14);     // Catch: Exception -> L7
        JSONObject r3 = new JSONObject(r1.optString("dynamic_creative"));     // Catch: Throwable -> L6
        r15.pvs(r3.optString(RemoteMessageConst.Notification.COLOR));     // Catch: Throwable -> L6
        r15.pvs(r3.optJSONArray("material_center"));     // Catch: Throwable -> L6
    L4:
        this.pvs.pvs(r15);     // Catch: Exception -> L7
        return;
    }

    static /* synthetic */ void pvs(yiw r0, Ju r1) {
        r0.icD(r1);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.Jd.so
    public void pvs(com.bytedance.sdk.component.adexpress.dynamic.NB.icD r1) {
        this.pvs = r1;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.Jd.so
    public void pvs(final Ju r3) {
        if (r3.kj() != 1) goto L6;
        icD(r3);
        return;
    L6:
        final String r1 = "dynamicparse";
        com.bytedance.sdk.component.adexpress.Jd.vG.pvs(new AnonymousClass1(this, r1, r3), 5);
    }
}
