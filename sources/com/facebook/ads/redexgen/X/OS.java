package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class OS implements View.OnClickListener {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ BI A00;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = r7[r8];
        if (A02[6].charAt(25) != 'i') goto L8;
        A02[3] = "5a6mLeJ2IjXboF1UfYYlwLhwsx6RVGTR";
        r7[r8] = (byte) ((r3 - r6) - 89);
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A01 = new byte[]{18, 5, 0, 1, 11};
    }

    static {
        A02 = new String[]{"c2PEJ6DOqpui9EPvmckbHNLd48C", "0LubsyKGJKKePfKATMceGef14XY86Ri5", "M6oVByKNfKe8LZIrCewzhyGONHgeYcNo", "g1oo9eCM7RcmOvTxZ1VejNMrbdbCR0G4", "3al8rHdAj04D", "Lmo63BJo3ocNRJpk0", "u0Zxd4kfnWeayuGPbNnNq6ZbpiAglx3D", "JRUzdnx3lrNIQCskW6e2Avl8V"};
        A01();
    }

    public OS(BI r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r6) {
        if (KL.A02(this) == false) goto L15;
        return;
    L15:
        this.A00.getCtaButton().A09(A00(0, 5, 67));     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        if (A02[3].charAt(5) != 'e') goto L12;
        String[] r2 = A02;
        r2[2] = "oQ6hKoRa6K50vxrlE5lU8mLQHveYoJVv";
        r2[1] = "5HqmMGmqvKeUZ55y8iy1lLJbe1y4dd8I";
        KL.A00(th, this);
        return;
    L12:
        throw new RuntimeException();
    }
}
