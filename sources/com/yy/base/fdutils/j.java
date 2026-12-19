package com.yy.base.fdutils;

import android.os.Build;
import android.os.Process;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class j {
    private static int a = -1;
    private static int b = -1;

    public interface a<T> {
        void onSuccess(T r1);
    }

    static {
    }

    public j() {
    }

    public static /* synthetic */ void a(a r0) {
        q(r0);
    }

    public static /* synthetic */ void b(a r0, HashMap r1) {
        m(r0, r1);
    }

    public static /* synthetic */ void c(a r0, File[] r1) {
        p(r0, r1);
    }

    public static /* synthetic */ void d(a r0) {
        r(r0);
    }

    public static /* synthetic */ void e(a r0, HashMap r1) {
        o(r0, r1);
    }

    public static /* synthetic */ void f(a r0) {
        n(r0);
    }

    public static void g(final a<HashMap<String, Integer>> r1) {
        u.q(new g(r1));
    }

    public static void h(final a<String> r1) {
        g(new i(r1));
    }

    public static void i(final a<Integer> r1) {
        u.q(new d(r1));
    }

    private static File j() {
        File r1 = new File("/proc/" + l() + "/fd");
        if (r1.exists() == true) goto L5;
        return null;
    L5:
        if (r1.canRead() == false) goto L9;
        return r1;
    L9:
        return null;
    }

    public static int k() {
        if (b != (-1)) goto L35;
        File r2 = new File("/proc/" + l() + "/limits");
        if (r2.exists() == false) goto L35;
        if (r2.isFile() == false) goto L35;
        if (r2.canRead() == false) goto L35;
        BufferedReader r3 = null;
        BufferedReader r5 = new BufferedReader(new InputStreamReader(new FileInputStream(r2)));     // Catch: Throwable -> L27 Exception -> L29
    L39:
        String r4 = r5.readLine();     // Catch: Throwable -> L23 Exception -> L25
        if (r4 == null) goto L21;
        if (r4.startsWith("Max open files") == false) goto L21;
        String[] r0 = r4.substring(14).trim().replaceAll("\\s{1,}", " ").split(" ");     // Catch: Throwable -> L23 Exception -> L25
        if (r0.length != 3) goto L19;
        b = Integer.parseInt(r0[0]);     // Catch: Throwable -> L23 Exception -> L25
    L22:
        t(r5);
        goto L35
    L19:
        m.d("FdsController", "getMaxFDCount, wrong value: " + r4, new Object[0]);     // Catch: Throwable -> L23 Exception -> L25
    L21:
        if (r4 != null) goto L39;
    L25:
        e = e;
        r3 = r5;
    L30:
        m.c("FdsController", "getMaxFDCount failed", e, new Object[0]);     // Catch: Throwable -> L27
        t(r3);
    L23:
        th = th;
        r3 = r5;
    L32:
        t(r3);
        throw th;
    L29:
        e = e;
    L27:
        th = th;
    L35:
        return b;
    }

    private static int l() {
        if (a != (-1)) goto L6;
        a = Process.myPid();
    L6:
        return a;
    }

    private static /* synthetic */ void m(a r0, HashMap r1) {
        r0.onSuccess(r1);
    }

    private static /* synthetic */ void n(final a r10) {
        final HashMap r0 = new HashMap();
        File r1 = j();
        if (r1 != null) goto L44;
    L8:
        File[] r2 = null;
    L9:
        if (r2 != null) goto L11;
    L40:
        u.W(new h(r10, r0));
        return;
    L11:
        if (r2.length <= 0) goto L40;
        int r4 = r2.length;     // Catch: Exception -> L38
        int r5 = 0;
    L13:
        if (r5 >= r4) goto L40;
        File r6 = r2[r5];     // Catch: Exception -> L38
        if (r6.exists() == false) goto L37;
        String r7 = new File(r6.getAbsolutePath()).getCanonicalPath();     // Catch: Exception -> L38
        if (Build.VERSION.SDK_INT < 26) goto L23;
        if (com.yy.base.fdutils.a.a(com.vungle.ads.internal.util.f.a(r6)) == false) goto L23;
        r7 = c.a(b.a(com.vungle.ads.internal.util.f.a(r6)));     // Catch: Exception -> L38
    L23:
        if (p1.E(r7) == true) goto L37;
        int r8 = r7.indexOf(":");     // Catch: Exception -> L38
        if (r8 < 0) goto L27;
        r7 = r7.substring(0, r8);     // Catch: Exception -> L38
    L27:
        int r9 = 1;
        if (r0.containsKey(r7) == false) goto L35;
        int r11 = ((Integer) r0.get(r7)).intValue() + 1;     // Catch: Exception -> L38
        if (r11 <= 0) goto L33;
        r9 = r11;
    L33:
        int r12 = Integer.valueOf(r9);     // Catch: Exception -> L38
    L34:
        r0.put(r7, r12);     // Catch: Exception -> L38
        goto L37
    L35:
        r12 = 1;     // Catch: Exception -> L38
    L37:
        r5 = r5 + 1;
    L38:
        e = move-exception;
        m.e("FdsController", e);
        goto L40
    L44:
        r2 = r1.listFiles();     // Catch: Exception -> L6
    L6:
        e = move-exception;
        m.c("FdsController", "", e, new Object[0]);
        goto L8
    }

    private static /* synthetic */ void o(a r4, HashMap r5) {
        if (r5 != null) goto L5;
    L6:
        r4.onSuccess("");
    L17:
        StringBuilder r1 = new StringBuilder("fdsWatch:");     // Catch: Throwable -> L13
        Iterator r6 = r5.entrySet().iterator();     // Catch: Throwable -> L13
    L9:
        if (r6.hasNext() == false) goto L11;
        Map.Entry r2 = (Map.Entry) r6.next();     // Catch: Throwable -> L13
        r1.append("fdname = ");     // Catch: Throwable -> L13
        r1.append((String) r2.getKey());     // Catch: Throwable -> L13
        r1.append(" , fdcount = ");     // Catch: Throwable -> L13
        r1.append(r2.getValue());     // Catch: Throwable -> L13
        r1.append("\n");     // Catch: Throwable -> L13
        goto L9
    L11:
        r4.onSuccess(r1.toString());     // Catch: Throwable -> L13
    L15:
        r4.onSuccess("");
        return;
    L13:
        th = move-exception;
        m.e("FdsController", th);
        goto L15
    L5:
        if (r5.size() > 0) goto L17;
        goto L6
    }

    private static /* synthetic */ void p(a r0, File[] r1) {
        r0.onSuccess(Integer.valueOf(r1.length));
    }

    private static /* synthetic */ void q(a r1) {
        r1.onSuccess(0);
    }

    private static /* synthetic */ void r(final a r4) {
        File r0 = j();
        if (r0 != null) goto L15;
    L8:
        final File[] r1 = null;
    L9:
        if (r1 != null) goto L11;
    L13:
        u.W(new f(r4));
        return;
    L11:
        if (r1.length <= 0) goto L13;
        u.W(new e(r4, r1));
        return;
    L15:
        r1 = r0.listFiles();     // Catch: Exception -> L6
    L6:
        e = move-exception;
        m.c("FdsController", "", e, new Object[0]);
        goto L8
    }

    public static String s() {
        return w1.c0(com.yy.base.g.b, "/proc/" + l() + "/limits");
    }

    private static void t(Closeable r3) {
        r3.close();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        m.c("FdsController", "safeClose failed", e, new Object[0]);
    }
}
