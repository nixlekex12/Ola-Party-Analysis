package com.yy.base.logger;

import com.yy.base.utils.w1;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.zip.CRC32;
import java.util.zip.CheckedInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
public class k {
    private static k a;

    private k() {
    }

    private void e(File r4, ZipInputStream r5) throws Exception {
    L2:
        ZipEntry r0 = r5.getNextEntry();
        if (r0 == null) goto L9;
        File r2 = new File(r4.getPath() + File.separator + r0.getName());
        h(r2);
        if (r0.isDirectory() == false) goto L7;
        r2.mkdirs();
    L8:
        r5.closeEntry();
        goto L2
    L7:
        f(r2, r5);
        goto L8
    }

    private void f(File r6, ZipInputStream r7) throws Exception {
        BufferedOutputStream r0 = new BufferedOutputStream(new FileOutputStream(r6));
        byte[] r1 = new byte[Segment.SHARE_MINIMUM];
    L3:
        int r3 = r7.read(r1, 0, Segment.SHARE_MINIMUM);
        if (r3 == (-1)) goto L6;
        r0.write(r1, 0, r3);
        goto L3
    L6:
        r0.write(r1);
        r0.close();
    }

    private void g(File r2) {
        if (r2.exists() == false) goto L6;
        r2.delete();
        return;
    }

    private void h(File r2) {
        File r3 = r2.getParentFile();
        if (r3.exists() == true) goto L6;
        h(r3);
        r3.mkdir();
        return;
    }

    public static synchronized k i() {
        monitor-enter(k.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (a != null) goto L7;
        a = new k();     // Catch: Throwable -> L10
    L7:
        k r1 = a;     // Catch: Throwable -> L10
        monitor-exit(k.class);
        return r1;
    }

    public androidx.core.util.d<Integer, String> a(List<File> r9, List<File> r10, long r11) {
        if ((r9.size() + r10.size()) <= 0) goto L5;
        StringBuilder r0 = new StringBuilder();
        r0.append(w1.d0());
        String r1 = File.separator;
        r0.append(r1);
        r0.append("zipLog");
        String r2 = r0.toString();
        File r3 = new File(r2);
        if (r3.exists() == true) goto L10;
        r3.mkdirs();
    L10:
        if (r11 != 0) goto L12;
        String r12 = r2 + r1 + "Android_Feedback_unknown_userId_" + com.yy.base.utils.xml.a.b("yyyy-MM-dd-HH-mm-ss").format(Long.valueOf(System.currentTimeMillis())) + ".zip";
    L13:
        androidx.core.util.d<Integer, String> r13 = b(r9, r10, r12);
        if (r13.a.intValue() != 0) goto L16;
        return r13;
    L16:
        return b(r9, r10, r12);
    L12:
        r12 = r2 + r1 + "Android_Feedback_" + r11 + "_" + com.yy.base.utils.xml.a.b("yyyy-MM-dd-HH-mm-ss").format(Long.valueOf(System.currentTimeMillis())) + ".zip";
        goto L13
    L5:
        return new androidx.core.util.d(-1012, "");
    }

    public androidx.core.util.d<Integer, String> b(List<File> r10, List<File> r11, String r12) {
        byte[] r3 = new byte[Segment.SHARE_MINIMUM];
        File r4 = new File(r12);
        if (r4.exists() == false) goto L76;
        r4.delete();
    L76:
        r4.createNewFile();     // Catch: IOException -> L73
        ZipOutputStream r13 = new ZipOutputStream(new FileOutputStream(r12));
        Iterator<File> r14 = r10.iterator();
    L10:
        if (r14.hasNext() == false) goto L37;
        File r6 = r14.next();
        if (r6 == null) goto L10;
        if (r6.exists() == false) goto L10;
        r13.putNextEntry(new ZipEntry(r6.getName()));     // Catch: IOException -> L34
        FileInputStream r7 = new FileInputStream(r6);     // Catch: FileNotFoundException -> L31
    L82:
        int r8 = r7.read(r3);     // Catch: IOException -> L28
        if (r8 <= 0) goto L96;
        r13.write(r3, 0, r8);     // Catch: IOException -> L28
        goto L82
    L96:
        r7.close();     // Catch: IOException -> L25
    L25:
        e = move-exception;
        m.c("LogZipCompress", "printStackTrace", e, new Object[0]);
        g(r4);
        return new androidx.core.util.d(-1010, "");
    L28:
        e = move-exception;
        m.c("LogZipCompress", "printStackTrace", e, new Object[0]);
        g(r4);
        return new androidx.core.util.d(-109, "");
    L31:
        e = move-exception;
        m.c("LogZipCompress", "printStackTrace", e, new Object[0]);
        g(r4);
        return new androidx.core.util.d(-108, "");
    L34:
        e = move-exception;
        m.c("LogZipCompress", "printStackTrace", e, new Object[0]);
        g(r4);
        return new androidx.core.util.d(-107, "");
    L37:
        Iterator<File> r15 = r11.iterator();
    L39:
        if (r15.hasNext() == false) goto L78;
        File r16 = r15.next();
        if (r16.isDirectory() == true) goto L39;
        r13.putNextEntry(new ZipEntry("sdklog" + File.separator + r16.getName()));     // Catch: IOException -> L61
        FileInputStream r9 = new FileInputStream(r16);     // Catch: FileNotFoundException -> L58
    L80:
        int r17 = r9.read(r3);     // Catch: IOException -> L55
        if (r17 <= 0) goto L94;
        r13.write(r3, 0, r17);     // Catch: IOException -> L55
        goto L80
    L94:
        r9.close();     // Catch: IOException -> L52
    L52:
        e = move-exception;
        m.c("LogZipCompress", "printStackTrace", e, new Object[0]);
        g(r4);
        return new androidx.core.util.d(-106, "");
    L55:
        e = move-exception;
        m.c("LogZipCompress", "printStackTrace", e, new Object[0]);
        g(r4);
        return new androidx.core.util.d(-105, "");
    L58:
        e = move-exception;
        m.c("LogZipCompress", "printStackTrace", e, new Object[0]);
        g(r4);
        return new androidx.core.util.d(-104, "");
    L61:
        e = move-exception;
        m.c("LogZipCompress", "printStackTrace", e, new Object[0]);
        g(r4);
        return new androidx.core.util.d(-103, "");
    L78:
        r13.closeEntry();     // Catch: IOException -> L67
        r13.close();     // Catch: IOException -> L67
        return new androidx.core.util.d(0, r4.getAbsolutePath());
    L67:
        e = move-exception;
        m.c("LogZipCompress", "printStackTrace", e, new Object[0]);
        return new androidx.core.util.d(-1011, "");
    L70:
        e = move-exception;
        m.c("LogZipCompress", "printStackTrace", e, new Object[0]);
        return new androidx.core.util.d(-102, "");
    L73:
        e = move-exception;
        m.c("LogZipCompress", "printStackTrace", e, new Object[0]);
        return new androidx.core.util.d(-101, "");
    }

    public void c(File r3, File r4) throws Exception {
        ZipInputStream r5 = new ZipInputStream(new CheckedInputStream(new FileInputStream(r3), new CRC32()));
        e(r4, r5);
        r5.close();
    }

    public void d(File r2, String r3) throws Exception {
        c(r2, new File(r3));
    }
}
