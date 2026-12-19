package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class A2 extends AbstractC3555Ps {
    public final /* synthetic */ T4 A00;

    public A2(T4 r1) {
        this.A00 = r1;
    }

    private final void A00(C3556Pt r3) {
        new Handler(Looper.getMainLooper()).post(new PS(this));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC31428s
    public final /* bridge */ /* synthetic */ void A03(C31408q r1) {
        A00((C3556Pt) r1);
    }
}
