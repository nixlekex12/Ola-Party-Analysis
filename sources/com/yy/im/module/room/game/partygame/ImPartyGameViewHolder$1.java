package com.yy.im.module.room.game.partygame;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.im.module.room.game.d;
import com.yy.im.module.room.game.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
final class ImPartyGameViewHolder$1 extends Lambda implements Function1<View, Unit> {
    final /* synthetic */ Function1<a, Unit> $onGameClick;
    final /* synthetic */ c this$0;

    /* JADX WARN: Multi-variable type inference failed */
    ImPartyGameViewHolder$1(c r1, Function1<? super a, Unit> r2) {
        this.this$0 = r1;
        this.$onGameClick = r2;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(View r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "it");
        e.a.e(this.this$0.getData().b(), c.s(this.this$0));
        Function1<a, Unit> r4 = this.$onGameClick;
        a r0 = this.this$0.getData();
        Intrinsics.checkNotNullExpressionValue(r0, RemoteMessageConst.DATA);
        r4.invoke(r0);
        d.a.a(this.this$0.getData().b(), this.this$0.getAdapterPosition());
    }
}
