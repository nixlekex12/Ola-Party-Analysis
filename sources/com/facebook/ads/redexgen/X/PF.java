package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class PF extends InputStream {
    public int A00;
    public long A01;
    public InterfaceC3331Gu A02;
    public final Uri A03;
    public final C3779Ym A04;
    public final InterfaceC3330Gt A05;
    public final String A06;

    public PF(C3779Ym r2, Uri r3, InterfaceC3330Gt r4) throws IOException {
        this.A04 = r2;
        this.A05 = r4;
        this.A03 = r3;
        this.A06 = R0.A08(r2, r3);
        A00(0);
    }

    private void A00(int r9) throws IOException {
        InterfaceC3331Gu r0 = this.A02;
        if (r0 == null) goto L5;
        r0.close();
    L5:
        this.A02 = this.A05.A4X();
        this.A01 = (int) this.A02.ADl(new C3335Gy(this.A03, r9, -1, this.A06));
    }

    @Override // java.io.InputStream
    public final int available() {
        return ((int) this.A01) - this.A00;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.A02.close();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        byte[] b = new byte[1];
        return read(b);
    }

    @Override // java.io.InputStream
    public final int read(byte[] r3, int r4, int r5) throws IOException {
        int r1 = this.A02.read(r3, r4, r5);
        int read = this.A00;
        this.A00 = read + r1;
        return r1;
    }

    @Override // java.io.InputStream
    public final long skip(long r7) throws IOException {
        long r3 = this.A01;
        int r5 = this.A00;
        long skipped = r3 - ((long) r5);
        if (skipped > 0) goto L6;
        return 0;
    L6:
        if (r7 <= skipped) goto L8;
        r7 = skipped;
    L8:
        int r0 = (int) (((long) r5) + r7);
        this.A00 = r0;
        A00(r0);
        return r7;
    }
}
