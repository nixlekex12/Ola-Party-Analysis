package com.hiyo.grace.dns;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public abstract class b implements h.a {

    @NotNull
    private final f a;

    public b(@NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
    }

    @NotNull
    protected final f a() {
        return this.a;
    }
}
