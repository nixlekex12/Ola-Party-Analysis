package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3291Fd extends AbstractC3913bZ {
    public static byte[] A02;
    public static final String A03 = null;
    public final Uri A00;
    public final Map<String, String> A01;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 79);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A02 = new byte[]{122, 93, 85, 80, 89, 88, 28, 72, 83, 28, 83, 76, 89, 82, 28, 80, 85, 82, 87, 28, 73, 78, 80, 6, 28, 43, 46, 41, 44};
    }

    static {
        A01();
        A03 = C3291Fd.class.getSimpleName();
    }

    public C3291Fd(C3780Yn r7, J2 r8, String r9, Uri r10, Map<String, String> mExtraData, C29430o r12, boolean r13) {
        super(r7, r8, r9, r12, r13);
        this.A00 = r10;
        this.A01 = mExtraData;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3913bZ
    public final EnumC29360g A0D() {
        EnumC29360g r1 = EnumC29360g.A08;
        if (this.A02 == false) goto L5;
        r1 = A0G();
    L5:
        A0E(this.A01, r1);
        return r1;
    }

    public final EnumC29360g A0G() {
        EnumC29360g r6 = EnumC29360g.A08;
        C3428Kv.A0C(new C3428Kv(), this.A00, AbstractC3431Ky.A00(this.A00.getQueryParameter(A00(25, 4, 8))), this.A02);     // Catch: Exception -> L4
        return r6;
    L4:
        String r0 = A00(0, 25, 115) + this.A00.toString();
        return EnumC29360g.A03;
    }
}
