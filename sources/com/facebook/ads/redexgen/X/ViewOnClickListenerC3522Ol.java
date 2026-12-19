package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ol, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC3522Ol implements View.OnClickListener {
    public static byte[] A01;
    public final /* synthetic */ TT A00;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 2);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{41, 50, 50, 49, Utf8.REPLACEMENT_BYTE, 60, 47};
    }

    public ViewOnClickListenerC3522Ol(TT r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r6) {
        if (KL.A02(this) == false) goto L13;
        return;
    L13:
    L10:
        th = move-exception;
        KL.A00(th, this);
        return;
    L7:
        if (TT.A0j(this.A00) == true) goto L15;
        TT.A0G(this.A00).A02(A00(0, 7, 95));     // Catch: Throwable -> L10
        return;
    }
}
