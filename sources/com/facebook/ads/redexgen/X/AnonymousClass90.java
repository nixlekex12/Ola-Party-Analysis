package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.90, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum AnonymousClass90 extends Enum<AnonymousClass90> {
    public static byte[] A00;
    public static final /* synthetic */ AnonymousClass90[] A01 = null;
    public static final AnonymousClass90 A02 = null;
    public static final AnonymousClass90 A03 = null;
    public static final AnonymousClass90 A04 = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 19);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{58, 57, 40, Utf8.REPLACEMENT_BYTE, 52, 57, 56, 35, 46, 57, Utf8.REPLACEMENT_BYTE, 51, 46, 56, 47, 67, 64, 81, 70, 77, 90, 71, 80, 67, 67, 64, 87, 90, 81, 74, 74, 90, 86, 72, 68, 73, 73, 77, 76, 92, 81, 70, 64, 76, 81, 71, 80, 92, 87, 76, 92, 69, 70, 87, 64, 75};
    }

    static {
        A01();
        AnonymousClass90 r5 = new AnonymousClass90(A00(0, 15, 111), 0);
        A02 = r5;
        AnonymousClass90 r3 = new AnonymousClass90(A00(37, 19, 16), 1);
        A04 = r3;
        AnonymousClass90 r1 = new AnonymousClass90(A00(15, 22, 22), 2);
        A03 = r1;
        A01 = new AnonymousClass90[]{r5, r3, r1};
    }

    public AnonymousClass90(String r1, int r2) {
        super(r1, r2);
    }

    public static AnonymousClass90 valueOf(String r1) {
        return (AnonymousClass90) Enum.valueOf(AnonymousClass90.class, r1);
    }

    public static AnonymousClass90[] values() {
        return (AnonymousClass90[]) A01.clone();
    }
}
