package com.yy.hiyo.channel.component.textgroup.gameplay;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.IGameService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseGamePresenter {

    @Nullable
    private Function1<? super GameInfo, Unit> a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    public BaseGamePresenter() {
        this.a = new BaseGamePresenter$panelCallback$1(this);
        this.b = new com.yy.base.event.kvo.helper.a(this);
    }

    public static final /* synthetic */ void a(BaseGamePresenter r0, GameInfo r1) {
        r0.f(r1);
    }

    private final void f(GameInfo r3) {
        if (r3 == null) goto L9;
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L10;
        IGameService r1 = (IGameService) r0.U(IGameService.class);
        if (r1 == null) goto L11;
        r1.Wf(r3, GameDownloadInfo.DownloadType.no_pause);
        return;
    L11:
        return;
    L10:
        return;
    }

    @NotNull
    protected final com.yy.base.event.kvo.helper.a b() {
        return this.b;
    }

    @Nullable
    public final Function1<GameInfo, Unit> c() {
        return this.a;
    }

    public abstract void d(@NotNull String r1);

    public void e(@NotNull GameInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "gameInfo");
    }

    @KvoMethodAnnotation(name = "state", sourceClass = GameDownloadInfo.class, thread = 1)
    public final void onDownloadGame(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        com.yy.base.event.kvo.e r4 = r3.t();
        Intrinsics.checkNotNullExpressionValue(r4, "event.source<GameDownloadInfo>()");
        GameDownloadInfo r5 = (GameDownloadInfo) r4;
        if (r5.getState() != GameDownloadInfo.DownloadState.download_finish) goto L6;
        String r6 = r5.gameId;
        Intrinsics.checkNotNullExpressionValue(r6, "gameDownloadInfo.gameId");
        d(r6);
        return;
    }
}
