package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.ads.NativeAd;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ZM implements P0 {
    public final /* synthetic */ NativeAd A00;
    public final /* synthetic */ ZH A01;
    public final /* synthetic */ V2 A02;

    public ZM(ZH r1, V2 r2, NativeAd r3) {
        this.A01 = r1;
        this.A02 = r2;
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.P0
    public final void A9L() {
    }

    @Override // com.facebook.ads.redexgen.X.P0
    public final void ABO(B0 r5) {
        new Handler(Looper.getMainLooper()).postDelayed(new ZN(this, r5), 1);
    }

    @Override // com.facebook.ads.redexgen.X.P0
    public final void ABd() {
        if (ZH.A03(this.A01) == null) goto L6;
        ZH.A03(this.A01).A08();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.P0
    public final void ADL(View r3, MotionEvent r4) {
        this.A02.A19().A06(ZH.A02(this.A01), r4, r3, r3);
        if (r4.getAction() == 1) goto L5;
        return;
    L5:
        if (ZH.A0K(this.A01, this.A00) == false) goto L7;
        return;
    L7:
        if (this.A02.A12() == null) goto L12;
        this.A02.A12().onClick(r3);
        return;
    }
}
