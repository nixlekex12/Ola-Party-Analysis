package com.huawei.secure.android.common.ssl.util;

import android.database.Cursor;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f {
    public f() {
    }

    public static long a(InputStream r1, OutputStream r2) throws IOException {
        return a(r1, r2, new byte[4096]);
    }

    public static long a(InputStream r4, OutputStream r5, byte[] r6) throws IOException {
        long r0 = 0;
    L3:
        int r2 = r4.read(r6);
        if ((-1) == r2) goto L6;
        r5.write(r6, 0, r2);
        r0 = r0 + ((long) r2);
        goto L3
    L6:
        return r0;
    }

    public static InputStream a(byte[] r1) throws IOException {
        return new ByteArrayInputStream(r1);
    }

    public static void a(Cursor r0) {
        if (r0 == null) goto L5;
        r0.close();
        return;
    }

    public static void a(Closeable r1) {
        if (r1 == null) goto L9;
        r1.close();     // Catch: IOException -> L5
        return;
    L5:
        g.b("IOUtil", "closeSecure IOException");
        return;
    }

    public static void a(File r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (r1.exists() == true) goto L6;
        return;
    L6:
        if (r1.delete() == true) goto L11;
        g.b("IOUtil", "deleteSecure exception");
        return;
    }

    public static void a(InputStream r0) {
        a(r0);
    }

    public static void a(OutputStream r0) {
        a(r0);
    }

    public static void a(Reader r0) {
        a(r0);
    }

    public static void a(Writer r0) {
        a(r0);
    }

    public static void a(String r1) {
        if (TextUtils.isEmpty(r1) == true) goto L6;
        a(new File(r1));
        return;
    }

    public static byte[] b(InputStream r1) throws IOException {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        a(r1, r0);
        return r0.toByteArray();
    }
}
