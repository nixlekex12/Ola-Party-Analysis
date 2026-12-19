package com.huawei.secure.android.common.util;

import android.database.Cursor;
import android.text.TextUtils;
import android.util.Log;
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
public class IOUtil {
    public IOUtil() {
    }

    public static void close(Cursor r0) {
        if (r0 == null) goto L5;
        r0.close();
        return;
    }

    public static void closeSecure(Closeable r1) {
        if (r1 == null) goto L9;
        r1.close();     // Catch: IOException -> L5
        return;
    L5:
        Log.e("IOUtil", "closeSecure IOException");
        return;
    }

    public static void closeSecure(InputStream r0) {
        closeSecure(r0);
    }

    public static void closeSecure(OutputStream r0) {
        closeSecure(r0);
    }

    public static void closeSecure(Reader r0) {
        closeSecure(r0);
    }

    public static void closeSecure(Writer r0) {
        closeSecure(r0);
    }

    public static long copy(InputStream r1, OutputStream r2) throws IOException {
        return copy(r1, r2, new byte[4096]);
    }

    public static long copy(InputStream r4, OutputStream r5, byte[] r6) throws IOException {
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

    public static void deleteSecure(File r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (r1.exists() == true) goto L6;
        return;
    L6:
        if (r1.delete() == true) goto L11;
        Log.e("IOUtil", "deleteSecure exception");
        return;
    }

    public static void deleteSecure(String r1) {
        if (TextUtils.isEmpty(r1) == true) goto L6;
        deleteSecure(new File(r1));
        return;
    }

    public static byte[] toByteArray(InputStream r1) throws IOException {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        copy(r1, r0);
        return r0.toByteArray();
    }

    public static InputStream toInputStream(byte[] r1) throws IOException {
        return new ByteArrayInputStream(r1);
    }
}
