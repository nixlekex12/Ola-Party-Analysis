package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Oi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC3519Oi implements View.OnClickListener {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ TT A00;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A02[6].charAt(10) != 'D') goto L6;
        String[] r2 = A02;
        r2[2] = "t4xutyPnAWvSKPJUD0NJxEchNrBIH7fo";
        r2[0] = "mOxo7NoxjINZF7CLuWUnFWlPSsoX4esJ";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] - r6) - 114);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A01() {
        A01 = new byte[]{48, 52, 40, 46, 44};
    }

    static {
        A02 = new String[]{"0HsLQMHMjdf9XxY0FoFJM6DI5mSYk5cq", "dhr4behIProWKSykj", "GE701vnHE9lzBn3SwA4tW4e1BtUaptEm", "cLSMigQ4cfHVDaX8bfW4FJ5X08fXhUZC", "1xDVph1vyW65p7zSnZeJ5giXq27He7tX", "cas2Jd68DEdp6", "xZiGDxwVLZDgesSRv509BK1mAeaT2HFq", "7L9x50qsEvVQf3Iy1"};
        A01();
    }

    public ViewOnClickListenerC3519Oi(TT r1) {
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
        TT.A0G(this.A00).A02(A00(0, 5, 85));     // Catch: Throwable -> L10
        return;
    }
}
