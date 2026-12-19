package com.ycloud.audio;

import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes4.dex */
public class n {
    RandomAccessFile a;
    private int b;
    private long c;
    private int d;
    private int e;

    public n() {
    }

    private byte[] b(long r16, long r18, long r20, int r22) {
        long r2 = (((long) r22) * r20) * 2;
        return new byte[]{82, 73, 70, 70, (byte) (r18 & 255), (byte) ((r18 >> 8) & 255), (byte) ((r18 >> 16) & 255), (byte) ((r18 >> 24) & 255), 87, 65, 86, 69, 102, 109, 116, 32, 16, 0, 0, 0, 1, 0, (byte) r22, 0, (byte) (r20 & 255), (byte) ((r20 >> 8) & 255), (byte) ((r20 >> 16) & 255), (byte) ((r20 >> 24) & 255), (byte) (r2 & 255), (byte) ((r2 >> 8) & 255), (byte) ((r2 >> 16) & 255), (byte) ((r2 >> 24) & 255), 4, 0, 16, 0, 100, 97, 116, 97, (byte) (r16 & 255), (byte) ((r16 >> 8) & 255), (byte) ((r16 >> 16) & 255), (byte) ((r16 >> 24) & 255)};
    }

    public void a() {
        RandomAccessFile r0 = this.a;
        if (r0 != null) goto L11;
        return;
    L11:
        r0.seek(0);     // Catch: IOException -> L8
        long r4 = this.c;     // Catch: IOException -> L8
        this.a.write(b(r4, (r4 + 44) - 8, this.d, this.e), 0, 44);     // Catch: IOException -> L8
        this.a.setLength(this.c + 44);     // Catch: IOException -> L8
        this.a.close();     // Catch: IOException -> L8
        return;
    L8:
        e = move-exception;
        e.printStackTrace();
    }

    public void c(String r11, int r12, int r13) {
        this.a = new RandomAccessFile(r11, "rw");     // Catch: IOException -> L4 Throwable -> L6
        this.c = 0;     // Catch: IOException -> L4 Throwable -> L6
        this.d = r12;     // Catch: IOException -> L4 Throwable -> L6
        this.e = r13;     // Catch: IOException -> L4 Throwable -> L6
        this.b = r13 * 2;     // Catch: IOException -> L4 Throwable -> L6
        this.a.write(b(0, (44 + 0) - 8, r12, r13), 0, 44);     // Catch: IOException -> L4 Throwable -> L6
        return;
    L6:
        e = move-exception;
        e.printStackTrace();
    }

    public void d() {
        RandomAccessFile r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        this.c = 0;
        r0.seek(44);     // Catch: IOException -> L8
        return;
    L8:
        e = move-exception;
        e.printStackTrace();
    }

    public long e() {
        int r0 = this.d;
        if (r0 == 0) goto L8;
        int r1 = this.e;
        if (r1 != 0) goto L7;
        return 0;
    L7:
        return (this.c * 1000) / ((long) ((r0 * r1) * 2));
    L8:
        return 0;
    }

    public void f(byte[] r3, int r4, int r5) {
        RandomAccessFile r0 = this.a;
        if (r0 != null) goto L10;
        return;
    L10:
        r0.write(r3, r4, r5);     // Catch: IOException -> L7
        this.c += (long) r5;     // Catch: IOException -> L7
        return;
    L7:
        e = move-exception;
        e.printStackTrace();
    }
}
