package com.yy.hiyo.camera.album.extensions;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
final class ActivityKt$addNoMedia$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0<Unit> $callback;

    ActivityKt$addNoMedia$2(Function0<Unit> r1) {
        this.$callback = r1;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.$callback.invoke();
    }
}
