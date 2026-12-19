package com.facebook.ads.redexgen.X;

import android.widget.ImageView;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class SL extends O4 {
    public final ImageView A00;
    public final C3780Yn A01;

    public SL(C3780Yn r5) {
        super(r5);
        this.A01 = r5;
        ImageView r3 = new ImageView(r5);
        this.A00 = r3;
        r3.setAdjustViewBounds(true);
        addView(r3, new RelativeLayout.LayoutParams(-2, -1));
    }

    public final void A00(String r4) {
        AsyncTaskC3657Tq downloadImageTask = new AsyncTaskC3657Tq(this.A00, this.A01);
        downloadImageTask.A04();
        downloadImageTask.A07(r4);
    }
}
