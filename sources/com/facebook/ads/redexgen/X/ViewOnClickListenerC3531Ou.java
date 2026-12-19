package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ou, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC3531Ou implements View.OnClickListener {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ B4 A00;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A02;
        String r1 = r2[5];
        String r0 = r2[6];
        if (r1.length() != r0.length()) goto L6;
        A02[7] = "lANcDcBPHZozyZY8XltfLEaPbGbTaXPo";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 66);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A01() {
        A01 = new byte[]{123, 121, 106, 119, 109, 107, 125, 116, 71, 123, 121, 106, 124};
    }

    static {
        A02 = new String[]{"RlzIrkXQUMxOBA0f8ntZcWMgp1uQyBL3", "nfM1dm9yUJ1maOB1", "3Svkd2lvdRmofYAbs9dZJwxmjeUnr2xh", "sPY6jFiS09X65Brr28D6Svz4lO8XBbuT", "PIj7hiNW37fJivrisJGHqPiIf6kz6TA8", "QVlKdLc7hyZZsm", "AmJ5hR6WJTTjUY", "rwvyjD2ChM6DiqOHsUU0Xk1O1i7dVZAR"};
        A01();
    }

    public ViewOnClickListenerC3531Ou(B4 r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r6) {
        if (KL.A02(this) == false) goto L11;
        return;
    L11:
        B4.A00(this.A00).A09(A00(0, 13, 90));     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
    }
}
