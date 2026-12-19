package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9a, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C31499a extends AbstractC3555Ps {
    public final /* synthetic */ C3638Sx A00;

    public C31499a(C3638Sx r1) {
        this.A00 = r1;
    }

    private final void A00(C3556Pt r3) {
        new Handler(Looper.getMainLooper()).post(new RunnableC3537Pa(this));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC31428s
    public final /* bridge */ /* synthetic */ void A03(C31408q r1) {
        A00((C3556Pt) r1);
    }
}
