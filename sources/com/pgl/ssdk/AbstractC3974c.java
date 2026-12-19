package com.pgl.ssdk;

import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.zip.ZipFile;

/* JADX INFO: renamed from: com.pgl.ssdk.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3974c {

    /* JADX INFO: renamed from: com.pgl.ssdk.c$a */
    public static class a extends C3986o {
        public a(long r1, long r3, int r5, long r6, ByteBuffer r8) {
            super(r1, r3, r5, r6, r8);
        }
    }

    public static a a(InterfaceC3984m r20) throws IOException, C3985n {
        C3982k<ByteBuffer, Long> r0 = AbstractC3983l.a(r20);
        if (r0 == null) goto L15;
        ByteBuffer r10 = r0.a();
        long r8 = r0.b().longValue();
        r10.order(ByteOrder.LITTLE_ENDIAN);
        long r3 = AbstractC3983l.b(r10);
        if (r3 > r8) goto L13;
        long r5 = AbstractC3983l.c(r10);
        long r1 = r3 + r5;
        if (r1 > r8) goto L11;
        C3986o r2 = new C3986o(r3, r5, AbstractC3983l.d(r10), r8, r10);
        return new a(r2.a(), r2.c(), r2.b(), r2.e(), r2.d());
    L11:
        throw new C3985n("ZIP Central Directory overlaps with End of Central Directory. CD end: " + r1 + ", EoCD start: " + r8);
    L13:
        throw new C3985n("ZIP Central Directory start offset out of range: " + r3 + ". ZIP End of Central Directory offset: " + r8);
    L15:
        throw new C3985n("ZIP End of Central Directory record not found");
    }

    public static C3975d a(InterfaceC3984m r11, C3986o r12) throws IOException, C3973b {
        long r0 = r12.a();
        long r2 = r12.c() + r0;
        long r4 = r12.e();
        if (r2 != r4) goto L31;
        if (r0 < 32) goto L29;
        C3981j r13 = (C3981j) r11;
        ByteBuffer r14 = r13.a(r0 - 24, 24);
        ByteOrder r3 = ByteOrder.LITTLE_ENDIAN;
        r14.order(r3);
        if (r14.getLong(8) != 2334950737559900225L) goto L27;
        if (r14.getLong(16) != 3617552046287187010L) goto L27;
        long r5 = r14.getLong(0);
        if (r5 < r14.capacity()) goto L25;
        if (r5 > 2147483639) goto L25;
        long r7 = (int) (8 + r5);
        long r1 = r0 - r7;
        if (r1 < 0) goto L23;
        ByteBuffer r15 = r13.a(r1, 8);
        r15.order(r3);
        long r6 = r15.getLong(0);
        if (r6 != r5) goto L21;
        return new C3975d(r1, r13.a(r1, r7));
    L21:
        throw new C3973b("APK Signing Block sizes in header and footer do not match: " + r6 + " vs " + r5);
    L23:
        throw new C3973b("APK Signing Block offset out of range: ".concat(String.valueOf(r1)));
    L25:
        throw new C3973b("APK Signing Block size out of range: ".concat(String.valueOf(r5)));
    L27:
        throw new C3973b("No APK Signing Block before ZIP Central Directory");
    L29:
        throw new C3973b("APK too small for APK Signing Block. ZIP Central Directory offset: ".concat(String.valueOf(r0)));
    L31:
        throw new C3973b("ZIP Central Directory is not immediately followed by End of Central Directory. CD end: " + r2 + ", EoCD start: " + r4);
    }

    public static void a(Closeable r0) {
        if (r0 != null) goto L7;
        return;
    L7:
        r0.close();     // Catch: IOException -> L6
        return;
    }

    public static void a(Runnable r1) {
        Q r0 = M.a().c();
        if (r0 == null) goto L6;
        r0.post(r1);
        return;
    }

    public static void a(ZipFile r0) {
        if (r0 != null) goto L7;
        return;
    L7:
        r0.close();     // Catch: IOException -> L6
        return;
    }
}
