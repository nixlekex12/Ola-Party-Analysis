package com.tp.ads;

import com.tp.adx.sdk.ui.InnerActivity;

/* JADX INFO: loaded from: classes4.dex */
public class n implements Runnable {
    public final /* synthetic */ InnerActivity a;

    public n(InnerActivity r1) {
        this.a = r1;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.h.getVisibility() == 8) goto L5;
        return;
    L5:
        if (this.a.k.getVisibility() != 8) goto L9;
        this.a.h.setVisibility(0);
        this.a.i.setVisibility(0);
        return;
    }
}
