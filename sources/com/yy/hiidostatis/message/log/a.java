package com.yy.hiidostatis.message.log;

import android.app.Application;
import android.content.Context;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiidostatis.inner.util.h;
import com.yy.hiidostatis.inner.util.hdid.f;
import com.yy.hiidostatis.inner.util.l;
import com.yy.hiidostatis.inner.util.n;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static a h;
    private static boolean i;
    private final StringBuilder a;
    private volatile int b;
    private volatile boolean c;
    private FileOutputStream d;
    private String e;
    private Context f;
    private Runnable g;

    /* JADX INFO: renamed from: com.yy.hiidostatis.message.log.a$a, reason: collision with other inner class name */
    class RunnableC1021a implements Runnable {
        final /* synthetic */ a a;

        RunnableC1021a(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.a(this.a, false);
            if (a.b(this.a) == 1) goto L7;
            a.c(this.a).setLength(0);
            return;
        L7:
            if (a.d(this.a) == null) goto L26;
        L25:
            StringBuilder r0 = a.c(this.a);     // Catch: Throwable -> L24
            monitor-enter(r0);     // Catch: Throwable -> L24
            String r2 = a.c(this.a).toString();     // Catch: Throwable -> L20
            a.c(this.a).setLength(0);     // Catch: Throwable -> L20
            monitor-exit(r0);     // Catch: Throwable -> L20
            goto L30
        L16:
            if (r2.isEmpty() == true) goto L18;
            a.d(this.a).write(r2.getBytes("UTF-8"));     // Catch: Throwable -> L24
        L18:
            a.d(this.a).flush();     // Catch: Throwable -> L24
            return;
        L20:
            th = move-exception;
            throw th;     // Catch: Throwable -> L24
        L30:
            return;
        L26:
            a.e(this.a, new FileOutputStream(a.f(this.a)));     // Catch: Throwable -> L10
        }
    }

    class b implements Runnable {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.hiidostatis.message.log.a$b$a, reason: collision with other inner class name */
        class C1022a implements FilenameFilter {
            final /* synthetic */ b a;

            C1022a(b r1) {
                this.a = r1;
            }

            @Override // java.io.FilenameFilter
            public boolean accept(File r1, String r2) {
                return r2.startsWith("hdtrace");
            }
        }

        /* JADX INFO: renamed from: com.yy.hiidostatis.message.log.a$b$b, reason: collision with other inner class name */
        class C1023b implements Comparator<File> {
            final /* synthetic */ b a;

            C1023b(b r1) {
                this.a = r1;
            }

            public int a(File r1, File r2) {
                return r1.getName().compareTo(r2.getName());
            }

            @Override // java.util.Comparator
            public /* bridge */ /* synthetic */ int compare(File r1, File r2) {
                return a(r1, r2);
            }
        }

        b(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList r0 = new ArrayList();
            if (a.g(this.a) == null) goto L9;
            File[] r1 = new File(a.g(this.a)).listFiles(new C1022a(this));
            if (r1 == null) goto L9;
            if (r1.length <= 0) goto L9;
            r0.addAll(Arrays.asList(r1));
        L9:
            Collections.sort(r0, new C1023b(this));
            if (r0.size() <= 2) goto L19;
            int r2 = r0.size() - 2;
            long r3 = 0;
        L12:
            if (r2 <= 0) goto L24;
            File r4 = (File) r0.get(r2);
            r3 = r3 + r4.length();
            if (r3 <= 104857600) goto L18;
            if (r4.delete() == false) goto L18;
            r3 = r3 - r4.length();
        L18:
            r2 = r2 - 1;
            goto L12
        L24:
            return;
        }
    }

    static {
        h = new a();
        i = true;
    }

    public a() {
        this.a = new StringBuilder();
        this.b = 0;
        this.g = new RunnableC1021a(this);
    }

    static /* synthetic */ boolean a(a r0, boolean r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ int b(a r0) {
        return r0.b;
    }

    static /* synthetic */ StringBuilder c(a r0) {
        return r0.a;
    }

    static /* synthetic */ FileOutputStream d(a r0) {
        return r0.d;
    }

    static /* synthetic */ FileOutputStream e(a r0, FileOutputStream r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ String f(a r0) {
        return r0.o();
    }

    static /* synthetic */ String g(a r0) {
        return r0.e;
    }

    private void h(String r3) {
        StringBuilder r0 = this.a;
        monitor-enter(r0);
        this.a.append(r3);     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        y();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private void i(String r8, StatisContent r9) {
        if (this.b != (-1)) goto L14;
        return;
    L14:
        Locale r0 = Locale.CHINA;     // Catch: Exception -> L11
        Object[] r2 = new Object[6];     // Catch: Exception -> L11
        int r4 = 0;
        r2[0] = x();     // Catch: Exception -> L11
        r2[1] = r8.substring(0, 8);     // Catch: Exception -> L11
        r2[2] = r9.l();     // Catch: Exception -> L11
        r2[3] = r9.o();     // Catch: Exception -> L11
        r2[4] = Long.valueOf(r9.m());     // Catch: Exception -> L11
        if (r9.t() == true) goto L9;
        r4 = 1;
    L9:
        r2[5] = Integer.valueOf(r4);     // Catch: Exception -> L11
        h(String.format(r0, "A,%s,%s,%s,%s,%d,%d\n", r2));     // Catch: Exception -> L11
        return;
    L11:
        e = move-exception;
        e.printStackTrace();
    }

    public static void j(String r1, StatisContent r2) {
        if (i == false) goto L6;
        h.i(r1, r2);
        return;
    }

    private void k(String r5, String r6) {
        if (this.b != (-1)) goto L5;
        return;
    L5:
        h(String.format(Locale.CHINA, "D,%s,%s_%s\n", new Object[]{x(), r5, r6}));
    }

    public static void l(String r1, String r2) {
        if (i == false) goto L6;
        h.k(r1, r2);
        return;
    }

    private void m(String r5) {
        if (this.b != (-1)) goto L5;
        return;
    L5:
        h(String.format(Locale.CHINA, "E,%s,%s\n", new Object[]{x(), r5}));
    }

    public static void n(String r1) {
        if (i == false) goto L6;
        h.m(r1);
        return;
    }

    private String o() {
        String r0 = this.e;
        new File(r0).mkdirs();     // Catch: Throwable -> L6
    L4:
        Locale r1 = Locale.CHINA;
        Context r3 = this.f;
        return String.format(r1, "%s%s%s_%s_%s.txt", new Object[]{r0, File.separator, "hdtrace", x(), h.b(r3, f.d(r3))});
    }

    public static void q(Context r1) {
        h.p(r1);
    }

    private void r(String r5) {
        if (this.b != (-1)) goto L5;
        return;
    L5:
        h(String.format(Locale.CHINA, "S,%s,%s\n", new Object[]{x(), r5}));
    }

    public static void s(String r1) {
        if (i == false) goto L6;
        h.r(r1);
        return;
    }

    public static void t(boolean r0) {
        i = r0;
    }

    private void u() {
        l.d().a(new b(this));
    }

    private void v(String r5) {
        if (this.b != (-1)) goto L5;
        return;
    L5:
        h(String.format(Locale.CHINA, "F,%s,%s\n", new Object[]{x(), r5}));
    }

    public static void w(String r1) {
        if (i == false) goto L6;
        h.v(r1);
        return;
    }

    private String x() {
        return n.f("yyyyMMddHHmmssSSS", System.currentTimeMillis());
    }

    private void y() {
        if (this.b == 1) goto L6;
        return;
    L6:
        if (this.c == true) goto L9;
        this.c = true;
        l.d().a(this.g);
        return;
    }

    public synchronized void p(Context r6) {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (this.b == 0) goto L18;
    L13:
        monitor-exit(this);
        return;
    L18:
        if ((r6 instanceof Application) == false) goto L8;
        Context r0 = r6;
    L9:
        this.f = r0;     // Catch: Throwable -> L11
        this.e = String.format(Locale.CHINA, "%s%s%s", new Object[]{r6.getCacheDir().getAbsolutePath(), File.separator, "hdstatis"});     // Catch: Throwable -> L11
        this.b = 1;     // Catch: Throwable -> L11
        u();     // Catch: Throwable -> L11
        goto L12
    L8:
        r0 = r6.getApplicationContext();     // Catch: Throwable -> L11
    L12:
        this.b = -1;     // Catch: Throwable -> L15
        goto L13
    }
}
