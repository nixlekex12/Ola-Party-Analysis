package com.yy.hiyo.channel.plugins.general.bottombar;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class BasicBottomPresenter$drawerStatusCallback$2 extends Lambda implements Function0<com.yy.base.callback.a<Integer>> {
    final /* synthetic */ BasicBottomPresenter this$0;

    BasicBottomPresenter$drawerStatusCallback$2(BasicBottomPresenter r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(BasicBottomPresenter r0, Integer r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(BasicBottomPresenter r2, Integer r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 != null) goto L6;
        return;
    L6:
        if (r3.intValue() == 2) goto L8;
        return;
    L8:
        if (BasicBottomPresenter.ej(r2) == false) goto L12;
        BasicBottomPresenter.oj(r2, 0);
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final com.yy.base.callback.a<Integer> invoke() {
        final BasicBottomPresenter r0 = this.this$0;
        return new j(r0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ com.yy.base.callback.a<Integer> invoke() {
        return invoke();
    }
}
