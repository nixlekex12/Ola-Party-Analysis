package com.yy.hiyo.plugintools.voter.data;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.vote.OptionItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public class c {

    @NotNull
    private final OptionItem a;
    private long b;
    private int c;

    public c(@NotNull OptionItem r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "item");
        this.a = r2;
        this.b = r3;
    }

    public final int a() {
        return this.c;
    }

    @NotNull
    public final OptionItem b() {
        return this.a;
    }

    public final long c() {
        return this.b;
    }

    public final void d(int r1) {
        this.c = r1;
    }

    public final void e(long r1) {
        this.b = r1;
    }
}
