package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3714Vw implements InterfaceC3331Gu {
    public static byte[] A05;
    public static String[] A06;
    public long A00;
    public Uri A01;
    public RandomAccessFile A02;
    public boolean A03;
    public final HG<? super C3714Vw> A04;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 99);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        byte[] r3 = {-23};
        if (A06[3].length() == 0) goto L7;
        String[] r2 = A06;
        r2[2] = "0CNdTW9yzTlkWk7IYlaLkwwChYLMq6mo";
        r2[1] = "0Hm8psTbLgTGmvvfzx0WFuRjr22Bb9pe";
        A05 = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A06 = new String[]{"2AQ", "PKEE8tvP1F9G5CS2asOfHv5i9NmL9OD8", "nghUlW0EKiCso94RSH6SGDaiGhOOZ9vR", "y3nJ4vSOM9HwnTFSw", "dDA", "lgpDjnw", "z3SCjqWwobuDiPiZI", "K1NyJtZzbkl5fIhEU"};
        A01();
    }

    public C3714Vw() {
        this(null);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.HG != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.FileDataSource> */
    public C3714Vw(HG<? super C3714Vw> r1) {
        this.A04 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final Uri A8E() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final long ADl(C3335Gy r6) throws H1 {
        this.A01 = r6.A04;     // Catch: IOException -> L16
        RandomAccessFile r1 = new RandomAccessFile(r6.A04.getPath(), A00(0, 1, 20));     // Catch: IOException -> L16
        this.A02 = r1;     // Catch: IOException -> L16
        r1.seek(r6.A03);     // Catch: IOException -> L16
        if (r6.A02 != (-1)) goto L6;
        long r3 = this.A02.length() - r6.A03;     // Catch: IOException -> L16
    L5:
        this.A00 = r3;     // Catch: IOException -> L16
        if (r3 < 0) goto L15;
        this.A03 = true;
        HG<? super C3714Vw> r0 = this.A04;
        if (r0 == null) goto L13;
        r0.ADP(this, r6);
    L13:
        return this.A00;
    L15:
        throw new EOFException();     // Catch: IOException -> L16
    L6:
        r3 = r6.A02;     // Catch: IOException -> L16
    L16:
        e = move-exception;
        throw new H1(e);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final void close() throws H1 {
        this.A01 = null;
        RandomAccessFile r0 = this.A02;     // Catch: IOException -> L12 Throwable -> L15
        if (r0 == null) goto L6;
        r0.close();     // Catch: IOException -> L12 Throwable -> L15
    L6:
        this.A02 = null;
        if (this.A03 == false) goto L24;
        this.A03 = false;
        HG<? super C3714Vw> r1 = this.A04;
        if (r1 == null) goto L25;
        r1.ADO(this);
        return;
    L25:
        return;
    L24:
        return;
    L15:
        th = move-exception;
        this.A02 = null;
        if (this.A03 == false) goto L21;
        this.A03 = false;
        HG<? super C3714Vw> r2 = this.A04;
        if (r2 == null) goto L21;
        r2.ADO(this);
    L21:
        throw th;
    L12:
        e = move-exception;
        throw new H1(e);     // Catch: Throwable -> L15
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final int read(byte[] r6, int r7, int r8) throws H1 {
        if (r8 != 0) goto L5;
        return 0;
    L5:
        long r0 = this.A00;
        if (r0 != 0) goto L18;
        return -1;
    L18:
        int r4 = this.A02.read(r6, r7, (int) Math.min(r0, r8));     // Catch: IOException -> L15
        if (r4 <= 0) goto L14;
        this.A00 -= (long) r4;
        HG<? super C3714Vw> r1 = this.A04;
        if (r1 == null) goto L14;
        r1.AB1(this, r4);
    L14:
        return r4;
    L15:
        e = move-exception;
        throw new H1(e);
    }
}
