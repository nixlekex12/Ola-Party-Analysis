package com.hiyo.grace.task;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
final class GraceRunnable$mSuccessRun$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ GraceRunnable this$0;

    GraceRunnable$mSuccessRun$2(GraceRunnable r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(GraceRunnable r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(GraceRunnable r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (GraceRunnable.c(r3).a(false, true) == false) goto L6;
        GraceRunnable.a(r3).g(GraceRunnable.b(r3));
        GraceRunnable.e(r3).run();
        return;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Runnable invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Runnable invoke2() {
        final GraceRunnable r0 = this.this$0;
        return new b(r0);
    }
}
