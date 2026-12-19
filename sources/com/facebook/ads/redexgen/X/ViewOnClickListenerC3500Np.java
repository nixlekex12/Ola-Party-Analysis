package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Np, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC3500Np implements View.OnClickListener {
    public static String[] A01;
    public final /* synthetic */ C3654Tn A00;

    static {
        A01 = new String[]{"itOWPxSAafQZkTcpSE", "P8wVkr4WQB2iTQj27U1zAKNwbIgp5ttm", "3fifleoLwZA9ZUHROlHUKOtdLR5u4T8w", "3T74ydaV22", "9uWerCzeZ8xawRpMyxj77IpYV", "ULhUZegm5nSDnYs3Ds4NwOgfcNiZFAvv", "CnafhHPdNyHtxs0BoCQt5IwpL7l3OIL1", "MX4uPfGpQbRpYZ87lJTfxvNpA"};
    }

    public ViewOnClickListenerC3500Np(C3654Tn r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r6) {
        if (KL.A02(this) == false) goto L15;
        return;
    L15:
        C3654Tn.A03(this.A00);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        String[] r2 = A01;
        String r1 = r2[7];
        String r0 = r2[4];
        if (r1.length() != r0.length()) goto L12;
        String[] r3 = A01;
        r3[7] = "eKgsbHFhDVYlHC4UrNgZgZ37z";
        r3[4] = "vADQv3Fh0d5p8ZODn5ENkbcNb";
        KL.A00(th, this);
        return;
    L12:
        throw new RuntimeException();
    }
}
