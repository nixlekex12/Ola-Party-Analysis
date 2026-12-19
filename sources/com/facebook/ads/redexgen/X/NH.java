package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class NH implements View.OnClickListener {
    public static byte[] A01;
    public final /* synthetic */ NJ A00;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 66);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{-58, -57, -44, -38, -39, -97, -57, -47, -58, -45, -48, 20, 33, 18, 20, 22, 39, 28, 41, 28, 39, 44, -60, -47, -57, -43, -46, -52, -57, -111, -52, -47, -41, -56, -47, -41, -111, -60, -58, -41, -52, -46, -47, -111, -71, -84, -88, -70};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // android.view.View.OnClickListener
    public final void onClick(View r7) {
        if (KL.A02(this) == false) goto L23;
        return;
    L23:
    L20:
        th = move-exception;
        KL.A00(th, this);
        return;
    L7:
        if (TextUtils.isEmpty(NJ.A07(this.A00)) == false) goto L9;
        return;
    L9:
        if (A00(0, 11, 35).equals(NJ.A07(this.A00)) == true) goto L27;
        Intent r1 = new Intent(A00(22, 26, 33), AbstractC3431Ky.A00(NJ.A07(this.A00)));     // Catch: Throwable -> L20
        r1.addFlags(268435456);     // Catch: Throwable -> L20
        NJ.A04(this.A00).A0E().A8g();     // Catch: Throwable -> L20
        C3418Kj.A0C(NJ.A04(this.A00), r1);     // Catch: C3416Kh -> L13 Throwable -> L20
        NJ.A05(this.A00).ACR();     // Catch: C3416Kh -> L13 Throwable -> L20
    L26:
        return;
    L13:
        e = move-exception;
        Throwable r0 = e.getCause();     // Catch: Throwable -> L20
        C3416Kh r4 = e;
        if (r0 == null) goto L17;
        r4 = e.getCause();     // Catch: Throwable -> L20
    L17:
        NJ.A04(this.A00).A07().A9a(A00(11, 11, 113), C8A.A00, new C8B(r4));     // Catch: Throwable -> L20
        return;
    }

    public NH(NJ r1) {
        this.A00 = r1;
    }
}
