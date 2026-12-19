package com.facebook.ads.redexgen.X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class PY extends AnimatorListenerAdapter {
    public static String[] A02;
    public final /* synthetic */ C3638Sx A00;
    public final /* synthetic */ boolean A01;

    static {
        A02 = new String[]{"665X2CVNVi5qi0mjwkQllZ1Z3hi7SqJ", "IxMbBgN5orcIqYb5gE7I2VSAtMRKiR19", "DUuEpa5mCFfr8tNdbIs12A8n692GEBy4", "BCx81yYWcJIFbJYbIPtGYr5Yts79gdA8", "TuoPSsX0Ttr7GVLKV65Uo8NHw92QaFBx", "DISqui5OzmKtzneiZfMM3I4nAphI7c5A", "RGs1eSEzkCCuxrcdmM0vBsAuPUV1dHLM", "i2aTxnVrgF4AF1SiY0ePTGr2MrnzxiND"};
    }

    public PY(C3638Sx r1, boolean r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator r5) {
        super.onAnimationEnd(r5);
        C3638Sx.A0I(this.A00).setTranslationY(0.0f);
        C3638Sx.A0b(this.A00);
        if (this.A01 == false) goto L5;
        return;
    L5:
        if (C3638Sx.A0H(this.A00) == null) goto L13;
        U1 r3 = C3638Sx.A0H(this.A00);
        String[] r2 = A02;
        String r1 = r2[2];
        String r4 = r2[5];
        if (r1.charAt(0) != r4.charAt(0)) goto L9;
        A02[7] = "YuVJDdeMntZwiATJvQeG4uMSFeQioDy3";
        r3.destroy();
        return;
    L9:
        throw new RuntimeException();
    }
}
