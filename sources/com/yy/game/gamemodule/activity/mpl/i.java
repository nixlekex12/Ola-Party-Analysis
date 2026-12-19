package com.yy.game.gamemodule.activity.mpl;

import android.content.Context;
import android.view.KeyEvent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends com.yy.framework.core.k implements com.yy.game.gamemodule.activity.mpl.a {

    @NotNull
    public static final b h = null;

    @Nullable
    private MPLRankGameResultWindow a;

    @NotNull
    private String b;

    @NotNull
    private final com.yy.hiyo.game.service.protocol.c c;

    @Nullable
    private com.yy.hiyo.game.service.bean.j d;

    @Nullable
    private GameInfo f;

    @NotNull
    private String g;

    public static final class a extends com.yy.hiyo.game.service.protocol.a {
        final /* synthetic */ i a;

        a(i r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onGameExited(@Nullable com.yy.hiyo.game.service.bean.j r2, int r3) {
            m.l("MPLRankGameResultWindowController", "onGameExited", new Object[0]);
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onLoadGameFinish(@Nullable com.yy.hiyo.game.service.bean.j r1, int r2, @Nullable DefaultWindow r3) {
            m.l("MPLRankGameResultWindowController", "onLoadGameFinish finishType = " + r2, new Object[0]);
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onPlayGameFinish(@Nullable com.yy.hiyo.game.service.bean.j r3, int r4) {
            m.l("MPLRankGameResultWindowController", "onPlayGameFinish finishType = " + r4, new Object[0]);
            if (r3 == null) goto L6;
            i.xO(this.a, r3);
            return;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onPlayGameStart(@Nullable com.yy.hiyo.game.service.bean.j r3) {
            m.l("MPLRankGameResultWindowController", "onPlayGameStart", new Object[0]);
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onPreGameExit(@Nullable com.yy.hiyo.game.service.bean.j r3) {
            m.l("MPLRankGameResultWindowController", "onPreGameExit", new Object[0]);
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onPreloadGame(@Nullable com.yy.hiyo.game.service.bean.j r3) {
            m.l("MPLRankGameResultWindowController", "onPreloadGame", new Object[0]);
            i.wO(this.a);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c implements com.yy.game.gamemodule.activity.mpl.b.a {
        final /* synthetic */ Ref$IntRef a;
        final /* synthetic */ i b;
        final /* synthetic */ int c;

        c(Ref$IntRef r1, i r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public static /* synthetic */ void a(c r0, i r1, int r2, Ref$IntRef r3) {
            b(r0, r1, r2, r3);
        }

        private static final void b(c r7, i r8, int r9, Ref$IntRef r10) {
            Intrinsics.checkNotNullParameter(r7, "this$0");
            Intrinsics.checkNotNullParameter(r8, "this$1");
            Intrinsics.checkNotNullParameter(r10, "$retryCount");
            com.yy.game.gamemodule.activity.mpl.b.a.a(r7, com.yy.appbase.account.b.n(), i.vO(r8), r9);
            r10.element++;
        }

        @Override // com.yy.game.gamemodule.activity.mpl.b.a
        public void onFail(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            m.l("MPLRankGameResultWindowController", "queryGameResult failed:" + r3, new Object[0]);
        }

        @Override // com.yy.game.gamemodule.activity.mpl.b.a
        public void onSuccess(@NotNull List<e> r4) {
            Intrinsics.checkNotNullParameter(r4, "gameResults");
            if (r4.isEmpty() == true) goto L5;
            MPLRankGameResultWindow r0 = i.uO(this.b);
            if (r0 == null) goto L14;
            r0.Ec(r4);
            return;
        L14:
            return;
        L5:
            if (this.a.element >= 3) goto L7;
            m.d("MPLRankGameResultWindowController", "get game results fail,retryCount:" + this.a.element, new Object[0]);
            final i r5 = this.b;
            final int r1 = this.c;
            final Ref$IntRef r2 = this.a;
            u.r(new j(this, r5, r1, r2), 2000);
            return;
        L7:
            ToastUtils.l(i.tO(this.b), R.string.check_network_and_retry);
        }
    }

    static {
        h = new b(null);
    }

    public i(@Nullable com.yy.framework.core.m r1) {
        super(r1);
        this.b = "";
        this.g = "";
        this.c = new a(this);
    }

    private final void AO() {
        com.yy.hiyo.game.service.bean.j r0 = this.d;
        if (r0 == null) goto L14;
        Object r1 = r0.getExtendValue("mpl_id", "");
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlin.String");
        String r2 = (String) r1;
        this.g = r2;
        GameInfo r3 = this.f;
        if (r3 == null) goto L7;
        String r4 = r3.gid;
    L8:
        String r5 = r4;
        if (r5 != null) goto L11;
        return;
    L11:
        if (p1.G(r2) == false) goto L16;
        k.a.b(r5, this.g, 2, 0, 0);
        m.l("MPLRankGameResultWindowController", "reportPageShow", new Object[0]);
        return;
    L16:
        return;
    L7:
        r4 = null;
        goto L8
    }

    private final void BO() {
        com.yy.hiyo.game.service.bean.j r0 = this.d;
        if (r0 == null) goto L13;
        Object r1 = r0.getExtendValue("mpl_id", "");
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlin.String");
        String r2 = (String) r1;
        this.g = r2;
        GameInfo r3 = this.f;
        if (r3 == null) goto L7;
        String r4 = r3.gid;
    L8:
        if (r4 != null) goto L10;
        return;
    L10:
        if (p1.G(r2) == false) goto L15;
        k.a.a(r4, this.g, 2, 2);
        m.l("MPLRankGameResultWindowController", "reportPlayAgainClcik", new Object[0]);
        return;
    L15:
        return;
    L7:
        r4 = null;
        goto L8
    }

    private final void CO() {
    }

    public static final /* synthetic */ Context tO(i r0) {
        return r0.mContext;
    }

    public static final /* synthetic */ MPLRankGameResultWindow uO(i r0) {
        return r0.a;
    }

    public static final /* synthetic */ String vO(i r0) {
        return r0.b;
    }

    public static final /* synthetic */ void wO(i r0) {
        r0.CO();
    }

    public static final /* synthetic */ void xO(i r0, com.yy.hiyo.game.service.bean.j r1) {
        r0.d = r1;
    }

    private final void yO() {
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).eM(null);
        MPLRankGameResultWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(false, r0);
        this.a = null;
        return;
    }

    private final void zO(int r8) {
        c r2 = new c(new Ref$IntRef(), this, r8);
        com.yy.game.gamemodule.activity.mpl.b.a.a(r2, com.yy.appbase.account.b.n(), this.b, r8);
    }

    public final void DO(@NotNull l r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        this.d = r4.b();
        this.b = r4.c();
        this.f = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r4.a());
        if (this.a != null) goto L5;
        Object r5 = r4.b().getExtendValue("mpl_award_type", 0);
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Int");
        int r6 = ((Integer) r5).intValue();
        this.a = new MPLRankGameResultWindow(this.mContext, this, r6);
    L5:
        MPLRankGameResultWindow r7 = this.a;
        if (r7 == null) goto L8;
        r7.setSingleTop(false);
        r7.setTransparent(true);
        this.mWindowMgr.r(r7, false);
    L8:
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).eM(null);
        GameInfo r8 = this.f;
        if (r8 == null) goto L11;
        zO(r8.getGameMode());
    L11:
        AO();
    }

    @Override // com.yy.game.gamemodule.activity.mpl.a
    public void d() {
        yO();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(@Nullable AbstractWindow r2) {
        super.onWindowAttach(r2);
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).registerGameLifecycle(this.c);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r3) {
        CO();
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).unRegisterGameLifecycle(this.c);
        super.onWindowDetach(r3);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public boolean onWindowKeyEvent(int r3, @Nullable KeyEvent r4) {
        if (r3 != 4) goto L11;
        boolean r5 = false;
        if (r4 != null) goto L7;
    L9:
        if (r5 == false) goto L11;
        yO();
        goto L11
    L7:
        if (r4.getAction() != 1) goto L9;
        r5 = true;
    L11:
        return true;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r2) {
        this.mDeviceMgr.q();
        super.onWindowShown(r2);
    }

    @Override // com.yy.game.gamemodule.activity.mpl.a
    public void y() {
        GameInfo r1 = this.f;
        if (r1 == null) goto L21;
        com.yy.hiyo.game.service.bean.j r2 = this.d;
        if (r2 == null) goto L21;
        MPLRankGameResultWindow r3 = this.a;
        if (r3 == null) goto L10;
        this.mWindowMgr.p(false, r3);
    L10:
        if (r1.getGameMode() != 3) goto L16;
        com.yy.hiyo.game.service.bean.k r4 = new com.yy.hiyo.game.service.bean.k(GameContextDef$JoinFrom.FROM_PLAY_AGAIN);
        if (r2.getExtendData() == null) goto L14;
        r4.addAllExtendValue(r2.getExtendData());
    L14:
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).l6(r4, r2.getGameInfo().getGameMode());
        goto L21
    L16:
        if (r1.getGameMode() != 1) goto L21;
        com.yy.hiyo.game.service.bean.i r5 = new com.yy.hiyo.game.service.bean.i(r2.getFrom());
        if (r2.getExtendData() == null) goto L20;
        r5.addAllExtendValue(r2.getExtendData());
    L20:
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).R6(r2.getGameInfo(), r5, null);
    L21:
        BO();
    }
}
