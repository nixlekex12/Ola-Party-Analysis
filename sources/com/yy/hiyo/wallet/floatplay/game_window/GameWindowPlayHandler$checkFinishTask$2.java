package com.yy.hiyo.wallet.floatplay.game_window;

import com.yy.base.logger.m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
final class GameWindowPlayHandler$checkFinishTask$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ GameWindowPlayHandler this$0;

    GameWindowPlayHandler$checkFinishTask$2(GameWindowPlayHandler r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(GameWindowPlayHandler r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(GameWindowPlayHandler r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        m.l("FloatPlayGameWindow", "checkFinishTask %s", new Object[]{r3.toString()});
        GameWindowPlayHandler.s(r3, GameWindowPlayHandler.y(r3));
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Runnable invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Runnable invoke2() {
        final GameWindowPlayHandler r0 = this.this$0;
        return new g(r0);
    }
}
