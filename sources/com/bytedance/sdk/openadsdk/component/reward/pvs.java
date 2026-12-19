package com.bytedance.sdk.openadsdk.component.reward;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    public static void pvs(final cR r2, final boolean r3) {
        com.bytedance.sdk.openadsdk.core.Ju.icD().post(new AnonymousClass1(r2, r3));
    }

    public static void pvs(com.bytedance.sdk.openadsdk.core.model.pvs r1, int r2) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (r1.vG() != null) goto L6;
        return;
    L6:
        if (r1.vG().size() > 0) goto L9;
        return;
    L9:
        if (r2 < r1.vG().size()) goto L11;
        r2 = 0;
    L11:
        cR r3 = r1.vG().get(r2);
        pvs(r3, !TextUtils.isEmpty(Jd.pvs(mnm.pvs()).pvs(r3)));
    }
}
