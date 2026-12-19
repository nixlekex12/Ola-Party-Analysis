package com.facebook.ads.redexgen.X;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3624Sj extends KT {
    public final /* synthetic */ InterfaceC3542Pf A00;
    public final /* synthetic */ C3543Pg A01;

    public C3624Sj(C3543Pg r1, InterfaceC3542Pf r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        AlphaAnimation r2 = new AlphaAnimation(1.0f, 0.0f);
        r2.setDuration(300);
        r2.setInterpolator(new AccelerateInterpolator());
        r2.setAnimationListener(new C3625Sk(this));
        this.A01.startAnimation(r2);
    }
}
