package com.bytedance.sdk.component.NB.vG.pvs.pvs;

import android.util.Log;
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
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class pvs implements Closeable {
    static final Pattern pvs = null;
    public static final OutputStream vG = null;
    private int IP;
    private final File Jd;
    private final LinkedHashMap<String, icD> Ju;
    private long Mxy;
    private final File NB;
    private final int Wyp;
    private long bNS;
    final ExecutorService icD;
    private Writer kj;
    private long mnm;
    private long qh;
    private final File sUS;
    private final int so;
    private final Callable<Void> vA;
    private final File yiw;

    private final class icD {
        private boolean Jd;
        private C0202pvs NB;
        private final String icD;
        final /* synthetic */ pvs pvs;
        private long sUS;
        private final long[] vG;

        private icD(pvs r1, String r2) {
            this.pvs = r1;
            this.icD = r2;
            this.vG = new long[pvs.NB(r1)];
        }

        /* synthetic */ icD(pvs r1, String r2, AnonymousClass1 r3) {
            this(r1, r2);
        }

        static /* synthetic */ boolean Jd(icD r0) {
            return r0.Jd;
        }

        static /* synthetic */ long NB(icD r2) {
            return r2.sUS;
        }

        private IOException icD(String[] r4) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(r4));
        }

        static /* synthetic */ long[] icD(icD r0) {
            return r0.vG;
        }

        static /* synthetic */ long pvs(icD r0, long r1) {
            r0.sUS = r1;
            return r1;
        }

        static /* synthetic */ C0202pvs pvs(icD r0) {
            return r0.NB;
        }

        static /* synthetic */ C0202pvs pvs(icD r0, C0202pvs r1) {
            r0.NB = r1;
            return r1;
        }

        static /* synthetic */ void pvs(icD r0, String[] r1) throws IOException {
            r0.pvs(r1);
        }

        private void pvs(String[] r5) throws IOException {
            if (r5.length != pvs.NB(this.pvs)) goto L13;
            int r0 = 0;
        L14:
            if (r0 >= r5.length) goto L9;
            this.vG[r0] = Long.parseLong(r5[r0]);     // Catch: NumberFormatException -> L10
            r0 = r0 + 1;
            goto L14
        L9:
            return;
        L11:
            throw icD(r5);
        L13:
            throw icD(r5);
        }

        static /* synthetic */ boolean pvs(icD r0, boolean r1) {
            r0.Jd = r1;
            return r1;
        }

        static /* synthetic */ String vG(icD r0) {
            return r0.icD;
        }

        public File icD(int r5) {
            return new File(pvs.sUS(this.pvs), this.icD + "." + r5 + ".tmp");
        }

        public File pvs(int r5) {
            return new File(pvs.sUS(this.pvs), this.icD + "." + r5);
        }

        public String pvs() throws IOException {
            StringBuilder r0 = new StringBuilder();
            long[] r1 = this.vG;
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

    /* JADX INFO: renamed from: com.bytedance.sdk.component.NB.vG.pvs.pvs.pvs$pvs, reason: collision with other inner class name */
    public final class C0202pvs {
        private boolean Jd;
        private boolean NB;
        private final icD icD;
        final /* synthetic */ pvs pvs;
        private final boolean[] vG;

        /* JADX INFO: renamed from: com.bytedance.sdk.component.NB.vG.pvs.pvs.pvs$pvs$pvs, reason: collision with other inner class name */
        private class C0203pvs extends FilterOutputStream {
            final /* synthetic */ C0202pvs pvs;

            private C0203pvs(C0202pvs r1, OutputStream r2) {
                this.pvs = r1;
                super(r2);
            }

            /* synthetic */ C0203pvs(C0202pvs r1, OutputStream r2, AnonymousClass1 r3) {
                this(r1, r2);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                ((FilterOutputStream) this).out.close();     // Catch: IOException -> L4
                return;
            L4:
                C0202pvs.pvs(this.pvs, true);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                ((FilterOutputStream) this).out.flush();     // Catch: IOException -> L4
                return;
            L4:
                C0202pvs.pvs(this.pvs, true);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int r2) {
                ((FilterOutputStream) this).out.write(r2);     // Catch: IOException -> L4
                return;
            L4:
                C0202pvs.pvs(this.pvs, true);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] r2, int r3, int r4) {
                ((FilterOutputStream) this).out.write(r2, r3, r4);     // Catch: IOException -> L4
                return;
            L4:
                C0202pvs.pvs(this.pvs, true);
            }
        }

        private C0202pvs(pvs r1, icD r2) {
            this.pvs = r1;
            this.icD = r2;
            if (icD.Jd(r2) == false) goto L5;
            boolean[] r3 = null;
        L6:
            this.vG = r3;
            return;
        L5:
            r3 = new boolean[pvs.NB(r1)];
            goto L6
        }

        /* synthetic */ C0202pvs(pvs r1, icD r2, AnonymousClass1 r3) {
            this(r1, r2);
        }

        static /* synthetic */ boolean[] icD(C0202pvs r0) {
            return r0.vG;
        }

        static /* synthetic */ icD pvs(C0202pvs r0) {
            return r0.icD;
        }

        static /* synthetic */ boolean pvs(C0202pvs r0, boolean r1) {
            r0.Jd = r1;
            return r1;
        }

        public void icD() throws IOException {
            pvs.pvs(this.pvs, this, false);
        }

        public OutputStream pvs(int r4) throws IOException {
            if (r4 < 0) goto L29;
            if (r4 >= pvs.NB(this.pvs)) goto L29;
            pvs r0 = this.pvs;
            monitor-enter(r0);
        L25:
            th = move-exception;
            throw th;
        L8:
            if (icD.pvs(this.icD) != this) goto L24;
            if (icD.Jd(this.icD) == true) goto L12;
            this.vG[r4] = true;     // Catch: Throwable -> L25
        L12:
            File r5 = this.icD.icD(r4);     // Catch: Throwable -> L25
            FileOutputStream r1 = new FileOutputStream(r5);     // Catch: FileNotFoundException -> L15 Throwable -> L25
        L17:
            C0203pvs r6 = new C0203pvs(this, r1, null);     // Catch: Throwable -> L25
            monitor-exit(r0);     // Catch: Throwable -> L25
            return r6;
        L15:
            pvs.sUS(this.pvs).mkdirs();     // Catch: Throwable -> L25
            r1 = new FileOutputStream(r5);     // Catch: FileNotFoundException -> L20 Throwable -> L25
        L22:
            return pvs.vG;
        L24:
            throw new IllegalStateException();     // Catch: Throwable -> L25
        L29:
            throw new IllegalArgumentException("Expected index " + r4 + " to be greater than 0 and less than the maximum value count of " + pvs.NB(this.pvs));
        }

        public void pvs() throws IOException {
            if (this.Jd == false) goto L5;
            pvs.pvs(this.pvs, this, false);
            this.pvs.vG(icD.vG(this.icD));
        L6:
            this.NB = true;
            return;
        L5:
            pvs.pvs(this.pvs, this, true);
            goto L6
        }
    }

    public final class vG implements Closeable {
        private final InputStream[] Jd;
        private final long[] NB;
        private final String icD;
        final /* synthetic */ pvs pvs;
        private final long vG;

        private vG(pvs r1, String r2, long r3, InputStream[] r5, long[] r6) {
            this.pvs = r1;
            this.icD = r2;
            this.vG = r3;
            this.Jd = r5;
            this.NB = r6;
        }

        /* synthetic */ vG(pvs r1, String r2, long r3, InputStream[] r5, long[] r6, AnonymousClass1 r7) {
            this(r1, r2, r3, r5, r6);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            InputStream[] r0 = this.Jd;
            int r1 = r0.length;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L5;
            com.bytedance.sdk.component.NB.vG.vG.icD.pvs(r0[r2]);
            r2 = r2 + 1;
            goto L3
        }

        public InputStream pvs(int r2) {
            return this.Jd[r2];
        }
    }

    static {
        pvs = Pattern.compile("[a-z0-9_-]{1,120}");
        vG = new AnonymousClass2();
    }

    private pvs(File r5, int r6, int r7, long r8, ExecutorService r10) {
        this.Ju = new LinkedHashMap(0, 0.75f, true);
        this.bNS = -1;
        this.mnm = 0;
        this.vA = new AnonymousClass1(this);
        this.Jd = r5;
        this.so = r6;
        this.NB = new File(r5, "journal");
        this.sUS = new File(r5, "journal.tmp");
        this.yiw = new File(r5, "journal.bkp");
        this.Wyp = r7;
        this.Mxy = r8;
        this.icD = r10;
    }

    private void Jd() throws IOException {
        pvs(this.sUS);
        Iterator<icD> r0 = this.Ju.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L15;
        icD r1 = r0.next();
        int r3 = 0;
        if (icD.pvs(r1) == null) goto L8;
        icD.pvs(r1, null);
    L12:
        if (r3 >= this.Wyp) goto L14;
        pvs(r1.pvs(r3));
        pvs(r1.icD(r3));
        r3 = r3 + 1;
        goto L12
    L14:
        r0.remove();
    L8:
        if (r3 >= this.Wyp) goto L4;
        this.qh += icD.icD(r1)[r3];
        r3 = r3 + 1;
        goto L8
    }

    static /* synthetic */ void Jd(pvs r0) throws IOException {
        r0.NB();
    }

    private void Jd(String r9) throws IOException {
        int r1 = r9.indexOf(32);
        if (r1 == (-1)) goto L38;
        int r4 = r1 + 1;
        int r0 = r9.indexOf(32, r4);
        if (r0 != (-1)) goto L12;
        String r5 = r9.substring(r4);
        if (r1 == 6) goto L9;
    L13:
        icD r6 = this.Ju.get(r5);
        AnonymousClass1 r7 = null;
        if (r6 != null) goto L17;
        r6 = new icD(this, r5, r7);
        this.Ju.put(r5, r6);
    L17:
        if (r0 == (-1)) goto L23;
        if (r1 != 5) goto L23;
        if (r9.startsWith("CLEAN") == false) goto L23;
        String[] r10 = r9.substring(r0 + 1).split(" ");
        icD.pvs(r6, true);
        icD.pvs(r6, null);
        icD.pvs(r6, r10);
        return;
    L23:
        if (r0 != (-1)) goto L29;
        if (r1 != 5) goto L29;
        if (r9.startsWith("DIRTY") == false) goto L29;
        icD.pvs(r6, new C0202pvs(this, r6, r7));
        return;
    L29:
        if (r0 != (-1)) goto L36;
        if (r1 != 4) goto L36;
        if (r9.startsWith("READ") == false) goto L36;
        return;
    L36:
        throw new IOException("unexpected journal line: ".concat(r9));
    L9:
        if (r9.startsWith("REMOVE") == false) goto L13;
        this.Ju.remove(r5);
        return;
    L12:
        r5 = r9.substring(r4, r0);
        goto L13
    L38:
        throw new IOException("unexpected journal line: ".concat(r9));
    }

    static /* synthetic */ int NB(pvs r0) {
        return r0.Wyp;
    }

    private synchronized void NB() throws IOException {
        monitor-enter(this);
        Writer r0 = this.kj;     // Catch: Throwable -> L25
        if (r0 == null) goto L6;
        r0.close();     // Catch: Throwable -> L25
    L6:
        BufferedWriter r1 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.sUS), Jd.pvs));     // Catch: Throwable -> L25
        r1.write("libcore.io.DiskLruCache");     // Catch: Throwable -> L22
        r1.write("\n");     // Catch: Throwable -> L22
        r1.write("1");     // Catch: Throwable -> L22
        r1.write("\n");     // Catch: Throwable -> L22
        r1.write(Integer.toString(this.so));     // Catch: Throwable -> L22
        r1.write("\n");     // Catch: Throwable -> L22
        r1.write(Integer.toString(this.Wyp));     // Catch: Throwable -> L22
        r1.write("\n");     // Catch: Throwable -> L22
        r1.write("\n");     // Catch: Throwable -> L22
        Iterator<icD> r2 = this.Ju.values().iterator();     // Catch: Throwable -> L22
    L8:
        if (r2.hasNext() == false) goto L16;
        icD r3 = r2.next();     // Catch: Throwable -> L22
        if (icD.pvs(r3) == null) goto L14;
        String r4 = "DIRTY " + icD.vG(r3) + '\n';     // Catch: Throwable -> L22
    L13:
        r1.write(r4);     // Catch: Throwable -> L22
        goto L8
    L14:
        r4 = "CLEAN " + icD.vG(r3) + r3.pvs() + '\n';     // Catch: Throwable -> L22
        goto L13
    L16:
        r1.close();     // Catch: Throwable -> L25
        if (this.NB.exists() == false) goto L19;
        pvs(this.NB, this.yiw, true);     // Catch: Throwable -> L25
    L19:
        pvs(this.sUS, this.NB, false);     // Catch: Throwable -> L25
        this.yiw.delete();     // Catch: Throwable -> L25
        this.kj = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.NB, true), Jd.pvs));     // Catch: Throwable -> L25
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

    private void NB(String r4) {
        if (pvs.matcher(r4).matches() == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + r4 + "\"");
    }

    static /* synthetic */ void icD(pvs r0) throws IOException {
        r0.so();
    }

    static /* synthetic */ int pvs(pvs r0, int r1) {
        r0.IP = r1;
        return r1;
    }

    private synchronized C0202pvs pvs(String r6, long r7) throws IOException {
        monitor-enter(this);
        yiw();     // Catch: Throwable -> L20
        NB(r6);     // Catch: Throwable -> L20
        icD r0 = this.Ju.get(r6);     // Catch: Throwable -> L20
        AnonymousClass1 r3 = null;
        if (r7 == (-1)) goto L11;
        if (r0 != null) goto L8;
    L9:
        monitor-exit(this);
        return null;
    L8:
        if (icD.NB(r0) != r7) goto L9;
    L11:
        if (r0 != null) goto L14;
        r0 = new icD(this, r6, r3);     // Catch: Throwable -> L20
        this.Ju.put(r6, r0);     // Catch: Throwable -> L20
    L17:
        C0202pvs r8 = new C0202pvs(this, r0, r3);     // Catch: Throwable -> L20
        icD.pvs(r0, r8);     // Catch: Throwable -> L20
        this.kj.write("DIRTY " + r6 + '\n');     // Catch: Throwable -> L20
        this.kj.flush();     // Catch: Throwable -> L20
        monitor-exit(this);
        return r8;
    L14:
        if (icD.pvs(r0) == null) goto L17;
        monitor-exit(this);
        return null;
    L20:
        th = move-exception;
        throw th;
    }

    public static pvs pvs(File r10, int r11, int r12, long r13, ExecutorService r15) throws IOException {
        if (r13 <= 0) goto L22;
        if (r12 <= 0) goto L20;
        File r0 = new File(r10, "journal.bkp");
        if (r0.exists() == false) goto L11;
        File r1 = new File(r10, "journal");
        if (r1.exists() == false) goto L10;
        r0.delete();
        goto L11
    L10:
        pvs(r0, r1, false);
    L11:
        pvs r2 = new pvs(r10, r11, r12, r13, r15);
        if (r2.NB.exists() == true) goto L23;
    L17:
        r10.mkdirs();
        pvs r3 = new pvs(r10, r11, r12, r13, r15);
        r3.NB();
        return r3;
    L23:
        r2.vG();     // Catch: IOException -> L15
        r2.Jd();     // Catch: IOException -> L15
        return r2;
    L15:
        e = move-exception;
        Log.w("DiskLruCache ", r10 + " is corrupt: " + e.getMessage() + ", removing");
        r2.icD();
        goto L17
    L20:
        throw new IllegalArgumentException("valueCount <= 0");
    L22:
        throw new IllegalArgumentException("maxSize <= 0");
    }

    static /* synthetic */ Writer pvs(pvs r0) {
        return r0.kj;
    }

    private synchronized void pvs(C0202pvs r10, boolean r11) throws IOException {
        monitor-enter(this);
        icD r0 = C0202pvs.pvs(r10);     // Catch: Throwable -> L46
        if (icD.pvs(r0) != r10) goto L45;
        int r1 = 0;
        if (r11 == false) goto L23;
        if (icD.Jd(r0) == true) goto L23;
        int r2 = 0;
    L11:
        if (r2 >= this.Wyp) goto L23;
        if (C0202pvs.icD(r10)[r2] == false) goto L20;
        if (r0.icD(r2).exists() == false) goto L16;
        r2 = r2 + 1;
        goto L11
    L16:
        r10.icD();     // Catch: Throwable -> L46
        monitor-exit(this);
        return;
    L20:
        r10.icD();     // Catch: Throwable -> L46
        throw new IllegalStateException("Newly created entry didn't create value for index ".concat(String.valueOf(r2)));     // Catch: Throwable -> L46
    L23:
        if (r1 >= this.Wyp) goto L31;
        File r12 = r0.icD(r1);     // Catch: Throwable -> L46
        if (r11 == true) goto L27;
        pvs(r12);     // Catch: Throwable -> L46
    L30:
        r1 = r1 + 1;     // Catch: Throwable -> L46
        goto L23
    L27:
        if (r12.exists() == false) goto L30;
        File r3 = r0.pvs(r1);     // Catch: Throwable -> L46
        r12.renameTo(r3);     // Catch: Throwable -> L46
        long r4 = icD.icD(r0)[r1];     // Catch: Throwable -> L46
        long r5 = r3.length();     // Catch: Throwable -> L46
        icD.icD(r0)[r1] = r5;     // Catch: Throwable -> L46
        this.qh = (this.qh - r4) + r5;     // Catch: Throwable -> L46
        goto L30
    L31:
        this.IP++;     // Catch: Throwable -> L46
        icD.pvs(r0, null);     // Catch: Throwable -> L46
        if ((icD.Jd(r0) | r11) == false) goto L36;
        icD.pvs(r0, true);     // Catch: Throwable -> L46
        this.kj.write("CLEAN " + icD.vG(r0) + r0.pvs() + '\n');     // Catch: Throwable -> L46
        if (r11 == false) goto L37;
        long r13 = this.mnm;     // Catch: Throwable -> L46
        this.mnm = 1 + r13;     // Catch: Throwable -> L46
        icD.pvs(r0, r13);     // Catch: Throwable -> L46
    L37:
        this.kj.flush();     // Catch: Throwable -> L46
        if (this.qh <= this.Mxy) goto L40;
    L41:
        this.icD.submit(this.vA);     // Catch: Throwable -> L46
    L42:
        monitor-exit(this);
        return;
    L40:
        if (sUS() == false) goto L42;
    L36:
        this.Ju.remove(icD.vG(r0));     // Catch: Throwable -> L46
        this.kj.write("REMOVE " + icD.vG(r0) + '\n');     // Catch: Throwable -> L46
        goto L37
    L45:
        throw new IllegalStateException();     // Catch: Throwable -> L46
    L46:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ void pvs(pvs r0, C0202pvs r1, boolean r2) throws IOException {
        r0.pvs(r1, r2);
    }

    private static void pvs(File r1) throws IOException {
        if (r1.exists() == true) goto L5;
        return;
    L5:
        if (r1.delete() == false) goto L8;
        return;
    L8:
        throw new IOException();
    }

    private static void pvs(File r0, File r1, boolean r2) throws IOException {
        if (r2 == false) goto L5;
        pvs(r1);
    L5:
        if (r0.renameTo(r1) == false) goto L8;
        return;
    L8:
        throw new IOException();
    }

    static /* synthetic */ File sUS(pvs r0) {
        return r0.Jd;
    }

    private boolean sUS() {
        int r0 = this.IP;
        if (r0 >= 2000) goto L5;
        return false;
    L5:
        if (r0 < this.Ju.size()) goto L10;
        return true;
    L10:
        return false;
    }

    private void so() throws IOException {
        long r0 = this.Mxy;
        long r2 = this.bNS;
        if (r2 < 0) goto L6;
        r0 = r2;
    L6:
        if (this.qh <= r0) goto L8;
        vG(this.Ju.entrySet().iterator().next().getKey());
        goto L6
    L8:
        this.bNS = -1;
    }

    private void vG() throws IOException {
        com.bytedance.sdk.component.NB.vG.pvs.pvs.vG r1 = new com.bytedance.sdk.component.NB.vG.pvs.pvs.vG(new FileInputStream(this.NB), Jd.pvs);
        String r2 = r1.pvs();     // Catch: Throwable -> L24
        String r3 = r1.pvs();     // Catch: Throwable -> L24
        String r4 = r1.pvs();     // Catch: Throwable -> L24
        String r5 = r1.pvs();     // Catch: Throwable -> L24
        String r6 = r1.pvs();     // Catch: Throwable -> L24
        if ("libcore.io.DiskLruCache".equals(r2) == false) goto L23;
        if ("1".equals(r3) == false) goto L23;
        if (Integer.toString(this.so).equals(r4) == false) goto L23;
        if (Integer.toString(this.Wyp).equals(r5) == false) goto L23;
        if ("".equals(r6) == false) goto L23;
        int r0 = 0;
    L27:
        Jd(r1.pvs());     // Catch: EOFException -> L16 Throwable -> L24
        r0 = r0 + 1;
        goto L27
    L16:
        this.IP = r0 - this.Ju.size();     // Catch: Throwable -> L24
        if (r1.icD() == false) goto L19;
        NB();     // Catch: Throwable -> L24
    L20:
        com.bytedance.sdk.component.NB.vG.vG.icD.pvs(r1);
        return;
    L19:
        this.kj = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.NB, true), Jd.pvs));     // Catch: Throwable -> L24
    L23:
        throw new IOException("unexpected journal header: [" + r2 + ", " + r3 + ", " + r5 + ", " + r6 + "]");     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        com.bytedance.sdk.component.NB.vG.vG.icD.pvs(r1);
        throw th;
    }

    static /* synthetic */ boolean vG(pvs r0) {
        return r0.sUS();
    }

    private void yiw() {
        if (this.kj == null) goto L6;
        return;
    L6:
        throw new IllegalStateException("cache is closed");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (this.kj != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        Iterator r0 = new ArrayList(this.Ju.values()).iterator();     // Catch: Throwable -> L16
    L9:
        if (r0.hasNext() == false) goto L13;
        icD r1 = (icD) r0.next();     // Catch: Throwable -> L16
        if (icD.pvs(r1) == null) goto L9;
        icD.pvs(r1).icD();     // Catch: Throwable -> L16
        goto L9
    L13:
        so();     // Catch: Throwable -> L16
        this.kj.close();     // Catch: Throwable -> L16
        this.kj = null;     // Catch: Throwable -> L16
        monitor-exit(this);
    }

    public C0202pvs icD(String r3) throws IOException {
        return pvs(r3, -1);
    }

    public void icD() throws IOException {
        close();
        Jd.pvs(this.Jd);
    }

    public synchronized vG pvs(String r12) throws IOException {
        monitor-enter(this);
        yiw();     // Catch: Throwable -> L32
        NB(r12);     // Catch: Throwable -> L32
        icD r0 = this.Ju.get(r12);     // Catch: Throwable -> L32
        if (r0 != null) goto L9;
        monitor-exit(this);
        return null;
    L9:
        if (icD.Jd(r0) == true) goto L12;
        monitor-exit(this);
        return null;
    L12:
        InputStream[] r8 = new InputStream[this.Wyp];     // Catch: Throwable -> L32
        int r2 = 0;
        int r3 = 0;
    L37:
        if (r3 >= this.Wyp) goto L18;
        r8[r3] = new FileInputStream(r0.pvs(r3));     // Catch: FileNotFoundException -> L35 Throwable -> L32
        r3 = r3 + 1;
        goto L37
    L18:
        this.IP++;     // Catch: Throwable -> L32
        this.kj.append("READ " + r12 + '\n');     // Catch: Throwable -> L32
        if (sUS() == false) goto L21;
        this.icD.submit(this.vA);     // Catch: Throwable -> L32
    L21:
        vG r1 = new vG(this, r12, icD.NB(r0), r8, icD.icD(r0), null);     // Catch: Throwable -> L32
        monitor-exit(this);
        return r1;
    L25:
        if (r2 >= this.Wyp) goto L30;
        InputStream r13 = r8[r2];     // Catch: Throwable -> L32
        if (r13 == null) goto L30;
        com.bytedance.sdk.component.NB.vG.vG.icD.pvs(r13);     // Catch: Throwable -> L32
        r2 = r2 + 1;
    L30:
        monitor-exit(this);
        return null;
    L32:
        th = move-exception;
        throw th;
    }

    public synchronized void pvs() throws IOException {
        monitor-enter(this);
        yiw();     // Catch: Throwable -> L6
        so();     // Catch: Throwable -> L6
        this.kj.flush();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized boolean vG(String r8) throws IOException {
        monitor-enter(this);
        yiw();     // Catch: Throwable -> L25
        NB(r8);     // Catch: Throwable -> L25
        icD r0 = this.Ju.get(r8);     // Catch: Throwable -> L25
        int r1 = 0;
        if (r0 != null) goto L6;
    L23:
        monitor-exit(this);
        return false;
    L6:
        if (icD.pvs(r0) != null) goto L23;
    L9:
        if (r1 >= this.Wyp) goto L18;
        File r2 = r0.pvs(r1);     // Catch: Throwable -> L25
        if (r2.exists() == false) goto L17;
        if (r2.delete() == true) goto L17;
        throw new IOException("failed to delete ".concat(String.valueOf(r2)));     // Catch: Throwable -> L25
    L17:
        this.qh -= icD.icD(r0)[r1];     // Catch: Throwable -> L25
        icD.icD(r0)[r1] = 0;     // Catch: Throwable -> L25
        r1 = r1 + 1;     // Catch: Throwable -> L25
        goto L9
    L18:
        this.IP++;     // Catch: Throwable -> L25
        this.kj.append("REMOVE " + r8 + '\n');     // Catch: Throwable -> L25
        this.Ju.remove(r8);     // Catch: Throwable -> L25
        if (sUS() == false) goto L21;
        this.icD.submit(this.vA);     // Catch: Throwable -> L25
    L21:
        monitor-exit(this);
        return true;
    L25:
        th = move-exception;
        throw th;
    }
}
