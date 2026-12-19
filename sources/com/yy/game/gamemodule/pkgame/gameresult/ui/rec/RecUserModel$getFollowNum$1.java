package com.yy.game.gamemodule.pkgame.gameresult.ui.rec;

import com.yy.hiyo.relation.base.RelationNumInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
final class RecUserModel$getFollowNum$1 extends Lambda implements Function1<RelationNumInfo, Unit> {
    final /* synthetic */ Function1<Integer, Unit> $callback;

    /* JADX WARN: Multi-variable type inference failed */
    RecUserModel$getFollowNum$1(Function1<? super Integer, Unit> r1) {
        this.$callback = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(RelationNumInfo r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull RelationNumInfo r4) {
        Intrinsics.checkNotNullParameter(r4, "it");
        this.$callback.invoke(Integer.valueOf((int) r4.getFollowNum()));
    }
}
