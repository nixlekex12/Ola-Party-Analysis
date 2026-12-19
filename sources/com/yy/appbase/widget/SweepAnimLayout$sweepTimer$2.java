package com.yy.appbase.widget;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
final class SweepAnimLayout$sweepTimer$2 extends Lambda implements Function0<SweepTimer> {
    final /* synthetic */ SweepAnimLayout this$0;

    SweepAnimLayout$sweepTimer$2(SweepAnimLayout r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(SweepAnimLayout r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(SweepAnimLayout r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        SweepAnimLayout.lc(r1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final SweepTimer invoke() {
        final SweepAnimLayout r0 = this.this$0;
        return new SweepTimer(new f(r0), SweepAnimLayout.gc(this.this$0), SweepAnimLayout.jc(this.this$0));
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ SweepTimer invoke() {
        return invoke();
    }
}
