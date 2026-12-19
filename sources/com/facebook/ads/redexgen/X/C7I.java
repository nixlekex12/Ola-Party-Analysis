package com.facebook.ads.redexgen.X;

import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7I, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7I extends QQ implements View.OnClickListener {
    public static String[] A05;
    public final AbstractC3557Pu A00;
    public final AbstractC3524On A01;
    public final O7 A02;
    public final NX A03;
    public final C3570Qh A04;

    static {
        A05 = new String[]{"dj2bca5KMhic7lU7SNdjndSTQwmssf52", "TPlcacN2BRfqpmqqou3eGj4ypEirHC", "lK1i5T", "LDnNwGMA5Xj1Rc4RK", "9vPtQslMJEvaRYxyY6ZiMi1q6kn3NQTo", "pbwCeIFhJ07zfEQSECI2TdcOW", "Wj7W52", "ztBFgo3EeJBil6N8wes8zN"};
    }

    public C7I(C3780Yn r2) {
        this(r2, null);
    }

    public C7I(C3780Yn r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public C7I(C3780Yn r7, AttributeSet r8, int r9) {
        super(r7, r8, r9);
        this.A03 = new C7P(this);
        this.A01 = new C7O(this);
        this.A02 = new C7M(this);
        this.A00 = new C7L(this);
        DisplayMetrics r5 = getResources().getDisplayMetrics();
        C3570Qh r4 = new C3570Qh(r7);
        this.A04 = r4;
        r4.setChecked(true);
        ViewGroup.LayoutParams r1 = new RelativeLayout.LayoutParams((int) (r5.density * 25.0f), (int) (r5.density * 25.0f));
        setVisibility(8);
        addView(r4, r1);
        setClickable(true);
        setFocusable(true);
    }

    public static /* synthetic */ C3570Qh A00(C7I r0) {
        return r0.A04;
    }

    @Override // com.facebook.ads.redexgen.X.QQ
    public final void A07() {
        super.A07();
        setOnClickListener(this);
        this.A04.setOnClickListener(this);
        if (getVideoView() == null) goto L6;
        getVideoView().getEventBus().A03(new AbstractC31428s[]{this.A03, this.A00, this.A01, this.A02});
        return;
    }

    @Override // com.facebook.ads.redexgen.X.QQ
    public final void A08() {
        if (getVideoView() == null) goto L5;
        getVideoView().getEventBus().A04(new AbstractC31428s[]{this.A02, this.A01, this.A00, this.A03});
    L5:
        setOnClickListener(null);
        this.A04.setOnClickListener(null);
        super.A08();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r6) {
        if (KL.A02(this) == false) goto L27;
        return;
    L27:
        SA r2 = getVideoView();     // Catch: Throwable -> L20
        if (r2 != null) goto L10;
        return;
    L10:
        if (r2.getState() != RB.A07) goto L12;
    L15:
        r2.A0b(QM.A04, 11);     // Catch: Throwable -> L20
        return;
    L12:
        if (r2.getState() == RB.A05) goto L15;
        if (r2.getState() == RB.A06) goto L15;
        if (r2.getState() != RB.A0A) goto L29;
        r2.A0e(true, 7);     // Catch: Throwable -> L20
        return;
    L29:
        return;
    L20:
        th = move-exception;
        if (A05[5].length() != 25) goto L24;
        A05[7] = "YsoDkb8mAWGLBYzRGBa3i8";
        KL.A00(th, this);
        return;
    L24:
        throw new RuntimeException();
    }

    public void setPauseAccessibilityLabel(String r2) {
        this.A04.setPauseAccessibilityLabel(r2);
    }

    public void setPlayAccessibilityLabel(String r2) {
        this.A04.setPlayAccessibilityLabel(r2);
    }
}
