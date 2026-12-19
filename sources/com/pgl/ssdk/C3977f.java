package com.pgl.ssdk;

import java.io.IOException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.pgl.ssdk.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C3977f {
    static {
        "0123456789abcdef".toCharArray();
    }

    public static C3978g a(InterfaceC3984m r11, C3986o r12, int r13) throws IOException, C3979h {
        C3975d r14 = AbstractC3974c.a(r11, r12);     // Catch: C3973b -> L44
        long r2 = r14.b();     // Catch: C3973b -> L44
        C3981j r15 = (C3981j) r14.a();
        ByteBuffer r16 = r15.a(0, (int) r15.a());
        ByteOrder r0 = ByteOrder.LITTLE_ENDIAN;
        r16.order(r0);
        if (r16.order() != r0) goto L43;
        int r1 = r16.capacity() - 24;
        if (r1 < 8) goto L41;
        int r4 = r16.capacity();
        if (r1 > r16.capacity()) goto L39;
        int r5 = r16.limit();
        int r6 = r16.position();
        int r7 = 0;
        r16.position(0);     // Catch: Throwable -> L35
        r16.limit(r1);     // Catch: Throwable -> L35
        r16.position(8);     // Catch: Throwable -> L35
        ByteBuffer r3 = r16.slice();     // Catch: Throwable -> L35
        r3.order(r16.order());     // Catch: Throwable -> L35
        r16.position(0);
        r16.limit(r5);
        r16.position(r6);
    L13:
        if (r3.hasRemaining() == false) goto L34;
        r7 = r7 + 1;
        if (r3.remaining() < 8) goto L32;
        long r8 = r3.getLong();
        if (r8 < 4) goto L30;
        if (r8 > 2147483647L) goto L30;
        int r9 = (int) r8;
        int r10 = r3.position() + r9;
        if (r9 > r3.remaining()) goto L28;
        if (r3.getInt() == r13) goto L25;
        r3.position(r10);
        goto L13
    L25:
        return new C3978g(a(r3, r9 - 4), r2, r12.a(), r12.e(), r12.d());
    L28:
        throw new C3979h("APK Signing Block entry #" + r7 + " size out of range: " + r9 + ", available: " + r3.remaining());
    L30:
        throw new C3979h("APK Signing Block entry #" + r7 + " size out of range: " + r8);
    L32:
        throw new C3979h("Insufficient data to read size of APK Signing Block entry #".concat(String.valueOf(r7)));
    L34:
        throw new C3979h("No APK Signature Scheme block in APK Signing Block with ID: ".concat(String.valueOf(r13)));
    L35:
        th = move-exception;
        r16.position(0);
        r16.limit(r5);
        r16.position(r6);
        throw th;
    L39:
        throw new IllegalArgumentException("end > capacity: " + r1 + " > " + r4);
    L41:
        throw new IllegalArgumentException("end < start: " + r1 + " < 8");
    L43:
        throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
    L44:
        e = move-exception;
        throw new C3979h(e.getMessage(), e);
    }

    public static ByteBuffer a(ByteBuffer r4) throws C3972a {
        if (r4.remaining() < 4) goto L15;
        int r0 = r4.getInt();
        if (r0 < 0) goto L13;
        if (r0 > r4.remaining()) goto L11;
        return a(r4, r0);
    L11:
        throw new C3972a("Length-prefixed field longer than remaining buffer. Field length: " + r0 + ", remaining: " + r4.remaining());
    L13:
        throw new IllegalArgumentException("Negative length");
    L15:
        throw new C3972a("Remaining buffer too short to contain length of length-prefixed field. Remaining: " + r4.remaining());
    }

    private static ByteBuffer a(ByteBuffer r3, int r4) {
        if (r4 < 0) goto L16;
        int r0 = r3.limit();
        int r1 = r3.position();
        int r5 = r4 + r1;
        if (r5 < r1) goto L14;
        if (r5 > r0) goto L14;
        r3.limit(r5);
        ByteBuffer r2 = r3.slice();     // Catch: Throwable -> L10
        r2.order(r3.order());     // Catch: Throwable -> L10
        r3.position(r5);     // Catch: Throwable -> L10
        r3.limit(r0);
        return r2;
    L10:
        th = move-exception;
        r3.limit(r0);
        throw th;
    L14:
        throw new BufferUnderflowException();
    L16:
        throw new IllegalArgumentException("size: ".concat(String.valueOf(r4)));
    }

    public static byte[] b(ByteBuffer r4) throws C3972a {
        int r0 = r4.getInt();
        if (r0 < 0) goto L11;
        if (r0 > r4.remaining()) goto L9;
        byte[] r1 = new byte[r0];
        r4.get(r1);
        return r1;
    L9:
        throw new C3972a("Underflow while reading length-prefixed value. Length: " + r0 + ", available: " + r4.remaining());
    L11:
        throw new C3972a("Negative length");
    }
}
