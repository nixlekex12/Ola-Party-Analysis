package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.NativeBannerAd;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Q8 extends LinearLayout {
    public Q8(C3780Yn r9, NativeBannerAd r10, JS r11, JR r12, AdOptionsView r13) {
        super(r9);
        TextView r7 = new TextView(getContext());
        r12.A08(r7);
        r7.setText(r10.getAdvertiserName());
        r7.setEllipsize(TextUtils.TruncateAt.END);
        r7.setMaxLines(1);
        TextView r5 = new TextView(getContext());
        r12.A06(r5);
        r5.setText(r10.getAdUntrimmedBodyText());
        if (r11 != JS.A07) goto L7;
        int r0 = 2;
    L5:
        r5.setLines(r0);
        LinearLayout r4 = new LinearLayout(getContext());
        r4.setOrientation(0);
        r4.setGravity(16);
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams(0, -2);
        r1.weight = 1.0f;
        r4.addView(r7, r1);
        r4.addView(r13, new LinearLayout.LayoutParams(-2, -2));
        setOrientation(1);
        ViewGroup.LayoutParams r2 = new LinearLayout.LayoutParams(-1, -2);
        addView(r4, r2);
        addView(r5, r2);
        return;
    L7:
        r0 = 1;
        goto L5
    }
}
