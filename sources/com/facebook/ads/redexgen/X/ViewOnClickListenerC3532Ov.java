package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ov, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC3532Ov implements View.OnClickListener {
    public static byte[] A01;
    public final /* synthetic */ B4 A00;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 50);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{92, 88, 84, 82, 80};
    }

    public ViewOnClickListenerC3532Ov(B4 r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r6) {
        if (KL.A02(this) == false) goto L11;
        return;
    L11:
        B4.A01(this.A00).A09(A00(0, 5, 7));     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
    }
}
