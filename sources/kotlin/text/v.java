package kotlin.text;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class v {
    public static /* synthetic */ long a(long r8, long r10) {
        if (r10 >= 0) goto L10;
        if ((r8 ^ Long.MIN_VALUE) >= (r10 ^ Long.MIN_VALUE)) goto L7;
        return 0;
    L7:
        return 1;
    L10:
        if (r8 >= 0) goto L12;
        int r0 = 1;
        long r4 = ((r8 >>> 1) / r10) << 1;
        if (((r8 - (r4 * r10)) ^ Long.MIN_VALUE) >= (r10 ^ Long.MIN_VALUE)) goto L18;
        r0 = 0;
    L18:
        return r4 + ((long) r0);
    L12:
        return r8 / r10;
    }
}
