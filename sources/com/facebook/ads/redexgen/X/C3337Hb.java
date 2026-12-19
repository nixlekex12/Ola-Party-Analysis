package com.facebook.ads.redexgen.X;

import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3337Hb extends OutputStream {
    public static byte[] A02;
    public boolean A00;
    public final FileOutputStream A01;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 56);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A02 = new byte[]{111, 90, 65, 67, 71, 77, 104, 71, 66, 75, 72, 111, 103, 98, 107, 106, 46, 122, 97, 46, 125, 119, 96, 109, 46, 104, 103, 98, 107, 46, 106, 107, 125, 109, 124, 103, 126, 122, 97, 124, 52};
    }

    public C3337Hb(File r2) throws FileNotFoundException {
        this.A00 = false;
        this.A01 = new FileOutputStream(r2);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.A00 == false) goto L5;
        return;
    L5:
        this.A00 = true;
        flush();
        this.A01.getFD().sync();     // Catch: IOException -> L7
    L9:
        this.A01.close();
        return;
    L7:
        e = move-exception;
        Log.w(A00(0, 10, 22), A00(10, 31, 54), e);
        goto L9
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        this.A01.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int r2) throws IOException {
        this.A01.write(r2);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] r2) throws IOException {
        this.A01.write(r2);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] r2, int r3, int r4) throws IOException {
        this.A01.write(r2, r3, r4);
    }
}
