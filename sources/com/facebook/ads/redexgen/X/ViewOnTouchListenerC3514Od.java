package com.facebook.ads.redexgen.X;

import android.view.MotionEvent;
import android.view.View;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Od, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnTouchListenerC3514Od implements View.OnTouchListener {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ TT A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 74);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{69, 67, 85, 66, 111, 83, 92, 89, 83, 91, 111, 89, 81, 82, 41, 47, 57, 46, 3, 55, 57, 37, 44, 61, 56, 3, Utf8.REPLACEMENT_BYTE, 48, 53, Utf8.REPLACEMENT_BYTE, 55, 3, 53, 61, 62};
    }

    static {
        A02 = new String[]{"IWk7s29a8CW3vlleHCDfAgE1s7GaPrN3", "GotOGy6JfY2C1poOz", "x44JkRqxpQdN5pJ4eQtPel4KzpxiNC69", "v", "k9cdUP", "QJZej3OaVhi0ilgrZ4I0rwFZFutNGTLV", "rZG0Brknx8nKyFnDp5S4OHtWYrbyN", "xZOvT4LNrEJqThSUBKywP"};
        A01();
    }

    public ViewOnTouchListenerC3514Od(TT r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View r5, MotionEvent r6) {
        switch(r6.getActionMasked()) {
            case 0: goto L14;
            case 1: goto L8;
            default: goto L4;
        };
    L4:
        String[] r2 = A02;
        String r1 = r2[5];
        String r3 = r2[0];
        if (r1.charAt(7) != r3.charAt(7)) goto L7;
        A02[7] = "cX8Lo";
        return false;
    L7:
        throw new RuntimeException();
    L8:
        TT.A05(this.A00);
        if (TT.A0o(this.A00) == true) goto L4;
        if (TT.A04(this.A00) < 5) goto L4;
        TT.A0t(this.A00, true);
        TT.A0a(this.A00, A00(0, 14, 122));
        goto L4
    L14:
        if (TT.A0n(this.A00) == true) goto L4;
        if (TT.A08(this.A00) == null) goto L4;
        if (TT.A08(this.A00).isAcceptingText() == false) goto L4;
        TT.A0s(this.A00, true);
        TT.A0a(this.A00, A00(14, 21, 22));
        goto L4
    }
}
