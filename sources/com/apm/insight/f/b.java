package com.apm.insight.f;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.CrashType;
import com.apm.insight.entity.c;
import com.apm.insight.k.g;
import com.apm.insight.l.q;
import com.apm.insight.l.v;
import com.apm.insight.runtime.a.f;
import com.apm.insight.runtime.p;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    @Nullable
    private static String a(StackTraceElement[] r2, int r3) {
        if (r2 != null) goto L4;
        return null;
    L4:
        if (r2.length <= 0) goto L15;
        StringBuilder r0 = new StringBuilder();
    L8:
        if (r3 >= r2.length) goto L11;
        v.a(r2[r3], r0);
        r3 = r3 + 1;
        goto L8
    L11:
        return r0.toString();
    L15:
        return null;
    }

    static /* synthetic */ void a(Object r0, Throwable r1, String r2, boolean r3, Map r4, String r5) {
        b(r0, r1, r2, r3, r4, r5);
    }

    public static void a(final Object r10, final Throwable r11, final String r12, final boolean r13, final Map<String, String> r14, final String r15, @NonNull final String r16) {
        p.b().a(new AnonymousClass2(r10, r11, r12, r13, r14, r15, r16));     // Catch: Throwable -> L4
        return;
    }

    public static void a(Throwable r1, String r2, boolean r3) {
        a(r1, r2, r3, "core_exception_monitor");
    }

    public static void a(Throwable r1, String r2, boolean r3, @NonNull String r4) {
        a(r1, r2, r3, null, r4);
    }

    public static void a(final Throwable r8, final String r9, final boolean r10, final Map<String, String> r11, @NonNull final String r12) {
        p.b().a(new AnonymousClass1(r8, r9, r10, r11, r12));     // Catch: Throwable -> L4
        return;
    }

    private static void a(Map<String, String> r4, c r5) {
        JSONObject r0 = new JSONObject();     // Catch: Throwable -> L10
        if (r4 == null) goto L14;
        Iterator<String> r1 = r4.keySet().iterator();     // Catch: Throwable -> L10
    L6:
        if (r1.hasNext() == false) goto L8;
        String r2 = r1.next();     // Catch: Throwable -> L10
        r0.put(r2, r4.get(r2));     // Catch: Throwable -> L10
        goto L6
    L8:
        r5.a("custom", r0);     // Catch: Throwable -> L10
        return;
    L14:
        return;
    }

    static /* synthetic */ void a(StackTraceElement[] r0, int r1, String r2, String r3, String r4, Map r5) {
        b(r0, r1, r2, r3, r4, r5);
    }

    public static void a(final StackTraceElement[] r8, final int r9, @Nullable final String r10, final String r11, final Map<String, String> r12) {
        p.b().a(new AnonymousClass3(r8, r9, r10, r11, r12));     // Catch: Throwable -> L4
        return;
    }

    private static void b(Object r7, Throwable r8, String r9, boolean r10, Map<String, String> r11, @NonNull String r12) {
        c(r7, r8, r9, r10, r11, "EnsureNotReachHere", r12);
    }

    static /* synthetic */ void b(Object r0, Throwable r1, String r2, boolean r3, Map r4, String r5, String r6) {
        c(r0, r1, r2, r3, r4, r5, r6);
    }

    private static void b(StackTraceElement[] r9, int r10, @Nullable String r11, String r12, @NonNull String r13, Map<String, String> r14) {
        if (r9 == null) goto L19;
    L14:
        th = move-exception;
        q.b(th);
        return;
    L4:
        if (r9.length <= (r10 + 1)) goto L20;
        StackTraceElement r2 = r9[r10];     // Catch: Throwable -> L14
        if (r2 != null) goto L9;
        return;
    L9:
        String r3 = a(r9, r10);     // Catch: Throwable -> L14
        if (TextUtils.isEmpty(r3) == false) goto L12;
        return;
    L12:
        c r15 = c.a(r2, r3, r11, Thread.currentThread().getName(), true, r12, r13);     // Catch: Throwable -> L14
        a(r14, r15);     // Catch: Throwable -> L14
        f.a().a(CrashType.ENSURE, r15);     // Catch: Throwable -> L14
        g.a(r15);     // Catch: Throwable -> L14
        q.b("[report] " + r11);     // Catch: Throwable -> L14
        return;
    L20:
        return;
    }

    private static void c(Object r9, Throwable r10, String r11, boolean r12, Map<String, String> r13, String r14, @NonNull String r15) {
        if (r10 != null) goto L18;
        return;
    L18:
        StackTraceElement[] r0 = r10.getStackTrace();     // Catch: Throwable -> L15
        StackTraceElement r2 = r0[0];     // Catch: Throwable -> L15
        if (r2 != null) goto L7;
        return;
    L7:
        String r3 = v.a(r10);     // Catch: Throwable -> L15
        if (TextUtils.isEmpty(r3) == false) goto L10;
        return;
    L10:
        c r16 = c.a(r2, r3, r11, Thread.currentThread().getName(), r12, r14, r15);     // Catch: Throwable -> L15
        if (r9 == null) goto L13;
        r16.a("exception_line_num", com.apm.insight.entity.b.a(r9, r10, r0));     // Catch: Throwable -> L15
    L13:
        a(r13, r16);     // Catch: Throwable -> L15
        f.a().a(CrashType.ENSURE, r16);     // Catch: Throwable -> L15
        g.a(r9, r16);     // Catch: Throwable -> L15
        q.b("[reportException] " + r11);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        q.b(th);
    }
}
