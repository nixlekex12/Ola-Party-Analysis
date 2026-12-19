package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class YX implements KJ {
    public YX() {
    }

    @Override // com.facebook.ads.redexgen.X.KJ
    public final void AFC(Throwable r3, Object r4) {
        if ((r4 instanceof InterfaceC31047b) == false) goto L9;
        C3780Yn adContext = ((InterfaceC31047b) r4).A5t();
        if (adContext == null) goto L13;
        adContext.A0O(r3);
        return;
    L13:
        return;
    L9:
        if ((r4 instanceof View) == false) goto L14;
        Context r1 = ((View) r4).getContext();
        if ((r1 instanceof C3780Yn) == false) goto L15;
        ((C3780Yn) r1).A0O(r3);
        return;
    L15:
        return;
    }
}
