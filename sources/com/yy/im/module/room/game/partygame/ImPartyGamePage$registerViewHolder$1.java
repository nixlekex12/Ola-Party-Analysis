package com.yy.im.module.room.game.partygame;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
final class ImPartyGamePage$registerViewHolder$1 extends Lambda implements Function1<a, Unit> {
    final /* synthetic */ b this$0;

    ImPartyGamePage$registerViewHolder$1(b r1) {
        this.this$0 = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(a r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "it");
        com.yy.im.module.room.game.a r0 = this.this$0.getGameOperationListener();
        if (r0 == null) goto L6;
        r0.q2(r2);
        return;
    }
}
