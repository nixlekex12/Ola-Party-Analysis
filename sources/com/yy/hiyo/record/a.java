package com.yy.hiyo.record;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yy.base.taskexecutor.u;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes9.dex */
class a {
    private static final Map<String, a> e = null;
    private static final Runnable f = null;
    private com.yy.base.diskcache.a a;
    private final Object b;
    private String c;
    private long d;

    /* JADX INFO: renamed from: com.yy.hiyo.record.a$a, reason: collision with other inner class name */
    class RunnableC2254a implements Runnable {
        RunnableC2254a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.a();
        }
    }

    static {
        e = new ConcurrentHashMap();
        f = new RunnableC2254a();
    }

    private a(String r3) {
        this.b = new Object();
        this.d = 0;
        this.c = r3;
    }

    static /* synthetic */ void a() {
        b();
    }

    private static synchronized void b() {
        monitor-enter(a.class);
        ArrayList r1 = new ArrayList();     // Catch: Throwable -> L20
        long r2 = System.currentTimeMillis();     // Catch: Throwable -> L20
        Iterator<a> r4 = e.values().iterator();     // Catch: Throwable -> L20
    L6:
        if (r4.hasNext() == false) goto L15;
        a r5 = r4.next();     // Catch: Throwable -> L20
        if ((r2 - r5.d) <= 300000) goto L6;
        r5.e().close();     // Catch: Exception -> L12 Throwable -> L20
    L14:
        r1.add(r5);     // Catch: Throwable -> L20
        goto L6
    L12:
        e = move-exception;
        com.yy.base.logger.m.e("AudioDiskLruCache", e);     // Catch: Throwable -> L20
        goto L14
    L15:
        Map<String, a> r3 = e;     // Catch: Throwable -> L20
        r3.values().removeAll(r1);     // Catch: Throwable -> L20
        if (r3.isEmpty() == true) goto L18;
        Runnable r6 = f;     // Catch: Throwable -> L20
        u.Z(r6);     // Catch: Throwable -> L20
        u.r(r6, 300000);     // Catch: Throwable -> L20
    L18:
        monitor-exit(a.class);
        return;
    L20:
        th = move-exception;
        throw th;
    }

    private File c(com.yy.base.diskcache.a r3, String r4) {
        com.yy.base.diskcache.a.e r5 = r3.v(i.b(r4));     // Catch: IOException -> L7
        if (r5 == null) goto L12;
        return r5.a(0);
    L12:
        return null;
    L7:
        com.yy.base.logger.m.d("AudioDiskLruCache", "getCache key: %s", new Object[]{r4});
        return null;
    }

    private com.yy.base.diskcache.a e() throws IOException {
        if (this.a != null) goto L15;
        Object r0 = this.b;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (this.a != null) goto L9;
        this.a = com.yy.base.diskcache.a.B(new File(this.c), 1, 1, 52428800);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return this.a;
    }

    public static synchronized a f(@NonNull String r5) {
        monitor-enter(a.class);
        String r6 = com.yy.appbase.record.a.c(r5);     // Catch: Throwable -> L10
        Map<String, a> r1 = e;     // Catch: Throwable -> L10
        a r2 = r1.get(r6);     // Catch: Throwable -> L10
        if (r2 != null) goto L7;
        r2 = new a(r6);     // Catch: Throwable -> L10
        r1.put(r6, r2);     // Catch: Throwable -> L10
    L7:
        r2.d = System.currentTimeMillis();     // Catch: Throwable -> L10
        b();     // Catch: Throwable -> L10
        monitor-exit(a.class);
        return r2;
    L10:
        th = move-exception;
        throw th;
    }

    private void g(com.yy.base.diskcache.a r5, String r6, File r7) {
        com.yy.base.diskcache.a.c r8 = r5.s(i.b(r6));     // Catch: IOException -> L30
        if (r8 == null) goto L41;
        OutputStream r0 = null;
        OutputStream r1 = r8.g(0);     // Catch: Throwable -> L22
        FileInputStream r2 = new FileInputStream(r7);     // Catch: Throwable -> L19
        byte[] r9 = new byte[2014];     // Catch: Throwable -> L17
    L9:
        int r3 = r2.read(r9);     // Catch: Throwable -> L17
        if (r3 == (-1)) goto L12;
        r1.write(r9, 0, r3);     // Catch: Throwable -> L17
        goto L9
    L12:
        r8.f();     // Catch: Throwable -> L17
        r8.e();     // Catch: IOException -> L30
        if (r1 == null) goto L16;
        r1.close();     // Catch: IOException -> L30
    L16:
        r2.close();     // Catch: IOException -> L30
        return;
    L17:
        th = th;
    L21:
        r0 = r1;
    L24:
        r8.e();     // Catch: IOException -> L30
        if (r0 == null) goto L27;
        r0.close();     // Catch: IOException -> L30
    L27:
        if (r2 == null) goto L29;
        r2.close();     // Catch: IOException -> L30
    L29:
        throw th;     // Catch: IOException -> L30
    L19:
        th = th;
        r2 = null;
    L22:
        th = th;
        r2 = null;
        goto L24
    L41:
        return;
    L30:
        e = move-exception;
        com.yy.base.logger.m.e("AudioDiskLruCache", e);
    }

    public File d(String r7) {
        com.yy.base.logger.m.l("AudioDiskLruCache", "getAudio key: %s", new Object[]{r7});
        if (TextUtils.isEmpty(r7) == false) goto L9;
        return null;
    L9:
        return c(e(), r7);
    L7:
        com.yy.base.logger.m.d("AudioDiskLruCache", "getAudio key: %s", new Object[]{r7});
        return null;
    }

    public void h(String r4, File r5) {
        com.yy.base.logger.m.l("AudioDiskLruCache", "putAudio key: %s, file: %s", new Object[]{r4, r5});
        g(e(), r4, r5);     // Catch: IOException -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.e("AudioDiskLruCache", e);
    }
}
