package com.duowan.hiyo.dress.innner.service;

import com.yy.base.taskexecutor.u;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
final class ExpireTask$repeatExecutor$2 extends Lambda implements Function0<com.yy.base.taskexecutor.i> {
    final /* synthetic */ l this$0;

    ExpireTask$repeatExecutor$2(l r1) {
        super(0);
    }

    public static /* synthetic */ void a(l r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(l r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        l.a(r1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final com.yy.base.taskexecutor.i invoke() {
        final l r1 = null;
        return u.j(new m(r1), 1000, false);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ com.yy.base.taskexecutor.i invoke() {
        return invoke();
    }
}
