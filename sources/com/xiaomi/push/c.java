package com.xiaomi.push;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    private final int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final OutputStream f245a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final byte[] f246a;
    private int b;

    public static class a extends IOException {
        a() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    private c(OutputStream r1, byte[] r2) {
        this.f245a = r1;
        this.f246a = r2;
        this.a = r2.length;
    }

    private c(byte[] r1, int r2, int r3) {
        this.f246a = r1;
        this.b = r2;
        this.a = r2 + r3;
    }

    public static int a(int r0) {
        if (r0 >= 0) goto L4;
        return 10;
    L4:
        return d(r0);
    }

    public static int a(int r0, int r1) {
        return c(r0) + a(r1);
    }

    public static int a(int r0, long r1) {
        return c(r0) + a(r1);
    }

    public static int a(int r0, com.xiaomi.push.a r1) {
        return c(r0) + a(r1);
    }

    public static int a(int r0, e r1) {
        return c(r0) + a(r1);
    }

    public static int a(int r0, String r1) {
        return c(r0) + a(r1);
    }

    public static int a(int r0, boolean r1) {
        return c(r0) + a(r1);
    }

    public static int a(long r0) {
        return b(r0);
    }

    public static int a(com.xiaomi.push.a r1) {
        return d(r1.a()) + r1.a();
    }

    public static int a(e r1) {
        int r2 = r1.b();
        return d(r2) + r2;
    }

    public static int a(String r1) {
        byte[] r2 = r1.getBytes("UTF-8");     // Catch: UnsupportedEncodingException -> L5
        return d(r2.length) + r2.length;
    L6:
        throw new RuntimeException("UTF-8 not supported.");
    }

    public static int a(boolean r0) {
        return 1;
    }

    public static c a(OutputStream r1) {
        return a(r1, 4096);
    }

    public static c a(OutputStream r1, int r2) {
        return new c(r1, new byte[r2]);
    }

    public static c a(byte[] r1, int r2, int r3) {
        return new c(r1, r2, r3);
    }

    public static int b(int r0) {
        return d(r0);
    }

    public static int b(int r0, int r1) {
        return c(r0) + b(r1);
    }

    public static int b(long r5) {
        if (((-128) & r5) != 0) goto L7;
        return 1;
    L7:
        if (((-16384) & r5) != 0) goto L11;
        return 2;
    L11:
        if (((-2097152) & r5) != 0) goto L15;
        return 3;
    L15:
        if (((-268435456) & r5) != 0) goto L19;
        return 4;
    L19:
        if (((-34359738368L) & r5) != 0) goto L23;
        return 5;
    L23:
        if (((-4398046511104L) & r5) != 0) goto L27;
        return 6;
    L27:
        if (((-562949953421312L) & r5) != 0) goto L31;
        return 7;
    L31:
        if (((-72057594037927936L) & r5) != 0) goto L35;
        return 8;
    L35:
        if ((r5 & Long.MIN_VALUE) != 0) goto L38;
        return 9;
    L38:
        return 10;
    }

    public static int c(int r1) {
        return d(f.a(r1, 0));
    }

    private void c() {
        OutputStream r0 = this.f245a;
        if (r0 == null) goto L7;
        r0.write(this.f246a, 0, this.b);
        this.b = 0;
        return;
    L7:
        throw new a();
    }

    public static int d(int r1) {
        if ((r1 & (-128)) != 0) goto L7;
        return 1;
    L7:
        if ((r1 & (-16384)) != 0) goto L11;
        return 2;
    L11:
        if (((-2097152) & r1) != 0) goto L15;
        return 3;
    L15:
        if ((r1 & (-268435456)) != 0) goto L18;
        return 4;
    L18:
        return 5;
    }

    public int a() {
        if (this.f245a != null) goto L7;
        return this.a - this.b;
    L7:
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array.");
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m403a() {
        if (this.f245a == null) goto L6;
        c();
        return;
    }

    public void a(byte r4) {
        if (this.b != this.a) goto L5;
        c();
    L5:
        byte[] r0 = this.f246a;
        int r1 = this.b;
        this.b = r1 + 1;
        r0[r1] = r4;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m404a(int r3) {
        if (r3 < 0) goto L4;
        m421d(r3);
        return;
    L4:
        m419b(r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m405a(int r2, int r3) {
        c(r2, 0);
        m404a(r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m406a(int r2, long r3) {
        c(r2, 0);
        m411a(r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m407a(int r2, com.xiaomi.push.a r3) {
        c(r2, 2);
        m412a(r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m408a(int r2, e r3) {
        c(r2, 2);
        m413a(r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m409a(int r2, String r3) {
        c(r2, 2);
        m414a(r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m410a(int r2, boolean r3) {
        c(r2, 0);
        m415a(r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m411a(long r1) {
        m419b(r1);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m412a(com.xiaomi.push.a r2) {
        byte[] r3 = r2.m246a();
        m421d(r3.length);
        a(r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m413a(e r2) {
        m421d(r2.a());
        r2.a(this);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m414a(String r2) {
        byte[] r3 = r2.getBytes("UTF-8");
        m421d(r3.length);
        a(r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m415a(boolean r1) {
        m420c(r1 ? 1 : 0);
    }

    public void a(byte[] r3) {
        m416a(r3, 0, r3.length);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m416a(byte[] r4, int r5, int r6) {
        int r0 = this.a;
        int r1 = this.b;
        if ((r0 - r1) < r6) goto L5;
        System.arraycopy(r4, r5, this.f246a, r1, r6);
        this.b += r6;
        return;
    L5:
        int r2 = r0 - r1;
        System.arraycopy(r4, r5, this.f246a, r1, r2);
        int r7 = r5 + r2;
        int r8 = r6 - r2;
        this.b = this.a;
        c();
        if (r8 > this.a) goto L8;
        System.arraycopy(r4, r7, this.f246a, 0, r8);
        this.b = r8;
        return;
    L8:
        this.f245a.write(r4, r7, r8);
    }

    public void b() {
        if (a() != 0) goto L6;
        return;
    L6:
        throw new IllegalStateException("Did not write as much data as expected.");
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m417b(int r1) {
        m421d(r1);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m418b(int r2, int r3) {
        c(r2, 0);
        m417b(r3);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m419b(long r6) {
    L3:
        if (((-128) & r6) == 0) goto L4;
        m420c((((int) r6) & 127) | TJ.FLAG_FORCESSE3);
        r6 = r6 >>> 7;
        goto L3
    L4:
        m420c((int) r6);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public void m420c(int r1) {
        a((byte) r1);
    }

    public void c(int r1, int r2) {
        m421d(f.a(r1, r2));
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public void m421d(int r2) {
    L3:
        if ((r2 & (-128)) == 0) goto L4;
        m420c((r2 & 127) | TJ.FLAG_FORCESSE3);
        r2 = r2 >>> 7;
        goto L3
    L4:
        m420c(r2);
    }
}
