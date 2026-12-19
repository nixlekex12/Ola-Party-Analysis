package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3904bQ implements P0 {
    public final /* synthetic */ C3901bN A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.P0
    public final void A9L() {
        String r1 = C3901bN.A02(this.A00).A10().A00();
        if (TextUtils.isEmpty(r1) == true) goto L6;
        C3428Kv.A0M(new C3428Kv(), C3901bN.A03(this.A00), AbstractC3431Ky.A00(r1), this.A00.A6T());
        return;
    }

    public C3904bQ(C3901bN r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.P0
    public final void ABO(B0 r5) {
        new Handler(Looper.getMainLooper()).postDelayed(new C3905bR(this, r5), 1);
    }

    @Override // com.facebook.ads.redexgen.X.P0
    public final void ABd() {
    }

    @Override // com.facebook.ads.redexgen.X.P0
    public final void ADL(View r1, MotionEvent r2) {
    }
}
