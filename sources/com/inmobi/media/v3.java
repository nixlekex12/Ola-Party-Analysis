package com.inmobi.media;

import androidx.annotation.NonNull;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public final class v3 implements Closeable {
    public static final Pattern p = null;
    public static final OutputStream q = null;
    public final File a;
    public final File b;
    public final File c;
    public final File d;
    public final int e;
    public long f;
    public final e g;
    public final int h;
    public long i;
    public Writer j;
    public final LinkedHashMap<String, d> k;
    public int l;
    public long m;
    public final ThreadPoolExecutor n;
    public final Callable<Void> o;

    public class a implements Callable<Void> {
        public final /* synthetic */ v3 a;

        public a(v3 r1) {
            this.a = r1;
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            v3 r0 = this.a;
            monitor-enter(r0);
            v3 r1 = this.a;     // Catch: Throwable -> L13
            if (r1.j != null) goto L8;
        L6:
            monitor-exit(r0);     // Catch: Throwable -> L13
            return null;
        L8:
            r1.f();     // Catch: Throwable -> L13
            if (this.a.b() == false) goto L6;
            this.a.e();     // Catch: Throwable -> L13
            this.a.l = 0;     // Catch: Throwable -> L13
        L13:
            th = move-exception;
            throw th;
        }
    }

    public class b extends OutputStream {
        public b() {
        }

        @Override // java.io.OutputStream
        public void write(int r1) throws IOException {
        }
    }

    public final class c {
        public final d a;
        public final boolean[] b;
        public boolean c;
        public final /* synthetic */ v3 d;

        public class a extends FilterOutputStream {
            public final /* synthetic */ c a;

            public a(c r1, OutputStream r2) {
                this.a = r1;
                super(r2);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                ((FilterOutputStream) this).out.close();     // Catch: IOException -> L4
                return;
            L4:
                c.a(this.a, true);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                ((FilterOutputStream) this).out.flush();     // Catch: IOException -> L4
                return;
            L4:
                c.a(this.a, true);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int r2) {
                ((FilterOutputStream) this).out.write(r2);     // Catch: IOException -> L4
                return;
            L4:
                c.a(this.a, true);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] r2, int r3, int r4) {
                ((FilterOutputStream) this).out.write(r2, r3, r4);     // Catch: IOException -> L4
                return;
            L4:
                c.a(this.a, true);
            }
        }

        public c(v3 r1, d r2) {
            this.d = r1;
            this.a = r2;
            if (d.a(r2) == false) goto L5;
            boolean[] r3 = null;
        L6:
            this.b = r3;
            return;
        L5:
            r3 = new boolean[v3.a(r1)];
            goto L6
        }

        public static /* synthetic */ boolean a(c r0, boolean r1) {
            r0.c = r1;
            return r1;
        }

        public OutputStream a(int r5) throws IOException {
            v3 r0 = this.d;
            monitor-enter(r0);
            d r1 = this.a;     // Catch: Throwable -> L22
            if (r1.d != this) goto L21;
            if (r1.c == true) goto L9;
            this.b[r5] = true;     // Catch: Throwable -> L22
        L9:
            File r6 = r1.b(r5);     // Catch: Throwable -> L22
            FileOutputStream r2 = new FileOutputStream(r6);     // Catch: FileNotFoundException -> L12 Throwable -> L22
        L14:
            a r7 = new a(this, r2);     // Catch: Throwable -> L22
            monitor-exit(r0);     // Catch: Throwable -> L22
            return r7;
        L12:
            this.d.a.mkdirs();     // Catch: Throwable -> L22
            r2 = new FileOutputStream(r6);     // Catch: FileNotFoundException -> L17 Throwable -> L22
        L19:
            return v3.q;
        L21:
            throw new IllegalStateException();     // Catch: Throwable -> L22
        L22:
            th = move-exception;
            throw th;
        }

        public void a() throws IOException {
            v3.a(this.d, this, false);
        }

        public void a(int r4, String r5) throws IOException {
            OutputStreamWriter r0 = null;
            OutputStreamWriter r1 = new OutputStreamWriter(a(r4), le.b);     // Catch: Throwable -> L9
            r1.write(r5);     // Catch: Throwable -> L7
            le.a(r1);
            return;
        L7:
            th = th;
            r0 = r1;
        L10:
            le.a(r0);
            throw th;
        L9:
            th = th;
            goto L10
        }
    }

    public final class d {
        public final String a;
        public final long[] b;
        public boolean c;
        public c d;
        public long e;
        public final /* synthetic */ v3 f;

        public d(v3 r1, String r2) {
            this.f = r1;
            this.a = r2;
            this.b = new long[v3.a(r1)];
        }

        public static /* synthetic */ boolean a(d r0) {
            return r0.c;
        }

        public static /* synthetic */ boolean a(d r0, boolean r1) {
            r0.c = r1;
            return r1;
        }

        public File a(int r5) {
            return new File(this.f.a, this.a + "." + r5);
        }

        public String a() throws IOException {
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

        public File b(int r5) {
            return new File(this.f.a, this.a + "." + r5 + ".tmp");
        }
    }

    public interface e {
        void a(@NonNull String r1);

        void a(String r1, int r2, File r3);
    }

    public final class f implements Closeable {
        public final InputStream[] a;

        public f(v3 r1, String r2, long r3, InputStream[] r5, long[] r6) {
            this.a = r5;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            InputStream[] r0 = this.a;
            int r1 = r0.length;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L5;
            le.a(r0[r2]);
            r2 = r2 + 1;
            goto L3
        }
    }

    static {
        p = Pattern.compile("[a-z0-9_-]{1,64}");
        q = new b();
    }

    public v3(File r18, int r19, int r20, long r21, e r23) {
        this.i = 0;
        this.k = new LinkedHashMap(0, 0.75f, true);
        this.m = 0;
        this.n = new com.yy.base.taskexecutor.hook.g(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), "\u200bcom.inmobi.media.v3", "com.inmobi.media.v3#<init>");
        this.o = new a(this);
        this.a = r18;
        this.e = r19;
        this.b = new File(r18, "journal");
        this.c = new File(r18, "journal.tmp");
        this.d = new File(r18, "journal.bkp");
        this.h = r20;
        this.f = r21;
        this.g = r23;
    }

    public static /* synthetic */ int a(v3 r0) {
        return r0.h;
    }

    public static void a(v3 r9, c r10, boolean r11) throws IOException {
        monitor-enter(r9);
        d r0 = r10.a;     // Catch: Throwable -> L45
        if (r0.d != r10) goto L44;
        int r1 = 0;
        if (r11 == false) goto L23;
        if (r0.c == true) goto L23;
        int r2 = 0;
    L11:
        if (r2 >= r9.h) goto L23;
        if (r10.b[r2] == false) goto L20;
        if (r0.b(r2).exists() == false) goto L16;
        r2 = r2 + 1;
        goto L11
    L16:
        r10.a();     // Catch: Throwable -> L45
    L17:
        monitor-exit(r9);
        return;
    L20:
        r10.a();     // Catch: Throwable -> L45
        throw new IllegalStateException("Newly created entry didn't create value for index " + r2);     // Catch: Throwable -> L45
    L23:
        if (r1 >= r9.h) goto L31;
        File r12 = r0.b(r1);     // Catch: Throwable -> L45
        if (r11 == true) goto L27;
        a(r12);     // Catch: Throwable -> L45
    L30:
        r1 = r1 + 1;     // Catch: Throwable -> L45
        goto L23
    L27:
        if (r12.exists() == false) goto L30;
        File r3 = r0.a(r1);     // Catch: Throwable -> L45
        r12.renameTo(r3);     // Catch: Throwable -> L45
        long r4 = r0.b[r1];     // Catch: Throwable -> L45
        long r5 = r3.length();     // Catch: Throwable -> L45
        r0.b[r1] = r5;     // Catch: Throwable -> L45
        r9.i = (r9.i - r4) + r5;     // Catch: Throwable -> L45
        goto L30
    L31:
        r9.l++;     // Catch: Throwable -> L45
        r0.d = null;     // Catch: Throwable -> L45
        if ((r0.c | r11) == false) goto L36;
        d.a(r0, true);     // Catch: Throwable -> L45
        r9.j.write("CLEAN " + r0.a + r0.a() + '\n');     // Catch: Throwable -> L45
        if (r11 == false) goto L37;
        long r13 = r9.m;     // Catch: Throwable -> L45
        r9.m = 1 + r13;     // Catch: Throwable -> L45
        r0.e = r13;     // Catch: Throwable -> L45
    L37:
        r9.j.flush();     // Catch: Throwable -> L45
        if (r9.i <= r9.f) goto L40;
    L41:
        r9.n.submit(r9.o);     // Catch: Throwable -> L45
        goto L17
    L40:
        if (r9.b() == false) goto L17;
    L36:
        r9.k.remove(r0.a);     // Catch: Throwable -> L45
        r9.j.write("REMOVE " + r0.a + '\n');     // Catch: Throwable -> L45
        goto L37
    L44:
        throw new IllegalStateException("CurrentEditor of Entry didn't match with CurrentEditor instance.");     // Catch: Throwable -> L45
    L45:
        th = move-exception;
        throw th;
    }

    public static void a(File r1) throws IOException {
        if (r1.exists() == true) goto L5;
        return;
    L5:
        if (r1.delete() == false) goto L8;
        return;
    L8:
        throw new IOException();
    }

    public static void a(File r0, File r1, boolean r2) throws IOException {
        if (r2 == false) goto L5;
        a(r1);
    L5:
        if (r0.renameTo(r1) == false) goto L8;
        return;
    L8:
        throw new IOException();
    }

    public c a(String r5) throws IOException {
        monitor-enter(this);
        a();     // Catch: Throwable -> L15
        e(r5);     // Catch: Throwable -> L15
        d r0 = this.k.get(r5);     // Catch: Throwable -> L15
        if (r0 != null) goto L7;
        r0 = new d(this, r5);     // Catch: Throwable -> L15
        this.k.put(r5, r0);     // Catch: Throwable -> L15
    L11:
        c r1 = new c(this, r0);     // Catch: Throwable -> L15
        r0.d = r1;     // Catch: Throwable -> L15
        this.j.write("DIRTY " + r5 + '\n');     // Catch: Throwable -> L15
        this.j.flush();     // Catch: Throwable -> L15
        monitor-exit(this);
        return r1;
    L7:
        if (r0.d == null) goto L11;
        monitor-exit(this);
        return null;
    L15:
        th = move-exception;
        throw th;
    }

    public final void a() {
        if (this.j == null) goto L6;
        return;
    L6:
        throw new IllegalStateException("cache is closed");
    }

    public synchronized f b(@NonNull String r11) throws IOException {
        monitor-enter(this);
        a();     // Catch: Throwable -> L35
        e(r11);     // Catch: Throwable -> L35
        d r0 = this.k.get(r11);     // Catch: Throwable -> L35
        if (r0 != null) goto L9;
        monitor-exit(this);
        return null;
    L9:
        if (r0.c == true) goto L12;
        monitor-exit(this);
        return null;
    L12:
        InputStream[] r8 = new InputStream[this.h];     // Catch: Throwable -> L35
        int r2 = 0;
        int r3 = 0;
    L38:
    L24:
        e r1 = this.g;     // Catch: Throwable -> L35
        if (r1 == null) goto L28;
        r1.a(r11);     // Catch: Throwable -> L35
    L28:
        if (r2 >= this.h) goto L34;
        InputStream r12 = r8[r2];     // Catch: Throwable -> L35
        if (r12 == null) goto L34;
        le.a(r12);     // Catch: Throwable -> L35
        r2 = r2 + 1;
    L34:
        return null;
    L15:
        if (r3 >= this.h) goto L18;
        r8[r3] = new FileInputStream(r0.a(r3));     // Catch: FileNotFoundException -> L24 Throwable -> L35
        r3 = r3 + 1;
        goto L38
    L18:
        this.l++;     // Catch: Throwable -> L35
        this.j.append("READ " + r11 + '\n');     // Catch: Throwable -> L35
        if (b() == false) goto L21;
        this.n.submit(this.o);     // Catch: Throwable -> L35
    L21:
        f r4 = new f(this, r11, r0.e, r8, r0.b);     // Catch: Throwable -> L35
        monitor-exit(this);
        return r4;
    L35:
        th = move-exception;
        throw th;
    }

    public final boolean b() {
        int r0 = this.l;
        if (r0 >= 2000) goto L5;
    L7:
        return false;
    L5:
        if (r0 < this.k.size()) goto L7;
        return true;
    }

    public final void c() throws IOException {
        a(this.c);
        Iterator<d> r0 = this.k.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L15;
        d r1 = r0.next();
        int r3 = 0;
        if (r1.d == null) goto L8;
        r1.d = null;
    L12:
        if (r3 >= this.h) goto L14;
        a(r1.a(r3));
        a(r1.b(r3));
        r3 = r3 + 1;
        goto L12
    L14:
        r0.remove();
    L8:
        if (r3 >= this.h) goto L4;
        this.i += r1.b[r3];
        r3 = r3 + 1;
        goto L8
    }

    public final void c(String r8) throws IOException {
        int r1 = r8.indexOf(32);
        if (r1 == (-1)) goto L46;
        int r4 = r1 + 1;
        int r0 = r8.indexOf(32, r4);
        if (r0 != (-1)) goto L12;
        String r5 = r8.substring(r4);
        if (r1 == 6) goto L9;
    L13:
        d r6 = this.k.get(r5);
        if (r6 != null) goto L17;
        r6 = new d(this, r5);
        this.k.put(r5, r6);
    L17:
        if (r0 == (-1)) goto L32;
        if (r1 != 5) goto L32;
        if (r8.startsWith("CLEAN") == false) goto L32;
        String[] r9 = r8.substring(r0 + 1).split(" ");
        d.a(r6, true);
        r6.d = null;
        if (r9.length != r6.f.h) goto L31;
        int r2 = 0;
    L47:
        if (r2 >= r9.length) goto L51;
        r6.b[r2] = Long.parseLong(r9[r2]);     // Catch: NumberFormatException -> L28
        r2 = r2 + 1;
        goto L47
    L51:
        return;
    L29:
        throw new IOException("unexpected journal line: " + Arrays.toString(r9));
    L31:
        throw new IOException("unexpected journal line: " + Arrays.toString(r9));
    L32:
        if (r0 != (-1)) goto L37;
        if (r1 != 5) goto L37;
        if (r8.startsWith("DIRTY") == false) goto L37;
        r6.d = new c(this, r6);
        return;
    L37:
        if (r0 != (-1)) goto L44;
        if (r1 != 4) goto L44;
        if (r8.startsWith("READ") == false) goto L44;
        return;
    L44:
        throw new IOException("unexpected journal line: " + r8);
    L9:
        if (r8.startsWith("REMOVE") == false) goto L13;
        this.k.remove(r5);
        return;
    L12:
        r5 = r8.substring(r4, r0);
        goto L13
    L46:
        throw new IOException("unexpected journal line: " + r8);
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
        c r1 = ((d) r0.next()).d;     // Catch: Throwable -> L16
        if (r1 == null) goto L9;
        r1.a();     // Catch: Throwable -> L16
        goto L9
    L13:
        f();     // Catch: Throwable -> L16
        this.j.close();     // Catch: Throwable -> L16
        this.j = null;     // Catch: Throwable -> L16
        monitor-exit(this);
    }

    public final void d() throws IOException {
        ad r1 = new ad(new FileInputStream(this.b), Segment.SIZE, le.a);
        String r2 = r1.b();     // Catch: Throwable -> L21
        String r3 = r1.b();     // Catch: Throwable -> L21
        String r4 = r1.b();     // Catch: Throwable -> L21
        String r5 = r1.b();     // Catch: Throwable -> L21
        String r6 = r1.b();     // Catch: Throwable -> L21
        if ("libcore.io.DiskLruCache".equals(r2) == false) goto L20;
        if ("1".equals(r3) == false) goto L20;
        if (Integer.toString(this.e).equals(r4) == false) goto L20;
        if (Integer.toString(this.h).equals(r5) == false) goto L20;
        if ("".equals(r6) == false) goto L20;
        int r0 = 0;
    L24:
        c(r1.b());     // Catch: EOFException -> L16 Throwable -> L21
        r0 = r0 + 1;
        goto L24
    L16:
        this.l = r0 - this.k.size();     // Catch: Throwable -> L21
        le.a(r1);
        return;
    L20:
        throw new IOException("unexpected journal header: [" + r2 + ", " + r3 + ", " + r5 + ", " + r6 + "]");     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        le.a(r1);
        throw th;
    }

    public synchronized boolean d(String r8) throws IOException {
        monitor-enter(this);
        a();     // Catch: Throwable -> L28
        e(r8);     // Catch: Throwable -> L28
        d r0 = this.k.get(r8);     // Catch: Throwable -> L28
        int r1 = 0;
        if (r0 != null) goto L6;
    L26:
        monitor-exit(this);
        return false;
    L6:
        if (r0.d != null) goto L26;
    L9:
        if (r1 >= this.h) goto L21;
        File r2 = r0.a(r1);     // Catch: Throwable -> L28
        e r3 = this.g;     // Catch: Throwable -> L28
        if (r3 == null) goto L14;
        r3.a(r8, r1, r2);     // Catch: Throwable -> L28
    L14:
        if (r2.exists() == false) goto L20;
        if (r2.delete() == true) goto L20;
        throw new IOException("failed to delete " + r2);     // Catch: Throwable -> L28
    L20:
        long r4 = this.i;     // Catch: Throwable -> L28
        long[] r5 = r0.b;     // Catch: Throwable -> L28
        this.i = r4 - r5[r1];     // Catch: Throwable -> L28
        r5[r1] = 0;     // Catch: Throwable -> L28
        r1 = r1 + 1;     // Catch: Throwable -> L28
        goto L9
    L21:
        this.l++;     // Catch: Throwable -> L28
        this.j.append("REMOVE " + r8 + '\n');     // Catch: Throwable -> L28
        this.k.remove(r8);     // Catch: Throwable -> L28
        if (b() == false) goto L24;
        this.n.submit(this.o);     // Catch: Throwable -> L28
    L24:
        monitor-exit(this);
        return true;
    L28:
        th = move-exception;
        throw th;
    }

    public final synchronized void e() throws IOException {
        monitor-enter(this);
        Writer r0 = this.j;     // Catch: Throwable -> L25
        if (r0 == null) goto L6;
        r0.close();     // Catch: Throwable -> L25
    L6:
        BufferedWriter r1 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.c), le.a));     // Catch: Throwable -> L25
        r1.write("libcore.io.DiskLruCache");     // Catch: Throwable -> L22
        r1.write("\n");     // Catch: Throwable -> L22
        r1.write("1");     // Catch: Throwable -> L22
        r1.write("\n");     // Catch: Throwable -> L22
        r1.write(Integer.toString(this.e));     // Catch: Throwable -> L22
        r1.write("\n");     // Catch: Throwable -> L22
        r1.write(Integer.toString(this.h));     // Catch: Throwable -> L22
        r1.write("\n");     // Catch: Throwable -> L22
        r1.write("\n");     // Catch: Throwable -> L22
        Iterator<d> r2 = this.k.values().iterator();     // Catch: Throwable -> L22
    L8:
        if (r2.hasNext() == false) goto L16;
        d r3 = r2.next();     // Catch: Throwable -> L22
        if (r3.d == null) goto L14;
        String r4 = "DIRTY " + r3.a + '\n';     // Catch: Throwable -> L22
    L13:
        r1.write(r4);     // Catch: Throwable -> L22
        goto L8
    L14:
        r4 = "CLEAN " + r3.a + r3.a() + '\n';     // Catch: Throwable -> L22
        goto L13
    L16:
        r1.close();     // Catch: Throwable -> L25
        if (this.b.exists() == false) goto L19;
        a(this.b, this.d, true);     // Catch: Throwable -> L25
    L19:
        a(this.c, this.b, false);     // Catch: Throwable -> L25
        this.d.delete();     // Catch: Throwable -> L25
        this.j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), le.a));     // Catch: Throwable -> L25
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

    public final void e(String r4) {
        if (p.matcher(r4).matches() == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,64}: \"" + r4 + "\"");
    }

    public final void f() throws IOException {
    L3:
        if (this.i <= this.f) goto L5;
        d(this.k.entrySet().iterator().next().getKey());
        goto L3
    }
}
