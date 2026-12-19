package com.bytedance.sdk.openadsdk.core.act;

import android.content.Context;
import android.net.Uri;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.browser.customtabs.d;

/* JADX INFO: loaded from: classes2.dex */
public class vG implements icD {
    public static void pvs(Context r1, String r2, CustomTabsIntent r3, Uri r4) {
        r3.a.setPackage(r2);
        r3.a(r1, r4);
    }

    @Override // com.bytedance.sdk.openadsdk.core.act.icD
    public void pvs() {
        throw null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.act.icD
    public void pvs(d r1) {
        throw null;
    }
}
