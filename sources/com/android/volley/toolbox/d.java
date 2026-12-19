package com.android.volley.toolbox;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class d implements com.android.volley.a {
    private final Map<String, a> a;
    private long b;
    private final c c;
    private final int d;

    @VisibleForTesting
    static class a {
        long a;
        final String b;
        final String c;
        final long d;
        final long e;
        final long f;
        final long g;
        final List<com.android.volley.e> h;

        a(String r13, com.android.volley.a.C0104a r14) {
            this(r13, r14.b, r14.c, r14.d, r14.e, r14.f, a(r14));
        }

        private a(String r1, String r2, long r3, long r5, long r7, long r9, List<com.android.volley.e> r11) {
            this.b = r1;
            if ("".equals(r2) == false) goto L5;
            r2 = null;
        L5:
            this.c = r2;
            this.d = r3;
            this.e = r5;
            this.f = r7;
            this.g = r9;
            this.h = r11;
        }

        private static List<com.android.volley.e> a(com.android.volley.a.C0104a r1) {
            List<com.android.volley.e> r0 = r1.h;
            if (r0 == null) goto L6;
            return r0;
        L6:
            return e.i(r1.g);
        }

        static a b(b r14) throws IOException {
            if (d.l(r14) != 538247942) goto L7;
            return new a(d.n(r14), d.n(r14), d.m(r14), d.m(r14), d.m(r14), d.m(r14), d.k(r14));
        L7:
            throw new IOException();
        }

        com.android.volley.a.C0104a c(byte[] r4) {
            com.android.volley.a.C0104a r0 = new com.android.volley.a.C0104a();
            r0.a = r4;
            r0.b = this.c;
            r0.c = this.d;
            r0.d = this.e;
            r0.e = this.f;
            r0.f = this.g;
            r0.g = e.j(this.h);
            r0.h = Collections.unmodifiableList(this.h);
            return r0;
        }

        boolean d(OutputStream r5) {
            d.s(r5, 538247942);     // Catch: IOException -> L8
            d.u(r5, this.b);     // Catch: IOException -> L8
            String r0 = this.c;     // Catch: IOException -> L8
            if (r0 != null) goto L6;
            r0 = "";
        L6:
            d.u(r5, r0);     // Catch: IOException -> L8
            d.t(r5, this.d);     // Catch: IOException -> L8
            d.t(r5, this.e);     // Catch: IOException -> L8
            d.t(r5, this.f);     // Catch: IOException -> L8
            d.t(r5, this.g);     // Catch: IOException -> L8
            d.r(this.h, r5);     // Catch: IOException -> L8
            r5.flush();     // Catch: IOException -> L8
            return true;
        L8:
            e = move-exception;
            com.android.volley.l.b("%s", new Object[]{e.toString()});
            return false;
        }
    }

    @VisibleForTesting
    static class b extends FilterInputStream {
        private final long a;
        private long b;

        b(InputStream r1, long r2) {
            super(r1);
            this.a = r2;
        }

        long a() {
            return this.a - this.b;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            int r0 = super.read();
            if (r0 == (-1)) goto L5;
            this.b++;
        L5:
            return r0;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] r3, int r4, int r5) throws IOException {
            int r6 = super.read(r3, r4, r5);
            if (r6 == (-1)) goto L5;
            this.b += (long) r6;
        L5:
            return r6;
        }
    }

    public interface c {
        File get();
    }

    public d(c r2) {
        this(r2, 5242880);
    }

    public d(c r5, int r6) {
        this.a = new LinkedHashMap(16, 0.75f, true);
        this.b = 0;
        this.c = r5;
        this.d = r6;
    }

    private String f(String r4) {
        int r0 = r4.length() / 2;
        return String.valueOf(r4.substring(0, r0).hashCode()) + String.valueOf(r4.substring(r0).hashCode());
    }

    private void g() {
        if (this.c.get().exists() == true) goto L6;
        com.android.volley.l.b("Re-initializing cache after external clearing.", new Object[0]);
        this.a.clear();
        this.b = 0;
        initialize();
        return;
    }

    private void h() {
        if (this.b >= this.d) goto L6;
        return;
    L6:
        if (com.android.volley.l.b == false) goto L8;
        com.android.volley.l.e("Pruning old cache entries.", new Object[0]);
    L8:
        long r2 = this.b;
        long r4 = SystemClock.elapsedRealtime();
        Iterator<Map.Entry<String, a>> r0 = this.a.entrySet().iterator();
        int r6 = 0;
    L10:
        if (r0.hasNext() == false) goto L18;
        a r7 = r0.next().getValue();
        if (e(r7.b).delete() == false) goto L14;
        this.b -= r7.a;
    L15:
        r0.remove();
        r6 = r6 + 1;
        if (this.b >= (this.d * 0.9f)) goto L10;
    L14:
        String r8 = r7.b;
        com.android.volley.l.b("Could not delete cache entry for key=%s, filename=%s", new Object[]{r8, f(r8)});
    L18:
        if (com.android.volley.l.b == false) goto L24;
        com.android.volley.l.e("pruned %d files, %d bytes, %d ms", new Object[]{Integer.valueOf(r6), Long.valueOf(this.b - r2), Long.valueOf(SystemClock.elapsedRealtime() - r4)});
        return;
    }

    private void i(String r8, a r9) {
        if (this.a.containsKey(r8) == true) goto L5;
        this.b += r9.a;
    L6:
        this.a.put(r8, r9);
        return;
    L5:
        this.b += r9.a - this.a.get(r8).a;
        goto L6
    }

    private static int j(InputStream r1) throws IOException {
        int r2 = r1.read();
        if (r2 == (-1)) goto L6;
        return r2;
    L6:
        throw new EOFException();
    }

    static List<com.android.volley.e> k(b r6) throws IOException {
        int r0 = l(r6);
        if (r0 < 0) goto L12;
        if (r0 != 0) goto L6;
        List<com.android.volley.e> r1 = Collections.emptyList();
    L7:
        int r2 = 0;
    L8:
        if (r2 >= r0) goto L10;
        r1.add(new com.android.volley.e(n(r6).intern(), n(r6).intern()));
        r2 = r2 + 1;
        goto L8
    L10:
        return r1;
    L6:
        r1 = new ArrayList();
        goto L7
    L12:
        throw new IOException("readHeaderList size=" + r0);
    }

    static int l(InputStream r2) throws IOException {
        int r0 = (((j(r2) << 0) | 0) | (j(r2) << 8)) | (j(r2) << 16);
        return (j(r2) << 24) | r0;
    }

    static long m(InputStream r7) throws IOException {
        return (((((((((((long) j(r7)) & 255) << 0) | 0) | ((((long) j(r7)) & 255) << 8)) | ((((long) j(r7)) & 255) << 16)) | ((((long) j(r7)) & 255) << 24)) | ((((long) j(r7)) & 255) << 32)) | ((((long) j(r7)) & 255) << 40)) | ((((long) j(r7)) & 255) << 48)) | ((255 & ((long) j(r7))) << 56);
    }

    static String n(b r2) throws IOException {
        return new String(q(r2, m(r2)), "UTF-8");
    }

    private void p(String r5) {
        a r6 = this.a.remove(r5);
        if (r6 == null) goto L6;
        this.b -= r6.a;
        return;
    }

    @VisibleForTesting
    static byte[] q(b r6, long r7) throws IOException {
        long r0 = r6.a();
        if (r7 < 0) goto L11;
        if (r7 > r0) goto L11;
        int r2 = (int) r7;
        if (r2 != r7) goto L11;
        byte[] r8 = new byte[r2];
        new DataInputStream(r6).readFully(r8);
        return r8;
    L11:
        throw new IOException("streamToBytes length=" + r7 + ", maxLength=" + r0);
    }

    static void r(List<com.android.volley.e> r2, OutputStream r3) throws IOException {
        if (r2 == null) goto L7;
        s(r3, r2.size());
        Iterator<com.android.volley.e> r4 = r2.iterator();
    L5:
        if (r4.hasNext() == false) goto L10;
        com.android.volley.e r0 = r4.next();
        u(r3, r0.a());
        u(r3, r0.b());
        goto L5
    L10:
        return;
    L7:
        s(r3, 0);
    }

    static void s(OutputStream r1, int r2) throws IOException {
        r1.write((r2 >> 0) & 255);
        r1.write((r2 >> 8) & 255);
        r1.write((r2 >> 16) & 255);
        r1.write((r2 >> 24) & 255);
    }

    static void t(OutputStream r2, long r3) throws IOException {
        r2.write((byte) (r3 >>> 0));
        r2.write((byte) (r3 >>> 8));
        r2.write((byte) (r3 >>> 16));
        r2.write((byte) (r3 >>> 24));
        r2.write((byte) (r3 >>> 32));
        r2.write((byte) (r3 >>> 40));
        r2.write((byte) (r3 >>> 48));
        r2.write((byte) (r3 >>> 56));
    }

    static void u(OutputStream r2, String r3) throws IOException {
        byte[] r4 = r3.getBytes("UTF-8");
        t(r2, r4.length);
        r2.write(r4, 0, r4.length);
    }

    @Override // com.android.volley.a
    public synchronized void a(String r4, boolean r5) {
        monitor-enter(this);
        com.android.volley.a.C0104a r0 = get(r4);     // Catch: Throwable -> L11
        if (r0 == null) goto L9;
        r0.f = 0;     // Catch: Throwable -> L11
        if (r5 == false) goto L8;
        r0.e = 0;     // Catch: Throwable -> L11
    L8:
        b(r4, r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.android.volley.a
    public synchronized void b(String r8, com.android.volley.a.C0104a r9) {
        monitor-enter(this);
        long r0 = this.b;     // Catch: Throwable -> L23
        byte[] r2 = r9.a;     // Catch: Throwable -> L23
        long r1 = r0 + ((long) r2.length);     // Catch: Throwable -> L23
        int r3 = this.d;     // Catch: Throwable -> L23
        if (r1 > r3) goto L7;
    L10:
        File r4 = e(r8);     // Catch: Throwable -> L23
        BufferedOutputStream r5 = new BufferedOutputStream(d(r4));     // Catch: IOException -> L17 Throwable -> L23
        a r6 = new a(r8, r9);     // Catch: IOException -> L17 Throwable -> L23
        if (r6.d(r5) == false) goto L15;
        r5.write(r9.a);     // Catch: IOException -> L17 Throwable -> L23
        r5.close();     // Catch: IOException -> L17 Throwable -> L23
        r6.a = r4.length();     // Catch: IOException -> L17 Throwable -> L23
        i(r8, r6);     // Catch: IOException -> L17 Throwable -> L23
        h();     // Catch: IOException -> L17 Throwable -> L23
    L21:
        monitor-exit(this);
        return;
    L15:
        r5.close();     // Catch: IOException -> L17 Throwable -> L23
        com.android.volley.l.b("Failed to write header for %s", new Object[]{r4.getAbsolutePath()});     // Catch: IOException -> L17 Throwable -> L23
        throw new IOException();     // Catch: IOException -> L17 Throwable -> L23
    L18:
        if (r4.delete() == true) goto L20;
        com.android.volley.l.b("Could not clean up file %s", new Object[]{r4.getAbsolutePath()});     // Catch: Throwable -> L23
    L20:
        g();     // Catch: Throwable -> L23
        goto L21
    L7:
        if (r2.length <= (r3 * 0.9f)) goto L10;
        monitor-exit(this);
        return;
    L23:
        th = move-exception;
        throw th;
    }

    @VisibleForTesting
    InputStream c(File r2) throws FileNotFoundException {
        return new FileInputStream(r2);
    }

    @VisibleForTesting
    OutputStream d(File r2) throws FileNotFoundException {
        return new FileOutputStream(r2);
    }

    public File e(String r3) {
        return new File(this.c.get(), f(r3));
    }

    @Override // com.android.volley.a
    public synchronized com.android.volley.a.C0104a get(String r11) {
        monitor-enter(this);
        a r0 = this.a.get(r11);     // Catch: Throwable -> L28
        if (r0 != null) goto L8;
        monitor-exit(this);
        return null;
    L8:
        File r2 = e(r11);     // Catch: Throwable -> L28
        b r6 = new b(new BufferedInputStream(c(r2)), r2.length());     // Catch: IOException -> L24 Throwable -> L28
        a r7 = a.b(r6);     // Catch: Throwable -> L21
        if (TextUtils.equals(r11, r7.b) == true) goto L17;
        com.android.volley.l.b("%s: key=%s, found=%s", new Object[]{r2.getAbsolutePath(), r11, r7.b});     // Catch: Throwable -> L21
        p(r11);     // Catch: Throwable -> L21
        r6.close();     // Catch: IOException -> L24 Throwable -> L28
        monitor-exit(this);
        return null;
    L17:
        com.android.volley.a.C0104a r1 = r0.c(q(r6, r6.a()));     // Catch: Throwable -> L21
        r6.close();     // Catch: IOException -> L24 Throwable -> L28
        monitor-exit(this);
        return r1;
    L21:
        th = move-exception;
        r6.close();     // Catch: IOException -> L24 Throwable -> L28
        throw th;     // Catch: IOException -> L24 Throwable -> L28
    L24:
        e = move-exception;
        com.android.volley.l.b("%s: %s", new Object[]{r2.getAbsolutePath(), e.toString()});     // Catch: Throwable -> L28
        o(r11);     // Catch: Throwable -> L28
        return null;
    L28:
        th = move-exception;
        throw th;
    }

    @Override // com.android.volley.a
    public synchronized void initialize() {
        monitor-enter(this);
        File r0 = this.c.get();     // Catch: Throwable -> L27
        int r2 = 0;
        if (r0.exists() == false) goto L6;
        File[] r1 = r0.listFiles();     // Catch: Throwable -> L27
        if (r1 != null) goto L14;
        monitor-exit(this);
        return;
    L14:
        int r3 = r1.length;     // Catch: Throwable -> L27
    L15:
        if (r2 >= r3) goto L25;
        File r4 = r1[r2];     // Catch: Throwable -> L27
        long r5 = r4.length();     // Catch: IOException -> L23 Throwable -> L27
        b r6 = new b(new BufferedInputStream(c(r4)), r5);     // Catch: IOException -> L23 Throwable -> L27
        a r7 = a.b(r6);     // Catch: Throwable -> L20
        r7.a = r5;     // Catch: Throwable -> L20
        i(r7.b, r7);     // Catch: Throwable -> L20
        r6.close();     // Catch: IOException -> L23 Throwable -> L27
    L24:
        r2 = r2 + 1;
    L20:
        th = move-exception;
        r6.close();     // Catch: IOException -> L23 Throwable -> L27
        throw th;     // Catch: IOException -> L23 Throwable -> L27
    L23:
        r4.delete();     // Catch: Throwable -> L27
        goto L24
    L25:
        monitor-exit(this);
        return;
    L6:
        if (r0.mkdirs() == true) goto L8;
        com.android.volley.l.c("Unable to create cache dir %s", new Object[]{r0.getAbsolutePath()});     // Catch: Throwable -> L27
    L8:
        monitor-exit(this);
        return;
    L27:
        th = move-exception;
        throw th;
    }

    public synchronized void o(String r4) {
        monitor-enter(this);
        boolean r0 = e(r4).delete();     // Catch: Throwable -> L8
        p(r4);     // Catch: Throwable -> L8
        if (r0 == true) goto L6;
        com.android.volley.l.b("Could not delete cache entry for key=%s, filename=%s", new Object[]{r4, f(r4)});     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
