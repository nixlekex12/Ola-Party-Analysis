package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class OK implements View.OnClickListener {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ C3646Tf A00;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = r7[r8] ^ r6;
        if (A02[2].length() == 2) goto L9;
        A02[4] = "tqBSefJA8FkovjSgYNKxEGKjBcizSh9O";
        r7[r8] = (byte) (r3 ^ 15);
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A01 = new byte[]{114, 118, 122, 124, 126};
    }

    static {
        A02 = new String[]{"", "HBnrsW65aYWVvlJTMpWxFuU7z6MV4xxJ", "tXIuQqWBvr", "", "VtieTS2CshWtQMI3l6Acm9um24vRFq1J", "25ZZ2FxRZN7AWJhoRaY84f3F1yf7l7BH", "QBWydbCUfoNWyqRHIYB4mtuveM9uMuB5", "ip309lScFF5SkXTTlyumKzm4Zaw9hedS"};
        A01();
    }

    public OK(C3646Tf r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r6) {
        if (KL.A02(this) == false) goto L11;
        return;
    L11:
        this.A00.getCtaButton().A09(A00(0, 5, 20));     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
    }
}
