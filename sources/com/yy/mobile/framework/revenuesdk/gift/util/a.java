package com.yy.mobile.framework.revenuesdk.gift.util;

import androidx.annotation.Nullable;
import com.yy.mobile.framework.revenuesdk.baseapi.log.b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.InflaterOutputStream;

/* JADX INFO: loaded from: classes10.dex */
public final class a {
    @Nullable
    public static byte[] a(String r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        if (r3.length() == 0) goto L17;
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        DeflaterOutputStream r1 = new DeflaterOutputStream(r0);     // Catch: IOException -> L9
        r1.write(r3.getBytes(Charset.forName("UTF-8")));     // Catch: IOException -> L9
        r1.close();     // Catch: IOException -> L9
    L12:
        return r0.toByteArray();
    L9:
        e = move-exception;
        b.e("gzip compress error.", e.getMessage(), new Object[0]);
        goto L12
    L17:
        return null;
    }

    public static String b(byte[] r3) {
        if (r3 != null) goto L5;
    L20:
        return "";
    L5:
        if (r3.length == 0) goto L20;
        ByteArrayOutputStream r1 = new ByteArrayOutputStream();
        InflaterOutputStream r2 = new InflaterOutputStream(r1);     // Catch: Exception -> L18
        r2.write(r3);     // Catch: Throwable -> L12
        String r4 = r1.toString("UTF-8");     // Catch: Throwable -> L12
        r2.close();     // Catch: Exception -> L18
        return r4;
    L12:
        th = move-exception;
        r2.close();     // Catch: Throwable -> L15
    L17:
        throw th;     // Catch: Exception -> L18
    L15:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Exception -> L18
    L18:
        e = move-exception;
        b.e("ZLib compress error", e.getMessage(), new Object[0]);
        goto L20
    }
}
