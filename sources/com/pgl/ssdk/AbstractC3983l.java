package com.pgl.ssdk;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.pgl.ssdk.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3983l {
    public static C3982k<ByteBuffer, Long> a(InterfaceC3984m r5) throws IOException {
        C3981j r6 = (C3981j) r5;
        if (r6.a() >= 22) goto L6;
        return null;
    L6:
        C3982k<ByteBuffer, Long> r0 = a(r6, 0);
        if (r0 == null) goto L10;
        return r0;
    L10:
        return a(r6, 65535);
    }

    private static C3982k<ByteBuffer, Long> a(InterfaceC3984m r10, int r11) throws IOException {
        if (r11 < 0) goto L23;
        if (r11 > 65535) goto L23;
        C3981j r12 = (C3981j) r10;
        long r1 = r12.a();
        if (r1 >= 22) goto L8;
        return null;
    L8:
        int r13 = ((int) Math.min(r11, r1 - 22)) + 22;
        long r2 = r1 - ((long) r13);
        ByteBuffer r14 = r12.a(r2, r13);
        r14.order(ByteOrder.LITTLE_ENDIAN);
        a(r14);
        int r15 = r14.capacity();
        if (r15 < 22) goto L17;
        int r16 = r15 - 22;
        int r4 = Math.min(r16, 65535);
        int r6 = 0;
    L11:
        if (r6 > r4) goto L17;
        int r7 = r16 - r6;
        if (r14.getInt(r7) != 101010256) goto L16;
        if ((r14.getShort(r7 + 20) & 65535) != r6) goto L16;
    L18:
        if (r7 != (-1)) goto L20;
        return null;
    L20:
        r14.position(r7);
        ByteBuffer r17 = r14.slice();
        r17.order(ByteOrder.LITTLE_ENDIAN);
        return new C3982k(r17, Long.valueOf(r2 + ((long) r7)));
    L16:
        r6 = r6 + 1;
    L17:
        r7 = -1;
    L23:
        throw new IllegalArgumentException("maxCommentSize: ".concat(String.valueOf(r11)));
    }

    static void a(ByteBuffer r1) {
        if (r1.order() != ByteOrder.LITTLE_ENDIAN) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
    }

    public static long b(ByteBuffer r4) {
        a(r4);
        return ((long) r4.getInt(r4.position() + 16)) & 4294967295L;
    }

    public static long c(ByteBuffer r4) {
        a(r4);
        return ((long) r4.getInt(r4.position() + 12)) & 4294967295L;
    }

    public static int d(ByteBuffer r1) {
        a(r1);
        return r1.getShort(r1.position() + 10) & 65535;
    }
}
