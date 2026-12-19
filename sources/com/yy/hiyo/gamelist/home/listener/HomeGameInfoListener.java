package com.yy.hiyo.gamelist.home.listener;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.m;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.service.callback.u;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.mvp.base.h;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class HomeGameInfoListener implements u, m {

    @NotNull
    private final h a;

    @NotNull
    private final String b;

    @NotNull
    private final com.yy.base.callback.a<GameInfo> c;

    @NotNull
    private final i d;

    @NotNull
    private final Runnable f;

    public static final class a implements Runnable {
        final /* synthetic */ HomeGameInfoListener a;

        a(HomeGameInfoListener r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.taskexecutor.u.Z(this);
            GameInfo r0 = HomeGameInfoListener.d(this.a).getGameInfoByGid(this.a.h());
            this.a.g().onResponse(r0);
            HomeGameInfoListener.c(this.a);
        }
    }

    public HomeGameInfoListener(@NotNull h r3, @NotNull String r4, int r5, boolean r6, @NotNull com.yy.base.callback.a<GameInfo> r7) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        Intrinsics.checkNotNullParameter(r4, "gid");
        Intrinsics.checkNotNullParameter(r7, "callback");
        this.a = r3;
        this.b = r4;
        this.c = r7;
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(i.class);
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.game.service.IGameInfoService");
        i r1 = (i) r0;
        this.d = r1;
        a r2 = new a(this);
        this.f = r2;
        GameInfo r8 = r1.getGameInfoByGid(r4);
        if (r8 == null) goto L5;
        r7.onResponse(r8);
        return;
    L5:
        com.yy.base.taskexecutor.u.X(r2, r5);
        r1.addGameInfoListener(this, false);
        if (r6 == false) goto L10;
        r3.getLifecycle().a(this);
        return;
    }

    public static /* synthetic */ void a(HomeGameInfoListener r0) {
        i(r0);
    }

    public static /* synthetic */ void b(HomeGameInfoListener r0) {
        f(r0);
    }

    public static final /* synthetic */ void c(HomeGameInfoListener r0) {
        r0.e();
    }

    public static final /* synthetic */ i d(HomeGameInfoListener r0) {
        return r0.d;
    }

    private final void e() {
        this.a.getLifecycle().c(this);
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.gamelist.home.listener.a(this));
    }

    private static final void f(HomeGameInfoListener r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.d.removeGameInfoListener(r1);
    }

    private static final void i(HomeGameInfoListener r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.d.removeGameInfoListener(r1);
    }

    @NotNull
    public final com.yy.base.callback.a<GameInfo> g() {
        return this.c;
    }

    @NotNull
    public final String h() {
        return this.b;
    }

    @Override // com.yy.hiyo.game.service.callback.u
    public void j2(@NotNull GameInfoSource r2, @NotNull List<? extends GameInfo> r3) {
        Intrinsics.checkNotNullParameter(r2, "source");
        Intrinsics.checkNotNullParameter(r3, "list");
        GameInfo r4 = this.d.getGameInfoByGid(this.b);
        if (r4 == null) goto L6;
        com.yy.base.taskexecutor.u.W(new b(this));
        com.yy.base.taskexecutor.u.Z(this.f);
        this.c.onResponse(r4);
        e();
        return;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onPageHide() {
        com.yy.base.taskexecutor.u.Z(this.f);
        this.c.onResponse(null);
        e();
    }
}
