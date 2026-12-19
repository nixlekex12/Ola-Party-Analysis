package com.yy.hiyo.bbs.service;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class l0 {
    private final int a;

    @NotNull
    private final Function1<Integer, Unit> b;

    @NotNull
    private final AtomicInteger c;

    /* JADX WARN: Multi-variable type inference failed */
    public l0(int r2, @NotNull Function1<? super Integer, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "onFinish");
        this.a = r2;
        this.b = r3;
        this.c = new AtomicInteger(r2);
    }

    public final void a() {
        com.yy.base.logger.m.l("BbsShareService.ShareImageCreator", "TaskCounter finishOne: count " + this.c.get(), new Object[0]);
        if (this.c.decrementAndGet() != 0) goto L6;
        this.b.invoke(Integer.valueOf(this.a));
        return;
    }
}
