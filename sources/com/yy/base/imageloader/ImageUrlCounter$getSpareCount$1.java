package com.yy.base.imageloader;

import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$IntRef;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
final class ImageUrlCounter$getSpareCount$1 extends Lambda implements Function2<Integer, HashMap<Integer, List<String>>, Unit> {
    final /* synthetic */ Ref$IntRef $count;

    ImageUrlCounter$getSpareCount$1(Ref$IntRef r1) {
        this.$count = r1;
        super(2);
    }

    public static /* synthetic */ void a(Function2 r0, Object r1, Object r2) {
        invoke$lambda$0(r0, r1, r2);
    }

    private static final void invoke$lambda$0(Function2 r1, Object r2, Object r3) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2, r3);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer r1, HashMap<Integer, List<String>> r2) {
        invoke2(r1, r2);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull Integer r2, @NotNull HashMap<Integer, List<String>> r3) {
        Intrinsics.checkNotNullParameter(r2, "t");
        Intrinsics.checkNotNullParameter(r3, "u");
        if (r3.keySet().contains(r2) == false) goto L6;
        final Ref$IntRef r0 = this.$count;
        final Function2<Integer, List<String>, Unit> r4 = new AnonymousClass1(r0);
        com.yy.base.event.kvo.map.n.a(r3, new n(r4));
        return;
    }
}
