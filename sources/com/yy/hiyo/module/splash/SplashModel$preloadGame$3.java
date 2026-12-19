package com.yy.hiyo.module.splash;

import com.yy.hiyo.app.ServiceManager;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.IGameService;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
final class SplashModel$preloadGame$3 extends Lambda implements Function1<com.yy.hiyo.game.service.i, Unit> {
    final /* synthetic */ HashSet<String> $games;

    SplashModel$preloadGame$3(HashSet<String> r1) {
        this.$games = r1;
        super(1);
    }

    public static /* synthetic */ void a(GameInfo r0, IGameService r1) {
        invoke$lambda$1$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$1$lambda$0(GameInfo r2, IGameService r3) {
        r3.hf(r2, GameDownloadInfo.DownloadType.silent, 50);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(com.yy.hiyo.game.service.i r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull com.yy.hiyo.game.service.i r7) {
        Intrinsics.checkNotNullParameter(r7, "$this$serviceOf");
        Iterator<T> r1 = this.$games.iterator();
    L4:
        if (r1.hasNext() == false) goto L12;
        String r2 = (String) r1.next();
        final GameInfo r3 = r7.getGameInfoByGid(r2);
        if (r3 == null) goto L7;
        if (ServiceManager.v().b(IGameService.class) == true) goto L10;
        ServiceManager.v().d(IGameService.class, new h(r3));
        goto L4
    L10:
        ((IGameService) ServiceManager.v().U(IGameService.class)).hf(r3, GameDownloadInfo.DownloadType.silent, 50);
        goto L4
    L7:
        com.yy.base.logger.m.l("SplashModel", "preloadGame " + r2 + ", but game info is null", new Object[0]);
        goto L4
    }
}
