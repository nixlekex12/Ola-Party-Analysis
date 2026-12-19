package com.tp.adx.sdk;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes4.dex */
public class a implements Runnable {
    public final /* synthetic */ InnerMediaVideoMgr.a a;

    public a(InnerMediaVideoMgr.a r1) {
        this.a = r1;
    }

    @Override // java.lang.Runnable
    public void run() {
        InnerMediaVideoMgr r0 = this.a.a;
        ViewGroup r1 = r0.w;
        if (r1 == null) goto L8;
        ViewGroup r2 = r0.v;
        if (r2 == null) goto L9;
        r1.addView(r2);
        return;
    L9:
        return;
    }
}
