package com.facebook.ads.redexgen.X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.RelativeLayout;
import com.applovin.mediation.MaxErrorCodes;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7C, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7C extends QQ {
    public final Paint A00;
    public final C3780Yn A01;
    public final JA A02;
    public final AbstractC3557Pu A03;
    public final AbstractC3524On A04;
    public final O7 A05;
    public final C3570Qh A06;

    public C7C(C3780Yn r10, boolean r11, JA r12) {
        super(r10);
        this.A04 = new C7F(this);
        this.A05 = new C7E(this);
        this.A03 = new C7D(this);
        this.A02 = r12;
        this.A01 = r10;
        C3570Qh r4 = new C3570Qh(r10, r11);
        this.A06 = r4;
        DisplayMetrics r2 = getResources().getDisplayMetrics();
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams((int) (((double) r2.density) * 23.76d), (int) (((double) r2.density) * 23.76d));
        r0.addRule(13);
        r4.setLayoutParams(r0);
        r4.setChecked(true);
        r4.setClickable(false);
        Paint r1 = new Paint();
        this.A00 = r1;
        r1.setStyle(Paint.Style.FILL);
        if (r11 == false) goto L7;
        r1.setColor(-1728053248);
    L5:
        AbstractC3447Lo.A0M(this, 0);
        addView(r4);
        setGravity(17);
        RelativeLayout.LayoutParams layout = new RelativeLayout.LayoutParams((int) (((double) r2.density) * 72.0d), (int) (((double) r2.density) * 72.0d));
        layout.addRule(13);
        setLayoutParams(layout);
        AbstractC3447Lo.A0G(1004, this);
        return;
    L7:
        r1.setColor(-1);
        r1.setAlpha(MaxErrorCodes.NO_FILL);
        goto L5
    }

    public static /* synthetic */ C3780Yn A00(C7C r0) {
        return r0.A01;
    }

    public static /* synthetic */ JA A01(C7C r0) {
        return r0.A02;
    }

    public static /* synthetic */ SA A02(C7C r0) {
        return r0.getVideoView();
    }

    public static /* synthetic */ SA A03(C7C r0) {
        return r0.getVideoView();
    }

    public static /* synthetic */ SA A04(C7C r0) {
        return r0.getVideoView();
    }

    public static /* synthetic */ SA A05(C7C r0) {
        return r0.getVideoView();
    }

    public static /* synthetic */ C3570Qh A06(C7C r0) {
        return r0.A06;
    }

    @Override // com.facebook.ads.redexgen.X.QQ
    public final void A07() {
        super.A07();
        if (getVideoView() == null) goto L5;
        getVideoView().getEventBus().A03(new AbstractC31428s[]{this.A04, this.A05, this.A03});
    L5:
        View.OnClickListener clickListener = new ViewOnClickListenerC3567Qe(this);
        setOnClickListener(clickListener);
    }

    @Override // com.facebook.ads.redexgen.X.QQ
    public final void A08() {
        setOnClickListener(null);
        if (getVideoView() == null) goto L5;
        getVideoView().getEventBus().A04(new AbstractC31428s[]{this.A03, this.A05, this.A04});
    L5:
        super.A08();
    }

    @Override // android.view.View
    public final void onDraw(Canvas r6) {
        int r2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int r1 = getHeight();
        int width = getPaddingTop();
        int r3 = r1 - width;
        int width2 = getPaddingBottom();
        int height = r3 - width2;
        int width3 = Math.min(r2, height);
        int centerY = width3 / 2;
        int height2 = width3 / 2;
        int width4 = getPaddingLeft();
        float r4 = width4 + centerY;
        int width5 = getPaddingTop();
        r6.drawCircle(r4, width5 + height2, centerY, this.A00);
        super.onDraw(r6);
    }
}
