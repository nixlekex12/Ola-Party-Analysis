package com.yy.hiyo.channel.plugins.radio.lunmic.schedule;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final String a;

    @NotNull
    private final List<com.yy.hiyo.channel.plugins.radio.lunmic.data.e> b;
    private long c;

    public a(@NotNull String r2, @NotNull List<com.yy.hiyo.channel.plugins.radio.lunmic.data.e> r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r3, "selectedTimes");
        this.a = r2;
        this.b = r3;
    }

    public final long a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    @NotNull
    public final List<com.yy.hiyo.channel.plugins.radio.lunmic.data.e> c() {
        return this.b;
    }

    public final void d(long r1) {
        this.c = r1;
    }
}
