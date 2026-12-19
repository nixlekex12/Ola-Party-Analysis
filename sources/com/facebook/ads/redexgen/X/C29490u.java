package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdPlacementType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0u, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C29490u {
    public static InterfaceC29440p A00;

    public C29490u() {
    }

    public final InterfaceC29440p A00(C3780Yn r3, AdPlacementType r4) {
        InterfaceC29440p r0 = A00;
        if (r0 == null) goto L6;
        return r0;
    L6:
        switch(C29480t.A00[r4.ordinal()]) {
            case 1: goto L18;
            case 2: goto L16;
            case 3: goto L14;
            case 4: goto L12;
            case 5: goto L10;
            default: goto L7;
        };
    L7:
        return null;
    L10:
        return new FY();
    L12:
        return new C3289Fb(r3);
    L14:
        return new C3898bK(r3);
    L16:
        return new C3900bM();
    L18:
        return new C3901bN();
    }
}
