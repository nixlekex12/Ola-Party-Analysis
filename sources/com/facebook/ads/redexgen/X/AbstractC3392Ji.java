package com.facebook.ads.redexgen.X;

import android.util.DisplayMetrics;
import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ji, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3392Ji {
    public static EnumC3390Jg A00(DisplayMetrics r3) {
        int r2 = (int) (r3.widthPixels / r3.density);
        int screenWidth = r3.heightPixels;
        int screenHeight = (int) (screenWidth / r3.density);
        if (LE.A04(r2, screenHeight) == true) goto L5;
        if (screenHeight <= r2) goto L10;
        return EnumC3390Jg.A0J;
    L10:
        return EnumC3390Jg.A0G;
    L5:
        return EnumC3390Jg.A0H;
    }

    public static void A01(DisplayMetrics r4, View r5, EnumC3388Je r6) {
        int r1 = (int) (r4.widthPixels / r4.density);
        int screenWidth = r6.A03();
        if (r1 < screenWidth) goto L7;
        int r3 = r4.widthPixels;
    L5:
        int screenWidth2 = r6.A02();
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(r3, (int) Math.ceil(screenWidth2 * r4.density));
        r2.addRule(14, -1);
        r5.setLayoutParams(r2);
        return;
    L7:
        int screenWidth3 = r6.A03();
        r3 = (int) Math.ceil(screenWidth3 * r4.density);
        goto L5
    }
}
