package com.tp.adx.sdk.ui.views;

import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public class e implements View.OnClickListener {
    public final /* synthetic */ InnerSecondEndCardView.f a;

    public e(InnerScrollDetailView r1, InnerSecondEndCardView.f r2) {
        this.a = r2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        InnerSecondEndCardView.f r4 = this.a;
        if (r4 == null) goto L6;
        r4.a("", "picture");
        return;
    }
}
