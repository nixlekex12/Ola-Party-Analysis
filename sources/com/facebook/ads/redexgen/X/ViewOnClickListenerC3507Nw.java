package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC3507Nw implements View.OnClickListener {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ BK A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 101);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        if (A02[7].charAt(24) != 'n') goto L5;
        String[] r2 = A02;
        r2[2] = "onCZLFvGkKiXvi8omTZne";
        r2[3] = "abRPxd6rYbi4uG3hrN9CP";
        A01 = new byte[]{70, 66, 78, 72, 74};
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A02 = new String[]{"l4N2Kcxoefptdq", "", "xCyGfauY8Cv8y6z1j6nB0", "I2vrbV9C0ptJWrRodxY1O", "AmZ6eVz7znw", "py", "GJkVNgHUEop", "nCT0hemhHj6ffYmr5ag1r7dDnEHHnadR"};
        A01();
    }

    public ViewOnClickListenerC3507Nw(BK r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r6) {
        if (KL.A02(this) == false) goto L15;
        return;
    L15:
        BK.A00(this.A00).A09(A00(0, 5, 74));     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
        if (A02[0].length() == 28) goto L14;
        String[] r2 = A02;
        r2[6] = "DOCXsrSX8m5";
        r2[1] = "";
        return;
    L14:
        throw new RuntimeException();
    }
}
