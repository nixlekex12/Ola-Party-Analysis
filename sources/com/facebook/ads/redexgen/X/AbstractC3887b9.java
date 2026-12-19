package com.facebook.ads.redexgen.X;

import com.facebook.ads.RewardData;
import com.facebook.ads.internal.protocol.AdPlacementType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3887b9 implements InterfaceC29440p {
    public int A00;
    public long A01;
    public RewardData A02;

    public abstract int A0G();

    public abstract C1F A0H();

    public abstract boolean A0I();

    public AbstractC3887b9() {
    }

    public final void A00(int r1) {
        this.A00 = r1;
    }

    public final void A01(long r1) {
        this.A01 = r1;
    }

    public final void A02(RewardData r1) {
        this.A02 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29440p
    public final AdPlacementType A7e() {
        return AdPlacementType.REWARDED_VIDEO;
    }
}
