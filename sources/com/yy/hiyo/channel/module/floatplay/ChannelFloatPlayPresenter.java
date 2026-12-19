package com.yy.hiyo.channel.module.floatplay;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.bean.EnterInfo;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.mvp.base.callback.n;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.floatplay.FloatPlayType;
import com.yy.hiyo.wallet.base.floatplay.FromSource;
import com.yy.hiyo.wallet.base.floatplay.StartPlayResultCode;
import com.yy.hiyo.wallet.base.floatplay.e;
import com.yy.hiyo.wallet.base.floatplay.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ChannelFloatPlayPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, ChannelPageContext<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a h = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.wallet.base.floatplay.d {
        b() {
        }

        @Override // com.yy.hiyo.wallet.base.floatplay.d
        public void a(@NotNull f r3) {
            Intrinsics.checkNotNullParameter(r3, "result");
            m.l("ChannelFloatPlayPresenter", "checkStartWhenJoin result: %s", new Object[]{r3});
        }
    }

    public static final class c implements com.yy.hiyo.wallet.base.floatplay.d {
        final /* synthetic */ ChannelFloatPlayPresenter a;

        c(ChannelFloatPlayPresenter r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.hiyo.wallet.base.floatplay.d
        public void a(@NotNull f r4) {
            Intrinsics.checkNotNullParameter(r4, "result");
            m.l("ChannelFloatPlayPresenter", "startFloatGame result: %s", new Object[]{r4});
            if (r4.a() != StartPlayResultCode.SUCCESS) goto L6;
            ((com.yy.hiyo.wallet.base.floatplay.c) ((ChannelPageContext) this.a.getMvpContext()).getServiceManager().U(com.yy.hiyo.wallet.base.floatplay.c.class)).P7(((IGamePlayPresenter) this.a.getPresenter(IGamePlayPresenter.class)).getRoomGameBridge());
            return;
        }
    }

    public static final class d implements com.yy.hiyo.wallet.base.floatplay.d {
        d() {
        }

        @Override // com.yy.hiyo.wallet.base.floatplay.d
        public void a(@NotNull f r3) {
            Intrinsics.checkNotNullParameter(r3, "result");
            m.l("ChannelFloatPlayPresenter", "startFloatGame result: %s", new Object[]{r3});
        }
    }

    static {
        h = new a(null);
    }

    public ChannelFloatPlayPresenter() {
    }

    public static /* synthetic */ void jf(ChannelFloatPlayPresenter r0) {
        mf(r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void kf(EnterInfo r5) {
        if (r5 == null) goto L11;
        e r0 = new e(FloatPlayType.Companion.a(r5.getOpenGameType()), r5.getOpenGameId(), e(), FromSource.OFFICEAL);
        Object r6 = ((ChannelPageContext) getMvpContext()).F7().extra.get("game_extend");
        if ((r6 instanceof String) == false) goto L6;
        String r7 = (String) r6;
    L7:
        if (r7 != null) goto L9;
        r7 = "";
    L9:
        r0.A(getChannel().t3().d4());
        nf(r0);
        ((com.yy.hiyo.wallet.base.floatplay.c) ((ChannelPageContext) getMvpContext()).getServiceManager().U(com.yy.hiyo.wallet.base.floatplay.c.class)).nC(r0, new b(), r7);
        return;
    L6:
        r7 = null;
        goto L7
    }

    private final boolean lf() {
        if (getChannel().R2().yf().mode == 1) goto L7;
        return false;
    L7:
        return true;
    }

    private static final void mf(ChannelFloatPlayPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.getChannel().i3() == null) goto L6;
        r1.kf(r1.getChannel().i3().g);
        return;
    }

    private final void nf(e r5) {
        int[] r0 = ((SeatPresenter) getPresenter(SeatPresenter.class)).Sf();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.length == 2) goto L7;
    L9:
        boolean r1 = false;
    L10:
        if (r1 == true) goto L13;
        r0 = null;
    L13:
        if (r0 == null) goto L17;
        r5.x(48);
        r5.y(r0[1] - com.yy.appbase.f.c);
        return;
    L17:
        return;
    L7:
        if (r0[1] <= 0) goto L9;
        r1 = true;
        goto L10
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "page");
        super.Fc(r4, r5);
        if (r5 == false) goto L5;
    L11:
        if (r5 == true) goto L14;
        u.U(n.f(this, new com.yy.hiyo.channel.module.floatplay.a(this)));
        return;
    L14:
        return;
    L5:
        if (lf() == true) goto L11;
        if (((ChannelPageContext) getMvpContext()).Eb(IGamePlayPresenter.class) == false) goto L11;
        if (((com.yy.hiyo.wallet.base.floatplay.c) ((ChannelPageContext) getMvpContext()).getServiceManager().U(com.yy.hiyo.wallet.base.floatplay.c.class)).W0() == false) goto L11;
        ((com.yy.hiyo.wallet.base.floatplay.c) ((ChannelPageContext) getMvpContext()).getServiceManager().U(com.yy.hiyo.wallet.base.floatplay.c.class)).P7(((IGamePlayPresenter) getPresenter(IGamePlayPresenter.class)).getRoomGameBridge());
        goto L11
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable com.yy.hiyo.channel.cbase.c r2) {
        super.la(r2);
        if (lf() == false) goto L5;
        return;
    L5:
        if (((ChannelPageContext) getMvpContext()).Eb(IGamePlayPresenter.class) == false) goto L9;
        ((com.yy.hiyo.wallet.base.floatplay.c) ((ChannelPageContext) getMvpContext()).getServiceManager().U(com.yy.hiyo.wallet.base.floatplay.c.class)).P7(null);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void pf(@NotNull ActivityAction r9) {
        Intrinsics.checkNotNullParameter(r9, "action");
        String r10 = r9.linkUrl;
        if (((i) ServiceManagerProxy.getService(i.class)).getGameInfoByIdWithType(r10, GameInfoSource.FLOAT_PLAY) != null) goto L6;
        m.d("ChannelFloatPlayPresenter", "startGame gameInfo is null, gid: %s", new Object[]{r10});
        return;
    L6:
        FloatPlayType r0 = FloatPlayType.GAME;
        Intrinsics.checkNotNullExpressionValue(r10, "gid");
        e r3 = new e(r0, r10, e(), FromSource.ACT_PANEL);
        r3.r("roomGameList");
        r3.A(getChannel().t3().d4());
        nf(r3);
        com.hgrouter.service.b r11 = ((ChannelPageContext) getMvpContext()).getServiceManager().U(com.yy.hiyo.wallet.base.floatplay.c.class);
        Intrinsics.checkNotNullExpressionValue(r11, "mvpContext.serviceManage…tPlayService::class.java)");
        com.yy.hiyo.wallet.base.floatplay.c.a.a((com.yy.hiyo.wallet.base.floatplay.c) r11, r3, new c(this), null, 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void qf(@NotNull ActivityAction r8) {
        Intrinsics.checkNotNullParameter(r8, "action");
        e r2 = new e(FloatPlayType.Web, String.valueOf(r8.originType), e(), FromSource.ACT_PANEL);
        r2.A(getChannel().t3().d4());
        nf(r2);
        com.hgrouter.service.b r9 = ((ChannelPageContext) getMvpContext()).getServiceManager().U(com.yy.hiyo.wallet.base.floatplay.c.class);
        Intrinsics.checkNotNullExpressionValue(r9, "mvpContext.serviceManage…tPlayService::class.java)");
        com.yy.hiyo.wallet.base.floatplay.c.a.a((com.yy.hiyo.wallet.base.floatplay.c) r9, r2, new d(), null, 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void rf(@NotNull e r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.MessageBody.PARAM);
        c0 r0 = ((ChannelPageContext) getMvpContext()).getServiceManager();
        if (r0 == null) goto L8;
        com.yy.hiyo.wallet.base.floatplay.c r1 = (com.yy.hiyo.wallet.base.floatplay.c) r0.U(com.yy.hiyo.wallet.base.floatplay.c.class);
        if (r1 == null) goto L9;
        com.yy.hiyo.wallet.base.floatplay.c.a.a(r1, r8, null, null, 6, null);
        return;
    L9:
        return;
    }
}
