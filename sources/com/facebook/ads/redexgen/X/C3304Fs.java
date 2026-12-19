package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3304Fs extends AbstractC3916bc<C0Q> {
    public static byte[] A00;
    public static String[] A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = (byte) ((r7[r8] ^ r6) ^ 53);
        String[] r2 = A01;
        String r1 = r2[6];
        String r9 = r2[4];
        if (r1.charAt(28) == r9.charAt(28)) goto L9;
        String[] r10 = A01;
        r10[6] = "RdAktgh8TRx4T7uGZoOvXD5Nm8OQ26SP";
        r10[4] = "NAulEfMGB5fp7nDMqJdUUmABB5JXpKUM";
        r7[r8] = r3;
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A00 = new byte[]{17, 10, 19, 19};
    }

    static {
        A01 = new String[]{"jR7SgdIzlKHk76CXDj7yskV4BbEyGCpu", "dz14xHNKN2eKa", "osoaj0nOm4U0DksUsx9ydi6yveTqdDmo", "CW4NBbEoC8f", "oKML8tkCm175rZI2zBYjmvrxKy9flX2h", "0JuTJ32H1trbcwgA0tUu0T5MtnfghwR4", "xx3SSYxbJNPIpDYr1BHpXDm7lAtLM5T8", "wtTCE0DbZnhIRkOUKlXj85m9jjBjTzDL"};
        A01();
    }

    public C3304Fs(String r1) {
        super(r1);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3916bc
    public final /* bridge */ /* synthetic */ C0Y A04(C0Q r2) {
        return A05(r2);
    }

    public final C0Y A05(C0Q r5) {
        if (r5 != null) goto L6;
        String r1 = A00(0, 4, 74);
    L5:
        return new C0Y(this, r1);
    L6:
        r1 = A00(0, 0, 56) + r5.A02();
        goto L5
    }
}
