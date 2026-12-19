package com.tp.ads;

import com.tp.adx.open.TPInnerMediaView;
import com.tp.adx.sdk.ui.InnerActivity;

/* JADX INFO: loaded from: classes4.dex */
public class p implements d0.d {
    public final /* synthetic */ InnerActivity a;

    public p(InnerActivity r1) {
        this.a = r1;
    }

    public void a() {
        InnerActivity.m(this.a, false);
        TPInnerMediaView r0 = this.a.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isPlaying() == true) goto L9;
        this.a.a.start();
        return;
    }
}
