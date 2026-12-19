package com.facebook.ads.redexgen.X;

import android.R;
import android.animation.ObjectAnimator;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.view.animation.LinearInterpolator;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.huawei.hms.android.HwBuildEx;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class KP extends RelativeLayout implements QN {
    public static byte[] A08;
    public static final int A09 = 0;
    public int A00;
    public ObjectAnimator A01;
    public ProgressBar A02;
    public AbstractC31428s A03;
    public AbstractC31428s A04;
    public AbstractC31428s A05;
    public AbstractC31428s A06;
    public SA A07;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A08, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 20);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A08 = new byte[]{-71, -69, -72, -80, -69, -82, -68, -68};
    }

    static {
        A03();
        A09 = (int) (LD.A02 * 6.0f);
    }

    public KP(C3780Yn r4) {
        this(r4, A09, -12549889, 0);
    }

    public KP(C3780Yn r5, int r6, int r7, int r8) {
        super(r5);
        this.A00 = -1;
        this.A06 = new C7B(this);
        this.A04 = new C7A(this);
        this.A05 = new AnonymousClass79(this);
        this.A03 = new AnonymousClass78(this);
        this.A02 = new ProgressBar(r5, null, R.attr.progressBarStyleHorizontal);
        A06(r7, r8);
        this.A02.setMax(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, r6);
        addView(this.A02, r1);
    }

    public static /* synthetic */ SA A00(KP r0) {
        return r0.A07;
    }

    private void A02() {
        ObjectAnimator r0 = this.A01;
        if (r0 == null) goto L6;
        r0.cancel();
        this.A01.setTarget(null);
        this.A01 = null;
        this.A02.clearAnimation();
        return;
    }

    public static /* synthetic */ void A04(KP r0) {
        r0.A02();
    }

    public final void A05() {
        A02();
        String r0 = A01(0, 8, 53);
        ObjectAnimator r2 = ObjectAnimator.ofInt(this.A02, r0, new int[]{0, 0});
        this.A01 = r2;
        r2.setDuration(0);
        this.A01.setInterpolator(new LinearInterpolator());
        this.A01.start();
        this.A00 = -1;
    }

    public final void A06(int r8, int r9) {
        ColorDrawable r6 = new ColorDrawable(r9);
        ColorDrawable r5 = new ColorDrawable(r9);
        Drawable secProgressDr = new ScaleDrawable(new ColorDrawable(r8), 8388611, 1.0f, -1.0f);
        LayerDrawable r1 = new LayerDrawable(new Drawable[]{r6, r5, secProgressDr});
        r1.setId(0, R.id.background);
        r1.setId(1, R.id.secondaryProgress);
        r1.setId(2, R.id.progress);
        this.A02.setProgressDrawable(r1);
    }

    public final void A07(boolean r9) {
        if (this.A07 != null) goto L5;
        return;
    L5:
        A02();
        int r7 = this.A07.getCurrentPositionInMillis();
        int r6 = this.A07.getDuration();
        if (r6 <= 0) goto L12;
        int r3 = (r7 * HwBuildEx.VersionCodes.CUR_DEVELOPMENT) / r6;
    L8:
        int r5 = this.A00;
        if (r5 >= r3) goto L11;
        if (r6 <= r7) goto L18;
        if (r9 == false) goto L17;
        ObjectAnimator r2 = ObjectAnimator.ofInt(this.A02, A01(0, 8, 53), new int[]{r5, r3});
        this.A01 = r2;
        int position = Math.min(250, r6 - r7);
        r2.setDuration(position);
        this.A01.setInterpolator(new LinearInterpolator());
        this.A01.start();
    L15:
        this.A00 = r3;
        return;
    L17:
        this.A02.setProgress(r3);
        goto L15
    L18:
        return;
    L11:
        return;
    L12:
        r3 = 0;
        goto L8
    }

    @Override // com.facebook.ads.redexgen.X.QN
    public final void A9R(SA r5) {
        this.A07 = r5;
        r5.getEventBus().A03(new AbstractC31428s[]{this.A04, this.A05, this.A06, this.A03});
    }

    @Override // com.facebook.ads.redexgen.X.QN
    public final void AGl(SA r5) {
        r5.getEventBus().A04(new AbstractC31428s[]{this.A06, this.A05, this.A04, this.A03});
        this.A07 = null;
    }
}
