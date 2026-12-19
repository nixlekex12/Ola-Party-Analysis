package com.hiyo.grace.components;

import com.hiyo.grace.Grace;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
final class GraceCreateHelper$createGrace$1 extends Lambda implements Function1<Grace.a, Unit> {
    public static final GraceCreateHelper$createGrace$1 INSTANCE = null;

    static {
        INSTANCE = new GraceCreateHelper$createGrace$1();
    }

    GraceCreateHelper$createGrace$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Grace.a r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull Grace.a r2) {
        Intrinsics.checkNotNullParameter(r2, "$this$null");
    }
}
