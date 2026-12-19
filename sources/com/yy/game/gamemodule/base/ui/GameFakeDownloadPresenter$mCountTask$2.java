package com.yy.game.gamemodule.base.ui;

import com.yy.base.taskexecutor.u;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
final class GameFakeDownloadPresenter$mCountTask$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ GameFakeDownloadPresenter this$0;

    GameFakeDownloadPresenter$mCountTask$2(GameFakeDownloadPresenter r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(GameFakeDownloadPresenter r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(GameFakeDownloadPresenter r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        int r0 = GameFakeDownloadPresenter.c(r5);
        if (r0 <= 98) goto L5;
        return;
    L5:
        GameFakeDownloadPresenter.d(r5, GameFakeDownloadPresenter.b(r5) + 1);
        r5.e().q(Integer.valueOf(r0));
        u.X(GameFakeDownloadPresenter.a(r5), 1000);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Runnable invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Runnable invoke2() {
        final GameFakeDownloadPresenter r0 = this.this$0;
        return new b(r0);
    }
}
