package com.facebook.ads.redexgen.X;

import android.util.Log;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class YW implements KZ {
    public static byte[] A01;
    public final /* synthetic */ C3779Ym A00;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 15);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{68, 64, 67, 119, 102, 107, 103, 108, 97, 103, 76, 103, 118, 117, 109, 112, 105, 15, 52, Utf8.REPLACEMENT_BYTE, 34, 42, Utf8.REPLACEMENT_BYTE, 57, 46, Utf8.REPLACEMENT_BYTE, 62, 122, Utf8.REPLACEMENT_BYTE, 40, 40, 53, 40, 116, 121, 104, 123, 105, 114, 69, 105, 114, 115, 127, 118, 126};
    }

    public YW(C3779Ym r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.KZ
    public final void A9S(int r6, Throwable r7) {
        Log.e(A00(0, 17, 13), A00(17, 17, 85), r7);
        AnonymousClass89 r4 = this.A00.A07();
        C8B r3 = new C8B(r7);
        r4.A9a(A00(34, 12, 21), r6, r3);
    }
}
