package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Va, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3692Va implements InterfaceC3967cd<C3374Io, C3379It> {
    public VX A00;

    public C3692Va(VX r1) {
        this.A00 = r1;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ca != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC3967cd
    public final void A5c(C3964ca<C3374Io, C3379It> r3, InterfaceC3954cP r4) {
        switch(Im.A00[r4.A8J(r3).ordinal()]) {
            case 1: goto L5;
            case 2: goto L5;
            default: goto L4;
        };
    L4:
        return;
    L5:
        this.A00.A02(r3, r4);
    }
}
