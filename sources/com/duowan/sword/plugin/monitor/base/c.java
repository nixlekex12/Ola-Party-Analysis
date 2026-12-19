package com.duowan.sword.plugin.monitor.base;

import android.os.Build;
import android.os.Debug;
import android.text.TextUtils;
import com.apm.insight.l.y;
import com.duowan.sword.plugin.s;
import com.duowan.sword.plugin.t;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.h;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class c {

    @NotNull
    private static final Regex a = null;

    @NotNull
    private static final Regex b = null;

    @NotNull
    private static final Regex c = null;

    @JvmField
    @NotNull
    public static e d;

    @JvmField
    @NotNull
    public static a e;

    @JvmField
    @NotNull
    public static d f;

    @JvmField
    @NotNull
    public static f g;

    @JvmField
    public static int h;

    @Nullable
    private static File i;

    @Nullable
    private static File j;

    static {
        a = new Regex("VmSize:\\s*(\\d+)\\s*kB");
        b = new Regex("VmRSS:\\s*(\\d+)\\s*kB");
        c = new Regex("Threads:\\s*(\\d+)\\s*");
        d = new e(0, 0, 0, 7, null);
        e = new a(0, 0, 0, 0, 0.0f, 31, null);
        f = new d(0, 0, 0, 0, 0, 0, 0, 0, 255, null);
        g = new f(0, 0, 0, false, 15, null);
    }

    public static /* synthetic */ boolean a(File r0, String r1) {
        return c(r0, r1);
    }

    public static final int b() {
        h = 0;
        Result.a r1 = Result.Companion;     // Catch: Throwable -> L14
        if (j != null) goto L6;
        j = new File("/proc/self/fd");     // Catch: Throwable -> L14
    L6:
        File r2 = j;     // Catch: Throwable -> L14
        if (r2 == null) goto L11;
        File[] r3 = r2.listFiles(new b());     // Catch: Throwable -> L14
        if (r3 == null) goto L11;
        int r4 = r3.length;     // Catch: Throwable -> L14
    L12:
        Object r5 = Result.m826constructorimpl(Integer.valueOf(r4));     // Catch: Throwable -> L14
    L17:
        if (Result.m832isFailureimpl(r5) == false) goto L19;
        r5 = 0;
    L19:
        int r0 = ((Number) r5).intValue();
        h = r0;
        return r0;
    L11:
        r4 = 0;
    L14:
        th = move-exception;
        Result.a r6 = Result.Companion;
        r5 = Result.m826constructorimpl(n.a(th));
        goto L17
    }

    private static final boolean c(File r0, String r1) {
        return TextUtils.isDigitsOnly(r1);
    }

    @NotNull
    public static final a d() {
        a r12 = new a(0, 0, 0, 0, 0.0f, 31, null);
        long r0 = Runtime.getRuntime().maxMemory();
        long r2 = Segment.SHARE_MINIMUM;
        r12.a = r0 / r2;
        r12.b = Runtime.getRuntime().totalMemory() / r2;
        long r1 = Runtime.getRuntime().freeMemory() / r2;
        r12.c = r1;
        long r3 = r12.b - r1;
        r12.d = r3;
        r12.e = (r3 * 1.0f) / r12.a;
        e = r12;
        return r12;
    }

    @NotNull
    public static final d e() {
        d r14 = new d(0, 0, 0, 0, 0, 0, 0, 0, 255, null);
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L13
        Debug.MemoryInfo r1 = new Debug.MemoryInfo();     // Catch: Throwable -> L13
        Debug.getMemoryInfo(r1);     // Catch: Throwable -> L13
        if (Build.VERSION.SDK_INT < 23) goto L8;
        String r2 = y.a(r1, "summary.java-heap");     // Catch: Throwable -> L13
        Intrinsics.checkNotNullExpressionValue(r2, "mi.getMemoryStat(\"summary.java-heap\")");     // Catch: Throwable -> L13
        d r3 = r14;
        r3.b = Long.parseLong(r2);     // Catch: Throwable -> L11
        String r4 = y.a(r1, "summary.native-heap");     // Catch: Throwable -> L11
        Intrinsics.checkNotNullExpressionValue(r4, "mi.getMemoryStat(\"summary.native-heap\")");     // Catch: Throwable -> L11
        r3.c = Long.parseLong(r4);     // Catch: Throwable -> L11
        String r5 = y.a(r1, "summary.code");     // Catch: Throwable -> L11
        Intrinsics.checkNotNullExpressionValue(r5, "mi.getMemoryStat(\"summary.code\")");     // Catch: Throwable -> L11
        r3.d = Long.parseLong(r5);     // Catch: Throwable -> L11
        String r6 = y.a(r1, "summary.stack");     // Catch: Throwable -> L11
        Intrinsics.checkNotNullExpressionValue(r6, "mi.getMemoryStat(\"summary.stack\")");     // Catch: Throwable -> L11
        r3.e = Long.parseLong(r6);     // Catch: Throwable -> L11
        String r7 = y.a(r1, "summary.graphics");     // Catch: Throwable -> L11
        Intrinsics.checkNotNullExpressionValue(r7, "mi.getMemoryStat(\"summary.graphics\")");     // Catch: Throwable -> L11
        r3.f = Long.parseLong(r7);     // Catch: Throwable -> L11
        String r8 = y.a(r1, "summary.system");     // Catch: Throwable -> L11
        Intrinsics.checkNotNullExpressionValue(r8, "mi.getMemoryStat(\"summary.system\")");     // Catch: Throwable -> L11
        r3.g = Long.parseLong(r8);     // Catch: Throwable -> L11
        String r9 = y.a(r1, "summary.total-pss");     // Catch: Throwable -> L11
        Intrinsics.checkNotNullExpressionValue(r9, "mi.getMemoryStat(\"summary.total-pss\")");     // Catch: Throwable -> L11
        r3.a = Long.parseLong(r9);     // Catch: Throwable -> L11
        String r10 = y.a(r1, "summary.total-swap");     // Catch: Throwable -> L11
        Intrinsics.checkNotNullExpressionValue(r10, "mi.getMemoryStat(\"summary.total-swap\")");     // Catch: Throwable -> L11
        r3.h = Long.parseLong(r10);     // Catch: Throwable -> L11
    L9:
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L11
    L16:
        f = r3;
        return r3;
    L8:
        r3 = r14;
        r3.b = r1.dalvikPrivateDirty;     // Catch: Throwable -> L11
        r3.c = r1.nativePrivateDirty;     // Catch: Throwable -> L11
        r3.g = (r1.getTotalPss() - r1.getTotalPrivateDirty()) - r1.getTotalPrivateClean();     // Catch: Throwable -> L11
        r3.a = r1.getTotalPss();     // Catch: Throwable -> L11
    L11:
        th = th;
    L15:
        Result.a r11 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
    L13:
        th = th;
        r3 = r14;
        goto L15
    }

    @NotNull
    public static final e f() {
        e r9 = new e(0, 0, 0, 7, null);
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L35
        if (i != null) goto L6;
        i = new File("/proc/self/status");     // Catch: Throwable -> L35
    L6:
        File r1 = i;     // Catch: Throwable -> L35
        Unit r2 = null;
        if (r1 == null) goto L33;
        Charset r3 = kotlin.text.b.b;     // Catch: Throwable -> L35
        Reader r4 = new InputStreamReader(new FileInputStream(r1), r3);     // Catch: Throwable -> L35
        if ((r4 instanceof BufferedReader) == false) goto L12;
        BufferedReader r5 = (BufferedReader) r4;     // Catch: Throwable -> L35
    L42:
        Iterator<String> r6 = TextStreamsKt.d(r5).iterator();     // Catch: Throwable -> L28
    L15:
        if (r6.hasNext() == false) goto L25;
        String r7 = r6.next();     // Catch: Throwable -> L28
        if (h.P(r7, "VmSize", false, 2, null) == true) goto L18;
        if (h.P(r7, "VmRSS", false, 2, null) == true) goto L21;
        if (h.P(r7, "Threads", false, 2, null) == false) goto L15;
        r9.c = g(c, r7);     // Catch: Throwable -> L28
        goto L15
    L21:
        r9.b = g(b, r7);     // Catch: Throwable -> L28
        goto L15
    L18:
        r9.a = g(a, r7);     // Catch: Throwable -> L28
        goto L15
    L25:
        Unit r8 = Unit.a;     // Catch: Throwable -> L28
        kotlin.io.b.a(r5, null);     // Catch: Throwable -> L35
        r2 = Unit.a;     // Catch: Throwable -> L35
        goto L33
    L28:
        th = move-exception;
        throw th;     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        kotlin.io.b.a(r5, th);     // Catch: Throwable -> L35
        throw th;     // Catch: Throwable -> L35
    L12:
        r5 = new BufferedReader(r4, Segment.SIZE);     // Catch: Throwable -> L35
    L33:
        Result.m826constructorimpl(r2);     // Catch: Throwable -> L35
    L37:
        d = r9;
        return r9;
    L35:
        th = move-exception;
        Result.a r10 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
        goto L37
    }

    private static final long g(Regex r0, String r1) {
        MatchResult r2 = r0.matchEntire(h.f1(r1).toString());
        if (r2 == null) goto L9;
        List<String> r3 = r2.b();
        if (r3 == null) goto L9;
        String r4 = (String) r.k0(r3, 1);
        if (r4 == null) goto L9;
        return Long.parseLong(r4);
    L9:
        return 0;
    }

    public static final void h() {
        d();
        f();
        b();
        if (t.g() == true) goto L6;
        s.f("Monitor.SystemInfo", "----Monitor Memory----", new Object[0]);
        a r1 = e;
        s.f("Monitor.SystemInfo", "[java] max:" + r1.a + " used ratio:" + ((int) (r1.e * 100)) + "%", new Object[0]);
        e r2 = d;
        s.f("Monitor.SystemInfo", "[proc] Threads:" + r2.c + " FDs:" + h + " VmSize:" + r2.a + "kB VmRss:" + r2.b + "kB", new Object[0]);
        return;
    }
}
