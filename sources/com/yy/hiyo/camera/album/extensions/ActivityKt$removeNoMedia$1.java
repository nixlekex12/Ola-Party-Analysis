package com.yy.hiyo.camera.album.extensions;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
final class ActivityKt$removeNoMedia$1 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ Function0<Unit> $callback;

    ActivityKt$removeNoMedia$1(Function0<Unit> r1) {
        this.$callback = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
        invoke(r1.booleanValue());
        return Unit.a;
    }

    public final void invoke(boolean r1) {
        Function0<Unit> r2 = this.$callback;
        if (r2 == null) goto L6;
        r2.invoke();
        return;
    }
}
