package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class M8 implements View.OnClickListener {
    public final /* synthetic */ C29551a A00;
    public final /* synthetic */ JA A01;
    public final /* synthetic */ M9 A02;
    public final /* synthetic */ MC A03;
    public final /* synthetic */ String A04;

    public M8(M9 r1, JA r2, MC r3, String r4, C29551a r5) {
        this.A02 = r1;
        this.A01 = r2;
        this.A03 = r3;
        this.A04 = r4;
        this.A00 = r5;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r6) {
        if (KL.A02(this) == false) goto L16;
        return;
    L16:
        this.A01.A04(J9.A0A, null);     // Catch: Throwable -> L13
        if (M9.A00(this.A02).A0O(M9.A01(this.A02).A01(), true) == false) goto L10;
        this.A03.A9M(this.A04, this.A00);     // Catch: Throwable -> L13
        return;
    L10:
        if (TextUtils.isEmpty(this.A00.A00()) == true) goto L18;
        C3428Kv.A0M(new C3428Kv(), M9.A01(this.A02), AbstractC3431Ky.A00(this.A00.A00()), this.A04);     // Catch: Throwable -> L13
        return;
    L18:
        return;
    L13:
        th = move-exception;
        KL.A00(th, this);
    }
}
