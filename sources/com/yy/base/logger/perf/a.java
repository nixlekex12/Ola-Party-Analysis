package com.yy.base.logger.perf;

import com.yy.base.logger.m;
import com.yy.base.logger.o;
import com.yy.base.utils.d1;
import com.yy.base.utils.filestorage.b;
import com.yy.base.utils.g;
import com.yy.base.utils.w1;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static boolean a;
    private static boolean b;
    private static boolean c;
    private static final ArrayList<o.b> d = null;
    private static final HashMap<String, o.b> e = null;

    static {
        b = g.e();
        boolean r1 = false;
        if (g.e() == true) goto L5;
    L9:
        c = r1;
        d = new ArrayList(2);
        e = new HashMap(2);
        return;
    L5:
        if (d1.q() == false) goto L9;
        if (d1.g("key_force_log_perf_stack", false) == false) goto L9;
        r1 = true;
        goto L9
    }

    public static void a(String r3, Object... r4) {
        if (b == false) goto L26;
        if (r3 == null) goto L26;
        if (c == true) goto L8;
    L24:
        m.l("PerfApm_All", r3, r4);
        goto L26
    L8:
        if (r3.startsWith("Net_") == false) goto L10;
    L23:
        m.c("PerfApm_All", r3, new RuntimeException(), r4);
        goto L26
    L10:
        if (r3.startsWith("SharedPInit_") == true) goto L23;
        if (r3.startsWith("SharedPSave_") == true) goto L23;
        if (r3.startsWith("DataBox_") == true) goto L23;
        if (r3.startsWith("ThreadCreate_") == true) goto L23;
        if (r3.startsWith("Downloader_") == true) goto L23;
        if (r3.startsWith("Hiido_") == true) goto L23;
        if (r3.startsWith("Svgaload_%s") == false) goto L24;
    L26:
        if (a == true) goto L28;
        return;
    L28:
        String r5 = r3 + " " + Thread.currentThread().toString();
        ArrayList<o.b> r0 = d;
        monitor-enter(r0);
        Iterator<o.b> r1 = r0.iterator();     // Catch: Throwable -> L36
    L32:
        if (r1.hasNext() == false) goto L34;
        r1.next().a(r5, r4);     // Catch: Throwable -> L36
        goto L32
    L34:
        monitor-exit(r0);     // Catch: Throwable -> L36
        return;
    L36:
        th = move-exception;
        throw th;
    }

    public static void b(String r6, String r7, Object... r8) {
        if (a == true) goto L5;
        return;
    L5:
        ArrayList<o.b> r9 = d;
        monitor-enter(r9);
        HashMap<String, o.b> r10 = e;     // Catch: Throwable -> L23
        o.b r0 = r10.get(r6);     // Catch: Throwable -> L23
        if (r0 == null) goto L10;
        r9.remove(r0);     // Catch: Throwable -> L23
        r10.remove(r6);     // Catch: Throwable -> L23
    L10:
        monitor-exit(r9);     // Catch: Throwable -> L23
        if (r0 == null) goto L30;
        File r11 = new File(b.l().d(true, com.yy.base.env.b.a).getAbsolutePath() + File.separator + "PerfActionLog.txt");
        if (w1.j0(r11.getAbsolutePath()) == true) goto L15;
    L21:
        m.l("PerfActionLog", "end filesize:%s", new Object[]{Long.valueOf(r11.length())});
        r0.b(r11, "End!\n", new Object[0]);
        return;
    L15:
        if (r11.length() <= 20971520) goto L21;
        m.d("PerfActionLog", " delete by file exceed size!", new Object[0]);
        w1.B(r11);     // Catch: Exception -> L19
    L19:
        e = move-exception;
        m.d("PerfActionLog", " delete" + e.toString(), new Object[0]);
        goto L21
    L30:
        return;
    L23:
        th = move-exception;
        throw th;
    }

    public static void c(boolean r1) {
        if (g.e() == false) goto L6;
        a = r1;
        return;
    }

    public static void d(String r1, String r2, Object... r3) {
        if (a == true) goto L5;
        return;
    L5:
        ArrayList<o.b> r0 = d;
        monitor-enter(r0);
        o.b r4 = o.d(r1, r2, r3);     // Catch: Throwable -> L10
        r0.add(r4);     // Catch: Throwable -> L10
        e.put(r1, r4);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
