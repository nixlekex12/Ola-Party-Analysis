package com.yy.appbase.push;

import com.yy.base.utils.d1;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class PushShowLimitManager {

    @NotNull
    public static final PushShowLimitManager a = null;
    private static long b;

    @Nullable
    private static String c;
    private static long d;

    @NotNull
    private static final List<String> e = null;

    @NotNull
    private static AtomicInteger f;
    private static volatile long g;

    @Nullable
    private static volatile Runnable h;

    public static final enum LimitType extends Enum<LimitType> {
        private static final /* synthetic */ LimitType[] $VALUES = null;
        public static final LimitType LIMIT_PRIORITY = null;
        public static final LimitType LIMIT_SHOW = null;
        public static final LimitType NO_LIMIT = null;
        private final int type;

        private static final /* synthetic */ LimitType[] $values() {
            return new LimitType[]{NO_LIMIT, LIMIT_SHOW, LIMIT_PRIORITY};
        }

        static {
            NO_LIMIT = new LimitType("NO_LIMIT", 0, 0);
            LIMIT_SHOW = new LimitType("LIMIT_SHOW", 1, 1);
            LIMIT_PRIORITY = new LimitType("LIMIT_PRIORITY", 2, 2);
            $VALUES = $values();
        }

        private LimitType(String r1, int r2, int r3) {
            super(r1, r2);
            this.type = r3;
        }

        public static LimitType valueOf(String r1) {
            return (LimitType) Enum.valueOf(LimitType.class, r1);
        }

        public static LimitType[] values() {
            return (LimitType[]) $VALUES.clone();
        }

        public final int getType() {
            return this.type;
        }
    }

    static {
        a = new PushShowLimitManager();
        b = -1;
        d = -1;
        e = kotlin.collections.r.p(new String[]{"718", "720", "728", "512"});
        f = new AtomicInteger(0);
    }

    private PushShowLimitManager() {
    }

    public static /* synthetic */ void a() {
        c();
    }

    @JvmStatic
    @NotNull
    public static final LimitType b(long r9) {
        boolean r0 = a.d(r9);
        com.yy.base.logger.m.l("PushShowLimitManager", "checkRestrictByState: " + r0, new Object[0]);
        if (r0 == true) goto L5;
        long r7 = 0;
        if (g == 0) goto L10;
        r7 = System.currentTimeMillis() - g;
    L10:
        com.yy.base.logger.m.l("PushShowLimitManager", "check limit: showCount = " + f.get() + ", duration = " + r7, new Object[0]);
        if (r7 <= 3000) goto L13;
        f.set(0);
    L21:
        return LimitType.NO_LIMIT;
    L13:
        if (h != null) goto L16;
        Runnable r1 = new c0();
        h = r1;
        com.yy.base.taskexecutor.u.X(r1, 3000);
    L16:
        if (f.getAndIncrement() < 3) goto L21;
        com.yy.yylite.commonbase.hiido.a r10 = com.yy.yylite.commonbase.hiido.a.o().d("20025571").p("function_id", "show_limit").p("push_id", String.valueOf(r9)).p("limit", "3");
        Intrinsics.checkNotNullExpressionValue(r10, "obtain().eventId(\"200255…       .put(\"limit\", \"3\")");
        com.yy.appbase.extensions.e.b(r10);
        return LimitType.LIMIT_SHOW;
    L5:
        return LimitType.LIMIT_SHOW;
    }

    private static final void c() {
        f.set(0);
        h = null;
    }

    private final boolean d(long r2) {
        if (e(r2) == false) goto L5;
    L8:
        return true;
    L5:
        if (f(r2) == true) goto L8;
        return false;
    }

    private final boolean e(long r1) {
        return false;
    }

    private final boolean f(long r1) {
        return false;
    }

    private final long g() {
        if (b >= 0) goto L6;
        b = d1.n("key_push_last_show_day", System.currentTimeMillis());
    L6:
        return b;
    }

    @JvmStatic
    public static final void h() {
        com.yy.base.logger.m.l("PushShowLimitManager", "init splash finish time", new Object[0]);
        g = System.currentTimeMillis();
    }

    private final void i(long r4) {
        if (d != r4) goto L5;
        return;
    L5:
        if (r4 <= 0) goto L9;
        d = r4;
        d1.x("key_continuous_push_no_click_date", r4);
        return;
    }

    private final void j(String r2) {
        if (Intrinsics.c(c, r2) == true) goto L7;
        if (r2 == null) goto L8;
        c = r2;
        d1.y("key_push_click_data", r2);
        return;
    L8:
        return;
    }

    private final void k(long r4) {
        if (b != r4) goto L5;
        return;
    L5:
        if (r4 <= 0) goto L9;
        b = r4;
        d1.x("key_push_last_show_day", r4);
        return;
    }

    @JvmStatic
    public static final void l() {
        String r0 = com.yy.base.utils.l.a(Calendar.getInstance().getTime(), "yyyy-MM-dd");
        com.yy.base.logger.m.l("PushShowLimitManager", "push click, today: " + r0, new Object[0]);
        PushShowLimitManager r1 = a;
        r1.j(r0);
        r1.i(System.currentTimeMillis());
        d1.x("key_push_click_time", System.currentTimeMillis());
    }

    @JvmStatic
    public static final void m() {
        long r0 = System.currentTimeMillis();
        PushShowLimitManager r3 = a;
        com.yy.base.logger.m.l("PushShowLimitManager", "push show, last show time: %s, new show time: %s", new Object[]{com.yy.base.utils.m.b(r3.g(), "yyyy-MM-dd"), com.yy.base.utils.m.b(r0, "yyyy-MM-dd")});
        r3.k(r0);
    }
}
