package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3959cU {
    public InterfaceC3960cV A00;
    public C3946cH A01;
    public final InterfaceC3960cV A02;
    public final InterfaceC3968ce A03;
    public final InterfaceC3961cW A04;
    public final LinkedHashMap<Integer, Runnable> A05;

    public C3959cU(InterfaceC3968ce r2, InterfaceC3961cW r3) {
        this.A05 = new LinkedHashMap();
        this.A02 = new HD(this);
        this.A03 = r2;
        this.A04 = r3;
    }

    public static /* synthetic */ InterfaceC3960cV A00(C3959cU r0) {
        return r0.A00;
    }

    public static C3959cU A01() {
        return new C3959cU(new HH(), null);
    }

    public static /* synthetic */ LinkedHashMap A02(C3959cU r0) {
        return r0.A05;
    }

    private void A03(AbstractC3962cY r3, InterfaceC3966cc r4, HB r5) {
        C3946cH r1 = C3946cH.A00(r3, r4, r5);
        this.A01 = r1;
        if (0 == 0) goto L5;
        r1.A01(null);
    L5:
        this.A01.A02(this.A02);
    }

    private final void A04(InterfaceC3945cG r2) {
        C3946cH localViewpointWatcher = this.A01;
        if (localViewpointWatcher == null) goto L7;
        if (r2 == null) goto L8;
        localViewpointWatcher.A03(r2);
        return;
    L8:
        return;
    }

    private final void A05(InterfaceC3945cG r2, C3964ca r3) {
        C3946cH localViewpointWatcher = this.A01;
        if (localViewpointWatcher == null) goto L8;
        if (r2 == null) goto L9;
        if (r3 == null) goto L10;
        localViewpointWatcher.A04(r2, r3);
        return;
    L10:
        return;
    L9:
        return;
    }

    public final void A06(View r2) {
        if (r2 == null) goto L6;
        H3 r0 = H3.A00(r2);
    L4:
        A04(r0);
        return;
    L6:
        r0 = null;
        goto L4
    }

    public final void A07(View r2, C3964ca r3) {
        if (r2 == null) goto L6;
        H3 r0 = H3.A00(r2);
    L4:
        A05(r0, r3);
        return;
    L6:
        r0 = null;
        goto L4
    }

    public final void A08(AbstractC3962cY r4, View r5) {
        if (r4 == null) goto L6;
        if (r5 == null) goto L7;
        final InterfaceC3961cW r1 = null;
        A03(r4, new HE(r5, this.A03), new C31006w(r1));
        return;
    L7:
        return;
    }
}
