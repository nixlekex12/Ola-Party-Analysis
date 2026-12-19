package com.yy.hiyo.game.framework;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.hiyo.game.service.IGameService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class GameDownloadPresenter$mCountdownTask$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ GameDownloadPresenter this$0;

    GameDownloadPresenter$mCountdownTask$2(GameDownloadPresenter r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(GameDownloadPresenter r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(GameDownloadPresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (((IGameService) ServiceManagerProxy.getService(IGameService.class)).ak(r3.k()) == true) goto L5;
        m.l("GameDownloadPresenter", "startNonForceUpdateCountdown, 倒计时完成后未下载成功：" + r3.k(), new Object[0]);
        r3.l().n(2);
        r3.g();
    L5:
        GameDownloadPresenter.b(r3);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Runnable invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Runnable invoke2() {
        final GameDownloadPresenter r0 = this.this$0;
        return new i(r0);
    }
}
