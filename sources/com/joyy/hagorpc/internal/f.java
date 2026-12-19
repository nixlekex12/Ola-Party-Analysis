package com.joyy.hagorpc.internal;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.msgpack.value.Variable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class f {

    @NotNull
    public static final f a = null;

    @NotNull
    private static volatile com.joyy.hagorpc.e b;

    static {
        a = new f();
        b = new com.joyy.hagorpc.impl.a();
    }

    private f() {
    }

    @Nullable
    public final byte[] a(@Nullable byte[] r8) {
        byte[] r0 = new byte[Segment.SHARE_MINIMUM];     // Catch: IOException -> L17
        ByteArrayOutputStream r2 = new ByteArrayOutputStream();     // Catch: IOException -> L17
        ByteArrayInputStream r3 = new ByteArrayInputStream(r8);     // Catch: IOException -> L15
        GZIPInputStream r9 = new GZIPInputStream(r3);     // Catch: IOException -> L13
    L39:
        int r4 = r9.read(r0);     // Catch: IOException -> L11
        if (r4 == (-1)) goto L9;
        r2.write(r0, 0, r4);     // Catch: IOException -> L11
        goto L39
    L9:
        byte[] r1 = r2.toByteArray();     // Catch: IOException -> L11
        r9.close();     // Catch: IOException -> L11
        r3.close();     // Catch: IOException -> L11
        r2.close();     // Catch: IOException -> L11
        return r1;
    L11:
        e = e;
    L19:
        b.a("GzipUtils", "", e);
        if (r9 != null) goto L33;
    L24:
        if (r3 == null) goto L26;
        r3.close();     // Catch: Exception -> L22
    L26:
        if (r2 == null) goto L30;
        r2.close();     // Catch: Exception -> L22
    L22:
        e = move-exception;
        b.a("GzipUtils", "", e);
    L30:
        return null;
    L33:
        r9.close();     // Catch: Exception -> L22
    L13:
        e = e;
        r9 = null;
    L15:
        e = e;
        r9 = null;
        r3 = null;
    L17:
        e = e;
        r9 = null;
        r2 = null;
        r3 = null;
        goto L19
    }

    @Nullable
    public final byte[] b(@Nullable byte[] r11) {
        if (b.isDebuggable() == false) goto L5;
        long r1 = System.currentTimeMillis();
    L6:
        boolean r3 = false;
        int r4 = -1;
        org.msgpack.core.c r5 = null;
        byte[] r6 = null;
        org.msgpack.core.c r7 = org.msgpack.core.b.a(r11);     // Catch: Exception -> L32
        Variable r8 = new Variable();     // Catch: Exception -> L30
        r7.e0(r8);     // Catch: Exception -> L30
        if (r8.z() == false) goto L11;
        Map<org.msgpack.value.u, org.msgpack.value.u> r9 = r8.b().f();     // Catch: Exception -> L30
    L12:
        if (r9 == null) goto L23;
        org.msgpack.value.u r10 = r9.get(new org.msgpack.value.impl.l("IsZip"));     // Catch: Exception -> L30
        if (r10 != null) goto L16;
    L18:
        org.msgpack.value.u r12 = r9.get(new org.msgpack.value.impl.l("ZipDataLen"));     // Catch: Exception -> L30
        if (r12 == null) goto L23;
        if (r12.y() == false) goto L23;
        r4 = r12.d().u();     // Catch: Exception -> L30
        goto L23
    L16:
        if (r10.n() == false) goto L18;
        r3 = r10.p().w();     // Catch: Exception -> L30
    L23:
        if (r4 <= 0) goto L25;
        r6 = new byte[r4];     // Catch: Exception -> L30
        r7.s(r6);     // Catch: Exception -> L30
    L25:
        if (r4 <= 0) goto L41;
        if (r3 == false) goto L29;
        r11 = a(r6);     // Catch: Exception -> L30
        goto L41
    L29:
        r11 = r6;
    L41:
        if (b.isDebuggable() == false) goto L43;
        b.c("GzipUtils", "onResponse gzip comsume:" + (System.currentTimeMillis() - r1));
    L43:
        return r11;
    L11:
        r9 = null;
    L30:
        e = e;
        r5 = r7;
    L34:
        if (r5 != null) goto L46;
    L39:
        b.a("GzipUtils", "", e);
        goto L41
    L46:
        r5.close();     // Catch: Exception -> L37
    L37:
        e = move-exception;
        b.a("GzipUtils", "", e);
    L32:
        e = e;
        goto L34
    L5:
        r1 = -1;
        goto L6
    }

    public final void c(@NotNull com.joyy.hagorpc.e r2) {
        Intrinsics.checkNotNullParameter(r2, "logger");
        b = r2;
    }
}
