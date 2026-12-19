package com.yy.hiyo.channel.component.common.dialog;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class OKCancelView$Companion$DEFAULT_ON_CANCEL$1 extends Lambda implements Function1<b, Unit> {
    public static final OKCancelView$Companion$DEFAULT_ON_CANCEL$1 INSTANCE = null;

    static {
        INSTANCE = new OKCancelView$Companion$DEFAULT_ON_CANCEL$1();
    }

    OKCancelView$Companion$DEFAULT_ON_CANCEL$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(b r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "dialog");
        r2.dismiss();
    }
}
