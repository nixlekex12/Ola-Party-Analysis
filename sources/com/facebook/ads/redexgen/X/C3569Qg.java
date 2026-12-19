package com.facebook.ads.redexgen.X;

import android.graphics.Paint;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3569Qg extends Paint {
    public final /* synthetic */ C3570Qh A00;
    public final /* synthetic */ boolean A01;

    public C3569Qg(C3570Qh r2, boolean r3) {
        this.A00 = r2;
        this.A01 = r3;
        setStyle(Paint.Style.FILL_AND_STROKE);
        setStrokeCap(Paint.Cap.ROUND);
        setStrokeWidth(3.0f);
        setAntiAlias(true);
        if (r3 == false) goto L7;
        int r0 = -1;
    L5:
        setColor(r0);
        return;
    L7:
        r0 = -10066330;
        goto L5
    }
}
