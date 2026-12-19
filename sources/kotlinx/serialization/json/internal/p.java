package kotlinx.serialization.json.internal;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class p {
    public static /* synthetic */ String a(long r10, int r12) {
        if (r10 != 0) goto L6;
        return "0";
    L6:
        if (r10 <= 0) goto L10;
        return Long.toString(r10, r12);
    L10:
        if (r12 >= 2) goto L12;
    L13:
        r12 = 10;
    L14:
        int r2 = 64;
        char[] r3 = new char[64];
        int r4 = r12 - 1;
        if ((r12 & r4) != 0) goto L21;
        int r5 = Integer.numberOfTrailingZeros(r12);
    L17:
        r2 = r2 - 1;
        r3[r2] = Character.forDigit(((int) r10) & r4, r12);
        r10 = r10 >>> r5;
        if (r10 != 0) goto L17;
    L29:
        return new String(r3, r2, 64 - r2);
    L21:
        if ((r12 & 1) != 0) goto L23;
        long r6 = (r10 >>> 1) / ((long) (r12 >>> 1));
    L24:
        long r7 = r12;
        r2 = 63;
        r3[63] = Character.forDigit((int) (r10 - (r6 * r7)), r12);
    L26:
        if (r6 <= 0) goto L29;
        r2 = r2 - 1;
        r3[r2] = Character.forDigit((int) (r6 % r7), r12);
        r6 = r6 / r7;
        goto L26
    L23:
        r6 = kotlin.text.v.a(r10, r12);
        goto L24
    L12:
        if (r12 <= 36) goto L14;
        goto L13
    }
}
