package tv.athena.live.utils;

import android.util.Log;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes12.dex */
public class w {
    private static void a(String r1) {
        File r0 = new File(r1);
        if (r0.exists() == false) goto L5;
        return;
    L5:
        r0.mkdirs();
    }

    public static boolean b(String r6, String r7) {
        if (r7.endsWith("/") == true) goto L5;
        r7 = r7 + "/";
    L5:
        a(r7);
        byte[] r0 = new byte[4096];
        ZipInputStream r2 = new ZipInputStream(new BufferedInputStream(new FileInputStream(r6)));     // Catch: Throwable -> L47
    L53:
        ZipEntry r8 = r2.getNextEntry();     // Catch: Throwable -> L39
        if (r8 == null) goto L36;
        String r3 = r8.getName();     // Catch: Throwable -> L39
        if (r3 == null) goto L53;
        if (r3.contains("../") == true) goto L53;
        File r4 = new File(r7 + r3);     // Catch: Throwable -> L39
        if (r8.isDirectory() == false) goto L17;
        r4.mkdirs();     // Catch: Throwable -> L39
    L26:
        r2.closeEntry();     // Catch: Throwable -> L39
        goto L53
    L17:
        File r9 = r4.getParentFile();     // Catch: Throwable -> L39
        if (r9.exists() == true) goto L20;
        r9.mkdirs();     // Catch: Throwable -> L39
    L20:
        FileOutputStream r10 = new FileOutputStream(r4);     // Catch: Throwable -> L39
    L51:
        int r5 = r2.read(r0);     // Catch: Throwable -> L28
        if (r5 <= 0) goto L24;
        r10.write(r0, 0, r5);     // Catch: Throwable -> L28
        goto L51
    L24:
        r10.flush();     // Catch: Throwable -> L28
        r10.close();     // Catch: Throwable -> L39
        goto L26
    L28:
        th = move-exception;
        throw th;     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        r10.close();     // Catch: Throwable -> L33
    L35:
        throw th;     // Catch: Throwable -> L39
    L33:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L39
        goto L35
    L36:
        r2.close();     // Catch: Throwable -> L47
        return true;
    L39:
        th = move-exception;
        throw th;     // Catch: Throwable -> L41
    L41:
        th = move-exception;
        r2.close();     // Catch: Throwable -> L44
    L46:
        throw th;     // Catch: Throwable -> L47
    L44:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L47
    L47:
        th = move-exception;
        a.c("UnzipFileUtil", Log.getStackTraceString(th));
        return false;
    }
}
