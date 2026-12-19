package com.yy.appbase.common;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class p<T> {

    @NotNull
    private final t<DataStatus> a;

    @Nullable
    private T b;

    public p() {
        t<DataStatus> r0 = new t();
        this.a = r0;
        r0.q(DataStatus.NONE);
    }

    @NotNull
    public final LiveData<DataStatus> a() {
        return this.a;
    }

    @Nullable
    public final DataStatus b() {
        return this.a.f();
    }

    public final void c(@NotNull DataStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "statusValue");
        d(r2, null);
    }

    public final void d(@NotNull DataStatus r2, @Nullable T r3) {
        Intrinsics.checkNotNullParameter(r2, "statusValue");
        this.b = r3;
        this.a.q(r2);
    }
}
