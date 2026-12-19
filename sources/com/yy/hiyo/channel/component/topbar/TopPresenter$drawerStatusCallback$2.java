package com.yy.hiyo.channel.component.topbar;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class TopPresenter$drawerStatusCallback$2 extends Lambda implements Function0<com.yy.base.callback.a<Integer>> {
    public static final TopPresenter$drawerStatusCallback$2 INSTANCE = null;

    static {
        INSTANCE = new TopPresenter$drawerStatusCallback$2();
    }

    TopPresenter$drawerStatusCallback$2() {
        super(0);
    }

    public static /* synthetic */ void a(Integer r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(Integer r0) {
        if (r0 == null) goto L6;
        r0.intValue();
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final com.yy.base.callback.a<Integer> invoke() {
        return new k();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ com.yy.base.callback.a<Integer> invoke() {
        return invoke();
    }
}
