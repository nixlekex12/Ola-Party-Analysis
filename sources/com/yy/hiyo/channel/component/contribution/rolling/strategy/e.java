package com.yy.hiyo.channel.component.contribution.rolling.strategy;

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

        @Override // com.yy.hiyo.channel.component.contribution.rolling.strategy.d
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
    public static final b a(@NotNull Direction r1) {
        Intrinsics.checkNotNullParameter(r1, HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION);
        return c(new com.yy.hiyo.channel.component.contribution.rolling.strategy.a(r1));
    }

    @JvmStatic
    @NotNull
    public static final b b() {
        return new a();
    }

    @JvmStatic
    @NotNull
    public static final b c(@NotNull b r1) {
        Intrinsics.checkNotNullParameter(r1, "orderStrategy");
        return new NonZeroFirstStrategy(r1);
    }

    @JvmStatic
    @NotNull
    public static final b d() {
        return new c();
    }
}
