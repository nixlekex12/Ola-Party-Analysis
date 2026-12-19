package com.bytedance.sdk.openadsdk.component.pvs;

import android.R;
import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenAdExpressView;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.rCZ;
import com.bytedance.sdk.openadsdk.core.nativeexpress.sUS;
import com.bytedance.sdk.openadsdk.core.nativeexpress.yiw;
import com.com.bytedance.overseas.sdk.pvs.Jd;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class icD {
    public static sUS icD(final cR r7, Activity r8, final com.bytedance.sdk.openadsdk.component.so.pvs r9, PAGAppOpenAdExpressView r10) {
        final Context r1 = r8.getApplicationContext();
        final String r3 = "open_ad";
        final int r4 = 4;
        sUS r6 = new AnonymousClass2(r1, r7, r3, r4, r9);
        r6.pvs(r10);
        pvs(r8.getApplicationContext(), r7, r6);
        pvs(r6, r7);
        return r6;
    }

    public static pvs pvs(cR r7, Activity r8, com.bytedance.sdk.openadsdk.component.so.pvs r9) {
        pvs r6 = new pvs(r8.getApplicationContext(), r7, "open_ad", 4, r9);
        r6.pvs(r8.findViewById(R.id.content));
        r6.icD(r8.findViewById(520093713));
        pvs(r8.getApplicationContext(), r7, r6);
        pvs(r6, r7);
        return r6;
    }

    public static yiw pvs(final cR r7, final Activity r8, final com.bytedance.sdk.openadsdk.component.so.pvs r9, PAGAppOpenAdExpressView r10) {
        final String r3 = "open_ad";
        final int r4 = 4;
        yiw r6 = new AnonymousClass1(r8, r7, r3, r4, r9);
        r6.pvs(r10);
        pvs(r8.getApplicationContext(), r7, r6);
        pvs(r6, r7);
        return r6;
    }

    private static void pvs(Context r2, cR r3, com.bytedance.sdk.openadsdk.core.icD.icD r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.jhZ() != 4) goto L8;
        r4.pvs(Jd.pvs(r2, r3, "open_ad"));
        return;
    }

    public static void pvs(com.bytedance.sdk.openadsdk.core.icD.icD r3, cR r4) {
        HashMap r0 = new HashMap();
        r0.put("click_area", Integer.valueOf(r4.kj()));
        if (cR.NB(r4) == false) goto L5;
        String r1 = "video_normal_ad";
    L6:
        r0.put("openad_creative_type", r1);
        if (rCZ.qh(r4) == false) goto L9;
        int r5 = 3;
    L10:
        r0.put("click_scence", Integer.valueOf(r5));
        r3.pvs(r0);
        return;
    L9:
        r5 = 1;
        goto L10
    L5:
        r1 = "image_normal_ad";
        goto L6
    }
}
