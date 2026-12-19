package com.bytedance.sdk.openadsdk;

import android.content.Context;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.component.yiw;
import com.bytedance.sdk.openadsdk.component.yiw.pvs;

/* JADX INFO: loaded from: classes2.dex */
public class TTC2Proxy {
    private TTC2Proxy() {
    }

    public static void a(Context r0) {
        pvs.pvs(r0);
    }

    public static void load(Context r1, AdSlot r2, PAGAppOpenAdLoadListener r3, int r4) {
        r2.setDurationSlotType(3);
        yiw.pvs(r1).pvs(r2, r3, r4);
    }
}
