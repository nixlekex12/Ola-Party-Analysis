package com.facebook.soloader;

import android.os.StrictMode;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class e extends p {
    protected final File a;
    protected final int b;
    protected final List<String> c;

    public e(File r2, int r3) {
        this(r2, r3, new String[0]);
    }

    public e(File r1, int r2, String[] r3) {
        this.a = r1;
        this.b = r2;
        this.c = Arrays.asList(r3);
    }

    private void f(String r4, f r5, int r6, StrictMode.ThreadPolicy r7) throws IOException {
        String[] r8 = d(r4, r5);
        int r9 = r8.length;
        int r0 = 0;
    L3:
        if (r0 >= r9) goto L9;
        String r1 = r8[r0];
        if (r1.startsWith("/") == true) goto L8;
        SoLoader.t(r1, r6 | 1, r7);
    L8:
        r0 = r0 + 1;
        goto L3
    }

    @Override // com.facebook.soloader.p
    public int a(String r2, int r3, StrictMode.ThreadPolicy r4) throws IOException {
        return g(r2, r3, this.a, r4);
    }

    protected f c(File r2) throws IOException {
        return new g(r2);
    }

    protected String[] d(String r4, f r5) throws IOException {
        boolean r0 = SoLoader.a;
        if (r0 == false) goto L14;
        a.a("SoLoader.getElfDependencies[", r4, "]");
    L14:
        String[] r6 = m.b(r4, r5);     // Catch: Throwable -> L9
        if (r0 == false) goto L8;
        a.b();
    L8:
        return r6;
    L9:
        th = move-exception;
        if (SoLoader.a == false) goto L13;
        a.b();
    L13:
        throw th;
    }

    @Nullable
    protected File e(String r3) throws IOException {
        File r0 = new File(this.a, r3);
        if (r0.exists() == false) goto L5;
        return r0;
    L5:
        return null;
    }

    protected int g(String r5, int r6, File r7, StrictMode.ThreadPolicy r8) throws IOException {
        if (SoLoader.b == null) goto L43;
        boolean r0 = false;
        if (this.c.contains(r5) == false) goto L7;
        return 0;
    L7:
        File r9 = e(r5);
        if (r9 != null) goto L11;
        return 0;
    L11:
        if ((r6 & 1) != 0) goto L13;
    L15:
        f r1 = null;
        if ((this.b & 1) == 0) goto L18;
        r0 = true;
    L18:
        boolean r2 = r9.getName().equals(r5);
        if (r0 == true) goto L46;
        if (r2 == false) goto L46;
    L22:
        if (r0 == false) goto L44;
        f(r5, r1, r6, r8);     // Catch: Throwable -> L38
    L44:
        if (r2 == false) goto L26;
        SoLoader.b.b(r9.getAbsolutePath(), r6);     // Catch: UnsatisfiedLinkError -> L30 Throwable -> L38
    L27:
        if (r1 == null) goto L29;
        r1.close();
    L29:
        return 1;
    L26:
        SoLoader.b.a(r9.getAbsolutePath(), r1, r6);     // Catch: UnsatisfiedLinkError -> L30 Throwable -> L38
    L30:
        e = move-exception;
        if (e.getMessage().contains("bad ELF magic") == true) goto L34;
        throw e;     // Catch: Throwable -> L38
    L34:
        if (r1 == null) goto L36;
        r1.close();
    L36:
        return 3;
    L38:
        th = move-exception;
        if (r1 == null) goto L41;
        r1.close();
    L41:
        throw th;
    L46:
        r1 = c(r9);     // Catch: Throwable -> L38
        goto L22
    L13:
        if ((this.b & 2) == 0) goto L15;
        return 2;
    L43:
        throw new IllegalStateException("SoLoader.init() not yet called");
    }

    @Override // com.facebook.soloader.p
    public String toString() {
        String r0 = String.valueOf(this.a.getCanonicalPath());     // Catch: IOException -> L4
    L6:
        return getClass().getName() + "[root = " + r0 + " flags = " + this.b + ']';
    L4:
        r0 = this.a.getName();
        goto L6
    }
}
