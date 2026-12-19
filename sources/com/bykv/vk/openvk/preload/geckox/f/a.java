package com.bykv.vk.openvk.preload.geckox.f;

import com.bykv.vk.openvk.preload.geckox.g.c;
import com.bykv.vk.openvk.preload.geckox.utils.j;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public String a;
    public String b;
    public volatile File c;
    volatile Long d;
    public AtomicBoolean e;
    private volatile com.bykv.vk.openvk.preload.geckox.f.a.a f;

    a(String r3, String r4) {
        this.e = new AtomicBoolean(false);
        this.a = r3;
        this.b = r4;
    }

    public static String a(String r0, String r1) {
        return r1.substring(r0.length() + 1);
    }

    private synchronized File c(String r8) throws Exception {
        monitor-enter(this);
    L32:
        th = move-exception;
        throw th;
    L4:
        if (this.c == null) goto L9;
        File r9 = this.c;     // Catch: Throwable -> L32
        monitor-exit(this);
        return r9;
    L9:
        if (this.d != null) goto L12;
    L15:
        StringBuilder r0 = new StringBuilder();     // Catch: Throwable -> L32
        r0.append(this.a);     // Catch: Throwable -> L32
        String r4 = File.separator;     // Catch: Throwable -> L32
        r0.append(r4);     // Catch: Throwable -> L32
        r0.append(r8);     // Catch: Throwable -> L32
        r0.append(r4);     // Catch: Throwable -> L32
        r0.append("select.lock");     // Catch: Throwable -> L32
        com.bykv.vk.openvk.preload.geckox.g.b r1 = com.bykv.vk.openvk.preload.geckox.g.b.a(r0.toString());     // Catch: Throwable -> L32
    L29:
        th = move-exception;
        r1.a();     // Catch: Throwable -> L32
        throw th;     // Catch: Throwable -> L32
    L17:
        if (this.d != null) goto L20;
        this.d = j.a(new File(this.a, r8));     // Catch: Throwable -> L29
    L20:
        if (this.d != null) goto L25;
        this.d = -1L;     // Catch: Throwable -> L29
        r1.a();     // Catch: Throwable -> L32
        monitor-exit(this);
        return null;
    L25:
        File r2 = new File(this.a, r4 + r8 + r4 + this.d + r4 + "using.lock");     // Catch: Throwable -> L29
        this.c = r2.getParentFile();     // Catch: Throwable -> L29
        c.a(r2.getAbsolutePath());     // Catch: Throwable -> L29
        File r10 = this.c;     // Catch: Throwable -> L29
        r1.a();     // Catch: Throwable -> L32
        monitor-exit(this);
        return r10;
    L12:
        if (this.d.longValue() != (-1)) goto L15;
        monitor-exit(this);
        return null;
    }

    public final synchronized com.bykv.vk.openvk.preload.geckox.f.a.a a(String r4) throws Exception {
        monitor-enter(this);
    L28:
        th = move-exception;
        throw th;
    L4:
        if (this.f == null) goto L8;
        com.bykv.vk.openvk.preload.geckox.f.a.a r5 = this.f;     // Catch: Throwable -> L28
        monitor-exit(this);
        return r5;
    L8:
        File r0 = c(r4);     // Catch: Throwable -> L28
        if (r0 == null) goto L27;
        File r6 = new File(r0, "res.macv");     // Catch: Throwable -> L28
        File r1 = new File(r0, "res");     // Catch: Throwable -> L28
        if (r1.exists() == false) goto L17;
        if (r1.isDirectory() == false) goto L17;
        com.bykv.vk.openvk.preload.geckox.f.a.a r7 = new com.bykv.vk.openvk.preload.geckox.f.a.c(r0);     // Catch: Throwable -> L28
    L15:
        this.f = r7;     // Catch: Throwable -> L28
        com.bykv.vk.openvk.preload.geckox.f.a.a r8 = this.f;     // Catch: Throwable -> L28
        monitor-exit(this);
        return r8;
    L17:
        if (r6.exists() == false) goto L25;
        if (r6.isFile() == false) goto L25;
        r7 = new com.bykv.vk.openvk.preload.geckox.f.a.b(r0);     // Catch: Throwable -> L28
    L25:
        throw new RuntimeException("can not find res, dir:" + r0.getAbsolutePath());     // Catch: Throwable -> L28
    L27:
        throw new FileNotFoundException("channel no exist，channel:".concat(String.valueOf(r4)));     // Catch: Throwable -> L28
    }

    public final int b(String r3) {
        File r0 = new File(c(r3), "res");     // Catch: Exception -> L10
        if (r0.exists() == true) goto L5;
        return 0;
    L5:
        if (r0.isDirectory() == false) goto L17;
        int r4 = r0.listFiles().length;     // Catch: Exception -> L10
        if (r4 > 0) goto L9;
        return 0;
    L9:
        return r4 - 1;
    L17:
        return 0;
    L10:
        e = move-exception;
        e.printStackTrace();
        return 0;
    }
}
