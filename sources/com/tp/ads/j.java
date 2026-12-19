package com.tp.ads;

import com.tp.adx.sdk.ui.InnerActivity;
import com.tp.adx.sdk.ui.views.InnerSecondEndCardView;

/* JADX INFO: loaded from: classes4.dex */
public class j implements InnerSecondEndCardView.f {
    public final /* synthetic */ InnerActivity a;

    public j(InnerActivity r1) {
        this.a = r1;
    }

    @Override // com.tp.adx.sdk.ui.views.InnerSecondEndCardView.f
    public void a() {
    }

    @Override // com.tp.adx.sdk.ui.views.InnerSecondEndCardView.f
    public void a(String r4, String r5) {
        InnerActivity r6 = this.a;
        int r0 = InnerActivity.b0;
        r6.f(r5);
        InnerActivity r7 = this.a;
        r7.d.sendUnClickable(r7.X, r7.Y, "appdetail", r5);
    }
}
