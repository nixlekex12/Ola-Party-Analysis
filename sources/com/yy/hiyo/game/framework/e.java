package com.yy.hiyo.game.framework;

import com.yy.framework.core.m;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    @NotNull
    private final Map<Integer, Function1<m, a>> a;

    @Nullable
    private Function2<? super m, ? super Integer, ? extends a> b;

    public e() {
        this.a = new LinkedHashMap();
    }

    @Nullable
    public final a a(int r2, @NotNull m r3) {
        Intrinsics.checkNotNullParameter(r3, "environment");
        Function1<m, a> r4 = this.a.get(Integer.valueOf(r2));
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4.invoke(r3);
    }

    @Nullable
    public final a b(int r2, @NotNull m r3) {
        Intrinsics.checkNotNullParameter(r3, "environment");
        Function2<? super m, ? super Integer, ? extends a> r0 = this.b;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.invoke(r3, Integer.valueOf(r2));
    }

    public final void c(@NotNull Function2<? super m, ? super Integer, ? extends a> r2) {
        Intrinsics.checkNotNullParameter(r2, "openProvider");
        this.b = r2;
    }

    public final void d(int r2, @NotNull Function1<? super m, ? extends a> r3) {
        Intrinsics.checkNotNullParameter(r3, "provider");
        Integer r4 = Integer.valueOf(r2);
        this.a.put(r4, r3);
    }
}
