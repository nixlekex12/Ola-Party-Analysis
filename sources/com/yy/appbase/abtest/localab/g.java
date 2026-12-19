package com.yy.appbase.abtest.localab;

import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.s1;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class g {

    @NotNull
    public static final g a = null;

    @NotNull
    private static final Random b = null;

    @NotNull
    private static final ConcurrentHashMap<e, a> c = null;
    private static long d;

    private static final class a {

        @Nullable
        private volatile LocalAB a;
        private volatile boolean b;
        private volatile boolean c;

        public a(@Nullable LocalAB r1, boolean r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public /* synthetic */ a(LocalAB r2, boolean r3, boolean r4, int r5, DefaultConstructorMarker r6) {
            if ((r5 & 2) == 0) goto L6;
            r3 = false;
        L6:
            if ((r5 & 4) == 0) goto L8;
            r4 = false;
        L8:
            this(r2, r3, r4);
        }

        @Nullable
        public final LocalAB a() {
            return this.a;
        }

        public final boolean b() {
            return this.c;
        }

        public final boolean c() {
            return this.b;
        }

        public final void d(boolean r1) {
            this.c = r1;
        }

        public final void e(boolean r1) {
            this.b = r1;
        }

        public final void f(@Nullable LocalAB r1) {
            this.a = r1;
        }
    }

    static {
        a = new g();
        b = new Random();
        c = new ConcurrentHashMap();
    }

    private g() {
    }

    private final synchronized void a() {
        monitor-enter(this);
        long r0 = System.currentTimeMillis();     // Catch: Throwable -> L14
        if (s1.r(r0, d) == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        d = r0;     // Catch: Throwable -> L14
        Iterator<Map.Entry<e, a>> r1 = c.entrySet().iterator();     // Catch: Throwable -> L14
    L9:
        if (r1.hasNext() == false) goto L12;
        Map.Entry<e, a> r2 = r1.next();     // Catch: Throwable -> L14
        e r3 = r2.getKey();     // Catch: Throwable -> L14
        r2.getValue().d(false);     // Catch: Throwable -> L14
        goto L9
    L12:
        monitor-exit(this);
        return;
    L14:
        th = move-exception;
        throw th;
    }

    @JvmStatic
    @NotNull
    public static final Random b() {
        return b;
    }

    @JvmStatic
    @NotNull
    public static final LocalAB c(@NotNull e r13) {
        Intrinsics.checkNotNullParameter(r13, "key");
        a r0 = a.d(r13);
        LocalAB r1 = r0.a();
        if (r1 != null) goto L41;
        if (r13.d() > 0) goto L9;
        m.w("LocalPercent", "getTest key: " + r13 + " none, 总流量小于等于0", new Object[0]);
    L7:
        r1 = LocalAB.NONE;
    L37:
        if (r1 != null) goto L39;
        r1 = LocalAB.NONE;
    L39:
        r0.f(r1);
    L43:
        g r2 = a;
        r2.h(r13, r0);
        r2.j(r13, r0);
        return r1;
    L9:
        if (r13.d() < 100) goto L11;
    L10:
        boolean r5 = true;
    L18:
        if (r5 == false) goto L7;
        if (r13.a().isEmpty() == false) goto L23;
        m.w("LocalPercent", "getTest key: " + r13 + " none, 命中区间未定义", new Object[0]);
        goto L7
    L23:
        int r6 = b.nextInt(100);
        Iterator<d> r7 = r13.a().iterator();
        int r9 = 0;
    L25:
        if (r7.hasNext() == false) goto L37;
        d r10 = r7.next();
        int r11 = (r10.b() + r9) - 1;
        if (r9 > r6) goto L30;
        if (r6 > r11) goto L30;
        boolean r12 = true;
    L31:
        if (r12 == true) goto L33;
        r9 = r9 + r10.b();
        goto L25
    L33:
        if (com.yy.base.g.f == false) goto L35;
        m.l("LocalPercent", "getTest key: " + r13 + " hit: " + r6 + " 命中: " + r10 + ", left: " + r9 + ", right: " + r11, new Object[0]);
    L35:
        r1 = r10.a();
    L30:
        r12 = false;
        goto L31
    L11:
        int r8 = b.nextInt(100);
        if (com.yy.base.g.f == false) goto L15;
        m.l("LocalPercent", "getTest key: " + r13 + " hit: " + r8 + " total: " + r13.d(), new Object[0]);
    L15:
        if (r8 < r13.d()) goto L10;
        r5 = false;
        goto L18
    L41:
        if (com.yy.base.g.f == false) goto L43;
        m.l("LocalPercent", "getTest key: " + r13 + " 直接从缓存读取", new Object[0]);
        goto L43
    }

    private final a d(e r14) {
        a r0 = c.get(r14);
        if (r0 != null) goto L12;
        String r15 = d1.p(r14.toString(), "");
        Intrinsics.checkNotNullExpressionValue(r15, "testValue");
        if (r15.length() <= 0) goto L7;
        boolean r1 = true;
    L8:
        if (r1 == false) goto L11;
        return new a(LocalAB.Companion.a(r15), true, false, 4, null);
    L11:
        return new a(null, false, false, 6, null);
    L7:
        r1 = false;
        goto L8
    L12:
        return r0;
    }

    @JvmStatic
    public static final boolean e(@NotNull e r1) {
        Intrinsics.checkNotNullParameter(r1, "key");
        if (c(r1) != LocalAB.A) goto L5;
        return true;
    L5:
        return false;
    }

    @JvmStatic
    public static final boolean f(@NotNull e r1) {
        Intrinsics.checkNotNullParameter(r1, "key");
        if (c(r1) != LocalAB.B) goto L5;
        return true;
    L5:
        return false;
    }

    @JvmStatic
    public static final boolean g(@NotNull e r1) {
        Intrinsics.checkNotNullParameter(r1, "key");
        if (c(r1) != LocalAB.C) goto L5;
        return true;
    L5:
        return false;
    }

    private final void h(e r2, a r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        c.put(r2, r3);
        if (r3.c() == true) goto L8;
        r3.e(true);
        d1.y(r2.toString(), String.valueOf(r3.a()));
        return;
    }

    @JvmStatic
    public static final int i(int r1) {
        return b.nextInt(r1);
    }

    private final void j(e r3, a r4) {
        if (r4 == null) goto L4;
        LocalAB r0 = r4.a();
    L5:
        if (r0 != null) goto L7;
        return;
    L7:
        if (r4.a() == LocalAB.NONE) goto L15;
        a();
        if (r4.b() == true) goto L16;
        r4.d(true);
        i.E(r3.b(), String.valueOf(r4.a()));
        return;
    L16:
        return;
    L15:
        return;
    L4:
        r0 = null;
        goto L5
    }
}
