package com.facebook.ads.redexgen.X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3576Qn extends AnimatorListenerAdapter {
    public static String[] A01;
    public final /* synthetic */ KF A00;

    static {
        A01 = new String[]{"3J5cDVad4mW9vkElMc3OsUS7r8EZlE39", "h6bRkPy553bCAy1amrHUM8RqxgIOW2o8", "fpksqhdo9EiL3TJLaFmG7oCu1r9K", "lJjW0qitu5NILdXsS3BRz5RQsDn5loSa", "jrjPtqo2TtT08iP8QxuH9QitSJIqaNJp", "hUMcZshotDkSaD7wdQ9kJfmyHpwJvjMA", "tSCKCWomP5vbOsQQ1Yiozev7D3nD5ATQ", "aWL5kyBMd9kZhCXXBXyyL0Q3N4I1ZWNc"};
    }

    public C3576Qn(KF r1) {
        this.A00 = r1;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator r5) {
        if (KF.A06(this.A00) == false) goto L9;
        View r3 = KF.A00(this.A00);
        String[] r2 = A01;
        String r1 = r2[7];
        String r4 = r2[3];
        if (r1.charAt(14) != r4.charAt(14)) goto L7;
        String[] r6 = A01;
        r6[1] = "5h3ewWtRejeXOmvUGpWApkn5USeyTQr7";
        r6[6] = "VmmYRwr0EoTUCeedPY4atWiJqM07FMep";
        AbstractC3447Lo.A0H(r3);
        goto L9
    L7:
        throw new RuntimeException();
    L9:
        KF.A00(this.A00).setAlpha(0.0f);
        KF.A03(this.A00, EnumC3571Qi.A05);
        if (KF.A01(this.A00) == null) goto L13;
        KF.A01(this.A00).setListener(null);
        KF.A02(this.A00, null);
        return;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator r3) {
        KF.A03(this.A00, EnumC3571Qi.A03);
        if (KF.A01(this.A00) == null) goto L6;
        KF.A01(this.A00).setListener(null);
        KF.A02(this.A00, null);
        return;
    }
}
