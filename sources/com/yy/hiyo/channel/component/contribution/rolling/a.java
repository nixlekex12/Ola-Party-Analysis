package com.yy.hiyo.channel.component.contribution.rolling;

import com.yy.hiyo.channel.component.contribution.rolling.strategy.Direction;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    private com.yy.hiyo.channel.component.contribution.rolling.strategy.b a;

    @NotNull
    private final List<LinkedHashSet<Character>> b;

    public a() {
        this.a = com.yy.hiyo.channel.component.contribution.rolling.strategy.e.d();
        this.b = new ArrayList();
    }

    public final void a(@NotNull Iterable<Character> r4) {
        Intrinsics.checkNotNullParameter(r4, "orderList");
        List r0 = r.r(new Character[]{(char) 0});
        r.A(r0, r4);
        this.b.add(new LinkedHashSet(r0));
    }

    public final void b() {
        this.a.b();
    }

    public final void c(@NotNull CharSequence r3, @NotNull CharSequence r4) {
        Intrinsics.checkNotNullParameter(r3, "sourceText");
        Intrinsics.checkNotNullParameter(r4, "targetText");
        this.a.c(r3, r4, this.b);
    }

    @NotNull
    public final Pair<List<Character>, Direction> d(@NotNull CharSequence r3, @NotNull CharSequence r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "sourceText");
        Intrinsics.checkNotNullParameter(r4, "targetText");
        return this.a.a(r3, r4, r5, this.b);
    }

    @NotNull
    public final com.yy.hiyo.channel.component.contribution.rolling.strategy.b e() {
        return this.a;
    }

    @NotNull
    public final b f(@NotNull c r2, int r3, @NotNull List<? extends List<Character>> r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "previousProgress");
        Intrinsics.checkNotNullParameter(r4, "columns");
        return this.a.d(r2, r3, r4, r5);
    }

    public final void g(@NotNull com.yy.hiyo.channel.component.contribution.rolling.strategy.b r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }
}
