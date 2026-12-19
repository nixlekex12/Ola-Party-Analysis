package com.yy.hiyo.wallet.floatplay.game;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
final class GamePlayHandler$checkFinishTask$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ com.yy.hiyo.wallet.floatplay.handler.g $handlerCallback;
    final /* synthetic */ GamePlayHandler this$0;

    GamePlayHandler$checkFinishTask$2(GamePlayHandler r1, com.yy.hiyo.wallet.floatplay.handler.g r2) {
        this.this$0 = r1;
        this.$handlerCallback = r2;
        super(0);
    }

    public static /* synthetic */ void a(GamePlayHandler r0, com.yy.hiyo.wallet.floatplay.handler.g r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(GamePlayHandler r3, com.yy.hiyo.wallet.floatplay.handler.g r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$handlerCallback");
        com.yy.base.logger.m.l("FloatPlayGame", "checkFinishTask %s", new Object[]{r3.toString()});
        GamePlayHandler.x(r3, r4);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Runnable invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Runnable invoke2() {
        final GamePlayHandler r0 = this.this$0;
        final com.yy.hiyo.wallet.floatplay.handler.g r1 = this.$handlerCallback;
        return new h(r0, r1);
    }
}
