package com.yy.socialplatformbase.data;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class HagoShareData$Companion$build$1 extends Lambda implements Function1<HagoShareData.a, Unit> {
    public static final HagoShareData$Companion$build$1 INSTANCE = null;

    static {
        INSTANCE = new HagoShareData$Companion$build$1();
    }

    public HagoShareData$Companion$build$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(HagoShareData.a r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull HagoShareData.a r2) {
        Intrinsics.checkNotNullParameter(r2, "$this$null");
    }
}
