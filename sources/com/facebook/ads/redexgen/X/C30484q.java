package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4q, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C30484q extends C5 implements Comparable<C30484q> {
    public static String[] A01;
    public long A00;

    static {
        A01 = new String[]{"vLCiYmslEIO8pJY4aanHdZ7QImU9IQkS", "qKFqw4ir5U7ZeqBFISN4Zo", "jSoy0i9dh5CIlqD3dL3njwneSWVMxCrT", "BKJrnveI01f5DMln9XIqip", "hfsDVMr2hJ3AGnbNzVU4gQALPe", "leKVUsav6grkPqjsrOtcGAgCR95imu9O", "O7i9KhUKrr", "K8BeTV5Og7G1zujvrlQB8lJ7v8"};
    }

    public C30484q() {
    }

    public /* synthetic */ C30484q(C3309Fx r1) {
        this();
    }

    private final int A00(C30484q r11) {
        if (A04() != r11.A04()) goto L5;
        long r2 = this.A00 - r11.A00;
        if (r2 != 0) goto L19;
        long r3 = this.A00;
        long r4 = r11.A00;
        if (A01[0].charAt(21) != 'Z') goto L13;
        String[] r6 = A01;
        r6[5] = "YA5mbgM7zSdIgspcc6jY8TfuEeXD2Ehe";
        r6[2] = "tQeim9pVy3EkTEWbzOifosISYdgikQjr";
        r2 = r3 - r4;
        if (r2 != 0) goto L19;
        return 0;
    L13:
        throw new RuntimeException();
    L19:
        if (r2 <= 0) goto L21;
        return 1;
    L21:
        return -1;
    L5:
        if (A04() == false) goto L7;
        return 1;
    L7:
        return -1;
    }

    public static /* synthetic */ long A01(C30484q r0, long r1) {
        r0.A00 = r1;
        return r1;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(C30484q r2) {
        return A00(r2);
    }
}
