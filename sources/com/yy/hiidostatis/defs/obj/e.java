package com.yy.hiidostatis.defs.obj;

import com.yy.hiidostatis.inner.util.f;
import com.yy.hiidostatis.inner.util.n;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class e {
    private String a;
    private int b;
    private long c;
    private long d;
    private long e;

    public e(long r1, String r3, long r4, int r6, long r7) {
        this.a = r3;
        this.b = r6;
        this.c = r4;
        this.d = r7;
        if (r1 != 0) goto L5;
        r1 = a();
    L5:
        this.e = r1;
    }

    public e(String r10, long r11) {
        this(0, r10, r11, 0, System.currentTimeMillis());
    }

    private long a() {
        return ((this.d + (this.c * 1000)) * 10000) + ((long) (Math.random() * 10000.0d));
    }

    public static e g(File r14) {
        FileInputStream r2 = new FileInputStream(r14);     // Catch: Throwable -> L12
        byte[] r3 = n.n(r2);     // Catch: Throwable -> L10
        long r6 = h(r14.getName());     // Catch: Throwable -> L10
        long r12 = f.d(r3, 0);     // Catch: Throwable -> L10
        e r15 = new e(r6, new String(new com.yy.hiidostatis.inner.util.cipher.a((r14.getName() + "*&Hjkfa{{07").getBytes()).b(r3, 20, r3.length - 20), "utf-8").trim(), f.c(r3, 8), f.c(r3, 16), r12);     // Catch: Throwable -> L10
        r2.close();     // Catch: IOException -> L7
    L9:
        return r15;
    L7:
        e = move-exception;
        e.printStackTrace();
    L10:
        th = th;
    L38:
        com.yy.hiidostatis.inner.util.log.c.c("", th.getMessage(), new Object[0]);     // Catch: Throwable -> L21
        if (r2 != null) goto L28;
    L20:
        return null;
    L28:
        r2.close();     // Catch: IOException -> L18
    L18:
        e = move-exception;
        e.printStackTrace();
    L21:
        th = move-exception;
        if (r2 != null) goto L30;
    L27:
        throw th;
    L30:
        r2.close();     // Catch: IOException -> L25
    L25:
        e = move-exception;
        e.printStackTrace();
    L12:
        th = th;
        r2 = null;
        goto L38
    }

    public static long h(String r2) {
    L7:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c("", th.getMessage(), new Object[0]);
        return 0;
    L4:
        if (r2.endsWith(".sec") == false) goto L13;
        return Long.parseLong(r2.substring(0, r2.length() - 4));
    L13:
        return 0;
    }

    private File i(File r4) {
        String r5 = r4.getAbsolutePath();
        StringBuilder r0 = new StringBuilder(r5.length() + 25);
        r0.append(r5);
        r0.append("/");
        r0.append(this.e);
        r0.append(".sec");
        return new File(r0.toString());
    }

    public void b(File r6) {
        if (this.e != 0) goto L5;
        return;
    L5:
        String r7 = r6.getAbsolutePath();
        StringBuilder r0 = new StringBuilder(r7.length() + 25);
        r0.append(r7);
        r0.append("/");
        r0.append(this.e);
        r0.append(".sec");
        new File(r0.toString()).delete();
    }

    public String c() {
        return this.a;
    }

    public long d() {
        return this.e;
    }

    public int e() {
        return this.b;
    }

    public long f() {
        return this.d;
    }

    public int j() {
        int r0 = this.b + 1;
        this.b = r0;
        return r0;
    }

    public boolean k(File r7) {
        File r8 = i(r7);
        if (r8.exists() == false) goto L5;
        return true;
    L5:
        FileOutputStream r0 = null;
        byte[] r2 = new com.yy.hiidostatis.inner.util.cipher.a((r8.getName() + "*&Hjkfa{{07").getBytes()).c(this.a.getBytes("utf-8"));     // Catch: Throwable -> L14
        FileOutputStream r3 = new FileOutputStream(r8);     // Catch: Throwable -> L14
        r3.write(f.b(this.d));     // Catch: Throwable -> L13
        r3.write(f.b(this.c));     // Catch: Throwable -> L13
        r3.write(f.a(this.b));     // Catch: Throwable -> L13
        r3.write(r2);     // Catch: Throwable -> L13
        r3.flush();     // Catch: Throwable -> L13
        r3.close();     // Catch: IOException -> L10
    L12:
        return true;
    L10:
        e = move-exception;
        e.printStackTrace();
    L13:
        r0 = r3;
    L15:
        if (r0 == null) goto L30;
        r0.close();     // Catch: IOException -> L18
        return false;
    L18:
        e = move-exception;
        e.printStackTrace();
        return false;
    L30:
        return false;
    }
}
