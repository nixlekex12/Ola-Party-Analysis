package com.facebook.ads.redexgen.X;

import com.facebook.ads.VideoStartReason;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3443Lk {
    public static QM A00(VideoStartReason r2) {
        switch(C3442Lj.A00[r2.ordinal()]) {
            case 1: goto L11;
            case 2: goto L9;
            case 3: goto L7;
            default: goto L5;
        };
    L5:
        return QM.A03;
    L7:
        return QM.A04;
    L9:
        return QM.A03;
    L11:
        return QM.A02;
    }
}
