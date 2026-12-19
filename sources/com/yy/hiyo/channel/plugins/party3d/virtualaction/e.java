package com.yy.hiyo.channel.plugins.party3d.virtualaction;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    @NotNull
    public static final e a = null;

    static {
        a = new e();
    }

    private e() {
    }

    @NotNull
    public final byte[] a(int r4) {
        return new byte[]{(byte) ((r4 >>> 8) & 255), (byte) (r4 & 255)};
    }

    @Nullable
    public final g b(int r7, @NotNull byte[] r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        Charset r3 = StandardCharsets.UTF_8;     // Catch: Exception -> L18
        Intrinsics.checkNotNullExpressionValue(r3, "UTF_8");     // Catch: Exception -> L18
        if (h.P(new String(r8, r3), "virtual", false, 2, null) == true) goto L6;
        return null;
    L6:
        Charset r4 = Charset.forName("UTF-8");     // Catch: Exception -> L18
        Intrinsics.checkNotNullExpressionValue(r4, "forName(charsetName)");     // Catch: Exception -> L18
        byte[] r0 = "virtual".getBytes(r4);     // Catch: Exception -> L18
        Intrinsics.checkNotNullExpressionValue(r0, "this as java.lang.String).getBytes(charset)");     // Catch: Exception -> L18
        int r1 = r0.length;     // Catch: Exception -> L18
        byte[] r9 = c(r8, r1, r8.length - r1);     // Catch: Exception -> L18
        if (r9.length >= 4) goto L10;
        return null;
    L10:
        if (c(r9, 0, 1)[0] == 1) goto L12;
        return null;
    L12:
        byte r2 = c(r9, 1, 1)[0];     // Catch: Exception -> L18
        if (r7 == 0) goto L16;
        if (r2 == r7) goto L16;
        return null;
    L16:
        byte[] r10 = c(r9, 4, e(c(r9, 2, 2)));     // Catch: Exception -> L18
        g r11 = new g();     // Catch: Exception -> L18
        r11.d(r2);     // Catch: Exception -> L18
        r11.c(r10);     // Catch: Exception -> L18
        return r11;
    L18:
        e = move-exception;
        m.d("VirtualActionUtils", "e:" + e, new Object[0]);
        return null;
    }

    @NotNull
    public final byte[] c(@Nullable byte[] r3, int r4, int r5) {
        byte[] r0 = new byte[r5];
        System.arraycopy(r3, r4, r0, 0, r5);
        return r0;
    }

    @NotNull
    public final byte[] d(int r5, @NotNull byte[] r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        Charset r0 = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(r0, "forName(charsetName)");
        byte[] r1 = "virtual".getBytes(r0);
        Intrinsics.checkNotNullExpressionValue(r1, "this as java.lang.String).getBytes(charset)");
        ByteBuffer r2 = ByteBuffer.allocate((((r1.length + 1) + 1) + 2) + r6.length);
        r2.put(r1);
        r2.put((byte) 1);
        r2.put((byte) r5);
        r2.put(a(r6.length));
        r2.put(r6);
        byte[] r7 = r2.array();
        Intrinsics.checkNotNullExpressionValue(r7, "byteBuffer.array()");
        return r7;
    }

    public final int e(@NotNull byte[] r3) {
        Intrinsics.checkNotNullParameter(r3, "arr");
        int r0 = (r3[0] << 8) & 65280;
        return (r3[1] | r0) & 255;
    }
}
