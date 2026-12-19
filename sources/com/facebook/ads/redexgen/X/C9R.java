package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9R, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9R extends AbstractC3555Ps {
    public final /* synthetic */ C9Q A00;

    public C9R(C9Q r1) {
        this.A00 = r1;
    }

    private final void A00(C3556Pt r3) {
        new Handler(Looper.getMainLooper()).post(new RunnableC3544Ph(this));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC31428s
    public final /* bridge */ /* synthetic */ void A03(C31408q r1) {
        A00((C3556Pt) r1);
    }
}
