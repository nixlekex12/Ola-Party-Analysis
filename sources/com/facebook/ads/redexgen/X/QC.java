package com.facebook.ads.redexgen.X;

import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.NativeAd;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class QC extends LinearLayout {
    public static final int A00 = 0;
    public static final int A01 = 0;

    static {
        A00 = (int) (LD.A02 * 32.0f);
        A01 = (int) (LD.A02 * 8.0f);
    }

    public QC(C3780Yn r9, NativeAd r10, JR r11, O3 r12, AdOptionsView r13) {
        super(r9);
        setOrientation(0);
        r12.setFullCircleCorners(true);
        int r0 = A00;
        LinearLayout.LayoutParams iconViewParams = new LinearLayout.LayoutParams(r0, r0);
        iconViewParams.gravity = 16;
        iconViewParams.setMargins(0, 0, A01, 0);
        addView(r12, iconViewParams);
        TextView r6 = new TextView(r9);
        r11.A08(r6);
        r6.setMaxLines(1);
        r6.setText(r10.getAdvertiserName());
        TextView sponsoredTextView = new TextView(r9);
        r11.A06(sponsoredTextView);
        sponsoredTextView.setMaxLines(1);
        sponsoredTextView.setText(r10.getSponsoredTranslation());
        LinearLayout r4 = new LinearLayout(r9);
        r4.setOrientation(1);
        LinearLayout.LayoutParams iconViewParams2 = new LinearLayout.LayoutParams(0, -2);
        iconViewParams2.weight = 1.0f;
        iconViewParams2.gravity = 16;
        LinearLayout.LayoutParams textContainerParams = new LinearLayout.LayoutParams(-1, -2);
        r4.addView(r6, textContainerParams);
        LinearLayout.LayoutParams textContainerParams2 = new LinearLayout.LayoutParams(-1, -2);
        r4.addView(sponsoredTextView, textContainerParams2);
        addView(r4, iconViewParams2);
        ViewGroup.LayoutParams textContainerParams3 = new LinearLayout.LayoutParams(-2, -2);
        addView(r13, textContainerParams3);
    }
}
