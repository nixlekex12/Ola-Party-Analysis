package com.facebook.ads.redexgen.X;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8y, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C31478y implements Closeable {
    public static byte[] A03;
    public static String[] A04;
    public C31488z A00;
    public boolean A01;
    public final RandomAccessFile A02;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A03, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = r7[r8];
        if (A04[5].length() != 3) goto L8;
        A04[6] = "pH7cradwiFTKLrbheOx3UovjSmwH9sX8";
        r7[r8] = (byte) ((r3 ^ r6) ^ 38);
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A02() {
        A03 = new byte[]{95, 105, 110, 111, 115, 110, 90, 117, 112, 121, 60, 117, 111, 60, 125, 112, 110, 121, 125, 120, 101, 60, 127, 112, 115, 111, 121, 120, 15, 40, 48, 39, 42, 47, 34, 102, 54, 41, 53, 47, 50, 47, 41, 40, 124, 102, 110, 99, 34, 106, 99, 34, 111, 94, 91, 95};
    }

    static {
        A04 = new String[]{"SDO1JVQRVztc05U6wH4HJTiF5V86WLZV", "JUkWBi3mNnUEcI1zFAO0icxdG8wRWdD7", "QP9Vd5zf9OYRCERvVtyUemXpYBL6EKiE", "xOOYiIXMxQksUvny4QEKcKXl4UDniIsU", "x87Ktc1IWjLpjjicmuhI7Z2IzrOHGBC3", "WGZ", "wfI1QUU7hCcnQ3hBelCxr5juQnjBiotI", "E2gfbhu1TU9ChELgnqQ3ne7CNBbav8TU"};
        A02();
    }

    public C31478y(File r7) throws IOException {
        RandomAccessFile r5 = new RandomAccessFile(r7, A00(53, 3, 10));
        this.A02 = r5;
        if (r5.length() == 8) goto L6;
        r5.setLength(8);
        this.A00 = new C31488z(0, 0);
        A01();
        return;
    L6:
        int r2 = r5.readInt();
        int fileIdx = r5.readInt();
        if (r2 < 0) goto L9;
        if (fileIdx < 0) goto L9;
    L10:
        this.A00 = new C31488z(r2, fileIdx);
        return;
    L9:
        r2 = 0;
        fileIdx = 0;
        goto L10
    }

    private void A01() throws IOException {
        this.A02.seek(0);
        this.A02.writeInt(this.A00.A02());
        this.A02.writeInt(this.A00.A03());
        this.A02.getFD().sync();
    }

    public final C31488z A03() throws IOException {
        if (this.A01 == true) goto L7;
        return this.A00;
    L7:
        throw new IOException(A00(0, 28, 58));
    }

    public final void A04(C31488z r6) throws IOException {
        if (this.A01 == true) goto L13;
        if (r6.A02() < 0) goto L11;
        if (r6.A03() < 0) goto L11;
        this.A00 = r6;
        A01();
        return;
    L11:
        throw new IOException(String.format(Locale.US, A00(28, 25, 96), new Object[]{Integer.valueOf(r6.A02()), Integer.valueOf(r6.A03())}));
    L13:
        throw new IOException(A00(0, 28, 58));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.A01 == false) goto L5;
        return;
    L5:
        this.A01 = true;
        this.A02.close();
    }
}
