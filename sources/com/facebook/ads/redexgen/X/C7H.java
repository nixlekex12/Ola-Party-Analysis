package com.facebook.ads.redexgen.X;

import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7H, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7H extends QQ {
    public static String[] A01;
    public final AbstractC31428s<C3498Nn> A00;

    static {
        A01 = new String[]{"4h8fvEACfo1aNbNL", "KiY64Fil", "L", "TPcthrsJz3ToBiwYAQ4xewU", "cWfSExW1cmjdZd3Ek8eXqqhjC3VFU", "NINEnIjXlG8iO8hrf55I2V2lHb1VufX", "CO", "8GF4DU4RrtKBXlYvExHV9F2Nh74lSozH"};
    }

    public C7H(C3780Yn r2) {
        this(r2, null);
    }

    public C7H(C3780Yn r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public C7H(C3780Yn r6, AttributeSet r7, int r8) {
        super(r6, r7, r8);
        this.A00 = new C3411Kb(this);
        int r4 = (int) TypedValue.applyDimension(1, 40.0f, getResources().getDisplayMetrics());
        ProgressBar r3 = new ProgressBar(getContext());
        r3.setIndeterminate(true);
        r3.getIndeterminateDrawable().setColorFilter(-1, PorterDuff.Mode.SRC_IN);
        RelativeLayout.LayoutParams spinnerParams = new RelativeLayout.LayoutParams(r4, r4);
        spinnerParams.addRule(13);
        addView(r3, spinnerParams);
    }

    @Override // com.facebook.ads.redexgen.X.QQ
    public final void A07() {
        super.A07();
        setVisibility(0);
        if (getVideoView() == null) goto L10;
        SA r3 = getVideoView();
        String[] r2 = A01;
        String r1 = r2[2];
        String r0 = r2[5];
        if (r1.length() == r0.length()) goto L9;
        A01[7] = "LLc1CvKTLQ71W60sfu5S1t2gX7MmeGtJ";
        r3.getEventBus().A05(this.A00);
        return;
    L9:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.QQ
    public final void A08() {
        if (getVideoView() == null) goto L7;
        C31418r<AbstractC31428s, C31408q> r4 = getVideoView().getEventBus();
        AbstractC31428s<C3498Nn> r3 = this.A00;
        String[] r2 = A01;
        String r1 = r2[2];
        String r0 = r2[5];
        if (r1.length() == r0.length()) goto L10;
        String[] r5 = A01;
        r5[3] = "4Zu3PRCBzV1MZjgNBq7KORh";
        r5[1] = "VnRIjxfO";
        r4.A06(r3);
        goto L7
    L10:
        throw new RuntimeException();
    L7:
        setVisibility(8);
        super.A08();
    }
}
