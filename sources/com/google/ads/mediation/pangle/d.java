package com.google.ads.mediation.pangle;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.PAGRequest;
import com.google.android.gms.ads.mediation.MediationAdConfiguration;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    public static void a(PAGRequest r1, String r2, MediationAdConfiguration r3) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        String r4 = r3.getWatermark();
        if (TextUtils.isEmpty(r4) == false) goto L8;
        return;
    L8:
        Map<String, Object> r5 = r1.getExtraInfo();
        if (r5 != null) goto L11;
        r5 = new HashMap();
    L11:
        r5.put("admob_watermark", r4);
        r1.setExtraInfo(r5);
    }
}
