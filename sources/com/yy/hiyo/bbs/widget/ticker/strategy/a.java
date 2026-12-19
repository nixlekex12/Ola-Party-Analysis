package com.yy.hiyo.bbs.widget.ticker.strategy;

import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface a {
    @NotNull
    Pair<List<Character>, Direction> a(@NotNull CharSequence r1, @NotNull CharSequence r2, int r3, @NotNull List<? extends Collection<Character>> r4);

    void b();

    void c(@NotNull CharSequence r1, @NotNull CharSequence r2, @NotNull List<? extends Collection<Character>> r3);

    @NotNull
    com.yy.hiyo.bbs.widget.ticker.b d(@NotNull com.yy.hiyo.bbs.widget.ticker.c r1, int r2, @NotNull List<? extends List<Character>> r3, int r4);
}
