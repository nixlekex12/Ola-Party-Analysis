package com.bumptech.glide.disklrucache;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.StrictMode;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.yy.base.taskexecutor.hook.f;
import com.yy.base.taskexecutor.hook.g;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Closeable {
    private final File a;
    private final File b;
    private final File c;
    private final File d;
    private final int f;
    private long g;
    private final int h;
    private long i;
    private Writer j;
    private final LinkedHashMap<String, d> k;
    private int l;
    private long m;
    final ThreadPoolExecutor n;
    private final Callable<Void> o;

    class a implements Callable<Void> {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        public Void a() throws Exception {
            b r0 = this.a;
            monitor-enter(r0);
        L13:
            th = move-exception;
            throw th;
        L5:
            if (b.a(this.a) != null) goto L8;
            monitor-exit(r0);     // Catch: Throwable -> L13
            return null;
        L8:
            b.c(this.a);     // Catch: Throwable -> L13
            if (b.g(this.a) == false) goto L11;
            b.h(this.a);     // Catch: Throwable -> L13
            b.i(this.a, 0);     // Catch: Throwable -> L13
        L11:
            monitor-exit(r0);     // Catch: Throwable -> L13
            return null;
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Void call() throws Exception {
            return a();
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.disklrucache.b$b, reason: collision with other inner class name */
    private static final class ThreadFactoryC0154b implements ThreadFactory {
        private ThreadFactoryC0154b() {
        }

        /* synthetic */ ThreadFactoryC0154b(a r1) {
            this();
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable r5) {
            monitor-enter(this);
            f r0 = new f(r5, "glide-disk-lru-cache-thread", "\u200bcom.bumptech.glide.disklrucache.DiskLruCache$DiskLruCacheThreadFactory", "com.bumptech.glide.disklrucache.DiskLruCache$DiskLruCacheThreadFactory#newThread");     // Catch: Throwable -> L6
            r0.setPriority(1);     // Catch: Throwable -> L6
            monitor-exit(this);
            return r0;
        L6:
            th = move-exception;
            throw th;
        }
    }

    public final class c {
        private final d a;
        private final boolean[] b;
        private boolean c;
        final /* synthetic */ b d;

        private c(b r1, d r2) {
            this.d = r1;
            this.a = r2;
            if (d.e(r2) == false) goto L5;
            boolean[] r3 = null;
        L6:
            this.b = r3;
            return;
        L5:
            r3 = new boolean[b.b(r1)];
            goto L6
        }

        /* synthetic */ c(b r1, d r2, a r3) {
            this(r1, r2);
        }

        static /* synthetic */ d c(c r0) {
            return r0.a;
        }

        static /* synthetic */ boolean[] d(c r0) {
            return r0.b;
        }

        public void a() throws IOException {
            b.e(this.d, this, false);
        }

        public void b() {
            if (this.c == true) goto L9;
            a();     // Catch: IOException -> L6
            return;
        L10:
            return;
        }

        public void e() throws IOException {
            b.e(this.d, this, true);
            this.c = true;
        }

        public File f(int r4) throws IOException {
            b r0 = this.d;
            monitor-enter(r0);
        L14:
            th = move-exception;
            throw th;
        L5:
            if (d.g(this.a) != this) goto L13;
            if (d.e(this.a) == true) goto L9;
            this.b[r4] = true;     // Catch: Throwable -> L14
        L9:
            File r5 = this.a.k(r4);     // Catch: Throwable -> L14
            b.d(this.d).mkdirs();     // Catch: Throwable -> L14
            monitor-exit(r0);     // Catch: Throwable -> L14
            return r5;
        L13:
            throw new IllegalStateException();     // Catch: Throwable -> L14
        }
    }

    private final class d {
        private final String a;
        private final long[] b;
        File[] c;
        File[] d;
        private boolean e;
        private c f;
        private long g;
        final /* synthetic */ b h;

        private d(b r7, String r8) {
            this.h = r7;
            this.a = r8;
            this.b = new long[b.b(r7)];
            this.c = new File[b.b(r7)];
            this.d = new File[b.b(r7)];
            StringBuilder r0 = new StringBuilder(r8);
            r0.append('.');
            int r9 = r0.length();
            int r1 = 0;
        L4:
            if (r1 >= b.b(r7)) goto L6;
            r0.append(r1);
            this.c[r1] = new File(b.d(r7), r0.toString());
            r0.append(".tmp");
            this.d[r1] = new File(b.d(r7), r0.toString());
            r0.setLength(r9);
            r1 = r1 + 1;
            goto L4
        }

        /* synthetic */ d(b r1, String r2, a r3) {
            this(r1, r2);
        }

        static /* synthetic */ long[] a(d r0) {
            return r0.b;
        }

        static /* synthetic */ String b(d r0) {
            return r0.a;
        }

        static /* synthetic */ long c(d r2) {
            return r2.g;
        }

        static /* synthetic */ long d(d r0, long r1) {
            r0.g = r1;
            return r1;
        }

        static /* synthetic */ boolean e(d r0) {
            return r0.e;
        }

        static /* synthetic */ boolean f(d r0, boolean r1) {
            r0.e = r1;
            return r1;
        }

        static /* synthetic */ c g(d r0) {
            return r0.f;
        }

        static /* synthetic */ c h(d r0, c r1) {
            r0.f = r1;
            return r1;
        }

        static /* synthetic */ void i(d r0, String[] r1) throws IOException {
            r0.n(r1);
        }

        private IOException m(String[] r4) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(r4));
        }

        private void n(String[] r5) throws IOException {
            if (r5.length != b.b(this.h)) goto L13;
            int r0 = 0;
        L14:
            if (r0 >= r5.length) goto L9;
            this.b[r0] = Long.parseLong(r5[r0]);     // Catch: NumberFormatException -> L10
            r0 = r0 + 1;
            goto L14
        L9:
            return;
        L11:
            throw m(r5);
        L13:
            throw m(r5);
        }

        public File j(int r2) {
            return this.c[r2];
        }

        public File k(int r2) {
            return this.d[r2];
        }

        public String l() throws IOException {
            StringBuilder r0 = new StringBuilder();
            long[] r1 = this.b;
            int r2 = r1.length;
            int r3 = 0;
        L3:
            if (r3 >= r2) goto L6;
            long r4 = r1[r3];
            r0.append(' ');
            r0.append(r4);
            r3 = r3 + 1;
            goto L3
        L6:
            return r0.toString();
        }
    }

    public final class e {
        private final String a;
        private final long b;
        private final long[] c;
        private final File[] d;
        final /* synthetic */ b e;

        private e(b r1, String r2, long r3, File[] r5, long[] r6) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.d = r5;
            this.c = r6;
        }

        /* synthetic */ e(b r1, String r2, long r3, File[] r5, long[] r6, a r7) {
            this(r1, r2, r3, r5, r6);
        }

        public File a(int r2) {
            return this.d[r2];
        }
    }

    private b(File r15, int r16, int r17, long r18) {
        this.k = new LinkedHashMap(0, 0.75f, true);
        this.m = 0;
        this.n = new g(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC0154b(null), "\u200bcom.bumptech.glide.disklrucache.DiskLruCache", "com.bumptech.glide.disklrucache.DiskLruCache#<init>");
        this.o = new a(this);
        this.a = r15;
        this.f = r16;
        this.b = new File(r15, "journal");
        this.c = new File(r15, "journal.tmp");
        this.d = new File(r15, "journal.bkp");
        this.h = r17;
        this.g = r18;
    }

    private boolean B() {
        int r0 = this.l;
        if (r0 >= 2000) goto L5;
    L7:
        return false;
    L5:
        if (r0 < this.k.size()) goto L7;
        return true;
    }

    public static b C(File r9, int r10, int r11, long r12) throws IOException {
        if (r12 <= 0) goto L22;
        if (r11 <= 0) goto L20;
        File r0 = new File(r9, "journal.bkp");
        if (r0.exists() == false) goto L11;
        File r1 = new File(r9, "journal");
        if (r1.exists() == false) goto L10;
        r0.delete();
        goto L11
    L10:
        W(r0, r1, false);
    L11:
        b r2 = new b(r9, r10, r11, r12);
        if (r2.b.exists() == true) goto L23;
    L17:
        r9.mkdirs();
        b r3 = new b(r9, r10, r11, r12);
        r3.R();
        return r3;
    L23:
        r2.O();     // Catch: IOException -> L15
        r2.K();     // Catch: IOException -> L15
        return r2;
    L15:
        e = move-exception;
        System.out.println("DiskLruCache " + r9 + " is corrupt: " + e.getMessage() + ", removing");
        r2.n();
        goto L17
    L20:
        throw new IllegalArgumentException("valueCount <= 0");
    L22:
        throw new IllegalArgumentException("maxSize <= 0");
    }

    private void K() throws IOException {
        p(this.c);
        Iterator<d> r0 = this.k.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L15;
        d r1 = r0.next();
        int r3 = 0;
        if (d.g(r1) == null) goto L8;
        d.h(r1, null);
    L12:
        if (r3 >= this.h) goto L14;
        p(r1.j(r3));
        p(r1.k(r3));
        r3 = r3 + 1;
        goto L12
    L14:
        r0.remove();
    L8:
        if (r3 >= this.h) goto L4;
        this.i += d.a(r1)[r3];
        r3 = r3 + 1;
        goto L8
    }

    private void O() throws IOException {
        com.bumptech.glide.disklrucache.c r1 = new com.bumptech.glide.disklrucache.c(new FileInputStream(this.b), com.bumptech.glide.disklrucache.d.a);
        String r2 = r1.d();     // Catch: Throwable -> L24
        String r3 = r1.d();     // Catch: Throwable -> L24
        String r4 = r1.d();     // Catch: Throwable -> L24
        String r5 = r1.d();     // Catch: Throwable -> L24
        String r6 = r1.d();     // Catch: Throwable -> L24
        if ("libcore.io.DiskLruCache".equals(r2) == false) goto L23;
        if ("1".equals(r3) == false) goto L23;
        if (Integer.toString(this.f).equals(r4) == false) goto L23;
        if (Integer.toString(this.h).equals(r5) == false) goto L23;
        if ("".equals(r6) == false) goto L23;
        int r0 = 0;
    L27:
        Q(r1.d());     // Catch: EOFException -> L16 Throwable -> L24
        r0 = r0 + 1;
        goto L27
    L16:
        this.l = r0 - this.k.size();     // Catch: Throwable -> L24
        if (r1.c() == false) goto L19;
        R();     // Catch: Throwable -> L24
    L20:
        com.bumptech.glide.disklrucache.d.a(r1);
        return;
    L19:
        this.j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), com.bumptech.glide.disklrucache.d.a));     // Catch: Throwable -> L24
    L23:
        throw new IOException("unexpected journal header: [" + r2 + ", " + r3 + ", " + r5 + ", " + r6 + "]");     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        com.bumptech.glide.disklrucache.d.a(r1);
        throw th;
    }

    private void Q(String r9) throws IOException {
        int r1 = r9.indexOf(32);
        if (r1 == (-1)) goto L36;
        int r4 = r1 + 1;
        int r0 = r9.indexOf(32, r4);
        if (r0 != (-1)) goto L12;
        String r5 = r9.substring(r4);
        if (r1 == 6) goto L9;
    L13:
        d r6 = this.k.get(r5);
        a r7 = null;
        if (r6 != null) goto L17;
        r6 = new d(this, r5, r7);
        this.k.put(r5, r6);
    L17:
        if (r0 == (-1)) goto L22;
        if (r1 != 5) goto L22;
        if (r9.startsWith("CLEAN") == false) goto L22;
        String[] r10 = r9.substring(r0 + 1).split(" ");
        d.f(r6, true);
        d.h(r6, null);
        d.i(r6, r10);
        return;
    L22:
        if (r0 != (-1)) goto L27;
        if (r1 != 5) goto L27;
        if (r9.startsWith("DIRTY") == false) goto L27;
        d.h(r6, new c(this, r6, r7));
        return;
    L27:
        if (r0 != (-1)) goto L34;
        if (r1 != 4) goto L34;
        if (r9.startsWith("READ") == false) goto L34;
        return;
    L34:
        throw new IOException("unexpected journal line: " + r9);
    L9:
        if (r9.startsWith("REMOVE") == false) goto L13;
        this.k.remove(r5);
        return;
    L12:
        r5 = r9.substring(r4, r0);
        goto L13
    L36:
        throw new IOException("unexpected journal line: " + r9);
    }

    private synchronized void R() throws IOException {
        monitor-enter(this);
        Writer r0 = this.j;     // Catch: Throwable -> L25
        if (r0 == null) goto L6;
        k(r0);     // Catch: Throwable -> L25
    L6:
        BufferedWriter r1 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.c), com.bumptech.glide.disklrucache.d.a));     // Catch: Throwable -> L25
        r1.write("libcore.io.DiskLruCache");     // Catch: Throwable -> L22
        r1.write("\n");     // Catch: Throwable -> L22
        r1.write("1");     // Catch: Throwable -> L22
        r1.write("\n");     // Catch: Throwable -> L22
        r1.write(Integer.toString(this.f));     // Catch: Throwable -> L22
        r1.write("\n");     // Catch: Throwable -> L22
        r1.write(Integer.toString(this.h));     // Catch: Throwable -> L22
        r1.write("\n");     // Catch: Throwable -> L22
        r1.write("\n");     // Catch: Throwable -> L22
        Iterator<d> r2 = this.k.values().iterator();     // Catch: Throwable -> L22
    L8:
        if (r2.hasNext() == false) goto L16;
        d r3 = r2.next();     // Catch: Throwable -> L22
        if (d.g(r3) == null) goto L14;
        String r4 = "DIRTY " + d.b(r3) + '\n';     // Catch: Throwable -> L22
    L13:
        r1.write(r4);     // Catch: Throwable -> L22
        goto L8
    L14:
        r4 = "CLEAN " + d.b(r3) + r3.l() + '\n';     // Catch: Throwable -> L22
        goto L13
    L16:
        k(r1);     // Catch: Throwable -> L25
        if (this.b.exists() == false) goto L19;
        W(this.b, this.d, true);     // Catch: Throwable -> L25
    L19:
        W(this.c, this.b, false);     // Catch: Throwable -> L25
        this.d.delete();     // Catch: Throwable -> L25
        this.j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), com.bumptech.glide.disklrucache.d.a));     // Catch: Throwable -> L25
        monitor-exit(this);
        return;
    L22:
        th = move-exception;
        k(r1);     // Catch: Throwable -> L25
        throw th;     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;
    }

    private static void W(File r0, File r1, boolean r2) throws IOException {
        if (r2 == false) goto L5;
        p(r1);
    L5:
        if (r0.renameTo(r1) == false) goto L8;
        return;
    L8:
        throw new IOException();
    }

    static /* synthetic */ Writer a(b r0) {
        return r0.j;
    }

    private void a0() throws IOException {
    L3:
        if (this.i <= this.g) goto L5;
        V(this.k.entrySet().iterator().next().getKey());
        goto L3
    }

    static /* synthetic */ int b(b r0) {
        return r0.h;
    }

    static /* synthetic */ void c(b r0) throws IOException {
        r0.a0();
    }

    static /* synthetic */ File d(b r0) {
        return r0.a;
    }

    static /* synthetic */ void e(b r0, c r1, boolean r2) throws IOException {
        r0.m(r1, r2);
    }

    static /* synthetic */ boolean g(b r0) {
        return r0.B();
    }

    static /* synthetic */ void h(b r0) throws IOException {
        r0.R();
    }

    static /* synthetic */ int i(b r0, int r1) {
        r0.l = r1;
        return r1;
    }

    private void j() {
        if (this.j == null) goto L6;
        return;
    L6:
        throw new IllegalStateException("cache is closed");
    }

    @TargetApi(AvailableCode.ERROR_NO_ACTIVITY)
    private static void k(Writer r2) throws IOException {
        if (Build.VERSION.SDK_INT >= 26) goto L6;
        r2.close();
        return;
    L6:
        StrictMode.ThreadPolicy r0 = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(com.bumptech.glide.disklrucache.a.a(new StrictMode.ThreadPolicy.Builder(r0)).build());
        r2.close();     // Catch: Throwable -> L10
        StrictMode.setThreadPolicy(r0);
        return;
    L10:
        th = move-exception;
        StrictMode.setThreadPolicy(r0);
        throw th;
    }

    private synchronized void m(c r10, boolean r11) throws IOException {
        monitor-enter(this);
        d r0 = c.c(r10);     // Catch: Throwable -> L46
        if (d.g(r0) != r10) goto L45;
        int r1 = 0;
        if (r11 == false) goto L23;
        if (d.e(r0) == true) goto L23;
        int r2 = 0;
    L11:
        if (r2 >= this.h) goto L23;
        if (c.d(r10)[r2] == false) goto L20;
        if (r0.k(r2).exists() == false) goto L16;
        r2 = r2 + 1;
        goto L11
    L16:
        r10.a();     // Catch: Throwable -> L46
        monitor-exit(this);
        return;
    L20:
        r10.a();     // Catch: Throwable -> L46
        throw new IllegalStateException("Newly created entry didn't create value for index " + r2);     // Catch: Throwable -> L46
    L23:
        if (r1 >= this.h) goto L31;
        File r12 = r0.k(r1);     // Catch: Throwable -> L46
        if (r11 == true) goto L27;
        p(r12);     // Catch: Throwable -> L46
    L30:
        r1 = r1 + 1;     // Catch: Throwable -> L46
        goto L23
    L27:
        if (r12.exists() == false) goto L30;
        File r3 = r0.j(r1);     // Catch: Throwable -> L46
        r12.renameTo(r3);     // Catch: Throwable -> L46
        long r4 = d.a(r0)[r1];     // Catch: Throwable -> L46
        long r5 = r3.length();     // Catch: Throwable -> L46
        d.a(r0)[r1] = r5;     // Catch: Throwable -> L46
        this.i = (this.i - r4) + r5;     // Catch: Throwable -> L46
        goto L30
    L31:
        this.l++;     // Catch: Throwable -> L46
        d.h(r0, null);     // Catch: Throwable -> L46
        if ((d.e(r0) | r11) == false) goto L36;
        d.f(r0, true);     // Catch: Throwable -> L46
        this.j.append("CLEAN");     // Catch: Throwable -> L46
        this.j.append(' ');     // Catch: Throwable -> L46
        this.j.append(d.b(r0));     // Catch: Throwable -> L46
        this.j.append(r0.l());     // Catch: Throwable -> L46
        this.j.append('\n');     // Catch: Throwable -> L46
        if (r11 == false) goto L37;
        long r13 = this.m;     // Catch: Throwable -> L46
        this.m = 1 + r13;     // Catch: Throwable -> L46
        d.d(r0, r13);     // Catch: Throwable -> L46
    L37:
        v(this.j);     // Catch: Throwable -> L46
        if (this.i <= this.g) goto L40;
    L41:
        this.n.submit(this.o);     // Catch: Throwable -> L46
    L42:
        monitor-exit(this);
        return;
    L40:
        if (B() == false) goto L42;
    L36:
        this.k.remove(d.b(r0));     // Catch: Throwable -> L46
        this.j.append("REMOVE");     // Catch: Throwable -> L46
        this.j.append(' ');     // Catch: Throwable -> L46
        this.j.append(d.b(r0));     // Catch: Throwable -> L46
        this.j.append('\n');     // Catch: Throwable -> L46
        goto L37
    L45:
        throw new IllegalStateException();     // Catch: Throwable -> L46
    L46:
        th = move-exception;
        throw th;
    }

    private static void p(File r1) throws IOException {
        if (r1.exists() == true) goto L5;
        return;
    L5:
        if (r1.delete() == false) goto L8;
        return;
    L8:
        throw new IOException();
    }

    private synchronized c u(String r6, long r7) throws IOException {
        monitor-enter(this);
        j();     // Catch: Throwable -> L20
        d r0 = this.k.get(r6);     // Catch: Throwable -> L20
        a r3 = null;
        if (r7 == (-1)) goto L11;
        if (r0 != null) goto L8;
    L9:
        monitor-exit(this);
        return null;
    L8:
        if (d.c(r0) != r7) goto L9;
    L11:
        if (r0 != null) goto L14;
        r0 = new d(this, r6, r3);     // Catch: Throwable -> L20
        this.k.put(r6, r0);     // Catch: Throwable -> L20
    L17:
        c r8 = new c(this, r0, r3);     // Catch: Throwable -> L20
        d.h(r0, r8);     // Catch: Throwable -> L20
        this.j.append("DIRTY");     // Catch: Throwable -> L20
        this.j.append(' ');     // Catch: Throwable -> L20
        this.j.append(r6);     // Catch: Throwable -> L20
        this.j.append('\n');     // Catch: Throwable -> L20
        v(this.j);     // Catch: Throwable -> L20
        monitor-exit(this);
        return r8;
    L14:
        if (d.g(r0) == null) goto L17;
        monitor-exit(this);
        return null;
    L20:
        th = move-exception;
        throw th;
    }

    @TargetApi(AvailableCode.ERROR_NO_ACTIVITY)
    private static void v(Writer r2) throws IOException {
        if (Build.VERSION.SDK_INT >= 26) goto L6;
        r2.flush();
        return;
    L6:
        StrictMode.ThreadPolicy r0 = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(com.bumptech.glide.disklrucache.a.a(new StrictMode.ThreadPolicy.Builder(r0)).build());
        r2.flush();     // Catch: Throwable -> L10
        StrictMode.setThreadPolicy(r0);
        return;
    L10:
        th = move-exception;
        StrictMode.setThreadPolicy(r0);
        throw th;
    }

    public synchronized boolean V(String r8) throws IOException {
        monitor-enter(this);
        j();     // Catch: Throwable -> L25
        d r0 = this.k.get(r8);     // Catch: Throwable -> L25
        int r1 = 0;
        if (r0 != null) goto L6;
    L23:
        monitor-exit(this);
        return false;
    L6:
        if (d.g(r0) != null) goto L23;
    L9:
        if (r1 >= this.h) goto L18;
        File r2 = r0.j(r1);     // Catch: Throwable -> L25
        if (r2.exists() == false) goto L17;
        if (r2.delete() == true) goto L17;
        throw new IOException("failed to delete " + r2);     // Catch: Throwable -> L25
    L17:
        this.i -= d.a(r0)[r1];     // Catch: Throwable -> L25
        d.a(r0)[r1] = 0;     // Catch: Throwable -> L25
        r1 = r1 + 1;     // Catch: Throwable -> L25
        goto L9
    L18:
        this.l++;     // Catch: Throwable -> L25
        this.j.append("REMOVE");     // Catch: Throwable -> L25
        this.j.append(' ');     // Catch: Throwable -> L25
        this.j.append(r8);     // Catch: Throwable -> L25
        this.j.append('\n');     // Catch: Throwable -> L25
        this.k.remove(r8);     // Catch: Throwable -> L25
        if (B() == false) goto L21;
        this.n.submit(this.o);     // Catch: Throwable -> L25
    L21:
        monitor-exit(this);
        return true;
    L25:
        th = move-exception;
        throw th;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (this.j != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        Iterator r0 = new ArrayList(this.k.values()).iterator();     // Catch: Throwable -> L16
    L9:
        if (r0.hasNext() == false) goto L13;
        d r1 = (d) r0.next();     // Catch: Throwable -> L16
        if (d.g(r1) == null) goto L9;
        d.g(r1).a();     // Catch: Throwable -> L16
        goto L9
    L13:
        a0();     // Catch: Throwable -> L16
        k(this.j);     // Catch: Throwable -> L16
        this.j = null;     // Catch: Throwable -> L16
        monitor-exit(this);
    }

    public void n() throws IOException {
        close();
        com.bumptech.glide.disklrucache.d.b(this.a);
    }

    public c s(String r3) throws IOException {
        return u(r3, -1);
    }

    public synchronized e w(String r10) throws IOException {
        monitor-enter(this);
        j();     // Catch: Throwable -> L25
        d r0 = this.k.get(r10);     // Catch: Throwable -> L25
        if (r0 != null) goto L9;
        monitor-exit(this);
        return null;
    L9:
        if (d.e(r0) == true) goto L12;
        monitor-exit(this);
        return null;
    L12:
        File[] r2 = r0.c;     // Catch: Throwable -> L25
        int r3 = r2.length;     // Catch: Throwable -> L25
        int r4 = 0;
    L13:
        if (r4 >= r3) goto L19;
        if (r2[r4].exists() == false) goto L16;
        r4 = r4 + 1;
        goto L13
    L16:
        monitor-exit(this);
        return null;
    L19:
        this.l++;     // Catch: Throwable -> L25
        this.j.append("READ");     // Catch: Throwable -> L25
        this.j.append(' ');     // Catch: Throwable -> L25
        this.j.append(r10);     // Catch: Throwable -> L25
        this.j.append('\n');     // Catch: Throwable -> L25
        if (B() == false) goto L22;
        this.n.submit(this.o);     // Catch: Throwable -> L25
    L22:
        e r8 = new e(this, r10, d.c(r0), r0.c, d.a(r0), null);     // Catch: Throwable -> L25
        monitor-exit(this);
        return r8;
    L25:
        th = move-exception;
        throw th;
    }
}
