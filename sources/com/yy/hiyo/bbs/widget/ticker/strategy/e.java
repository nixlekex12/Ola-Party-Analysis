package com.yy.hiyo.bbs.widget.ticker.strategy;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    @NotNull
    public static final e a = null;

    public static final class a extends d {
        a() {
        }

        @Override // com.yy.hiyo.bbs.widget.ticker.strategy.d
        @NotNull
        public Pair<List<Character>, Direction> e(char r1, char r2, int r3, @Nullable Iterable<Character> r4) {
            return o.a(r.e(Character.valueOf(r2)), Direction.SCROLL_DOWN);
        }
    }

    static {
        a = new e();
    }

    private e() {
    }

    @JvmStatic
    @NotNull
    public static final com.yy.hiyo.bbs.widget.ticker.strategy.a a() {
        return new a();
    }

    @JvmStatic
    @NotNull
    public static final com.yy.hiyo.bbs.widget.ticker.strategy.a b() {
        return new b();
    }

    @JvmStatic
    @NotNull
    public static final com.yy.hiyo.bbs.widget.ticker.strategy.a c(@NotNull Direction r3) {
        Intrinsics.checkNotNullParameter(r3, HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION);
        return new c(r3, null, 2, null);
    }
}
