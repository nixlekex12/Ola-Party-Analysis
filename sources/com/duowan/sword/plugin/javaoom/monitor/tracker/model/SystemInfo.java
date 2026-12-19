package com.duowan.sword.plugin.javaoom.monitor.tracker.model;

import android.os.Build;
import android.text.TextUtils;
import com.duowan.sword.plugin.s;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.j;
import kotlin.collections.r;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class SystemInfo {

    @NotNull
    public static final SystemInfo a = null;

    @NotNull
    private static final Regex b = null;

    @NotNull
    private static final Regex c = null;

    @NotNull
    private static final Regex d = null;

    @NotNull
    private static final Regex e = null;

    @NotNull
    private static final Regex f = null;

    @NotNull
    private static final Regex g = null;

    @NotNull
    private static final Regex h = null;

    @NotNull
    private static final Regex i = null;

    @NotNull
    private static c j;

    @NotNull
    private static c k;

    @NotNull
    private static b l;

    @NotNull
    private static b m;

    @NotNull
    private static a n;

    @NotNull
    private static a o;
    private static boolean p;

    @Metadata
    public static final class a {
        private long a;
        private long b;
        private long c;
        private long d;
        private float e;

        public a() {
            this(0, 0, 0, 0, 0.0f, 31, null);
        }

        public a(long r1, long r3, long r5, long r7, float r9) {
            this.a = r1;
            this.b = r3;
            this.c = r5;
            this.d = r7;
            this.e = r9;
        }

        public /* synthetic */ a(long r10, long r12, long r14, long r16, float r18, int r19, DefaultConstructorMarker r20) {
            long r1 = 0;
            if ((r19 & 1) == 0) goto L5;
            long r3 = 0;
        L7:
            if ((r19 & 2) == 0) goto L9;
            long r5 = 0;
        L11:
            if ((r19 & 4) == 0) goto L13;
            long r7 = 0;
        L15:
            if ((r19 & 8) != 0) goto L19;
            r1 = r16;
        L19:
            if ((r19 & 16) == 0) goto L21;
            float r0 = 0.0f;
        L22:
            this(r3, r5, r7, r1, r0);
            return;
        L21:
            r0 = r18;
            goto L22
        L13:
            r7 = r14;
            goto L15
        L9:
            r5 = r12;
            goto L11
        L5:
            r3 = r10;
            goto L7
        }

        public final long a() {
            return this.c;
        }

        public final long b() {
            return this.a;
        }

        public final float c() {
            return this.e;
        }

        public final long d() {
            return this.b;
        }

        public final long e() {
            return this.d;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof a) == true) goto L8;
            return false;
        L8:
            a r9 = (a) r8;
            if (this.a == r9.a) goto L12;
            return false;
        L12:
            if (this.b == r9.b) goto L15;
            return false;
        L15:
            if (this.c == r9.c) goto L18;
            return false;
        L18:
            if (this.d == r9.d) goto L21;
            return false;
        L21:
            if (Intrinsics.c(Float.valueOf(this.e), Float.valueOf(r9.e)) == true) goto L23;
            return false;
        L23:
            return true;
        }

        public final void f(long r1) {
            this.c = r1;
        }

        public final void g(long r1) {
            this.a = r1;
        }

        public final void h(float r1) {
            this.e = r1;
        }

        public int hashCode() {
            return (((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31) + Float.floatToIntBits(this.e);
        }

        public final void i(long r1) {
            this.b = r1;
        }

        public final void j(long r1) {
            this.d = r1;
        }

        @NotNull
        public String toString() {
            return "JavaHeap(max=" + this.a + ", total=" + this.b + ", free=" + this.c + ", used=" + this.d + ", rate=" + this.e + ")";
        }
    }

    @Metadata
    public static final class b {
        private int a;
        private int b;
        private int c;
        private int d;
        private int e;
        private float f;

        public b() {
            this(0, 0, 0, 0, 0, 0.0f, 63, null);
        }

        public b(int r1, int r2, int r3, int r4, int r5, float r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
        }

        public /* synthetic */ b(int r5, int r6, int r7, int r8, int r9, float r10, int r11, DefaultConstructorMarker r12) {
            int r0 = 0;
            if ((r11 & 1) == 0) goto L5;
            int r13 = 0;
        L7:
            if ((r11 & 2) == 0) goto L9;
            int r1 = 0;
        L11:
            if ((r11 & 4) == 0) goto L13;
            int r2 = 0;
        L15:
            if ((r11 & 8) == 0) goto L17;
            int r3 = 0;
        L19:
            if ((r11 & 16) != 0) goto L23;
            r0 = r9;
        L23:
            if ((r11 & 32) == 0) goto L25;
            float r14 = 0.0f;
        L26:
            this(r13, r1, r2, r3, r0, r14);
            return;
        L25:
            r14 = r10;
            goto L26
        L17:
            r3 = r8;
            goto L19
        L13:
            r2 = r7;
            goto L15
        L9:
            r1 = r6;
            goto L11
        L5:
            r13 = r5;
            goto L7
        }

        public final int a() {
            return this.c;
        }

        public final int b() {
            return this.e;
        }

        public final int c() {
            return this.b;
        }

        public final int d() {
            return this.d;
        }

        public final float e() {
            return this.f;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof b) == true) goto L8;
            return false;
        L8:
            b r6 = (b) r5;
            if (this.a == r6.a) goto L12;
            return false;
        L12:
            if (this.b == r6.b) goto L15;
            return false;
        L15:
            if (this.c == r6.c) goto L18;
            return false;
        L18:
            if (this.d == r6.d) goto L21;
            return false;
        L21:
            if (this.e == r6.e) goto L24;
            return false;
        L24:
            if (Intrinsics.c(Float.valueOf(this.f), Float.valueOf(r6.f)) == true) goto L26;
            return false;
        L26:
            return true;
        }

        public final int f() {
            return this.a;
        }

        public final void g(int r1) {
            this.c = r1;
        }

        public final void h(int r1) {
            this.e = r1;
        }

        public int hashCode() {
            return (((((((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + Float.floatToIntBits(this.f);
        }

        public final void i(int r1) {
            this.b = r1;
        }

        public final void j(int r1) {
            this.d = r1;
        }

        public final void k(float r1) {
            this.f = r1;
        }

        public final void l(int r1) {
            this.a = r1;
        }

        @NotNull
        public String toString() {
            return "MemInfo(totalInKb=" + this.a + ", freeInKb=" + this.b + ", availableInKb=" + this.c + ", IONHeap=" + this.d + ", cmaTotal=" + this.e + ", rate=" + this.f + ")";
        }
    }

    @Metadata
    public static final class c {
        private int a;
        private int b;
        private int c;

        public c() {
            this(0, 0, 0, 7, null);
        }

        public c(int r1, int r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public /* synthetic */ c(int r2, int r3, int r4, int r5, DefaultConstructorMarker r6) {
            if ((r5 & 1) == 0) goto L6;
            r2 = 0;
        L6:
            if ((r5 & 2) == 0) goto L9;
            r3 = 0;
        L9:
            if ((r5 & 4) == 0) goto L11;
            r4 = 0;
        L11:
            this(r2, r3, r4);
        }

        public final int a() {
            return this.c;
        }

        public final int b() {
            return this.a;
        }

        public final int c() {
            return this.b;
        }

        public final void d(int r1) {
            this.c = r1;
        }

        public final void e(int r1) {
            this.a = r1;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof c) == true) goto L8;
            return false;
        L8:
            c r6 = (c) r5;
            if (this.a == r6.a) goto L12;
            return false;
        L12:
            if (this.b == r6.b) goto L15;
            return false;
        L15:
            if (this.c == r6.c) goto L17;
            return false;
        L17:
            return true;
        }

        public final void f(int r1) {
            this.b = r1;
        }

        public int hashCode() {
            return (((this.a * 31) + this.b) * 31) + this.c;
        }

        @NotNull
        public String toString() {
            return "ProcStatus(thread=" + this.a + ", vssInKb=" + this.b + ", rssInKb=" + this.c + ")";
        }
    }

    static {
        SystemInfo r0 = new SystemInfo();
        a = r0;
        b = new Regex("VmSize:\\s*(\\d+)\\s*kB");
        c = new Regex("VmRSS:\\s*(\\d+)\\s*kB");
        d = new Regex("Threads:\\s*(\\d+)\\s*");
        e = new Regex("MemTotal:\\s*(\\d+)\\s*kB");
        f = new Regex("MemFree:\\s*(\\d+)\\s*kB");
        g = new Regex("MemAvailable:\\s*(\\d+)\\s*kB");
        h = new Regex("CmaTotal:\\s*(\\d+)\\s*kB");
        i = new Regex("ION_heap:\\s*(\\d+)\\s*kB");
        int r4 = 0;
        int r5 = 0;
        int r6 = 0;
        j = new c(r4, r5, r6, 7, null);
        k = new c(0, 0, 0, 7, null);
        l = new b(0, 0, 0, 0, 0, 0.0f, 63, null);
        m = new b(0, r4, r5, r6, 0, 0.0f, 63, null);
        n = new a(0, 0, 0, 0, 0.0f, 31, null);
        o = new a(0, 0, 0, 0, 0.0f, 31, null);
        p = true;
        p = r0.q();
    }

    private SystemInfo() {
    }

    public static final /* synthetic */ Regex a() {
        return g;
    }

    public static final /* synthetic */ Regex b() {
        return h;
    }

    public static final /* synthetic */ Regex c() {
        return f;
    }

    public static final /* synthetic */ Regex d() {
        return i;
    }

    public static final /* synthetic */ Regex e() {
        return e;
    }

    public static final /* synthetic */ Regex f() {
        return c;
    }

    public static final /* synthetic */ Regex g() {
        return d;
    }

    public static final /* synthetic */ Regex h() {
        return b;
    }

    public static final /* synthetic */ int i(SystemInfo r0, Regex r1, String r2) {
        return r0.r(r1, r2);
    }

    private final void j(File r4, Charset r5, Function1<? super String, Unit> r6) {
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L4
        TextStreamsKt.c(new BufferedReader(new InputStreamReader(new FileInputStream(r4), r5)), r6);     // Catch: Throwable -> L4
        Object r7 = Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L4
    L6:
        Result.m829exceptionOrNullimpl(r7);
        return;
    L4:
        th = move-exception;
        Result.a r8 = Result.Companion;
        r7 = Result.m826constructorimpl(n.a(th));
        goto L6
    }

    static /* synthetic */ void k(SystemInfo r0, File r1, Charset r2, Function1 r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L5;
        r2 = kotlin.text.b.b;
    L5:
        r0.j(r1, r2, r3);
    }

    private final boolean q() {
        return j.B(t(), "arm64-v8a");
    }

    private final int r(Regex r1, String r2) {
        MatchResult r3 = r1.matchEntire(h.f1(r2).toString());
        if (r3 == null) goto L9;
        List<String> r4 = r3.b();
        if (r4 == null) goto L9;
        String r5 = (String) r.k0(r4, 1);
        if (r5 == null) goto L9;
        return Integer.parseInt(r5);
    L9:
        return 0;
    }

    private final String[] t() {
        String[] r0 = Build.SUPPORTED_ABIS;
        Intrinsics.checkNotNullExpressionValue(r0, "SUPPORTED_ABIS");
        if (r0.length != 0) goto L5;
        boolean r1 = true;
    L7:
        if ((!r1) == false) goto L9;
        Intrinsics.checkNotNullExpressionValue(r0, "{\n      Build.SUPPORTED_ABIS\n    }");
        return r0;
    L9:
        String r2 = Build.CPU_ABI2;
        if (TextUtils.isEmpty(r2) == true) goto L13;
        return new String[]{Build.CPU_ABI, r2};
    L13:
        return new String[]{Build.CPU_ABI};
    L5:
        r1 = false;
        goto L7
    }

    @NotNull
    public final a l() {
        return n;
    }

    @NotNull
    public final a m() {
        return o;
    }

    @NotNull
    public final b n() {
        return l;
    }

    @NotNull
    public final c o() {
        return j;
    }

    public final boolean p() {
        return p;
    }

    public final void s() {
        o = n;
        m = l;
        k = j;
        n = new a(0, 0, 0, 0, 0.0f, 31, null);
        j = new c(0, 0, 0, 7, null);
        l = new b(0, 0, 0, 0, 0, 0.0f, 63, null);
        n.g(Runtime.getRuntime().maxMemory());
        n.i(Runtime.getRuntime().totalMemory());
        n.f(Runtime.getRuntime().freeMemory());
        a r0 = n;
        r0.j(r0.d() - n.a());
        a r1 = n;
        r1.h((r1.e() * 1.0f) / n.b());
        k(this, new File("/proc/self/status"), null, SystemInfo$refresh$1.INSTANCE, 1, null);
        k(this, new File("/proc/meminfo"), null, SystemInfo$refresh$2.INSTANCE, 1, null);
        b r2 = l;
        r2.k((r2.a() * 1.0f) / l.f());
        s.f("OOMMonitor_SystemInfo", "----OOM Monitor Memory----", new Object[0]);
        float r5 = 100;
        s.f("OOMMonitor_SystemInfo", "[java] max:" + n.b() + " used ratio:" + ((int) (n.c() * r5)) + "%", new Object[0]);
        s.f("OOMMonitor_SystemInfo", "[proc] VmSize:" + j.c() + "kB VmRss:" + j.a() + "kB Threads:" + j.b(), new Object[0]);
        s.f("OOMMonitor_SystemInfo", "[meminfo] MemTotal:" + l.f() + "kB MemFree:" + l.c() + "kB MemAvailable:" + l.a() + "kB", new Object[0]);
        s.f("OOMMonitor_SystemInfo", "avaliable ratio:" + ((int) (l.e() * r5)) + "% CmaTotal:" + l.b() + "kB ION_heap:" + l.d() + "kB", new Object[0]);
    }
}
