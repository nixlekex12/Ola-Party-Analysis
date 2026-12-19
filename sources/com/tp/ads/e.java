package com.tp.ads;

import android.widget.TextView;

/* JADX INFO: loaded from: classes4.dex */
public class e implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ com.tp.adx.sdk.ui.e b;

    public e(com.tp.adx.sdk.ui.e r1, int r2) {
        this.b = r1;
        this.a = r2;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tp.adx.sdk.ui.e r0 = this.b;
        int r1 = (((r0.m + 1) * 1000) - this.a) / 1000;
        TextView r2 = r0.g;
        if (r1 <= 0) goto L5;
        r2.setText(r1 + "s");
        return;
    L5:
        r2.setVisibility(8);
        this.b.h.setVisibility(0);
    }
}
