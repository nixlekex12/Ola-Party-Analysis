package com.applovin.impl.mediation;

import androidx.annotation.NonNull;
import com.applovin.mediation.MaxReward;

/* JADX INFO: loaded from: classes.dex */
public class MaxRewardImpl implements MaxReward {
    private final String a;
    private final int b;

    private MaxRewardImpl(int r1, String r2) {
        if (r1 < 0) goto L7;
        this.a = r2;
        this.b = r1;
        return;
    L7:
        throw new IllegalArgumentException("Reward amount must be greater than or equal to 0");
    }

    public static MaxReward create(int r1, String r2) {
        return new MaxRewardImpl(r1, r2);
    }

    public static MaxReward createDefault() {
        return create(0, "");
    }

    @Override // com.applovin.mediation.MaxReward
    public final int getAmount() {
        return this.b;
    }

    @Override // com.applovin.mediation.MaxReward
    public final String getLabel() {
        return this.a;
    }

    @NonNull
    public String toString() {
        return "MaxReward{amount=" + this.b + ", label=" + this.a + "}";
    }
}
