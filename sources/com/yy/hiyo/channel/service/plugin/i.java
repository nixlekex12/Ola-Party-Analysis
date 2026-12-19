package com.yy.hiyo.channel.service.plugin;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class i<A, B, C> implements j<A, B, C> {

    @NotNull
    private final Set<k<A, B>> a;

    public i() {
        this.a = new LinkedHashSet();
    }

    @NotNull
    public j<A, B, C> a(@NotNull k<? super A, ? extends B> r2) {
        Intrinsics.checkNotNullParameter(r2, "filter");
        this.a.add(r2);
        return this;
    }

    @NotNull
    public final Set<k<A, B>> b() {
        return this.a;
    }
}
