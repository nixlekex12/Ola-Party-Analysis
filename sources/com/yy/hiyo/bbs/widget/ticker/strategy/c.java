package com.yy.hiyo.bbs.widget.ticker.strategy;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends d {

    @NotNull
    private final Direction a;

    @NotNull
    private final a b;

    public c(@NotNull Direction r2, @NotNull a r3) {
        Intrinsics.checkNotNullParameter(r2, HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION);
        Intrinsics.checkNotNullParameter(r3, "otherStrategy");
        this.a = r2;
        this.b = r3;
    }

    public /* synthetic */ c(Direction r1, a r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = e.b();
    L5:
        this(r1, r2);
    }

    @Override // com.yy.hiyo.bbs.widget.ticker.strategy.d, com.yy.hiyo.bbs.widget.ticker.strategy.a
    @NotNull
    public Pair<List<Character>, Direction> a(@NotNull CharSequence r2, @NotNull CharSequence r3, int r4, @NotNull List<? extends Collection<Character>> r5) {
        Intrinsics.checkNotNullParameter(r2, "sourceText");
        Intrinsics.checkNotNullParameter(r3, "targetText");
        Intrinsics.checkNotNullParameter(r5, "charPool");
        return o.a(this.b.a(r2, r3, r4, r5).getFirst(), this.a);
    }
}
