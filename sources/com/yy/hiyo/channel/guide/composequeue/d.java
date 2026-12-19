package com.yy.hiyo.channel.guide.composequeue;

import com.yy.hiyo.channel.base.service.v;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class d implements Runnable {

    @NotNull
    private v a;

    @NotNull
    private final Function0<Unit> b;

    public d(@NotNull v r2, @NotNull Function0<Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "task");
        Intrinsics.checkNotNullParameter(r3, "onTimeOut");
        this.a = r2;
        this.b = r3;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.invoke();
    }
}
