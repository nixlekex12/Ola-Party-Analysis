package com.tencent.tcr.sdk.hide;

import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class k implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ l c;

    public k(l r1, int r2, int r3) {
        this.c = r1;
        this.a = r2;
        this.b = r3;
    }

    @Override // java.lang.Runnable
    public void run() {
        l r0 = this.c;
        int r1 = r0.a;
        int r2 = this.a;
        if (r1 == r2) goto L5;
    L7:
        r0.a = r2;
        r0.b = this.b;
        com.tencent.component.utils.d.a("ViewPort", String.format(Locale.ENGLISH, "setVideoSize[%d,%d]", new Object[]{Integer.valueOf(r2), Integer.valueOf(this.b)}));
        this.c.d();
        return;
    L5:
        if (r0.b != this.b) goto L7;
    }
}
