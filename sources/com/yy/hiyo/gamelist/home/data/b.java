package com.yy.hiyo.gamelist.home.data;

import androidx.annotation.AnyThread;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@AnyThread
public final class b<T> extends d0<T> {
    public b() {
    }

    public final <FROM> void g(@NotNull d0<FROM> r2, @NotNull Function1<? super FROM, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "source");
        Intrinsics.checkNotNullParameter(r3, "observer");
        r2.c(r3);
    }
}
