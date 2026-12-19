package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeBannerAd;
import java.util.ArrayList;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class SI extends LinearLayout implements QB {
    public static final int A03 = 0;
    public static final int A04 = 0;
    public static final int A05 = 0;
    public static final int A06 = 0;
    public static final int A07 = 0;
    public final NativeBannerAd A00;
    public final C3780Yn A01;
    public final ArrayList<View> A02;

    static {
        A04 = (int) (LD.A02 * 42.0f);
        A03 = (int) (LD.A02 * 48.0f);
        A05 = (int) (LD.A02 * 54.0f);
        A07 = (int) (LD.A02 * 4.0f);
        A06 = (int) (LD.A02 * 8.0f);
    }

    public SI(C3780Yn r17, NativeBannerAd r18, JR r19, JS r20, MediaView r21, AdOptionsView r22) {
        super(r17);
        ArrayList<View> r3 = new ArrayList();
        this.A02 = r3;
        this.A00 = r18;
        this.A01 = r17;
        LinearLayout r9 = new LinearLayout(getContext());
        r9.setOrientation(0);
        int r1 = A00(r20);
        O4 r6 = new O4(r17);
        r6.setFullCircleCorners(true);
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(r1, r1);
        r2.gravity = 16;
        r6.addView(r21, new LinearLayout.LayoutParams(-1, -1));
        r9.addView(r6, r2);
        Q8 r10 = new Q8(r17, r18, r20, r19, r22);
        int r7 = A06;
        r10.setPadding(r7, 0, 0, 0);
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(0, -2);
        r4.weight = 1.0f;
        r4.gravity = 16;
        r9.addView(r10, r4);
        if (r20 != JS.A0A) goto L7;
        int r11 = A07;
        setPadding(r11, r11, r11, r11);
        setOrientation(0);
        LinearLayout.LayoutParams ctaButtonParams = new LinearLayout.LayoutParams(0, -1);
        ViewGroup.LayoutParams r8 = new LinearLayout.LayoutParams(-2, -1);
        r9.setPadding(0, 0, r11, 0);
    L5:
        ctaButtonParams.weight = 1.0f;
        addView(r9, ctaButtonParams);
        TextView r5 = new TextView(getContext());
        int r0 = A07;
        r5.setPadding(r7, r0, r7, r0);
        r19.A05(r5);
        r5.setText(r18.getAdCallToAction());
        addView(r5, r8);
        r3.add(r21);
        r3.add(r5);
        return;
    L7:
        setPadding(r7, r7, r7, r7);
        setOrientation(1);
        ctaButtonParams = new LinearLayout.LayoutParams(-1, 0);
        r8 = new LinearLayout.LayoutParams(-1, -2);
        r9.setPadding(0, 0, 0, r7);
        goto L5
    }

    public static int A00(JS r2) {
        switch(Q9.A00[r2.ordinal()]) {
            case 1: goto L9;
            case 2: goto L7;
            default: goto L5;
        };
    L5:
        return A05;
    L7:
        return A03;
    L9:
        return A04;
    }

    @Override // com.facebook.ads.redexgen.X.QB
    public View getView() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.X.QB
    public ArrayList<View> getViewsForInteraction() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.QB
    public final void unregisterView() {
        this.A00.unregisterView();
    }
}
