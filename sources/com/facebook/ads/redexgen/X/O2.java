package com.facebook.ads.redexgen.X;

import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class O2 extends LinearLayout {
    public static String[] A05;
    public int A00;
    public List<GradientDrawable> A01;
    public final int A02;
    public final int A03;
    public final int A04;

    static {
        A05 = new String[]{"JiUd07qZ", "phaLMHqUBlp6P5RZzzm", "VtPMRXbuUkVLmtGCwM", "RgvNiIo52t", "FYi9K2JmgPw1hqWSXD3EPgcEPQmLRiB", "yPPKnDMDveXTdnfoUUkFxo3t2NtgVDwK", "Cr", "5lHXxybE2bQiDNmNKuHItJ8Sueck67l"};
    }

    public O2(C3780Yn r10, C1P r11, int r12) {
        super(r10);
        this.A00 = -1;
        setOrientation(0);
        setGravity(17);
        float r1 = LD.A02;
        int r6 = (int) (8.0f * r1);
        int i = (int) (6.0f * r1);
        this.A02 = (int) (1.0f * r1);
        int r2 = r11.A04(false);
        this.A04 = r2;
        this.A03 = AbstractC29962p.A01(r2, org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3);
        this.A01 = new ArrayList();
        int margin = 0;
    L3:
        if (margin >= r12) goto L5;
        GradientDrawable r3 = new GradientDrawable();
        r3.setShape(1);
        r3.setSize(r6, r6);
        r3.setStroke(this.A02, 0);
        ImageView r4 = new ImageView(r10);
        LinearLayout.LayoutParams r0 = new LinearLayout.LayoutParams(-2, -2);
        r0.setMargins(0, 0, i, 0);
        r0.gravity = 17;
        r4.setLayoutParams(r0);
        r4.setImageDrawable(r3);
        this.A01.add(r3);
        addView(r4);
        margin = margin + 1;
        goto L3
    L5:
        A00(0);
    }

    public final void A00(int r6) {
        if (this.A00 != r6) goto L5;
        return;
    L5:
        this.A00 = r6;
        if (A05[2].length() == 22) goto L16;
        String[] r2 = A05;
        r2[4] = "BJqXxH8n0fuaHx3JVwGHjWVcPjmBGjI";
        r2[7] = "ZUGfW6Md7SIL60yz7Eq8Bq3LU56iFcm";
        int i = 0;
    L9:
        if (i >= this.A01.size()) goto L14;
        if (i != r6) goto L13;
        int r4 = this.A04;
        int r3 = this.A04;
    L12:
        GradientDrawable r5 = this.A01.get(i);
        int bgColor = this.A02;
        r5.setStroke(bgColor, r3);
        this.A01.get(i).setColor(r4);
        this.A01.get(i).invalidateSelf();
        i = i + 1;
        goto L9
    L13:
        r4 = this.A03;
        r3 = 0;
        goto L12
    L14:
        return;
    L16:
        throw new RuntimeException();
    }
}
