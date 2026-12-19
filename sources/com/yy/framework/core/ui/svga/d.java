package com.yy.framework.core.ui.svga;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import kotlin.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class d {

    @NotNull
    public static final d a = null;
    private static final com.yy.base.diskcache.a b = null;

    static {
        a = new d();
        b = com.yy.base.diskcache.a.B(new File(com.yy.base.g.b.getCacheDir(), "svga_disk"), 2, 1, 268435456);
    }

    private d() {
    }

    private final String a(String r8) {
        MessageDigest r0 = MessageDigest.getInstance("MD5");
        Charset r1 = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(r1, "forName(charsetName)");
        byte[] r9 = r8.getBytes(r1);
        Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).getBytes(charset)");
        r0.update(r9);
        byte[] r10 = r0.digest();
        Intrinsics.checkNotNullExpressionValue(r10, "digest");
        int r2 = r10.length;
        String r3 = "";
        int r4 = 0;
    L3:
        if (r4 >= r2) goto L5;
        byte r5 = r10[r4];
        StringBuilder r6 = new StringBuilder();
        r6.append(r3);
        d0 r7 = d0.a;
        String r11 = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(r5)}, 1));
        Intrinsics.checkNotNullExpressionValue(r11, "format(format, *args)");
        r6.append(r11);
        r3 = r6.toString();
        r4 = r4 + 1;
        goto L3
    L5:
        return r3;
    }

    @Nullable
    public final File b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L5
        String r3 = a.a(r2);     // Catch: Throwable -> L5
        return b.v(r3).a(0);
    L5:
        th = move-exception;
        Result.a r1 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
        return null;
    }

    public final void c(@NotNull String r6, @NotNull InputStream r7, boolean r8) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r7, "inputStream");
        String r9 = a(r6);     // Catch: IOException -> L23
        com.yy.base.diskcache.a.c r10 = b.s(r9);     // Catch: IOException -> L23
        if (r10 == null) goto L30;
        OutputStream r0 = null;
        r0 = r10.g(0);     // Catch: Throwable -> L16
        byte[] r2 = new byte[2048];     // Catch: Throwable -> L16
    L7:
        int r3 = r7.read(r2);     // Catch: Throwable -> L16
        if (r3 == (-1)) goto L10;
        r0.write(r2, 0, r3);     // Catch: Throwable -> L16
        goto L7
    L10:
        r10.f();     // Catch: Throwable -> L16
        r10.e();     // Catch: IOException -> L23
        if (r0 == null) goto L14;
        r0.close();     // Catch: IOException -> L23
    L14:
        if (r8 == false) goto L31;
        r7.close();     // Catch: IOException -> L23
        return;
    L31:
        return;
    L16:
        th = move-exception;
        r10.e();     // Catch: IOException -> L23
        if (r0 == null) goto L20;
        r0.close();     // Catch: IOException -> L23
    L20:
        if (r8 == false) goto L22;
        r7.close();     // Catch: IOException -> L23
    L22:
        throw th;     // Catch: IOException -> L23
    L30:
        return;
    L23:
        e = move-exception;
        m.e("SvgaDiskCache", e);
    }
}
