package com.yy.hiyo.share;

import com.yy.hiyo.share.hagoshare.data.CardData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
final class ShowShareNativeDialogHelper$showNativeShareDialog$1$1$1 extends Lambda implements Function1<CardData, Unit> {
    final /* synthetic */ com.yy.hiyo.share.base.g $callback;
    final /* synthetic */ CardData $cardData;

    ShowShareNativeDialogHelper$showNativeShareDialog$1$1$1(CardData r1, com.yy.hiyo.share.base.g r2) {
        this.$cardData = r1;
        this.$callback = r2;
        super(1);
    }

    public static /* synthetic */ void a(CardData r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(CardData r1) {
        Intrinsics.checkNotNullParameter(r1, "$it");
        com.yy.hiyo.share.hagoshare.core.c.a.d(r1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(CardData r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull final CardData r5) {
        Intrinsics.checkNotNullParameter(r5, "it");
        if (4 != this.$cardData.getSource()) goto L5;
    L8:
        com.yy.base.taskexecutor.u.X(new v(r5), 100);
    L9:
        com.yy.hiyo.share.base.g r0 = this.$callback;
        if (r0 == null) goto L12;
        r0.a(new com.yy.hiyo.share.base.g.a(1, "success"));
    L12:
        com.yy.hiyo.share.hagoshare.selectpage.a.a.b(r5);
        return;
    L5:
        if (3 == this.$cardData.getSource()) goto L8;
        com.yy.hiyo.share.hagoshare.core.c.a.d(r5);
        goto L9
    }
}
