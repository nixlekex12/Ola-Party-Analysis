package com.yy.hiyo.mvp.base.callback;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes8.dex */
final class FunctionCallbackKt$DO_NOTHING$1 extends Lambda implements Function0<Unit> {
    public static final FunctionCallbackKt$DO_NOTHING$1 INSTANCE = null;

    static {
        INSTANCE = new FunctionCallbackKt$DO_NOTHING$1();
    }

    FunctionCallbackKt$DO_NOTHING$1() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
    }
}
