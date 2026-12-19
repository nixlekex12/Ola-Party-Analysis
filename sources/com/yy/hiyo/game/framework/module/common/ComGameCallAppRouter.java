package com.yy.hiyo.game.framework.module.common;

import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.framework.core.base.BaseGamePresenter;
import com.yy.hiyo.game.framework.core.player.u;
import com.yy.hiyo.game.framework.module.common.comhandlers.AddFriendHandler;
import com.yy.hiyo.game.framework.module.common.comhandlers.QueryBalanceHandler;
import com.yy.hiyo.game.framework.module.common.comhandlers.ReportThirdEventHandler;
import com.yy.hiyo.game.framework.module.common.comhandlers.a1;
import com.yy.hiyo.game.framework.module.common.comhandlers.a2;
import com.yy.hiyo.game.framework.module.common.comhandlers.b0;
import com.yy.hiyo.game.framework.module.common.comhandlers.b1;
import com.yy.hiyo.game.framework.module.common.comhandlers.c0;
import com.yy.hiyo.game.framework.module.common.comhandlers.c1;
import com.yy.hiyo.game.framework.module.common.comhandlers.d0;
import com.yy.hiyo.game.framework.module.common.comhandlers.d1;
import com.yy.hiyo.game.framework.module.common.comhandlers.e0;
import com.yy.hiyo.game.framework.module.common.comhandlers.e1;
import com.yy.hiyo.game.framework.module.common.comhandlers.f0;
import com.yy.hiyo.game.framework.module.common.comhandlers.f1;
import com.yy.hiyo.game.framework.module.common.comhandlers.g;
import com.yy.hiyo.game.framework.module.common.comhandlers.g0;
import com.yy.hiyo.game.framework.module.common.comhandlers.h0;
import com.yy.hiyo.game.framework.module.common.comhandlers.i0;
import com.yy.hiyo.game.framework.module.common.comhandlers.j0;
import com.yy.hiyo.game.framework.module.common.comhandlers.j1;
import com.yy.hiyo.game.framework.module.common.comhandlers.k;
import com.yy.hiyo.game.framework.module.common.comhandlers.k0;
import com.yy.hiyo.game.framework.module.common.comhandlers.k1;
import com.yy.hiyo.game.framework.module.common.comhandlers.l0;
import com.yy.hiyo.game.framework.module.common.comhandlers.m1;
import com.yy.hiyo.game.framework.module.common.comhandlers.n;
import com.yy.hiyo.game.framework.module.common.comhandlers.n0;
import com.yy.hiyo.game.framework.module.common.comhandlers.o0;
import com.yy.hiyo.game.framework.module.common.comhandlers.p;
import com.yy.hiyo.game.framework.module.common.comhandlers.p0;
import com.yy.hiyo.game.framework.module.common.comhandlers.q1;
import com.yy.hiyo.game.framework.module.common.comhandlers.r0;
import com.yy.hiyo.game.framework.module.common.comhandlers.r1;
import com.yy.hiyo.game.framework.module.common.comhandlers.s;
import com.yy.hiyo.game.framework.module.common.comhandlers.share.ComShareHandler;
import com.yy.hiyo.game.framework.module.common.comhandlers.share.imageshare.GameTakePhotoHandler;
import com.yy.hiyo.game.framework.module.common.comhandlers.share.imageshare.m;
import com.yy.hiyo.game.framework.module.common.comhandlers.t0;
import com.yy.hiyo.game.framework.module.common.comhandlers.v1;
import com.yy.hiyo.game.framework.module.common.comhandlers.w;
import com.yy.hiyo.game.framework.module.common.comhandlers.w0;
import com.yy.hiyo.game.framework.module.common.comhandlers.x1;
import com.yy.hiyo.game.framework.module.common.comhandlers.y;
import com.yy.hiyo.game.framework.module.common.comhandlers.y1;
import com.yy.hiyo.game.framework.module.common.comhandlers.z;
import com.yy.hiyo.game.framework.msg.controller.j;
import com.yy.hiyo.game.framework.video.h;
import com.yy.hiyo.game.framework.video.videohandlers.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class ComGameCallAppRouter extends BaseGamePresenter {
    public u i;
    private h j;
    private j k;

    public ComGameCallAppRouter() {
    }

    @Override // com.yy.hiyo.game.framework.core.base.BaseGamePresenter, com.yy.hiyo.game.base.module.ISupportHandler
    @NotNull
    public IGameCallAppHandler[] getSupportHandler() {
        IGameCallAppHandler[] r0 = new IGameCallAppHandler[64];
        r0[0] = new g0(Ze());
        r0[1] = new l0();
        r0[2] = new c1();
        r0[3] = new p0();
        r0[4] = new ReportThirdEventHandler();
        r0[5] = new z();
        r0[6] = new AddFriendHandler();
        r0[7] = new i0();
        r0[8] = new e1(kf());
        r0[9] = new y();
        r0[10] = new e0(Ze());
        r0[11] = new s();
        r0[12] = new f1(kf());
        r0[13] = new j1();
        r0[14] = new r0();
        r0[15] = new com.yy.hiyo.game.framework.module.common.comhandlers.officialMsg.d();
        r0[16] = new com.yy.hiyo.game.framework.module.common.comhandlers.officialMsg.f();
        r0[17] = new com.yy.hiyo.game.framework.module.common.comhandlers.officialMsg.b();
        GameInfo r2 = Ze().getGameInfo();
        Intrinsics.checkNotNullExpressionValue(r2, "gameContext.gameInfo");
        r0[18] = new com.yy.hiyo.game.framework.module.common.comhandlers.h(r2);
        GameInfo r3 = Ze().getGameInfo();
        Intrinsics.checkNotNullExpressionValue(r3, "gameContext.gameInfo");
        r0[19] = new com.yy.hiyo.game.framework.module.common.comhandlers.f(r3);
        r0[20] = new ComShareHandler();
        r0[21] = new h0();
        r0[22] = new k1();
        r0[23] = new com.yy.hiyo.game.framework.module.common.comhandlers.u();
        r0[24] = new g(getEnv());
        GameInfo r4 = Ze().getGameInfo();
        Intrinsics.checkNotNullExpressionValue(r4, "gameContext.gameInfo");
        r0[25] = new com.yy.hiyo.game.framework.module.common.comhandlers.f(r4);
        r0[26] = new k0();
        r0[27] = new com.yy.hiyo.game.framework.module.common.comhandlers.b();
        r0[28] = new com.yy.hiyo.game.framework.module.common.comhandlers.c();
        r0[29] = new com.yy.hiyo.game.framework.module.common.comhandlers.share.b();
        r0[30] = new q1();
        r0[31] = new w0();
        r0[32] = new k(kf());
        h r5 = this.j;
        h r6 = null;
        if (r5 != null) goto L5;
        Intrinsics.x("gameVideoCreateHandler");
        r5 = null;
    L5:
        r0[33] = new com.yy.hiyo.game.framework.video.videohandlers.f(r5);
        h r7 = this.j;
        if (r7 != null) goto L8;
        Intrinsics.x("gameVideoCreateHandler");
        r7 = null;
    L8:
        r0[34] = new com.yy.hiyo.game.framework.video.videohandlers.g(r7);
        h r8 = this.j;
        if (r8 != null) goto L11;
        Intrinsics.x("gameVideoCreateHandler");
        r8 = null;
    L11:
        r0[35] = new com.yy.hiyo.game.framework.video.videohandlers.h(r8);
        h r9 = this.j;
        if (r9 != null) goto L14;
        Intrinsics.x("gameVideoCreateHandler");
    L15:
        r0[36] = new i(r6);
        r0[37] = new a1(kf());
        r0[38] = new d1(kf());
        r0[39] = new f0();
        r0[40] = new com.yy.hiyo.game.framework.module.common.comhandlers.share.f(kf().yG());
        r0[41] = new com.yy.hiyo.game.framework.module.common.comhandlers.i();
        r0[42] = new n0(kf());
        r0[43] = new o0(kf());
        r0[44] = new w();
        r0[45] = new a2(kf());
        r0[46] = new b0(kf());
        r0[47] = new t0();
        r0[48] = new x1();
        r0[49] = new v1(kf());
        r0[50] = new n();
        r0[51] = new p(kf());
        r0[52] = new r1();
        r0[53] = new c0(Ze());
        r0[54] = new m(Ze());
        r0[55] = new GameTakePhotoHandler(Ze());
        r0[56] = new com.yy.hiyo.game.framework.module.common.comhandlers.d(kf());
        r0[57] = new d0();
        r0[58] = new j0();
        r0[59] = new b1(af(), Ze());
        r0[60] = new m1(kf().yG());
        r0[61] = new QueryBalanceHandler();
        r0[62] = new y1();
        r0[63] = new com.yy.hiyo.game.framework.module.common.comhandlers.j();
        return r0;
    L14:
        r6 = r9;
        goto L15
    }

    @NotNull
    public final u kf() {
        u r0 = this.i;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("mCallback");
        return null;
    }

    public final void lf(@NotNull u r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        mf(r4);
        this.k = new j(getEnv(), r4, df());
        h r0 = new h(getEnv(), Ye(), r4);
        this.j = r0;
        r0.TO(Ze().getGameInfo());
        if (Ze().getGameInfo().isWebGame() == false) goto L5;
    L6:
        j r5 = this.k;
        if (r5 != null) goto L9;
        Intrinsics.x("comGameCallAppWithEventHandler");
        r5 = null;
    L9:
        r5.init();
        return;
    L5:
        if (Ze().getGameInfo().isUnityGame() == true) goto L6;
    }

    public final void mf(@NotNull u r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    @Override // com.yy.hiyo.game.framework.core.base.BaseGamePresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        j r0 = this.k;
        if (r0 != null) goto L5;
        Intrinsics.x("comGameCallAppWithEventHandler");
        r0 = null;
    L5:
        r0.destroy();
    }
}
