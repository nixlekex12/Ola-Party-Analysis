package com.yy.hiyo.bbs.bussiness.publish.preset;

import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
final class BbsPresetTask$run$5$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ BbsPresetTask this$0;

    BbsPresetTask$run$5$1(BbsPresetTask r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(BbsPresetTask r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(BbsPresetTask r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.e<d> r0 = r2.c();
        if (r0 == null) goto L5;
        r0.onResult(r2.d());
    L5:
        r2.h(null);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        BbsPresetTask r0 = this.this$0;
        r0.i(r0.e() - 1);
        r0.e();
        m.l("BbsPresetTask", "finish " + this.this$0.e(), new Object[0]);
        if (this.this$0.e() > 0) goto L6;
        final BbsPresetTask r1 = this.this$0;
        u.W(new b(r1));
        return;
    }
}
