package com.yy.game.main.moudle.gameinfo.data;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.n;
import androidx.lifecycle.u;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.base.utils.d1;
import com.yy.hiyo.game.service.bean.m;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.rec.srv.home.GetGameStaticsReq;
import net.ihago.rec.srv.home.GetGameStaticsRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class GameRemoteSource {

    @NotNull
    private final com.yy.appbase.safelivedata.a<com.yy.architecture.b<GetGameStaticsRes>> a;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ GameRemoteSource a;

        public a(GameRemoteSource r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            GameRemoteSource.a(this.a).q(com.yy.architecture.b.a("", null));
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ GameRemoteSource a;
        final /* synthetic */ n b;
        final /* synthetic */ u c;

        public b(GameRemoteSource r1, n r2, u r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            GameRemoteSource.a(this.a).j(this.b, this.c);
        }
    }

    public GameRemoteSource() {
        this.a = new com.yy.appbase.safelivedata.a();
    }

    public static final /* synthetic */ com.yy.appbase.safelivedata.a a(GameRemoteSource r0) {
        return r0.a;
    }

    @NotNull
    public final LiveData<com.yy.architecture.b<GetGameStaticsRes>> b(@NotNull m r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("GameRemoteSource", "fetchGameStatics", new Object[0]);
        if (d1.g("ENV_HOME_DATA", false) == false) goto L8;
        com.yy.base.logger.m.d("GameRemoteSource", "fetchGameStatics 测试 强制使用内置，不请求", new Object[0]);
    L6:
        return this.a;
    L8:
        if (com.yy.appbase.account.b.n() > 0) goto L10;
        com.yy.base.logger.m.d("GameRemoteSource", "fetchGameStatics 未登录，不请求", new Object[0]);
        com.yy.base.taskexecutor.u.X(new a(this), 0);
        goto L6
    L10:
        GetGameStaticsReq r9 = new GetGameStaticsReq.Builder().GVer(Long.valueOf(r8.b())).GStaVers(r8.e()).GameLang(r8.d()).GameGroup(Integer.valueOf(r8.c())).build();
        p0.a r0 = p0.a;
        Object r1 = net.ihago.rec.srv.home.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r9, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.rec.srv.home.a) ((l) r1)).c(r9).a().a(new GameRemoteSource$fetchGameStatics$2(this)).a(new GameRemoteSource$fetchGameStatics$3(this));
        goto L6
    }

    public final void c(@NotNull n r2, @NotNull u<com.yy.architecture.b<GetGameStaticsRes>> r3) {
        Intrinsics.checkNotNullParameter(r2, "owner");
        Intrinsics.checkNotNullParameter(r3, "onChanged");
        if (com.yy.base.taskexecutor.u.O() == false) goto L5;
        a(this).j(r2, r3);
        return;
    L5:
        com.yy.base.taskexecutor.u.W(new b(this, r2, r3));
    }
}
