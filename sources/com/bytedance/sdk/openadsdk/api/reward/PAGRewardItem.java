package com.bytedance.sdk.openadsdk.api.reward;

/* JADX INFO: loaded from: classes2.dex */
public class PAGRewardItem {
    private final String icD;
    private final int pvs;

    public PAGRewardItem(int r1, String r2) {
        this.pvs = r1;
        this.icD = r2;
    }

    public int getRewardAmount() {
        return this.pvs;
    }

    public String getRewardName() {
        return this.icD;
    }
}
