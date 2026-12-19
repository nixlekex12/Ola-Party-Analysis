package com.tp.common;

import com.tp.adx.common.f;
import com.yy.base.taskexecutor.hook.g;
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
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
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
public final class DiskLruCache implements Closeable {
    public static final Pattern o = null;
    public static final OutputStream p = null;
    public final File a;
    public final File b;
    public final File c;
    public final File d;
    public final int e;
    public long f;
    public final int g;
    public long h;
    public Writer i;
    public final LinkedHashMap<String, c> j;
    public int k;
    public long l;
    public final ThreadPoolExecutor m;
    public final Callable<Void> n;

    public final class Editor {
        public final c a;
        public final boolean[] b;
        public boolean c;
        public boolean d;
        public final /* synthetic */ DiskLruCache e;

        public class a extends FilterOutputStream {
            public final /* synthetic */ Editor a;

            public a(Editor r1, OutputStream r2) {
                this.a = r1;
                super(r2);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                ((FilterOutputStream) this).out.close();     // Catch: IOException -> L4
                return;
            L4:
                Editor.a(this.a, true);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                ((FilterOutputStream) this).out.flush();     // Catch: IOException -> L4
                return;
            L4:
                Editor.a(this.a, true);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int r2) {
                ((FilterOutputStream) this).out.write(r2);     // Catch: IOException -> L4
                return;
            L4:
                Editor.a(this.a, true);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] r2, int r3, int r4) {
                ((FilterOutputStream) this).out.write(r2, r3, r4);     // Catch: IOException -> L4
                return;
            L4:
                Editor.a(this.a, true);
            }
        }

        public Editor(DiskLruCache r1, c r2) {
            this.e = r1;
            this.a = r2;
            if (c.a(r2) == false) goto L5;
            boolean[] r3 = null;
        L6:
            this.b = r3;
            return;
        L5:
            r3 = new boolean[DiskLruCache.a(r1)];
            goto L6
        }

        public static /* synthetic */ boolean a(Editor r0, boolean r1) {
            r0.c = r1;
            return r1;
        }

        public void abort() {
            DiskLruCache.a(this.e, this, false);
        }

        public void abortUnlessCommitted() {
            if (this.d == true) goto L9;
            abort();     // Catch: IOException -> L6
            return;
        L10:
            return;
        }

        public void commit() {
            if (this.c == false) goto L5;
            DiskLruCache.a(this.e, this, false);
            this.e.remove(this.a.a);
        L6:
            this.d = true;
            return;
        L5:
            DiskLruCache.a(this.e, this, true);
            goto L6
        }

        public String getString(int r1) {
            InputStream r2 = newInputStream(r1);
            if (r2 != null) goto L7;
            return null;
        L7:
            return DiskLruCache.a(r2);
        }

        public InputStream newInputStream(int r5) {
            DiskLruCache r0 = this.e;
            monitor-enter(r0);
            c r1 = this.a;     // Catch: Throwable -> L17
            if (r1.d != this) goto L16;
            if (r1.c == true) goto L21;
            monitor-exit(r0);     // Catch: Throwable -> L17
            return null;
        L21:
            FileInputStream r2 = new FileInputStream(this.a.a(r5));     // Catch: FileNotFoundException -> L13 Throwable -> L17
            monitor-exit(r0);     // Catch: Throwable -> L17
            return r2;
        L14:
            return null;
        L16:
            throw new IllegalStateException();     // Catch: Throwable -> L17
        L17:
            th = move-exception;
            throw th;
        }

        public OutputStream newOutputStream(int r5) {
            DiskLruCache r0 = this.e;
            monitor-enter(r0);
            c r1 = this.a;     // Catch: Throwable -> L22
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
            this.e.a.mkdirs();     // Catch: Throwable -> L22
            r2 = new FileOutputStream(r6);     // Catch: FileNotFoundException -> L17 Throwable -> L22
        L19:
            return DiskLruCache.p;
        L21:
            throw new IllegalStateException();     // Catch: Throwable -> L22
        L22:
            th = move-exception;
            throw th;
        }

        public void set(int r4, String r5) {
            OutputStreamWriter r0 = null;
            OutputStreamWriter r1 = new OutputStreamWriter(newOutputStream(r4), DiskLruCacheUtil.b);     // Catch: Throwable -> L9
            r1.write(r5);     // Catch: Throwable -> L7
            DiskLruCacheUtil.a(r1);
            return;
        L7:
            th = th;
            r0 = r1;
        L10:
            DiskLruCacheUtil.a(r0);
            throw th;
        L9:
            th = th;
            goto L10
        }
    }

    public final class Snapshot implements Closeable {
        public final String a;
        public final long b;
        public final InputStream[] c;
        public final long[] d;
        public final /* synthetic */ DiskLruCache e;

        public Snapshot(DiskLruCache r1, String r2, long r3, InputStream[] r5, long[] r6) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
            this.d = r6;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            InputStream[] r0 = this.c;
            int r1 = r0.length;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L5;
            DiskLruCacheUtil.a(r0[r2]);
            r2 = r2 + 1;
            goto L3
        }

        public Editor edit() {
            DiskLruCache r0 = this.e;
            String r1 = this.a;
            long r2 = this.b;
            Pattern r4 = DiskLruCache.o;
            return r0.a(r1, r2);
        }

        public InputStream getInputStream(int r2) {
            return this.c[r2];
        }

        public long getLength(int r4) {
            return this.d[r4];
        }

        public String getString(int r1) {
            return DiskLruCache.a(getInputStream(r1));
        }
    }

    public class a implements Callable<Void> {
        public final /* synthetic */ DiskLruCache a;

        public a(DiskLruCache r1) {
            this.a = r1;
        }

        @Override // java.util.concurrent.Callable
        public Void call() {
            DiskLruCache r0 = this.a;
            monitor-enter(r0);
            DiskLruCache r1 = this.a;     // Catch: Throwable -> L13
            if (r1.i == null) goto L10;
            r1.f();     // Catch: Throwable -> L13
            if (this.a.b() == false) goto L10;
            this.a.e();     // Catch: Throwable -> L13
            this.a.k = 0;     // Catch: Throwable -> L13
        L10:
            monitor-exit(r0);     // Catch: Throwable -> L13
            return null;
        L13:
            th = move-exception;
            throw th;
        }
    }

    public class b extends OutputStream {
        public b() {
        }

        @Override // java.io.OutputStream
        public void write(int r1) {
        }
    }

    public final class c {
        public final String a;
        public final long[] b;
        public boolean c;
        public Editor d;
        public long e;
        public final /* synthetic */ DiskLruCache f;

        public c(DiskLruCache r1, String r2) {
            this.f = r1;
            this.a = r2;
            this.b = new long[DiskLruCache.a(r1)];
        }

        public static /* synthetic */ boolean a(c r0) {
            return r0.c;
        }

        public static /* synthetic */ boolean a(c r0, boolean r1) {
            r0.c = r1;
            return r1;
        }

        public File a(int r5) {
            return new File(this.f.a, this.a + "." + r5);
        }

        public String a() {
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

    static {
        o = Pattern.compile("[a-z0-9_-]{1,64}");
        p = new b();
    }

    public DiskLruCache(File r18, int r19, int r20, long r21) {
        this.h = 0;
        this.j = new LinkedHashMap(0, 0.75f, true);
        this.l = 0;
        this.m = new g(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), "\u200bcom.tp.common.DiskLruCache", "com.tp.common.DiskLruCache#<init>");
        this.n = new a(this);
        this.a = r18;
        this.e = r19;
        this.b = new File(r18, "journal");
        this.c = new File(r18, "journal.tmp");
        this.d = new File(r18, "journal.bkp");
        this.g = r20;
        this.f = r21;
    }

    public static /* synthetic */ int a(DiskLruCache r0) {
        return r0.g;
    }

    public static String a(InputStream r4) {
        InputStreamReader r0 = new InputStreamReader(r4, DiskLruCacheUtil.b);
        StringWriter r5 = new StringWriter();     // Catch: Throwable -> L10
        char[] r1 = new char[Segment.SHARE_MINIMUM];     // Catch: Throwable -> L10
    L4:
        int r2 = r0.read(r1);     // Catch: Throwable -> L10
        if (r2 == (-1)) goto L7;
        r5.write(r1, 0, r2);     // Catch: Throwable -> L10
        goto L4
    L7:
        String r6 = r5.toString();     // Catch: Throwable -> L10
        r0.close();
        return r6;
    L10:
        th = move-exception;
        r0.close();
        throw th;
    }

    public static void a(DiskLruCache r9, Editor r10, boolean r11) {
        monitor-enter(r9);
        c r0 = r10.a;     // Catch: Throwable -> L45
        if (r0.d != r10) goto L44;
        int r1 = 0;
        if (r11 == false) goto L23;
        if (r0.c == true) goto L23;
        int r2 = 0;
    L11:
        if (r2 >= r9.g) goto L23;
        if (r10.b[r2] == false) goto L20;
        if (r0.b(r2).exists() == false) goto L16;
        r2 = r2 + 1;
        goto L11
    L16:
        r10.abort();     // Catch: Throwable -> L45
    L17:
        monitor-exit(r9);
        return;
    L20:
        r10.abort();     // Catch: Throwable -> L45
        throw new IllegalStateException("Newly created entry didn't create value for index " + r2);     // Catch: Throwable -> L45
    L23:
        if (r1 >= r9.g) goto L31;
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
        r9.h = (r9.h - r4) + r5;     // Catch: Throwable -> L45
        goto L30
    L31:
        r9.k++;     // Catch: Throwable -> L45
        r0.d = null;     // Catch: Throwable -> L45
        if ((r0.c | r11) == false) goto L36;
        c.a(r0, true);     // Catch: Throwable -> L45
        r9.i.write("CLEAN " + r0.a + r0.a() + '\n');     // Catch: Throwable -> L45
        if (r11 == false) goto L37;
        long r13 = r9.l;     // Catch: Throwable -> L45
        r9.l = 1 + r13;     // Catch: Throwable -> L45
        r0.e = r13;     // Catch: Throwable -> L45
    L37:
        r9.i.flush();     // Catch: Throwable -> L45
        if (r9.h <= r9.f) goto L40;
    L41:
        r9.m.submit(r9.n);     // Catch: Throwable -> L45
        goto L17
    L40:
        if (r9.b() == false) goto L17;
    L36:
        r9.j.remove(r0.a);     // Catch: Throwable -> L45
        r9.i.write("REMOVE " + r0.a + '\n');     // Catch: Throwable -> L45
        goto L37
    L44:
        throw new IllegalStateException();     // Catch: Throwable -> L45
    L45:
        th = move-exception;
        throw th;
    }

    public static void a(File r1) {
        if (r1.exists() == true) goto L5;
        return;
    L5:
        if (r1.delete() == false) goto L8;
        return;
    L8:
        throw new IOException();
    }

    public static void a(File r0, File r1, boolean r2) {
        if (r2 == false) goto L5;
        a(r1);
    L5:
        if (r0.renameTo(r1) == false) goto L8;
        return;
    L8:
        throw new IOException();
    }

    public static DiskLruCache open(File r9, int r10, int r11, long r12) {
        if (r12 <= 0) goto L22;
        if (r11 <= 0) goto L20;
        File r0 = new File(r9, "journal.bkp");
        if (r0.exists() == false) goto L11;
        File r1 = new File(r9, "journal");
        if (r1.exists() == false) goto L10;
        r0.delete();
        goto L11
    L10:
        a(r0, r1, false);
    L11:
        DiskLruCache r2 = new DiskLruCache(r9, r10, r11, r12);
        if (r2.b.exists() == true) goto L23;
    L17:
        r9.mkdirs();
        DiskLruCache r3 = new DiskLruCache(r9, r10, r11, r12);
        r3.e();
        return r3;
    L23:
        r2.d();     // Catch: IOException -> L15
        r2.c();     // Catch: IOException -> L15
        r2.i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(r2.b, true), DiskLruCacheUtil.a));     // Catch: IOException -> L15
        return r2;
    L15:
        e = move-exception;
        System.out.println("DiskLruCache " + r9 + " is corrupt: " + e.getMessage() + ", removing");
        r2.delete();
        goto L17
    L20:
        throw new IllegalArgumentException("valueCount <= 0");
    L22:
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public final synchronized Editor a(String r6, long r7) {
        monitor-enter(this);
        a();     // Catch: Throwable -> L20
        b(r6);     // Catch: Throwable -> L20
        c r0 = this.j.get(r6);     // Catch: Throwable -> L20
        if (r7 == (-1)) goto L11;
        if (r0 != null) goto L8;
    L9:
        monitor-exit(this);
        return null;
    L8:
        if (r0.e != r7) goto L9;
    L11:
        if (r0 != null) goto L14;
        r0 = new c(this, r6);     // Catch: Throwable -> L20
        this.j.put(r6, r0);     // Catch: Throwable -> L20
    L17:
        Editor r8 = new Editor(this, r0);     // Catch: Throwable -> L20
        r0.d = r8;     // Catch: Throwable -> L20
        this.i.write("DIRTY " + r6 + '\n');     // Catch: Throwable -> L20
        this.i.flush();     // Catch: Throwable -> L20
        monitor-exit(this);
        return r8;
    L14:
        if (r0.d == null) goto L17;
        monitor-exit(this);
        return null;
    L20:
        th = move-exception;
        throw th;
    }

    public final void a() {
        if (this.i == null) goto L6;
        return;
    L6:
        throw new IllegalStateException("cache is closed");
    }

    public final void a(String r8) {
        int r1 = r8.indexOf(32);
        if (r1 == (-1)) goto L46;
        int r4 = r1 + 1;
        int r0 = r8.indexOf(32, r4);
        if (r0 != (-1)) goto L12;
        String r5 = r8.substring(r4);
        if (r1 == 6) goto L9;
    L13:
        c r6 = this.j.get(r5);
        if (r6 != null) goto L17;
        r6 = new c(this, r5);
        this.j.put(r5, r6);
    L17:
        if (r0 == (-1)) goto L32;
        if (r1 != 5) goto L32;
        if (r8.startsWith("CLEAN") == false) goto L32;
        String[] r9 = r8.substring(r0 + 1).split(" ");
        c.a(r6, true);
        r6.d = null;
        if (r9.length != r6.f.g) goto L31;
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
        r6.d = new Editor(this, r6);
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
        this.j.remove(r5);
        return;
    L12:
        r5 = r8.substring(r4, r0);
        goto L13
    L46:
        throw new IOException("unexpected journal line: " + r8);
    }

    public final void b(String r4) {
        if (o.matcher(r4).matches() == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,64}: \"" + r4 + "\"");
    }

    public final boolean b() {
        int r0 = this.k;
        if (r0 >= 2000) goto L5;
    L7:
        return false;
    L5:
        if (r0 < this.j.size()) goto L7;
        return true;
    }

    public final void c() {
        a(this.c);
        Iterator<c> r0 = this.j.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L15;
        c r1 = r0.next();
        int r3 = 0;
        if (r1.d == null) goto L8;
        r1.d = null;
    L12:
        if (r3 >= this.g) goto L14;
        a(r1.a(r3));
        a(r1.b(r3));
        r3 = r3 + 1;
        goto L12
    L14:
        r0.remove();
    L8:
        if (r3 >= this.g) goto L4;
        this.h += r1.b[r3];
        r3 = r3 + 1;
        goto L8
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (this.i != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        Iterator r0 = new ArrayList(this.j.values()).iterator();     // Catch: Throwable -> L16
    L9:
        if (r0.hasNext() == false) goto L13;
        Editor r1 = ((c) r0.next()).d;     // Catch: Throwable -> L16
        if (r1 == null) goto L9;
        r1.abort();     // Catch: Throwable -> L16
        goto L9
    L13:
        f();     // Catch: Throwable -> L16
        this.i.close();     // Catch: Throwable -> L16
        this.i = null;     // Catch: Throwable -> L16
        monitor-exit(this);
    }

    public final void d() {
        f r1 = new f(new FileInputStream(this.b), Segment.SIZE, DiskLruCacheUtil.a);
        String r2 = r1.b();     // Catch: Throwable -> L21
        String r3 = r1.b();     // Catch: Throwable -> L21
        String r4 = r1.b();     // Catch: Throwable -> L21
        String r5 = r1.b();     // Catch: Throwable -> L21
        String r6 = r1.b();     // Catch: Throwable -> L21
        if ("libcore.io.DiskLruCache".equals(r2) == false) goto L20;
        if ("1".equals(r3) == false) goto L20;
        if (Integer.toString(this.e).equals(r4) == false) goto L20;
        if (Integer.toString(this.g).equals(r5) == false) goto L20;
        if ("".equals(r6) == false) goto L20;
        int r0 = 0;
    L24:
        a(r1.b());     // Catch: EOFException -> L16 Throwable -> L21
        r0 = r0 + 1;
        goto L24
    L16:
        this.k = r0 - this.j.size();     // Catch: Throwable -> L21
        DiskLruCacheUtil.a(r1);
        return;
    L20:
        throw new IOException("unexpected journal header: [" + r2 + ", " + r3 + ", " + r5 + ", " + r6 + "]");     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        DiskLruCacheUtil.a(r1);
        throw th;
    }

    public void delete() {
        close();
        DiskLruCacheUtil.a(this.a);
    }

    public final synchronized void e() {
        monitor-enter(this);
        Writer r0 = this.i;     // Catch: Throwable -> L26
        if (r0 == null) goto L6;
        r0.close();     // Catch: Throwable -> L26
    L6:
        BufferedWriter r1 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.c), DiskLruCacheUtil.a));     // Catch: Throwable -> L26
        r1.write("libcore.io.DiskLruCache");     // Catch: Throwable -> L23
        r1.write("\n");     // Catch: Throwable -> L23
        r1.write("1");     // Catch: Throwable -> L23
        r1.write("\n");     // Catch: Throwable -> L23
        r1.write(Integer.toString(this.e));     // Catch: Throwable -> L23
        r1.write("\n");     // Catch: Throwable -> L23
        r1.write(Integer.toString(this.g));     // Catch: Throwable -> L23
        r1.write("\n");     // Catch: Throwable -> L23
        r1.write("\n");     // Catch: Throwable -> L23
        Iterator<c> r2 = this.j.values().iterator();     // Catch: Throwable -> L23
    L8:
        if (r2.hasNext() == false) goto L17;
        c r3 = r2.next();     // Catch: Throwable -> L23
        if (r3.d == null) goto L14;
        StringBuilder r4 = new StringBuilder();     // Catch: Throwable -> L23
        r4.append("DIRTY ");     // Catch: Throwable -> L23
        r4.append(r3.a);     // Catch: Throwable -> L23
        r4.append('\n');     // Catch: Throwable -> L23
    L15:
        r1.write(r4.toString());     // Catch: Throwable -> L23
        goto L8
    L14:
        r4 = new StringBuilder();     // Catch: Throwable -> L23
        r4.append("CLEAN ");     // Catch: Throwable -> L23
        r4.append(r3.a);     // Catch: Throwable -> L23
        r4.append(r3.a());     // Catch: Throwable -> L23
        r4.append('\n');     // Catch: Throwable -> L23
        goto L15
    L17:
        r1.close();     // Catch: Throwable -> L26
        if (this.b.exists() == false) goto L20;
        a(this.b, this.d, true);     // Catch: Throwable -> L26
    L20:
        a(this.c, this.b, false);     // Catch: Throwable -> L26
        this.d.delete();     // Catch: Throwable -> L26
        this.i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), DiskLruCacheUtil.a));     // Catch: Throwable -> L26
        monitor-exit(this);
        return;
    L23:
        th = move-exception;
        r1.close();     // Catch: Throwable -> L26
        throw th;     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        throw th;
    }

    public Editor edit(String r3) {
        return a(r3, -1);
    }

    public final void f() {
    L3:
        if (this.h <= this.f) goto L5;
        remove(this.j.entrySet().iterator().next().getKey());
        goto L3
    }

    public synchronized void flush() {
        monitor-enter(this);
        a();     // Catch: Throwable -> L6
        f();     // Catch: Throwable -> L6
        this.i.flush();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized Snapshot get(String r11) {
        monitor-enter(this);
        a();     // Catch: Throwable -> L32
        b(r11);     // Catch: Throwable -> L32
        c r0 = this.j.get(r11);     // Catch: Throwable -> L32
        if (r0 != null) goto L9;
        monitor-exit(this);
        return null;
    L9:
        if (r0.c == true) goto L12;
        monitor-exit(this);
        return null;
    L12:
        InputStream[] r8 = new InputStream[this.g];     // Catch: Throwable -> L32
        int r2 = 0;
        int r3 = 0;
    L36:
        if (r3 >= this.g) goto L18;
        r8[r3] = new FileInputStream(r0.a(r3));     // Catch: FileNotFoundException -> L35 Throwable -> L32
        r3 = r3 + 1;
        goto L36
    L18:
        this.k++;     // Catch: Throwable -> L32
        this.i.append("READ " + r11 + '\n');     // Catch: Throwable -> L32
        if (b() == false) goto L21;
        this.m.submit(this.n);     // Catch: Throwable -> L32
    L21:
        Snapshot r1 = new Snapshot(this, r11, r0.e, r8, r0.b);     // Catch: Throwable -> L32
        monitor-exit(this);
        return r1;
    L25:
        if (r2 >= this.g) goto L30;
        InputStream r12 = r8[r2];     // Catch: Throwable -> L32
        if (r12 == null) goto L30;
        DiskLruCacheUtil.a(r12);     // Catch: Throwable -> L32
        r2 = r2 + 1;
    L30:
        monitor-exit(this);
        return null;
    L32:
        th = move-exception;
        throw th;
    }

    public File getDirectory() {
        return this.a;
    }

    public synchronized long getMaxSize() {
        monitor-enter(this);
        long r0 = this.f;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized boolean isClosed() {
        monitor-enter(this);
        if (this.i != null) goto L6;
        boolean r0 = true;
    L7:
        monitor-exit(this);
        return r0;
    L6:
        r0 = false;
    L9:
        th = move-exception;
        throw th;
    }

    public synchronized boolean remove(String r8) {
        monitor-enter(this);
        a();     // Catch: Throwable -> L25
        b(r8);     // Catch: Throwable -> L25
        c r0 = this.j.get(r8);     // Catch: Throwable -> L25
        int r1 = 0;
        if (r0 != null) goto L6;
    L23:
        monitor-exit(this);
        return false;
    L6:
        if (r0.d != null) goto L23;
    L9:
        if (r1 >= this.g) goto L18;
        File r2 = r0.a(r1);     // Catch: Throwable -> L25
        if (r2.exists() == false) goto L17;
        if (r2.delete() == true) goto L17;
        throw new IOException("failed to delete " + r2);     // Catch: Throwable -> L25
    L17:
        long r3 = this.h;     // Catch: Throwable -> L25
        long[] r4 = r0.b;     // Catch: Throwable -> L25
        this.h = r3 - r4[r1];     // Catch: Throwable -> L25
        r4[r1] = 0;     // Catch: Throwable -> L25
        r1 = r1 + 1;     // Catch: Throwable -> L25
        goto L9
    L18:
        this.k++;     // Catch: Throwable -> L25
        this.i.append("REMOVE " + r8 + '\n');     // Catch: Throwable -> L25
        this.j.remove(r8);     // Catch: Throwable -> L25
        if (b() == false) goto L21;
        this.m.submit(this.n);     // Catch: Throwable -> L25
    L21:
        monitor-exit(this);
        return true;
    L25:
        th = move-exception;
        throw th;
    }

    public synchronized void setMaxSize(long r1) {
        monitor-enter(this);
        this.f = r1;     // Catch: Throwable -> L6
        this.m.submit(this.n);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized long size() {
        monitor-enter(this);
        long r0 = this.h;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
