package com.yy.hiyo.module.homepage.noactionuser.strategy.game;

import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.im.GameMessageModel;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.v;
import com.yy.hiyo.module.homepage.noactionuser.NoActionUserActiveStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements com.yy.hiyo.module.homepage.noactionuser.c {

    @NotNull
    public static final a c = null;

    @Nullable
    private static e d;

    @NotNull
    private final com.yy.hiyo.module.homepage.noactionuser.e a;

    @Nullable
    private com.yy.hiyo.module.homepage.noactionuser.a b;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final e a(@NotNull com.yy.hiyo.module.homepage.noactionuser.e r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            e r0 = e.d();
            if (r0 != null) goto L6;
            e r1 = new e(r2);
            e.e(r1);
            return r1;
        L6:
            return r0;
        }
    }

    static {
        c = new a(null);
    }

    public e(@NotNull com.yy.hiyo.module.homepage.noactionuser.e r2) {
        Intrinsics.checkNotNullParameter(r2, "manager");
        this.a = r2;
    }

    public static /* synthetic */ void c(long r0) {
        i(r0);
    }

    public static final /* synthetic */ e d() {
        return d;
    }

    public static final /* synthetic */ void e(e r0) {
        d = r0;
    }

    private final GameMessageModel g(com.yy.hiyo.module.homepage.noactionuser.a r4) {
        GameMessageModel r0 = new GameMessageModel();
        r0.setToUserId(r4.f());
        r0.setToUserName(r4.e());
        r0.setGameId(r4.b());
        r0.setGameName(r4.c());
        r0.setFrom(1);
        r0.setType(0);
        r0.setContent("");
        return r0;
    }

    private final void h(final long r2) {
        u.W(new d(r2));
    }

    private static final void i(long r3) {
        Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        r1.putLong("target_uid", r3);
        r0.setData(r1);
        r0.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        v.r().n(r0);
    }

    private final void j(com.yy.hiyo.module.homepage.noactionuser.a r4) {
        m.l("GameStrategyHandler", "sendLocalGameInvite", new Object[0]);
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.im.m.r;
        r0.arg1 = 1;
        r0.arg2 = 1;
        r0.obj = g(r4);
        v.r().v(r0);
    }

    @Override // com.yy.hiyo.module.homepage.noactionuser.c
    public void a() {
        m.l("GameStrategyHandler", "onPanelHideByOutSideClick", new Object[0]);
        com.yy.hiyo.module.homepage.noactionuser.a r0 = this.b;
        if (r0 == null) goto L6;
        j(r0);
        NoActionUserActiveStatic.a.c(r0.b(), "", "", String.valueOf(r0.f()), NoActionUserActiveStatic.WindowType.GAME);
        return;
    }

    @Override // com.yy.hiyo.module.homepage.noactionuser.c
    public void b() {
        m.l("GameStrategyHandler", "onBtnClicked", new Object[0]);
        com.yy.hiyo.module.homepage.noactionuser.e.a.a(this.a, false, 1, null);
        com.yy.hiyo.module.homepage.noactionuser.a r0 = this.b;
        if (r0 == null) goto L6;
        h(r0.f());
        j(r0);
        NoActionUserActiveStatic.a.b(r0.b(), "", "", String.valueOf(r0.f()), NoActionUserActiveStatic.WindowType.GAME);
        return;
    }

    public void f(@NotNull com.yy.hiyo.module.homepage.noactionuser.a r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        this.b = r10;
        c r0 = new c(this.a.getContext(), null, 0, r10, this, 6, null);
        m.l("GameStrategyHandler", "active:" + r10, new Object[0]);
        if (this.a.b(r0) == false) goto L6;
        NoActionUserActiveStatic.a.d(r10.b(), "", "", String.valueOf(r10.f()), NoActionUserActiveStatic.WindowType.GAME);
        return;
    }

    @Override // com.yy.hiyo.module.homepage.noactionuser.c
    public void u1() {
        m.l("GameStrategyHandler", "onCloseClicked", new Object[0]);
        com.yy.hiyo.module.homepage.noactionuser.e.a.a(this.a, false, 1, null);
        com.yy.hiyo.module.homepage.noactionuser.a r0 = this.b;
        if (r0 == null) goto L6;
        j(r0);
        NoActionUserActiveStatic.a.c(r0.b(), "", "", String.valueOf(r0.f()), NoActionUserActiveStatic.WindowType.GAME);
        return;
    }
}
