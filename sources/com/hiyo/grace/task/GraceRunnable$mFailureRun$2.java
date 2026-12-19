package com.hiyo.grace.task;

import com.hago.kmmbase.g;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
final class GraceRunnable$mFailureRun$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ GraceRunnable this$0;

    GraceRunnable$mFailureRun$2(GraceRunnable r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(GraceRunnable r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(GraceRunnable r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (GraceRunnable.c(r4).a(false, true) == false) goto L10;
        Runnable r0 = GraceRunnable.d(r4);
        if (r0 == null) goto L7;
        r0.run();
    L7:
        g r1 = GraceRunnable.a(r4).r();
        if (r1 == null) goto L14;
        r1.e("GRACERunDisaster", "can not run for " + GraceRunnable.e(r4), null);
        return;
    L14:
        return;
    L10:
        g r2 = GraceRunnable.a(r4).r();
        if (r2 == null) goto L16;
        r2.d("GRACERunDisaster", "already run for " + GraceRunnable.e(r4));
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
        return new a(r0);
    }
}
