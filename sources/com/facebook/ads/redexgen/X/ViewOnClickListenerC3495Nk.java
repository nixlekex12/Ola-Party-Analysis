package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC3495Nk implements View.OnClickListener {
    public static String[] A03;
    public float A00;
    public float A01;
    public View.OnClickListener A02;

    static {
        A03 = new String[]{"5NPsaGxTntAZUh5vvPpYLifVDwpYE9gO", "yAdF8jFrPkVudWekKgJT40sKzU7M", "P84QernMh58Oht", "HVjKxCVNtxzSBN1ofjZs3kMRuF4TzLwS", "c9t8G7uI59pglLVDHXf1Cg7BVtBq", "zkFcC9XFE44gS7Ii7sdayH8FvB1qc1Nx", "mQLKSBYKXRgBaCP29rEHxwq0", "ifKB8OntsRJFcWFaLpGEPIeHfTRm85bo"};
    }

    public ViewOnClickListenerC3495Nk(View.OnClickListener r1) {
        this.A02 = r1;
    }

    public final void A00(float r1, float r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r10) {
        if (KL.A02(this) == false) goto L34;
        return;
    L34:
        int r6 = r10.getWidth();     // Catch: Throwable -> L31
        int r4 = r10.getHeight();     // Catch: Throwable -> L31
        int diff = Math.abs(r6 - r4) / 2;     // Catch: Throwable -> L31
        if (r6 == r4) goto L29;
        if (r6 <= r4) goto L17;
        float r7 = this.A00;     // Catch: Throwable -> L31
        if (r7 < diff) goto L17;
        int r8 = r6 - diff;
        String[] r2 = A03;
        String r1 = r2[1];
        String r0 = r2[4];
        int width = r1.length();
        if (width != r0.length()) goto L14;
        String[] r3 = A03;
        r3[1] = "IaFg43gDfmav4cpS3tfI5ukrEyaV";
        r3[4] = "YCQU4nAsEaYrX5eT9av2YKK9p1Sz";
        if (r7 <= r8) goto L29;
    L14:
        throw new RuntimeException();
    L17:
        if (r4 <= r6) goto L36;
        float r9 = this.A01;     // Catch: Throwable -> L31
        float r5 = diff;
        int width2 = A03[5].charAt(3);
        if (width2 == 66) goto L26;
        A03[0] = "DOfOMptgN0kFoREvgd3Bxl9Eys2o9Nt4";
        if (r9 >= r5) goto L24;
        return;
    L24:
        if (r9 <= (r4 - diff)) goto L29;
        return;
    L26:
        String[] r11 = A03;
        r11[1] = "SME7OxnBFewA4wdZ4tQVNxKrxX7o";
        r11[4] = "dj4w34xtzstsWLpNapZgfCztNtRS";
        if (r9 >= r5) goto L24;
        return;
    L36:
        return;
    L29:
        this.A02.onClick(r10);     // Catch: Throwable -> L31
        return;
    L31:
        th = move-exception;
        KL.A00(th, this);
    }
}
