package com.yy.hiyo.component.publicscreen;

import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.e1;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.component.publicscreen.msg.TeamUpRoomMsg;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.JoinApplyRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class TeamUpGuidePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.framework.core.t {

    @NotNull
    private String h;

    public static final class a implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ TeamUpGuidePresenter a;
        final /* synthetic */ TeamUpRoomMsg b;

        a(TeamUpGuidePresenter r1, TeamUpRoomMsg r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            com.yy.appbase.ui.dialog.g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            com.yy.appbase.ui.dialog.g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            TeamUpGuidePresenter.kf(this.a, this.b);
        }
    }

    public static final class b implements d1.k {
        final /* synthetic */ TeamUpGuidePresenter a;
        final /* synthetic */ TeamUpRoomMsg b;

        b(TeamUpGuidePresenter r1, TeamUpRoomMsg r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void b(@Nullable String r1, int r2) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void c(@Nullable String r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void k(@Nullable String r1, @Nullable String r2, @Nullable ChannelUser r3) {
            if (p1.E(r2) == false) goto L7;
            if (r3 == null) goto L8;
            TeamUpGuidePresenter.jf(this.a, this.b);
            return;
        L8:
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void l(@Nullable String r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void m(@Nullable String r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void n(@Nullable String r1, @Nullable String r2) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void o(@Nullable String r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public /* synthetic */ void p(String r1, JoinApplyRes r2) {
            e1.a(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void q(@Nullable String r1) {
        }
    }

    public TeamUpGuidePresenter() {
        this.h = "";
    }

    public static final /* synthetic */ void jf(TeamUpGuidePresenter r0, TeamUpRoomMsg r1) {
        r0.mf(r1);
    }

    public static final /* synthetic */ void kf(TeamUpGuidePresenter r0, TeamUpRoomMsg r1) {
        r0.pf(r1);
    }

    private final void mf(TeamUpRoomMsg r5) {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.J0;
        Bundle r1 = new Bundle();
        r1.putString("gid", r5.getGid());
        r1.putString(RemoteMessageConst.Notification.CHANNEL_ID, e());
        r1.putBoolean("groupParty", true);
        r0.setData(r1);
        this.h = r5.getGid();
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.H, this);
        com.yy.framework.core.v.r().v(r0);
    }

    private final void pf(TeamUpRoomMsg r4) {
        com.yy.hiyo.channel.base.service.e0 r0 = getChannel();
        if (r0 == null) goto L12;
        d1 r1 = r0.t3();
        if (r1 == null) goto L13;
        com.yy.hiyo.channel.base.x r2 = com.yy.hiyo.channel.base.x.a;
        com.yy.hiyo.channel.base.service.e0 r3 = getChannel();
        if (r3 == null) goto L9;
        EnterParam r5 = r3.v();
    L10:
        r1.kg(r2.a(r5), new b(this, r4));
        return;
    L9:
        r5 = null;
        goto L10
    L13:
        return;
    }

    public final void lf() {
        if (ChannelDefine.b(getChannel().R2().yf().mode) == false) goto L14;
        EnterParam r0 = getChannel().v();
        if (r0 == null) goto L7;
        int r1 = r0.entry;
    L9:
        if (r1 != EnterParam.e.t) goto L15;
        String r2 = (String) getChannel().v().getExtra("team_up_gid", "");
        if (p1.G(r2) == false) goto L16;
        PublicScreenPresenter r3 = (PublicScreenPresenter) getPresenter(PublicScreenPresenter.class);
        TeamUpRoomMsg r4 = j.j0(r2);
        Intrinsics.checkNotNullExpressionValue(r4, "generateTeamUpRoomMsg(gid)");
        r3.b8(r4);
        com.yy.hiyo.channel.cbase.module.teamup.a.a.q(e(), r2);
        return;
    L16:
        return;
    L15:
        return;
    L7:
        r1 = 0;
        goto L9
    }

    public final void nf(@NotNull TeamUpRoomMsg r6) {
        Intrinsics.checkNotNullParameter(r6, "teamUpRoomMsg");
        if (getChannel().t3().x4(com.yy.appbase.account.b.n()) == true) goto L5;
        com.yy.appbase.ui.dialog.f0 r0 = new com.yy.appbase.ui.dialog.f0(x0.k(R.string.tips_need_join_team_up_channel), x0.k(R.string.title_top_join), x0.k(R.string.cancel), new a(this, r6));
        new com.yy.framework.core.ui.dialog.frame.h(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext()).x(r0);
    L6:
        com.yy.hiyo.channel.cbase.module.teamup.a.a.p(e(), r6.getGid());
        return;
    L5:
        mf(r6);
        goto L6
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull com.yy.framework.core.y r13) {
        Intrinsics.checkNotNullParameter(r13, RemoteMessageConst.NOTIFICATION);
        Object r0 = r13.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (com.yy.appbase.notify.a.H == r13.a) goto L7;
        return;
    L7:
        if ((r0 instanceof String) == false) goto L21;
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.String");
        String r3 = (String) r0;
        if (r.e(r3) == false) goto L11;
        return;
    L11:
        ChannelDetailInfo r14 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.l.class)).tm(r3).x().a1();
        if (r14 == null) goto L16;
        ChannelInfo r15 = r14.baseInfo;
        if (r15 == null) goto L16;
        String r16 = r15.name;
    L17:
        RoomTrack r1 = RoomTrack.INSTANCE;
        r1.reportNewRoomSuccess("4", r3, r16, "2", "1", "0", String.valueOf(getChannel().t3().d4()), this.h, "", "");
        return;
    L16:
        r16 = null;
        goto L17
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.framework.core.z.i().t(com.yy.appbase.notify.a.H, this);
    }
}
