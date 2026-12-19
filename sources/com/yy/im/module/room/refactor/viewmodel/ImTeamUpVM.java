package com.yy.im.module.room.refactor.viewmodel;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.ITeamUpGameProfileService;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.im.chatim.IMContext;
import com.yy.im.chatim.IMViewModel;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ImTeamUpVM extends IMViewModel implements com.yy.framework.core.t {

    @NotNull
    public static final a g = null;

    @NotNull
    private final kotlin.j f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.im.chatim.d {
        final /* synthetic */ ImTeamUpVM a;
        final /* synthetic */ IMContext b;

        public static final class a implements com.yy.appbase.callback.b<Boolean> {
            final /* synthetic */ ImTeamUpVM a;
            final /* synthetic */ IMContext b;

            a(ImTeamUpVM r1, IMContext r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
                Intrinsics.checkNotNullParameter(r3, "ext");
            }

            public void a(@Nullable Boolean r4, @NotNull Object... r5) {
                Intrinsics.checkNotNullParameter(r5, "ext");
                ImTeamUpVM.cf(this.a);
                com.yy.base.event.kvo.list.a<TeamUpGameInfoBean> r6 = ((m1) ServiceManagerProxy.getService(m1.class)).a().getGameInfoList();
                if (r6 != null) goto L5;
            L8:
                boolean r7 = true;
            L9:
                if (r7 == false) goto L11;
                com.yy.im.model.a r8 = com.yy.im.module.room.utils.b.s(this.a.Ye(), false);
            L12:
                Intrinsics.checkNotNullExpressionValue(r8, "if (ServiceManagerProxy.…                        }");
                this.b.A().nf(r8, false);
                return;
            L11:
                r8 = com.yy.im.module.room.utils.b.s(this.a.Ye(), true);
                goto L12
            L5:
                if (r6.isEmpty() == true) goto L8;
                r7 = false;
                goto L9
            }
        }

        b(ImTeamUpVM r1, IMContext r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.im.chatim.d
        public void a(@NotNull List<com.yy.hiyo.im.base.data.c> r1, @NotNull com.yy.hiyo.im.base.data.c r2) {
            com.yy.im.chatim.d.a.a(this, r1, r2);
        }

        @Override // com.yy.im.chatim.d
        public void b(@NotNull List<com.yy.hiyo.im.base.data.c> r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, "imList");
            com.yy.im.chatim.d.a.b(this, r2, r3);
            if (r3 == false) goto L6;
            ImTeamUpVM r4 = this.a;
            ImTeamUpVM.df(r4, "MLBB", new a(r4, this.b));
            return;
        }
    }

    public static final class c implements ITeamUpGameProfileService.c {
        final /* synthetic */ ImTeamUpVM a;

        c(ImTeamUpVM r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.c
        public void a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "gid");
            this.a.lf(r2);
        }

        @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.c
        public void onHide() {
        }
    }

    public static final class d extends ITeamUpGameProfileService.a {
        final /* synthetic */ ImTeamUpVM a;

        d(ImTeamUpVM r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.a, com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.b
        public void S1() {
            this.a.nf(true);
        }

        @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.a, com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.b
        public void V1(@Nullable String r2) {
            this.a.lf(r2);
        }
    }

    static {
        g = new a(null);
    }

    public ImTeamUpVM() {
        this.f = kotlin.k.b(ImTeamUpVM$teamUpGamePresenter$2.INSTANCE);
    }

    public static /* synthetic */ void bf(TeamUpGameInfoBean r0, ImTeamUpVM r1, String r2) {
        mf(r0, r1, r2);
    }

    public static final /* synthetic */ void cf(ImTeamUpVM r0) {
        r0.ff();
    }

    public static final /* synthetic */ void df(ImTeamUpVM r0, String r1, com.yy.appbase.callback.b r2) {
        r0.gf(r1, r2);
    }

    private final void ff() {
        ((m1) ServiceManagerProxy.getService(m1.class)).gy();
    }

    private final void gf(String r2, com.yy.appbase.callback.b<Boolean> r3) {
        ((m1) ServiceManagerProxy.getService(m1.class)).Fg(r2, r3);
    }

    private final com.yy.hiyo.channel.base.l hf() {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        return (com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class);
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private final String m820if(String r4) {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        String r1 = null;
        if (r0 == null) goto L7;
        com.yy.hiyo.game.service.i r2 = (com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class);
        if (r2 == null) goto L7;
        GameInfo r5 = r2.getGameInfoByIdWithType(r4, GameInfoSource.IN_VOICE_ROOM);
    L8:
        if (r5 == null) goto L10;
        r1 = r5.getGname();
    L10:
        if (r1 != null) goto L13;
        return "";
    L13:
        return r1;
    L7:
        r5 = null;
        goto L8
    }

    private final ITeamUpGameProfileService jf() {
        return (ITeamUpGameProfileService) this.f.getValue();
    }

    private static final void mf(TeamUpGameInfoBean r7, ImTeamUpVM r8, String r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> r10 = com.yy.hiyo.im.n.a.m(r7, r8.Ye());
        com.yy.hiyo.im.l r1 = ((com.yy.hiyo.im.r) r8.getServiceManager().U(com.yy.hiyo.im.r.class)).wx();
        Intrinsics.checkNotNullExpressionValue(r1, "getServiceManager().getS…::class.java).sendService");
        if (r10 == null) goto L5;
        com.yy.hiyo.im.base.m r2 = (com.yy.hiyo.im.base.m) r10.first;
    L6:
        if (r10 == null) goto L8;
        ImMessageDBBean r3 = (ImMessageDBBean) r10.second;
    L9:
        com.yy.hiyo.im.l.a.a(r1, r2, r3, null, 4, null);
        r8.qf(r9);
        r8.getMvpContext().r().Vf(r9);
        return;
    L8:
        r3 = null;
        goto L9
    L5:
        r2 = null;
        goto L6
    }

    private final void qf(String r4) {
        com.yy.base.logger.m.l("ImTeamUpVM", "showSysCreateTeamUpChannel gid:" + r4, new Object[0]);
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        com.yy.im.model.a r5 = com.yy.im.module.room.utils.b.a(Ye(), r4);
        Intrinsics.checkNotNullExpressionValue(r5, "generateCreateTeamUpTipData(mTargetUid, gid)");
        getMvpContext().A().nf(r5, true);
    }

    public final void ef(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "gid");
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.d.J0;
        Bundle r2 = new Bundle();
        r2.putString("gid", r8);
        r2.putString(RemoteMessageConst.Notification.CHANNEL_ID, "");
        r2.putBoolean("groupParty", false);
        kotlin.jvm.internal.d0 r0 = kotlin.jvm.internal.d0.a;
        String r3 = x0.k(R.string.im_enter_team_up_channel_title);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string\n     …er_team_up_channel_title)");
        String r4 = String.format(r3, Arrays.copyOf(new Object[]{m820if(r8)}, 1));
        Intrinsics.checkNotNullExpressionValue(r4, "format(format, *args)");
        r2.putString("channelName", r4);
        r1.setData(r2);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.H, this);
        com.yy.framework.core.v.r().v(r1);
        getMvpContext().r().Uf(r8);
    }

    public void kf(@NotNull IMContext r4) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super.onInit(r4);
        com.yy.base.logger.m.l("ImTeamUpVM", "onInit", new Object[0]);
        r4.A().sf(new b(this, r4));
    }

    public final void lf(@Nullable final String r4) {
        com.yy.base.logger.m.l("ImTeamUpVM", "sendTeamUpGameCard gid:" + r4, new Object[0]);
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        Iterator<TeamUpGameInfoBean> r0 = ((m1) ServiceManagerProxy.getService(m1.class)).a().getGameInfoList().iterator();
    L7:
        if (r0.hasNext() == false) goto L15;
        final TeamUpGameInfoBean r1 = r0.next();
        if (Intrinsics.c(r1.getGid(), r4) == false) goto L7;
        com.yy.base.taskexecutor.u.q(new o0(r1, this, r4));
        return;
    }

    public final void nf(boolean r7) {
        jf().c(null, "", r7, ITeamUpGameProfileService.OpenTeamUpSource.TEAM_UP_IM, new c(this));
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r25) {
        String r1 = null;
        if (r25 == null) goto L5;
        Object r2 = r25.b;
    L6:
        if (r2 == null) goto L95;
        int r3 = com.yy.appbase.notify.a.H;
        if (r3 != r25.a) goto L95;
        Object r0 = r25.b;
        if ((r0 instanceof String) == false) goto L95;
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.String");
        String r9 = (String) r0;
        if (com.yy.base.utils.r.e(r9) == false) goto L14;
        return;
    L14:
        com.yy.framework.core.z.i().t(r3, this);
        com.yy.hiyo.channel.base.l r4 = hf();
        if (r4 == null) goto L23;
        com.yy.hiyo.channel.base.service.j r5 = r4.tm(r9);
        if (r5 == null) goto L23;
        com.yy.hiyo.channel.base.service.plugin.a r6 = r5.R2();
        if (r6 == null) goto L23;
        ChannelPluginData r7 = r6.yf();
        if (r7 == null) goto L23;
        String r21 = r7.getPluginId();
    L24:
        com.yy.hiyo.channel.base.l r8 = hf();
        if (r8 == null) goto L33;
        com.yy.hiyo.channel.base.service.j r10 = r8.tm(r9);
        if (r10 == null) goto L33;
        com.yy.hiyo.channel.base.service.plugin.a r11 = r10.R2();
        if (r11 == null) goto L33;
        ChannelPluginData r12 = r11.yf();
        if (r12 == null) goto L33;
        int r23 = r12.mode;
    L34:
        com.yy.hiyo.channel.base.l r13 = hf();
        if (r13 == null) goto L45;
        com.yy.hiyo.channel.base.service.j r14 = r13.tm(r9);
        if (r14 == null) goto L45;
        com.yy.hiyo.channel.base.service.y r15 = r14.x();
        if (r15 == null) goto L45;
        ChannelDetailInfo r16 = r15.a1();
        if (r16 == null) goto L45;
        ChannelInfo r17 = r16.baseInfo;
        if (r17 == null) goto L45;
        String r18 = r17.name;
    L46:
        com.yy.hiyo.channel.base.l r19 = hf();
        if (r19 == null) goto L76;
        com.yy.hiyo.channel.base.service.j r20 = r19.tm(r9);
        if (r20 == null) goto L76;
        com.yy.hiyo.channel.base.service.y r22 = r20.x();
        if (r22 == null) goto L76;
        ChannelDetailInfo r24 = r22.a1();
        if (r24 == null) goto L76;
        ChannelInfo r26 = r24.baseInfo;
        if (r26 == null) goto L76;
        String r27 = r26.avatar;
        if (r27 == null) goto L76;
        if (r27.length() != 0) goto L61;
        boolean r28 = true;
    L62:
        if (r28 == false) goto L75;
        com.yy.hiyo.channel.base.l r29 = hf();
        if (r29 == null) goto L74;
        com.yy.hiyo.channel.base.service.j r30 = r29.tm(r9);
        if (r30 == null) goto L74;
        com.yy.hiyo.channel.base.service.y r31 = r30.x();
        if (r31 == null) goto L74;
        ChannelDetailInfo r32 = r31.a1();
        if (r32 == null) goto L74;
        ChannelInfo r33 = r32.baseInfo;
        if (r33 == null) goto L74;
        r27 = r33.roomAvatar;
    L74:
        r27 = null;
    L75:
        String r110 = r27;
    L77:
        UserInfoKS r34 = getMvpContext().I().pf();
        UserInfoKS r35 = getMvpContext().I().nf();
        com.yy.hiyo.im.n r36 = com.yy.hiyo.im.n.a;
        long r37 = Ye();
        if (r34 == null) goto L80;
        String r38 = r34.avatar;
    L81:
        if (r34 == null) goto L83;
        String r39 = r34.nick;
    L84:
        if (r35 == null) goto L86;
        String r111 = r35.avatar;
    L88:
        if (r34 == null) goto L90;
        String r40 = r34.city;
    L91:
        if (r35 == null) goto L93;
        r1 = r35.city;
    L93:
        Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> r41 = r36.L(r37, r38, r39, r9, r18, r111, null, Intrinsics.c(r40, r1), "", "", "", "", r110, "", "", r21, "", r23);
        com.yy.hiyo.im.l r42 = ((com.yy.hiyo.im.r) getServiceManager().U(com.yy.hiyo.im.r.class)).wx();
        Intrinsics.checkNotNullExpressionValue(r42, "getServiceManager().getS…::class.java).sendService");
        com.yy.hiyo.im.l.a.a(r42, (com.yy.hiyo.im.base.m) r41.first, (ImMessageDBBean) r41.second, null, 4, null);
        return;
    L90:
        r40 = null;
        goto L91
    L86:
        r111 = null;
        goto L88
    L83:
        r39 = null;
        goto L84
    L80:
        r38 = null;
        goto L81
    L61:
        r28 = false;
    L76:
        r110 = null;
    L45:
        r18 = null;
    L33:
        r23 = -1;
    L23:
        r21 = null;
    L95:
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.framework.core.z.i().t(com.yy.appbase.notify.a.H, this);
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        kf((IMContext) r1);
    }

    public final void pf() {
        ITeamUpGameProfileService.DefaultImpls.b(jf(), null, null, new d(this), null, 10, null);
    }
}
