package com.yy.base.diskcache;

import com.yy.base.taskexecutor.p;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements Closeable {
    static final Pattern p = null;
    private static final OutputStream q = null;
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
    final p n;
    private final Runnable o;

    /* JADX INFO: renamed from: com.yy.base.diskcache.a$a, reason: collision with other inner class name */
    class RunnableC0801a implements Runnable {
        final /* synthetic */ a a;

        RunnableC0801a(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            a r0 = this.a;
            monitor-enter(r0);
        L21:
            th = move-exception;
            throw th;
        L5:
            if (a.b(this.a) != null) goto L27;
            monitor-exit(r0);     // Catch: Throwable -> L21
            return;
        L27:
            a.i(this.a);     // Catch: IOException -> L18 Throwable -> L21
        L10:
            if (a.g(this.a) == true) goto L24;
        L16:
            monitor-exit(r0);     // Catch: Throwable -> L21
            return;
        L24:
            a.h(this.a);     // Catch: IOException -> L13 Throwable -> L21
            a.d(this.a, 0);     // Catch: Throwable -> L21
            goto L16
        L13:
            e = move-exception;
            throw new RuntimeException(e);     // Catch: Throwable -> L21
        L18:
            e = move-exception;
            throw new RuntimeException(e);     // Catch: Throwable -> L21
        }
    }

    class b extends OutputStream {
        b() {
        }

        @Override // java.io.OutputStream
        public void write(int r1) throws IOException {
        }
    }

    public final class c {
        private final d a;
        private final boolean[] b;
        private boolean c;
        private boolean d;
        final /* synthetic */ a e;

        /* JADX INFO: renamed from: com.yy.base.diskcache.a$c$a, reason: collision with other inner class name */
        private class C0802a extends FilterOutputStream {
            final /* synthetic */ c a;

            private C0802a(c r1, OutputStream r2) {
                this.a = r1;
                super(r2);
            }

            /* synthetic */ C0802a(c r1, OutputStream r2, com.yy.base.diskcache.b r3) {
                this(r1, r2);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                ((FilterOutputStream) this).out.close();     // Catch: IOException -> L4
                return;
            L4:
                c.c(this.a, true);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                ((FilterOutputStream) this).out.flush();     // Catch: IOException -> L4
                return;
            L4:
                c.c(this.a, true);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int r2) {
                ((FilterOutputStream) this).out.write(r2);     // Catch: IOException -> L4
                return;
            L4:
                c.c(this.a, true);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] r2, int r3, int r4) {
                ((FilterOutputStream) this).out.write(r2, r3, r4);     // Catch: IOException -> L4
                return;
            L4:
                c.c(this.a, true);
            }
        }

        private c(a r1, d r2) {
            this.e = r1;
            this.a = r2;
            if (d.d(r2) == false) goto L5;
            boolean[] r3 = null;
        L6:
            this.b = r3;
            return;
        L5:
            r3 = new boolean[a.c(r1)];
            goto L6
        }

        /* synthetic */ c(a r1, d r2, com.yy.base.diskcache.c r3) {
            this(r1, r2);
        }

        static /* bridge */ /* synthetic */ d a(c r0) {
            return r0.a;
        }

        static /* bridge */ /* synthetic */ boolean[] b(c r0) {
            return r0.b;
        }

        static /* bridge */ /* synthetic */ void c(c r0, boolean r1) {
            r0.c = r1;
        }

        public void d() throws IOException {
            a.e(this.e, this, false);
        }

        public void e() {
            if (this.d == true) goto L11;
            d();     // Catch: IOException -> L6
            return;
        L6:
            e = move-exception;
            e.printStackTrace();
            return;
        }

        public void f() throws IOException {
            if (this.c == false) goto L5;
            a.e(this.e, this, false);
            this.e.R(d.b(this.a));
        L6:
            this.d = true;
            return;
        L5:
            a.e(this.e, this, true);
            goto L6
        }

        public OutputStream g(int r4) throws IOException {
            if (r4 < 0) goto L29;
            if (r4 >= a.c(this.e)) goto L29;
            a r0 = this.e;
            monitor-enter(r0);
        L25:
            th = move-exception;
            throw th;
        L8:
            if (d.a(this.a) != this) goto L24;
            if (d.d(this.a) == true) goto L12;
            this.b[r4] = true;     // Catch: Throwable -> L25
        L12:
            File r5 = this.a.k(r4);     // Catch: Throwable -> L25
            FileOutputStream r1 = new FileOutputStream(r5);     // Catch: FileNotFoundException -> L15 Throwable -> L25
        L17:
            C0802a r6 = new C0802a(this, r1, null);     // Catch: Throwable -> L25
            monitor-exit(r0);     // Catch: Throwable -> L25
            return r6;
        L15:
            a.a(this.e).mkdirs();     // Catch: Throwable -> L25
            r1 = new FileOutputStream(r5);     // Catch: FileNotFoundException -> L20 Throwable -> L25
        L22:
            return a.j();
        L24:
            throw new IllegalStateException();     // Catch: Throwable -> L25
        L29:
            throw new IllegalArgumentException("Expected index " + r4 + " to be greater than 0 and less than the maximum value count of " + a.c(this.e));
        }
    }

    private final class d {
        private final String a;
        private final long[] b;
        private boolean c;
        private c d;
        private long e;
        final /* synthetic */ a f;

        private d(a r1, String r2) {
            this.f = r1;
            this.a = r2;
            this.b = new long[a.c(r1)];
        }

        /* synthetic */ d(a r1, String r2, com.yy.base.diskcache.d r3) {
            this(r1, r2);
        }

        static /* bridge */ /* synthetic */ c a(d r0) {
            return r0.d;
        }

        static /* bridge */ /* synthetic */ String b(d r0) {
            return r0.a;
        }

        static /* bridge */ /* synthetic */ long[] c(d r0) {
            return r0.b;
        }

        static /* bridge */ /* synthetic */ boolean d(d r0) {
            return r0.c;
        }

        static /* bridge */ /* synthetic */ long e(d r2) {
            return r2.e;
        }

        static /* bridge */ /* synthetic */ void f(d r0, c r1) {
            r0.d = r1;
        }

        static /* bridge */ /* synthetic */ void g(d r0, boolean r1) {
            r0.c = r1;
        }

        static /* bridge */ /* synthetic */ void h(d r0, long r1) {
            r0.e = r1;
        }

        static /* bridge */ /* synthetic */ void i(d r0, String[] r1) {
            r0.n(r1);
        }

        private IOException m(String[] r4) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(r4));
        }

        private void n(String[] r5) throws IOException {
            if (r5.length != a.c(this.f)) goto L13;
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

        public File j(int r5) {
            return new File(a.a(this.f), this.a + "." + r5);
        }

        public File k(int r5) {
            return new File(a.a(this.f), this.a + "." + r5 + ".tmp");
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
        final /* synthetic */ a e;

        private e(a r1, String r2, long r3, File[] r5, long[] r6) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.d = r5;
            this.c = r6;
        }

        /* synthetic */ e(a r1, String r2, long r3, File[] r5, long[] r6, com.yy.base.diskcache.e r7) {
            this(r1, r2, r3, r5, r6);
        }

        public File a(int r2) {
            return this.d[r2];
        }
    }

    static {
        p = Pattern.compile("[a-z0-9_-]{1,120}");
        q = new b();
    }

    private a(File r5, int r6, int r7, long r8) {
        this.k = new LinkedHashMap(0, 0.75f, true);
        this.m = 0;
        this.n = new p(8, "DiskLruCache");
        this.o = new RunnableC0801a(this);
        this.a = r5;
        this.f = r6;
        this.b = new File(r5, "journal");
        this.c = new File(r5, "journal.tmp");
        this.d = new File(r5, "journal.bkp");
        this.h = r7;
        this.g = r8;
    }

    public static a B(File r9, int r10, int r11, long r12) throws IOException {
        if (r12 <= 0) goto L22;
        if (r11 <= 0) goto L20;
        File r0 = new File(r9, "journal.bkp");
        if (r0.exists() == false) goto L11;
        File r1 = new File(r9, "journal");
        if (r1.exists() == false) goto L10;
        r0.delete();
        goto L11
    L10:
        V(r0, r1, false);
    L11:
        a r2 = new a(r9, r10, r11, r12);
        if (r2.b.exists() == true) goto L23;
    L17:
        r9.mkdirs();
        a r3 = new a(r9, r10, r11, r12);
        r3.Q();
        return r3;
    L23:
        r2.K();     // Catch: IOException -> L15
        r2.C();     // Catch: IOException -> L15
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

    private void C() throws IOException {
        p(this.c);
        Iterator<d> r0 = this.k.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L15;
        d r1 = r0.next();
        int r3 = 0;
        if (d.a(r1) == null) goto L8;
        d.f(r1, null);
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
        this.i += d.c(r1)[r3];
        r3 = r3 + 1;
        goto L8
    }

    private void K() throws IOException {
        f r1 = new f(new FileInputStream(this.b), g.a);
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
        O(r1.d());     // Catch: EOFException -> L16 Throwable -> L24
        r0 = r0 + 1;
        goto L27
    L16:
        this.l = r0 - this.k.size();     // Catch: Throwable -> L24
        if (r1.c() == false) goto L19;
        Q();     // Catch: Throwable -> L24
    L20:
        g.a(r1);
        return;
    L19:
        this.j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), g.a));     // Catch: Throwable -> L24
    L23:
        throw new IOException("unexpected journal header: [" + r2 + ", " + r3 + ", " + r5 + ", " + r6 + "]");     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        g.a(r1);
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void O(String r9) throws IOException {
        int r1 = r9.indexOf(32);
        if (r1 == (-1)) goto L36;
        int r4 = r1 + 1;
        int r0 = r9.indexOf(32, r4);
        if (r0 != (-1)) goto L12;
        String r5 = r9.substring(r4);
        if (r1 == 6) goto L9;
    L13:
        d r6 = this.k.get(r5);
        com.yy.base.diskcache.d r7 = null;
        Object[] r8 = 0;
        if (r6 != null) goto L17;
        r6 = new d(this, r5, r7);
        this.k.put(r5, r6);
    L17:
        if (r0 == (-1)) goto L22;
        if (r1 != 5) goto L22;
        if (r9.startsWith("CLEAN") == false) goto L22;
        String[] r10 = r9.substring(r0 + 1).split(" ");
        d.g(r6, true);
        d.f(r6, null);
        d.i(r6, r10);
        return;
    L22:
        if (r0 != (-1)) goto L27;
        if (r1 != 5) goto L27;
        if (r9.startsWith("DIRTY") == false) goto L27;
        d.f(r6, new c(this, r6, r8 == true ? 1 : 0));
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

    private synchronized void Q() throws IOException {
        monitor-enter(this);
        Writer r0 = this.j;     // Catch: Throwable -> L25
        if (r0 == null) goto L6;
        r0.close();     // Catch: Throwable -> L25
    L6:
        BufferedWriter r1 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.c), g.a));     // Catch: Throwable -> L25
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
        if (d.a(r3) == null) goto L14;
        String r4 = "DIRTY " + d.b(r3) + '\n';     // Catch: Throwable -> L22
    L13:
        r1.write(r4);     // Catch: Throwable -> L22
        goto L8
    L14:
        r4 = "CLEAN " + d.b(r3) + r3.l() + '\n';     // Catch: Throwable -> L22
        goto L13
    L16:
        r1.close();     // Catch: Throwable -> L25
        if (this.b.exists() == false) goto L19;
        V(this.b, this.d, true);     // Catch: Throwable -> L25
    L19:
        V(this.c, this.b, false);     // Catch: Throwable -> L25
        this.d.delete();     // Catch: Throwable -> L25
        this.j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), g.a));     // Catch: Throwable -> L25
        monitor-exit(this);
        return;
    L22:
        th = move-exception;
        r1.close();     // Catch: Throwable -> L25
        throw th;     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;
    }

    private static void V(File r0, File r1, boolean r2) throws IOException {
        if (r2 == false) goto L5;
        p(r1);
    L5:
        if (r0.renameTo(r1) == false) goto L8;
        return;
    L8:
        throw new IOException();
    }

    private void W() throws IOException {
    L3:
        if (this.i <= this.g) goto L5;
        R(this.k.entrySet().iterator().next().getKey());
        goto L3
    }

    static /* bridge */ /* synthetic */ File a(a r0) {
        return r0.a;
    }

    private void a0(String r4) {
        if (p.matcher(r4).matches() == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + r4 + "\"");
    }

    static /* bridge */ /* synthetic */ Writer b(a r0) {
        return r0.j;
    }

    static /* bridge */ /* synthetic */ int c(a r0) {
        return r0.h;
    }

    static /* bridge */ /* synthetic */ void d(a r0, int r1) {
        r0.l = r1;
    }

    static /* bridge */ /* synthetic */ void e(a r0, c r1, boolean r2) {
        r0.m(r1, r2);
    }

    static /* bridge */ /* synthetic */ boolean g(a r0) {
        return r0.w();
    }

    static /* bridge */ /* synthetic */ void h(a r0) {
        r0.Q();
    }

    static /* bridge */ /* synthetic */ void i(a r0) {
        r0.W();
    }

    static /* bridge */ /* synthetic */ OutputStream j() {
        return q;
    }

    private void k() {
        if (this.j == null) goto L6;
        return;
    L6:
        throw new IllegalStateException("cache is closed");
    }

    private synchronized void m(c r10, boolean r11) throws IOException {
        monitor-enter(this);
        d r0 = c.a(r10);     // Catch: Throwable -> L46
        if (d.a(r0) != r10) goto L45;
        int r1 = 0;
        if (r11 == false) goto L23;
        if (d.d(r0) == true) goto L23;
        int r2 = 0;
    L11:
        if (r2 >= this.h) goto L23;
        if (c.b(r10)[r2] == false) goto L20;
        if (r0.k(r2).exists() == false) goto L16;
        r2 = r2 + 1;
        goto L11
    L16:
        r10.d();     // Catch: Throwable -> L46
        monitor-exit(this);
        return;
    L20:
        r10.d();     // Catch: Throwable -> L46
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
        long r4 = d.c(r0)[r1];     // Catch: Throwable -> L46
        long r5 = r3.length();     // Catch: Throwable -> L46
        d.c(r0)[r1] = r5;     // Catch: Throwable -> L46
        this.i = (this.i - r4) + r5;     // Catch: Throwable -> L46
        goto L30
    L31:
        this.l++;     // Catch: Throwable -> L46
        d.f(r0, null);     // Catch: Throwable -> L46
        if ((d.d(r0) | r11) == false) goto L36;
        d.g(r0, true);     // Catch: Throwable -> L46
        this.j.write("CLEAN " + d.b(r0) + r0.l() + '\n');     // Catch: Throwable -> L46
        if (r11 == false) goto L37;
        long r13 = this.m;     // Catch: Throwable -> L46
        this.m = 1 + r13;     // Catch: Throwable -> L46
        d.h(r0, r13);     // Catch: Throwable -> L46
    L37:
        this.j.flush();     // Catch: Throwable -> L46
        if (this.i <= this.g) goto L40;
    L41:
        this.n.execute(this.o);     // Catch: Throwable -> L46
    L42:
        monitor-exit(this);
        return;
    L40:
        if (w() == false) goto L42;
    L36:
        this.k.remove(d.b(r0));     // Catch: Throwable -> L46
        this.j.write("REMOVE " + d.b(r0) + '\n');     // Catch: Throwable -> L46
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

    /* JADX WARN: Multi-variable type inference failed */
    private synchronized c u(String r6, long r7) throws IOException {
        monitor-enter(this);
        k();     // Catch: Throwable -> L20
        a0(r6);     // Catch: Throwable -> L20
        d r0 = this.k.get(r6);     // Catch: Throwable -> L20
        com.yy.base.diskcache.d r3 = null;
        Object[] r4 = 0;
        if (r7 == (-1)) goto L11;
        if (r0 != null) goto L8;
    L9:
        monitor-exit(this);
        return null;
    L8:
        if (d.e(r0) != r7) goto L9;
    L11:
        if (r0 != null) goto L14;
        r0 = new d(this, r6, r3);     // Catch: Throwable -> L20
        this.k.put(r6, r0);     // Catch: Throwable -> L20
    L17:
        c r8 = new c(this, r0, r4 == true ? 1 : 0);     // Catch: Throwable -> L20
        d.f(r0, r8);     // Catch: Throwable -> L20
        this.j.write("DIRTY " + r6 + '\n');     // Catch: Throwable -> L20
        this.j.flush();     // Catch: Throwable -> L20
        monitor-exit(this);
        return r8;
    L14:
        if (d.a(r0) == null) goto L17;
        monitor-exit(this);
        return null;
    L20:
        th = move-exception;
        throw th;
    }

    private boolean w() {
        int r0 = this.l;
        if (r0 >= 2000) goto L5;
    L7:
        return false;
    L5:
        if (r0 < this.k.size()) goto L7;
        return true;
    }

    public synchronized boolean R(String r8) throws IOException {
        monitor-enter(this);
        k();     // Catch: Throwable -> L25
        a0(r8);     // Catch: Throwable -> L25
        d r0 = this.k.get(r8);     // Catch: Throwable -> L25
        int r1 = 0;
        if (r0 != null) goto L6;
    L23:
        monitor-exit(this);
        return false;
    L6:
        if (d.a(r0) != null) goto L23;
    L9:
        if (r1 >= this.h) goto L18;
        File r2 = r0.j(r1);     // Catch: Throwable -> L25
        if (r2.exists() == false) goto L17;
        if (r2.delete() == true) goto L17;
        throw new IOException("failed to delete " + r2);     // Catch: Throwable -> L25
    L17:
        this.i -= d.c(r0)[r1];     // Catch: Throwable -> L25
        d.c(r0)[r1] = 0;     // Catch: Throwable -> L25
        r1 = r1 + 1;     // Catch: Throwable -> L25
        goto L9
    L18:
        this.l++;     // Catch: Throwable -> L25
        this.j.append("REMOVE " + r8 + '\n');     // Catch: Throwable -> L25
        this.k.remove(r8);     // Catch: Throwable -> L25
        if (w() == false) goto L21;
        this.n.execute(this.o);     // Catch: Throwable -> L25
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
        if (d.a(r1) == null) goto L9;
        d.a(r1).d();     // Catch: Throwable -> L16
        goto L9
    L13:
        W();     // Catch: Throwable -> L16
        this.j.close();     // Catch: Throwable -> L16
        this.j = null;     // Catch: Throwable -> L16
        monitor-exit(this);
    }

    public void n() throws IOException {
        close();
        g.b(this.a);
    }

    public c s(String r3) throws IOException {
        return u(r3, -1);
    }

    public synchronized e v(String r12) throws IOException {
        monitor-enter(this);
        k();     // Catch: Throwable -> L28
        a0(r12);     // Catch: Throwable -> L28
        d r0 = this.k.get(r12);     // Catch: Throwable -> L28
        if (r0 != null) goto L9;
        monitor-exit(this);
        return null;
    L9:
        if (d.d(r0) == true) goto L12;
        monitor-exit(this);
        return null;
    L12:
        int r2 = this.h;     // Catch: Throwable -> L28
        File[] r8 = new File[r2];     // Catch: Throwable -> L28
        int r3 = 0;
        int r4 = 0;
    L14:
        if (r4 >= this.h) goto L16;
        r8[r4] = r0.j(r4);     // Catch: Throwable -> L28
        r4 = r4 + 1;     // Catch: Throwable -> L28
    L16:
        if (r3 >= r2) goto L22;
        if (r8[r3].exists() == false) goto L19;
        r3 = r3 + 1;
        goto L16
    L19:
        monitor-exit(this);
        return null;
    L22:
        this.l++;     // Catch: Throwable -> L28
        this.j.append("READ");     // Catch: Throwable -> L28
        this.j.append(' ');     // Catch: Throwable -> L28
        this.j.append(r12);     // Catch: Throwable -> L28
        this.j.append('\n');     // Catch: Throwable -> L28
        if (w() == false) goto L25;
        this.n.execute(this.o);     // Catch: Throwable -> L28
    L25:
        e r1 = new e(this, r12, d.e(r0), r8, d.c(r0), null);     // Catch: Throwable -> L28
        monitor-exit(this);
        return r1;
    L28:
        th = move-exception;
        throw th;
    }
}
