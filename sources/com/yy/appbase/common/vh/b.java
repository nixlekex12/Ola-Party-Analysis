package com.yy.appbase.common.vh;

import com.yy.appbase.common.event.c;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b<T> {

    @NotNull
    private final Function1<c, BaseItemBinder<T, ? extends BaseVH<T>>> a;

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull Function1<? super c, ? extends BaseItemBinder<T, ? extends BaseVH<T>>> r2) {
        Intrinsics.checkNotNullParameter(r2, "creator");
        this.a = r2;
    }

    @NotNull
    public final BaseItemBinder<T, ? extends BaseVH<T>> a(@Nullable c r2) {
        return this.a.invoke(r2);
    }
}
