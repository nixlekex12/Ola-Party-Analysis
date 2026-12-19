package com.bytedance.sdk.openadsdk;

import android.content.Context;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.component.reward.NB;
import com.bytedance.sdk.openadsdk.component.reward.Wyp;
import com.bytedance.sdk.openadsdk.component.reward.kj;
import com.bytedance.sdk.openadsdk.component.reward.yiw;
import com.bytedance.sdk.openadsdk.component.vG.icD;

/* JADX INFO: loaded from: classes2.dex */
public class TTC3Proxy {
    public TTC3Proxy() {
    }

    public static void a(Context r1) {
        kj.pvs(r1).pvs();     // Catch: Throwable -> L5
    L9:
        NB.pvs(r1).pvs();     // Catch: Throwable -> L6
        return;
    }

    public static void loadFull(Context r1, AdSlot r2, PAGInterstitialAdLoadListener r3) {
        r2.setDurationSlotType(8);
        NB.pvs(r1).pvs(r2, new icD(r3));
    }

    public static void loadReward(Context r1, AdSlot r2, PAGRewardedAdLoadListener r3) {
        r2.setDurationSlotType(7);
        kj.pvs(r1).pvs(r2, new yiw(r3));
    }

    public static void verityPlayable(String r0, int r1, String r2, String r3, String r4) {
        Wyp.pvs(r0, r1, r2, r3, r4);
    }
}
