package com.apm.insight.nativecrash;

import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.i;
import com.apm.insight.l.q;
import com.apm.insight.l.v;
import com.apm.insight.runtime.a.f;
import com.apm.insight.runtime.o;
import java.io.File;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public static int a() {
        return 6;
    }

    static /* synthetic */ String a(String r0) {
        return b(r0);
    }

    private static void a(String r4, String r5, String r6) {
        Iterator<ICrashCallback> r0 = o.a().d().iterator();
    L4:
        if (r0.hasNext() == false) goto L13;
        ICrashCallback r1 = r0.next();
        if ((r1 instanceof com.apm.insight.b) == true) goto L8;
        r1.onCrash(CrashType.NATIVE, r4, null);     // Catch: Throwable -> L11
        goto L4
    L8:
        ((com.apm.insight.b) r1).a(CrashType.NATIVE, r4, r6, r5);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        goto L4
    }

    @NonNull
    private static String b(String r6) {
        if (TextUtils.isEmpty(r6) == false) goto L6;
        return "";
    L6:
        if ("main".equalsIgnoreCase(r6) == true) goto L8;
        ThreadGroup r0 = Looper.getMainLooper().getThread().getThreadGroup();
        int r2 = r0.activeCount();
        Thread[] r3 = new Thread[r2 + (r2 / 2)];
        int r1 = r0.enumerate(r3);
        int r4 = 0;
    L10:
        if (r4 >= r1) goto L36;
        String r5 = r3[r4].getName();
        if (TextUtils.isEmpty(r5) == true) goto L21;
        if (r5.equals(r6) == true) goto L20;
        if (r5.startsWith(r6) == true) goto L20;
        if (r5.endsWith(r6) == false) goto L21;
    L20:
        return v.a(r3[r4].getStackTrace());
    L21:
        r4 = r4 + 1;
        goto L10
    L36:
        Iterator<Map.Entry<Thread, StackTraceElement[]>> r7 = Thread.getAllStackTraces().entrySet().iterator();     // Catch: Throwable -> L33
    L24:
        if (r7.hasNext() == false) goto L35;
        Map.Entry<Thread, StackTraceElement[]> r8 = r7.next();     // Catch: Throwable -> L33
        String r9 = r8.getKey().getName();     // Catch: Throwable -> L33
        if (r9.equals(r6) == true) goto L31;
        if (r9.startsWith(r6) == true) goto L31;
        if (r9.endsWith(r6) == false) goto L24;
    L31:
        return v.a(r8.getValue());
    L35:
        return "";
    L33:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        goto L35
    L8:
        return v.a(Looper.getMainLooper().getThread().getStackTrace());
    }

    @Keep
    public static void onNativeCrash(final String r11) {
        final long r2 = System.currentTimeMillis();
        q.a("[onNativeCrash] enter");
        com.apm.insight.k.b.a().b();     // Catch: Throwable -> L15
        final File r5 = com.apm.insight.l.o.e(new File(com.apm.insight.l.o.a(), i.f()));     // Catch: Throwable -> L15
        com.apm.insight.entity.a r6 = f.a().a(CrashType.NATIVE, null, new AnonymousClass1(r11, r5, r2), true);     // Catch: Throwable -> L15
        JSONObject r7 = r6.h();     // Catch: Throwable -> L15
        if (r7 == null) goto L12;
        if (r7.length() == 0) goto L12;
        long r8 = System.currentTimeMillis();     // Catch: Throwable -> L15
        long r3 = r8 - r2;
        r7.put("java_end", r8);     // Catch: Throwable -> L31
        r6.b("crash_cost", String.valueOf(r3));     // Catch: Throwable -> L31
        r6.a("crash_cost", String.valueOf(r3 / 1000));     // Catch: Throwable -> L31
    L10:
        File r0 = new File(r5.getAbsolutePath() + ".tmp");     // Catch: Throwable -> L15
        com.apm.insight.l.i.a(r0, r7, false);     // Catch: Throwable -> L15
        r0.renameTo(r5);     // Catch: Throwable -> L15
    L12:
        if (o.a().d().isEmpty() == true) goto L41;
        File r1 = new File(com.apm.insight.l.o.a(), i.f());     // Catch: Throwable -> L22
        e r4 = new e(r1);     // Catch: Throwable -> L22
        r4.b(r1);     // Catch: Throwable -> L22
        String r9 = r4.c();     // Catch: Throwable -> L22
        String r10 = r4.a();     // Catch: Throwable -> L22
    L20:
        a(r9, r10, r11);     // Catch: Throwable -> L22
        return;
    L41:
        return;
    L22:
        a("", null, r11);
        return;
    L15:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);     // Catch: Throwable -> L24
        if (o.a().d().isEmpty() == true) goto L42;
        File r12 = new File(com.apm.insight.l.o.a(), i.f());     // Catch: Throwable -> L22
        e r13 = new e(r12);     // Catch: Throwable -> L22
        r13.b(r12);     // Catch: Throwable -> L22
        r9 = r13.c();     // Catch: Throwable -> L22
        r10 = r13.a();     // Catch: Throwable -> L22
        goto L20
    L42:
        return;
    L24:
        th = move-exception;
    L29:
        a("", null, r11);
    L30:
        throw th;
    L26:
        if (o.a().d().isEmpty() == true) goto L30;
        File r14 = new File(com.apm.insight.l.o.a(), i.f());     // Catch: Throwable -> L29
        e r15 = new e(r14);     // Catch: Throwable -> L29
        r15.b(r14);     // Catch: Throwable -> L29
        a(r15.c(), r15.a(), r11);     // Catch: Throwable -> L29
        goto L30
    }
}
