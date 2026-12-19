package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.widget.Button;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3506Nv extends Button {
    public static final int A0A = 0;
    public static final int A0B = 0;
    public int A00;
    public int A01;
    public C1P A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final float A06;
    public final int A07;
    public final Runnable A08;
    public final Runnable A09;

    static {
        A0A = (int) (LD.A02 * 16.0f);
        A0B = (int) (LD.A02 * 4.0f);
    }

    public AbstractC3506Nv(C3780Yn r3, C1P r4) {
        super(r3);
        this.A03 = false;
        this.A01 = 0;
        this.A00 = 0;
        this.A04 = true;
        this.A05 = false;
        this.A08 = new C3651Tk(this);
        this.A09 = new C3650Tj(this);
        this.A02 = r4;
        this.A07 = C3369Ih.A04(r3);
        this.A06 = C3369Ih.A00(r3);
        AbstractC3447Lo.A0X(this, false, 16);
        setGravity(17);
        A03();
    }

    public static /* synthetic */ int A00(AbstractC3506Nv r0) {
        return r0.A07;
    }

    public static /* synthetic */ Runnable A01(AbstractC3506Nv r0) {
        return r0.A09;
    }

    public static /* synthetic */ Runnable A02(AbstractC3506Nv r0) {
        return r0.A08;
    }

    private void A03() {
        C1P r1 = this.A02;
        if (r1 == null) goto L5;
        this.A00 = r1.A08(this.A05);
        this.A01 = this.A02.A09(this.A05);
    L5:
        int r2 = this.A00;
        if (this.A04 == false) goto L10;
        int r0 = A0B;
    L8:
        AbstractC3447Lo.A0O(this, r2, r0);
        setTextColor(this.A01);
        return;
    L10:
        r0 = 0;
        goto L8
    }

    private void A04() {
        if (this.A07 >= 0) goto L5;
        return;
    L5:
        if (this.A03 == true) goto L13;
        this.A03 = true;
        if (C3369Ih.A2B(getContext()) == true) goto L10;
        return;
    L10:
        if (Build.VERSION.SDK_INT < 16) goto L15;
        postDelayed(this.A08, this.A07);
        return;
    L15:
        return;
    }

    public C1P getColorInfo() {
        return this.A02;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        A04();
    }

    public void setRoundedCornersEnabled(boolean r1) {
        this.A04 = r1;
        A03();
    }

    public void setText(String r2) {
        super.setText(r2.toUpperCase(Locale.US));
    }

    public void setUpButtonColors(C1P r1) {
        this.A02 = r1;
        A03();
    }

    public void setViewShowsOverMedia(boolean r1) {
        this.A05 = r1;
        A03();
    }
}
