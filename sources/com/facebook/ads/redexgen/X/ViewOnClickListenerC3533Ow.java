package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ow, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC3533Ow implements View.OnClickListener {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ B4 A00;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L11;
        r6[r7] = (byte) ((r6[r7] - r5) - 64);
        String[] r2 = A02;
        if (r2[3].charAt(0) == r2[5].charAt(0)) goto L9;
        String[] r8 = A02;
        r8[4] = "Zi88no4MMwuxGf1zzv2w2xAR9ETp";
        r8[0] = "yxj8C30kQopYdL";
        r7 = r7 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{-57, -70, -75, -74, -64};
    }

    static {
        A02 = new String[]{"MJZy3ru3ObFHqr", "IunSRocQz0vvNYqEQ6WXTBnuSQec0c7U", "iH4ooasOMZZ6EfnAKOxgPsEqW16lVkcC", "wQIWWSQp6aRcfY56FQGu2w3P9Sd9Rhog", "BeeZAa4D7z23VAiIiGM8IqY8zAew", "Zsw5t3FoKlBodSgf81TTJaZ87jgffbRR", "mBHzM8IKglqg77ZKWneYLvMdHmmr5BMp", "coiV8pY9OkYcSw3BWiptzGAPEmgTqyca"};
        A01();
    }

    public ViewOnClickListenerC3533Ow(B4 r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r6) {
        if (KL.A02(this) == false) goto L11;
        return;
    L11:
        B4.A02(this.A00).A09(A00(0, 5, 17));     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
    }
}
