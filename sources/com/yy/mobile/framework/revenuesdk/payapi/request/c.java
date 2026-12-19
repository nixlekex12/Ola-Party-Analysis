package com.yy.mobile.framework.revenuesdk.payapi.request;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class c extends l {
    private int s;
    private int t;

    @Nullable
    private String u;

    @NotNull
    private List<Integer> v;

    public c() {
        this.v = r.m();
    }

    @NotNull
    public final List<Integer> I() {
        return this.v;
    }

    public final int J() {
        return this.s;
    }

    @Nullable
    public final String K() {
        return this.u;
    }

    public final int L() {
        return this.t;
    }
}
