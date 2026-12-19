package com.duowan.sword.utils;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class SafeKt$safeLet$2 extends Lambda implements Function1<Throwable, Unit> {
    public static final SafeKt$safeLet$2 INSTANCE = null;

    static {
        INSTANCE = new SafeKt$safeLet$2();
    }

    public SafeKt$safeLet$2() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull Throwable r2) {
        Intrinsics.checkNotNullParameter(r2, "it");
    }
}
