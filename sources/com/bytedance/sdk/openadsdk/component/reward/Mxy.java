package com.bytedance.sdk.openadsdk.component.reward;

import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardItem;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;

/* JADX INFO: loaded from: classes2.dex */
public class Mxy implements com.bytedance.sdk.openadsdk.apiImpl.Jd.pvs {
    private final PAGRewardedAdInteractionCallback icD;
    private final PAGRewardedAdInteractionListener pvs;

    public Mxy(PAGRewardedAdInteractionCallback r1) {
        this.icD = r1;
    }

    public Mxy(PAGRewardedAdInteractionListener r1) {
        this.pvs = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.Jd.pvs
    public void icD() {
        PAGRewardedAdInteractionListener r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.onAdDismissed();
        return;
    L6:
        PAGRewardedAdInteractionCallback r1 = this.icD;
        if (r1 == null) goto L10;
        r1.onAdDismissed();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
    public void onAdClicked() {
        PAGRewardedAdInteractionListener r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.onAdClicked();
        return;
    L6:
        PAGRewardedAdInteractionCallback r1 = this.icD;
        if (r1 == null) goto L10;
        r1.onAdClicked();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.Jd.pvs
    public void pvs() {
        PAGRewardedAdInteractionListener r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.onAdShowed();
        return;
    L6:
        PAGRewardedAdInteractionCallback r1 = this.icD;
        if (r1 == null) goto L10;
        r1.onAdShowed();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.Jd.pvs
    public void pvs(boolean r2, int r3, String r4, int r5, String r6) {
        PAGRewardedAdInteractionListener r0 = this.pvs;
        if (r0 == null) goto L9;
        if (r2 == false) goto L7;
        r0.onUserEarnedReward(new PAGRewardItem(r3, r4));
        return;
    L7:
        r0.onUserEarnedRewardFail(r5, r6);
        return;
    L9:
        PAGRewardedAdInteractionCallback r1 = this.icD;
        if (r1 == null) goto L16;
        if (r2 == false) goto L14;
        r1.onUserEarnedReward(new PAGRewardItem(r3, r4));
        return;
    L14:
        r1.onUserEarnedRewardFail(new PAGErrorModel(r5, r6));
        return;
    }
}
