package com.facebook.soloader;

import android.content.Context;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.annotation.Nullable;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes2.dex */
@ThreadSafe
public class d extends p {
    private final Map<String, Set<String>> a;
    private final Set<String> b;
    private final File c;

    public d(Context r2) {
        this.a = new HashMap();
        String r3 = r2.getApplicationInfo().sourceDir;
        this.b = e("", r3);
        this.c = new File(r3);
    }

    public d(File r3) {
        this.a = new HashMap();
        this.b = e(q.h(r3.getName()), r3.getAbsolutePath());
        this.c = r3;
    }

    private synchronized void c(String r3, String r4) {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.a.containsKey(r3) == true) goto L6;
        this.a.put(r3, new HashSet());     // Catch: Throwable -> L9
    L6:
        this.a.get(r3).add(r4);     // Catch: Throwable -> L9
        monitor-exit(this);
    }

    private static String[] d(String r3, f r4) throws IOException {
        boolean r0 = SoLoader.a;
        if (r0 == false) goto L14;
        a.a("SoLoader.getElfDependencies[", r3, "]");
    L14:
        String[] r5 = m.b(r3, r4);     // Catch: Throwable -> L9
        if (r0 == false) goto L8;
        a.b();
    L8:
        return r5;
    L9:
        th = move-exception;
        if (SoLoader.a == false) goto L13;
        a.b();
    L13:
        throw th;
    }

    static Set<String> e(String r7, String r8) {
        HashSet r0 = new HashSet();
        String r1 = q.a.a();
        if (r1 == null) goto L11;
        String[] r2 = r1.split(":");
        int r3 = r2.length;
        int r4 = 0;
    L5:
        if (r4 >= r3) goto L11;
        String r5 = r2[r4];
        if (r5.contains(r7 + ".apk!/") == false) goto L9;
        r0.add(r5);
    L9:
        r4 = r4 + 1;
    L11:
        if (r0.isEmpty() == false) goto L15;
        String r9 = f(r8);
        if (r9 == null) goto L15;
        r0.add(r9);
    L15:
        return r0;
    }

    @Nullable
    private static String f(String r2) {
        String[] r0 = q.k();
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return null;
    L5:
        if (r0.length > 0) goto L7;
        return null;
    L7:
        return r2 + "!/lib/" + r0[0];
    }

    private void h(String r8, int r9, StrictMode.ThreadPolicy r10) throws IOException {
        ZipFile r1 = new ZipFile(this.c);
        Enumeration<? extends ZipEntry> r2 = r1.entries();     // Catch: Throwable -> L28
    L5:
        if (r2.hasMoreElements() == false) goto L26;
        ZipEntry r3 = r2.nextElement();     // Catch: Throwable -> L28
        if (r3 == null) goto L5;
        if (r3.getName().endsWith("/" + r8) == false) goto L5;
        h r4 = new h(r1, r3);     // Catch: Throwable -> L28
        String[] r11 = d(r8, r4);     // Catch: Throwable -> L20
        int r5 = r11.length;     // Catch: Throwable -> L20
        int r6 = 0;
    L12:
        if (r6 >= r5) goto L18;
        String r7 = r11[r6];     // Catch: Throwable -> L20
        if (r7.startsWith("/") == true) goto L17;
        SoLoader.t(r7, r9 | 1, r10);     // Catch: Throwable -> L20
    L17:
        r6 = r6 + 1;
        goto L12
    L18:
        r4.close();     // Catch: Throwable -> L28
    L20:
        th = move-exception;
        r4.close();     // Catch: Throwable -> L23
    L25:
        throw th;     // Catch: Throwable -> L28
    L23:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L28
    L26:
        r1.close();
        return;
    L28:
        th = move-exception;
        r1.close();     // Catch: Throwable -> L31
    L33:
        throw th;
    L31:
        th = move-exception;
        th.addSuppressed(th);
        goto L33
    }

    @Override // com.facebook.soloader.p
    public int a(String r6, int r7, StrictMode.ThreadPolicy r8) throws IOException {
        if (SoLoader.b == null) goto L22;
        Iterator<String> r0 = this.b.iterator();
    L6:
        if (r0.hasNext() == false) goto L19;
        String r1 = r0.next();
        Set<String> r2 = this.a.get(r1);
        if (TextUtils.isEmpty(r1) == true) goto L6;
        if (r2 == null) goto L6;
        if (r2.contains(r6) == false) goto L6;
        h(r6, r7, r8);
        r7 = r7 | 4;     // Catch: UnsatisfiedLinkError -> L17
        SoLoader.b.b(r1 + File.separator + r6, r7);     // Catch: UnsatisfiedLinkError -> L17
        return 1;
    L17:
        e = move-exception;
        Log.w("SoLoader", r6 + " not found on " + r1 + " flag: " + r7, e);
        goto L6
    L19:
        return 0;
    L22:
        throw new IllegalStateException("SoLoader.init() not yet called");
    }

    @Override // com.facebook.soloader.p
    protected void b(int r8) throws IOException {
        Iterator<String> r9 = this.b.iterator();
        String r0 = null;
    L4:
        if (r9.hasNext() == false) goto L36;
        String r1 = r9.next();
        if (TextUtils.isEmpty(r1) == true) goto L13;
        int r2 = r1.indexOf(33);
        if (r2 < 0) goto L13;
        int r3 = r2 + 2;
        if (r3 >= r1.length()) goto L13;
        r0 = r1.substring(r3);
    L13:
        if (TextUtils.isEmpty(r0) == true) goto L4;
        ZipFile r4 = new ZipFile(this.c);
        Enumeration<? extends ZipEntry> r5 = r4.entries();     // Catch: Throwable -> L30
    L18:
        if (r5.hasMoreElements() == false) goto L29;
        ZipEntry r6 = r5.nextElement();     // Catch: Throwable -> L30
        if (r6 == null) goto L18;
        if (r6.getName().startsWith(r0) == false) goto L18;
        if (r6.getName().endsWith(".so") == false) goto L18;
        if (r6.getMethod() != 0) goto L18;
        c(r1, r6.getName().substring(r0.length() + 1));     // Catch: Throwable -> L30
        goto L18
    L29:
        r4.close();
    L30:
        th = move-exception;
        r4.close();     // Catch: Throwable -> L33
    L35:
        throw th;
    L33:
        th = move-exception;
        th.addSuppressed(th);
        goto L35
    }

    public boolean g() {
        return !this.b.isEmpty();
    }

    @Override // com.facebook.soloader.p
    public String toString() {
        return getClass().getName() + "[root = " + this.b.toString() + ']';
    }
}
