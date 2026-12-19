package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class TI extends FrameLayout implements MD {
    public String A00;
    public final MC A01;
    public final PB A02;

    public TI(C3780Yn r1, MC r2, PB r3, String r4) {
        super(r1);
        this.A02 = r3;
        this.A01 = r2;
        this.A00 = r4;
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void A9Q(Intent r4, Bundle r5, C5V r6) {
        PB.A0B().incrementAndGet();
        this.A02.A0V();
        AbstractC3447Lo.A0J(this.A02.A0O());
        addView(this.A02.A0O(), new FrameLayout.LayoutParams(-1, -1));
        this.A01.A3U(this, new RelativeLayout.LayoutParams(-1, -1));
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void ACW(boolean r1) {
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void ACu(boolean r1) {
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void AFT(Bundle r1) {
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public String getCurrentClientToken() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final boolean onActivityResult(int r2, int r3, Intent r4) {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void onDestroy() {
        this.A02.A0U();
        if (this.A02.A0N() == null) goto L5;
        this.A02.A0N().ABd();
    L5:
        PB.A0B().decrementAndGet();
    }

    public void setListener(MC r1) {
    }
}
