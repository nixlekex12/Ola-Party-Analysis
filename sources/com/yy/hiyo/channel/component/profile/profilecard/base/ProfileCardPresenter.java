package com.yy.hiyo.channel.component.profile.profilecard.base;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.t1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.service.b1;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.base.service.z0;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.profile.giftwall.GiftWallPresenter;
import com.yy.hiyo.channel.component.profile.honor.HonorPresenter;
import com.yy.hiyo.channel.component.setting.report.ChannelReportManager;
import com.yy.hiyo.channel.component.setting.report.ChannelReportPresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.plugins.general.innerpresenter.GameOpenChannelPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.IMultiVideoPresenter;
import com.yy.hiyo.game.base.callback.IAppCallGameCallback;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import com.yy.webservice.WebEnvSettings;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nonnull;
import net.ihago.channel.srv.mgr.KickOffType;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ProfileCardPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements p, q {
    protected r h;

    class a implements IAppCallGameCallback {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ long c;
        final /* synthetic */ ProfileCardPresenter d;

        a(ProfileCardPresenter r1, String r2, String r3, long r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.hiyo.game.base.callback.IAppCallGameCallback
        public void onCallback(@NonNull String r14) {
            com.yy.base.logger.m.l("ProfileCardPresenter", "onFollowIconClick data: " + r14, new Object[0]);
            JSONObject r1 = new JSONObject(r14);     // Catch: Exception -> L10
            int r15 = r1.optInt("stateOne", 3);     // Catch: Exception -> L10
            int r3 = r1.optInt("stateTwo", 3);     // Catch: Exception -> L10
            long r8 = r1.optLong("placeNumOne", -1);     // Catch: Exception -> L10
            long r5 = r1.optLong("placeNumTwo", -1);     // Catch: Exception -> L10
            com.yy.yylite.commonbase.hiido.a r2 = com.yy.yylite.commonbase.hiido.a.o().d("60131092").p("function_id", "small_profile_follow_click").p("room_id", this.a).p("game_id", this.b).p("follow_status", r15 + "").p("followed_status", r3 + "").p("other_uid", this.c + "");     // Catch: Exception -> L10
            if (r15 != 2) goto L6;
            r2.p("follow_seat_id", r8 + "");     // Catch: Exception -> L10
        L6:
            if (r3 != 2) goto L8;
            r2.p("followed_seat_id", r5 + "");     // Catch: Exception -> L10
        L8:
            com.yy.yylite.commonbase.hiido.i.O(r2);     // Catch: Exception -> L10
            return;
        L10:
            e = move-exception;
            com.yy.base.logger.m.d("ProfileCardPresenter", "onFollowIconClick error: " + Log.getStackTraceString(e), new Object[0]);
        }
    }

    class b extends n0 {
        final /* synthetic */ ProfileCardPresenter b;

        b(ProfileCardPresenter r1) {
            this.b = r1;
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.base.n0
        protected void b(List<j1> r3) {
            if (this.b.isDestroyed() == false) goto L5;
            return;
        L5:
            if (com.yy.base.utils.r.f(r3) == true) goto L12;
            h1 r0 = this.b.getChannel().T2();
            Iterator<j1> r4 = r3.iterator();
        L8:
            if (r4.hasNext() == false) goto L13;
            r0.o2(r4.next());
            goto L8
        L13:
            return;
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.base.n0
        protected void c(List<j1> r3) {
            if (this.b.isDestroyed() == false) goto L5;
            return;
        L5:
            if (com.yy.base.utils.r.f(r3) == true) goto L12;
            h1 r0 = this.b.getChannel().T2();
            Iterator<j1> r4 = r3.iterator();
        L8:
            if (r4.hasNext() == false) goto L13;
            r0.Q6(r4.next());
            goto L8
        L13:
            return;
        }
    }

    class c implements com.yy.hiyo.channel.component.profile.profilecard.kickoff.a {
        final /* synthetic */ long a;
        final /* synthetic */ ProfileCardPresenter b;

        c(ProfileCardPresenter r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.kickoff.a
        public void a(int r5) {
            ProfileCardPresenter.pf(this.b, this.a, r5);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").e("kickout_reason").p("act_uid", this.a + "").p("gid", this.b.cf()).p("room_id", this.b.e()).p("kickout_type", r5 + "").p("user_role", this.b.getChannel().t3().d4() + ""));
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.kickoff.a
        public void cancel() {
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").e("kickout_reason").p("act_uid", this.a + "").p("gid", this.b.cf()).p("room_id", this.b.e()).p("kickout_type", "0").p("user_role", this.b.getChannel().t3().d4() + ""));
        }
    }

    class d implements com.yy.hiyo.channel.base.service.j.d {
        final /* synthetic */ int a;
        final /* synthetic */ long b;
        final /* synthetic */ ProfileCardPresenter c;

        class a implements com.yy.base.callback.a<com.yy.hiyo.channel.base.bean.k> {
            final /* synthetic */ long a;
            final /* synthetic */ d b;

            a(d r1, long r2) {
                this.b = r1;
                this.a = r2;
            }

            public void a(com.yy.hiyo.channel.base.bean.k r4) {
                if (r4.a() != 1) goto L5;
                ProfileCardPresenter r5 = this.b.c;
                long r0 = this.a;
                int r2 = 3;
            L6:
                ProfileCardPresenter.mf(r5, r0, r2);
                return;
            L5:
                r5 = this.b.c;
                r0 = this.a;
                r2 = 2;
                goto L6
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(com.yy.hiyo.channel.base.bean.k r1) {
                a(r1);
            }
        }

        d(ProfileCardPresenter r1, int r2, long r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.j.d
        public void a(int r1, String r2, Exception r3) {
            ToastUtils.q(((com.yy.hiyo.channel.cbase.context.c) this.c.getMvpContext()).getContext(), x0.k(R.string.short_tips_kick_off_failed), 0);
        }

        @Override // com.yy.hiyo.channel.base.service.j.d
        public void b(String r2, long r3, long r5) {
            ToastUtils.q(((com.yy.hiyo.channel.cbase.context.c) this.c.getMvpContext()).getContext(), x0.k(R.string.short_tips_kick_off_success), 0);
            if (this.a != KickOffType.KOT_UNFRIENDLY.getValue()) goto L6;
            ProfileCardPresenter.mf(this.c, r3, 1);
        L12:
            com.yy.base.logger.m.l("ProfileCardPresenter", "kickOutUser uid=%d success", new Object[]{Long.valueOf(r3)});
            return;
        L6:
            if (this.a != KickOffType.KOT_STRANGER.getValue()) goto L12;
            com.yy.hiyo.channel.base.service.e0 r4 = this.c.getChannel();
            if (r4 == null) goto L12;
            if (r4.Q() == null) goto L12;
            r4.Q().K3(new a(this, r3));
            goto L12
        }
    }

    class e implements com.yy.hiyo.channel.component.profile.profilecard.kickoff.b {
        final /* synthetic */ int a;
        final /* synthetic */ long b;
        final /* synthetic */ ProfileCardPresenter c;

        e(ProfileCardPresenter r1, int r2, long r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.kickoff.b
        public void a() {
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.kickoff.b
        public void b() {
            int r1 = this.a;
            if (r1 != 1) goto L7;
            ChannelReportManager r2 = new ChannelReportManager(this.c.getChannel());
            r2.E(((com.yy.hiyo.channel.cbase.context.c) this.c.getMvpContext()).getContext(), ((com.yy.hiyo.channel.cbase.context.c) this.c.getMvpContext()).getDialogLinkManager(), 17, this.b, this.c.Ze().baseInfo, "", this.c.getChannel().getOwnerUid(), 1);
            r2.E(((com.yy.hiyo.channel.cbase.context.c) this.c.getMvpContext()).getContext(), ((com.yy.hiyo.channel.cbase.context.c) this.c.getMvpContext()).getDialogLinkManager(), 11, this.b, this.c.Ze().baseInfo, "", this.c.getChannel().getOwnerUid(), 1);
            com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").e("kickout_report");
            StringBuilder r4 = new StringBuilder();
        L5:
            r4.append(this.b);
            r4.append("");
            com.yy.yylite.commonbase.hiido.i.O(r3.p("act_uid", r4.toString()));
            return;
        L7:
            if (r1 != 2) goto L10;
            com.yy.framework.core.v.r().d(com.yy.appbase.a.d.A, this.c.Ze().baseInfo.enterMode, -1, this.c.e());
            r3 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").e("kickout_set");
            r4 = new StringBuilder();
            goto L5
        L10:
            if (r1 != 3) goto L13;
            ((TopPresenter) this.c.getPresenter(TopPresenter.class)).Jf();
            r3 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").e("kickout_set_white");
            r4 = new StringBuilder();
            goto L5
        }
    }

    class f implements z0 {
        final /* synthetic */ long a;
        final /* synthetic */ boolean b;
        final /* synthetic */ ProfileCardPresenter c;

        f(ProfileCardPresenter r1, long r2, boolean r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void R(long r5) {
            if (r5 != 1) goto L5;
            ToastUtils.q(((com.yy.hiyo.channel.cbase.context.c) this.c.getMvpContext()).getContext(), x0.k(R.string.tips_channel_notice_no_permit), 0);
        L5:
            com.yy.base.logger.m.d("ProfileCardPresenter", "频道主/管理员操作uid:%d用户的麦状态状态为%b失败", new Object[]{Long.valueOf(this.a), Boolean.valueOf(this.b)});
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void onSuccess() {
            com.yy.base.logger.m.l("ProfileCardPresenter", "频道主/管理员操作uid:%d用户的麦状态为%b成功", new Object[]{Long.valueOf(this.a), Boolean.valueOf(this.b)});
        }
    }

    class g implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ long a;
        final /* synthetic */ ProfileCardPresenter b;

        g(ProfileCardPresenter r1, long r2) {
            this.b = r1;
            this.a = r2;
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
            ProfileCardPresenter.nf(this.b, this.a);
        }
    }

    class h implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ ProfileCardPresenter b;

        class a implements com.yy.appbase.service.callback.a0 {
            final /* synthetic */ h a;

            a(h r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.service.callback.a0
            public void a(int r1, String r2, String r3) {
                com.yy.base.logger.m.d("ProfileCardPresenter", "onRemoveMember getUserInfo error", new Object[0]);
            }

            @Override // com.yy.appbase.service.callback.a0
            public void b(int r5, List<UserInfoKS> r6) {
                if (com.yy.base.utils.r.f(r6) == true) goto L6;
                UserInfoKS r7 = r6.get(0);
                ToastUtils.q(((com.yy.hiyo.channel.cbase.context.c) this.a.b.getMvpContext()).getContext(), x0.l(R.string.tips_channel_remove_manager_success, new Object[]{r7.nick}), 1);
                return;
            }

            @Override // com.yy.appbase.service.callback.a0
            public /* synthetic */ int id() {
                return com.yy.appbase.service.callback.z.a(this);
            }
        }

        h(ProfileCardPresenter r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(this.a, new a(this));
        }
    }

    class i implements d1.p {
        final /* synthetic */ Runnable a;
        final /* synthetic */ ProfileCardPresenter b;

        i(ProfileCardPresenter r1, Runnable r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void a(String r1, int r2, String r3, Exception r4) {
            com.yy.base.logger.m.d("ProfileCardPresenter", "setRole error, code=%d, msg=%s", new Object[]{Integer.valueOf(r2), r3});
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tips_channel_join_net_error), 0);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void c(String r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void d(String r1, long r2, boolean r4) {
            this.a.run();
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void e(String r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void f() {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void g(String r1) {
            this.a.run();
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void h(String r3) {
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tips_channel_no_permission), 0);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void i() {
        }
    }

    class j implements IAppCallGameCallback {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ long c;
        final /* synthetic */ ProfileCardPresenter d;

        j(ProfileCardPresenter r1, String r2, String r3, long r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.hiyo.game.base.callback.IAppCallGameCallback
        public void onCallback(@NonNull String r14) {
            com.yy.base.logger.m.l("ProfileCardPresenter", "onMessageClick data: " + r14, new Object[0]);
            JSONObject r1 = new JSONObject(r14);     // Catch: Exception -> L10
            int r15 = r1.optInt("stateOne", 3);     // Catch: Exception -> L10
            int r3 = r1.optInt("stateTwo", 3);     // Catch: Exception -> L10
            long r8 = r1.optLong("placeNumOne", -1);     // Catch: Exception -> L10
            long r5 = r1.optLong("placeNumTwo", -1);     // Catch: Exception -> L10
            com.yy.yylite.commonbase.hiido.a r2 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "small_profile_message_click").p("room_id", this.a).p("game_id", this.b).p("follow_status", r15 + "").p("followed_status", r3 + "").p("other_uid", this.c + "");     // Catch: Exception -> L10
            if (r15 != 2) goto L6;
            r2.p("follow_seat_id", r8 + "");     // Catch: Exception -> L10
        L6:
            if (r3 != 2) goto L8;
            r2.p("followed_seat_id", r5 + "");     // Catch: Exception -> L10
        L8:
            com.yy.yylite.commonbase.hiido.i.O(r2);     // Catch: Exception -> L10
            return;
        L10:
            e = move-exception;
            com.yy.base.logger.m.d("ProfileCardPresenter", "onMessageClick error: " + Log.getStackTraceString(e), new Object[0]);
        }
    }

    public ProfileCardPresenter() {
    }

    public static /* synthetic */ void jf(ProfileCardPresenter r0, long r1) {
        r0.vf(r1);
    }

    public static /* synthetic */ void kf(ProfileCardPresenter r0, long r1, boolean r3) {
        r0.uf(r1, r3);
    }

    public static /* synthetic */ void lf(ProfileCardPresenter r0, String r1, long r2) {
        r0.wf(r1, r2);
    }

    static /* synthetic */ void mf(ProfileCardPresenter r0, long r1, int r3) {
        r0.zf(r1, r3);
    }

    static /* synthetic */ void nf(ProfileCardPresenter r0, long r1) {
        r0.xf(r1);
    }

    static /* synthetic */ void pf(ProfileCardPresenter r0, long r1, int r3) {
        r0.tf(r1, r3);
    }

    private boolean rf() {
        if (r() == false) goto L6;
        ToastUtils.l(com.yy.base.g.b, R.string.tips_can_not_click_in_game);
        return true;
    L6:
        return false;
    }

    private String sf(long r3, String r5) {
        if (TextUtils.isEmpty(r5) == true) goto L7;
        return t1.a(r5, "uid", "" + r3);
    L7:
        return UriProvider.B0(r3);
    }

    private void tf(long r4, int r6) {
        getChannel().O2(r4, new d(this, r6, r4), r6);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").e("room_kickout").p("uid", com.yy.appbase.account.b.n() + "").p("act_uid", r4 + "").p("plugin_id", cf()).p("room_id", e()).p("user_role", getChannel().t3().d4() + ""));
    }

    private /* synthetic */ void uf(long r6, boolean r8) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        EnterParam r0 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).F7();
        com.yy.hiyo.channel.base.bean.j1 r1 = (com.yy.hiyo.channel.base.bean.j1) r0.getExtra("ROOM_LIST_EVENT", null);
        if (r1 != null) goto L8;
    L10:
        String r2 = null;
    L12:
        if (TextUtils.isEmpty(r2) == false) goto L15;
        r2 = (String) r0.getExtra("token", null);
    L15:
        if (r6 == com.yy.appbase.account.b.n()) goto L17;
        RoomTrack r3 = RoomTrack.INSTANCE;
        String r4 = e();
        if (r8 == false) goto L23;
        r3.onVoiceRoomClickOpenMic(r4, "3", r2);
    L24:
        getChannel().D3().f4(r6, r8, new f(this, r6, r8));
        return;
    L23:
        r3.onVoiceRoomClickCloseMic(r4, "3", r2);
        goto L24
    L17:
        if (r8 == false) goto L19;
        getChannel().D3().p7(1, null);
        RoomTrack.INSTANCE.onVoiceRoomClickOpenMic(e(), "1", r2);
        return;
    L19:
        getChannel().D3().T8(1, null);
        RoomTrack.INSTANCE.onVoiceRoomClickCloseMic(e(), "1", r2);
        return;
    L8:
        if (TextUtils.isEmpty(r1.x()) == true) goto L10;
        r2 = r1.x();
        goto L12
    }

    private /* synthetic */ void vf(long r4) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.base.service.e0 r0 = getChannel();
        if (r0 != null) goto L8;
    L10:
        new com.yy.hiyo.channel.component.profile.profilecard.kickoff.h(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), new c(this, r4)).j0(ef());
        return;
    L8:
        if (r0.Q() == null) goto L10;
        r0.Q().K3(null);
        goto L10
    }

    private /* synthetic */ void wf(String r3, long r4) {
        new com.yy.framework.core.ui.dialog.frame.h(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext()).x(new com.yy.appbase.ui.dialog.f0.e().e(r3).f(x0.k(R.string.btn_ok)).h(x0.k(R.string.btn_cancel)).c(true).g(true).d(new g(this, r4)).a());
    }

    private void xf(long r9) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (rf() == true) goto L10;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.z2("1");
        h r0 = new h(this, r9);
        getChannel().t3().C2(r9, 1, "0", new i(this, r0));
        return;
    }

    private void zf(long r4, int r6) {
        new com.yy.hiyo.channel.component.profile.profilecard.kickoff.m(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), new e(this, r6, r4), r6).c0(ef());
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p
    public void A1(long r9, String r11, long r12) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (rf() == true) goto L10;
        ((ChannelReportPresenter) getPresenter(ChannelReportPresenter.class)).xf(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), r9, r11, r12);
        return;
    }

    public final void Af(long r2, @Nonnull OpenProfileFrom r4) {
        Bf(r2, true, r4);
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.q
    public void B5(long r2, com.yy.hiyo.channel.base.service.m0 r4) {
        getChannel().w3().me(r2, r4);
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p
    public void Be(long r3, String r5) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (rf() == true) goto L10;
        ((com.yy.appbase.service.h0) ServiceManagerProxy.d().U(com.yy.appbase.service.h0.class)).sw(sf(r3, r5), "");
        com.yy.hiyo.channel.cbase.channelhiido.a.a.Z1(e(), 2, 0);
        return;
    }

    public final void Bf(long r9, boolean r11, @Nonnull OpenProfileFrom r12) {
        Cf(r9, r11, r12, null, null, null);
    }

    public abstract void Cf(long r1, boolean r3, @Nonnull OpenProfileFrom r4, @Nullable Boolean r5, @Nullable String r6, @Nullable Long r7);

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p
    public void F3(final long r2) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (rf() == true) goto L10;
        new k0(this, r2).a();
        return;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p
    public void F6(long r11, String r13, String r14) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        com.yy.hiyo.relation.base.a r1 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        if (r1 == null) goto L8;
        r1.Bd(r11, com.yy.hiyo.relation.base.follow.c.a.b("1"), null, null);
    L8:
        ((IGamePlayPresenter) getPresenter(IGamePlayPresenter.class)).getRoleState(com.yy.appbase.account.b.n(), r11, new a(this, r13, r14, r11));
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p
    public void Ga(long r4) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (rf() == false) goto L8;
        return;
    L8:
        if (com.yy.base.utils.network.g.N(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext()) == true) goto L11;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
        return;
    L11:
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.relation.base.follow.a.a;
        Bundle r1 = new Bundle();
        r1.putLong("uid", r4);
        r0.setData(r1);
        com.yy.framework.core.v.r().v(r0);
        com.yy.hiyo.channel.base.hiido.b.i(getChannel().e());
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p
    public void J6(UserInfoKS r10) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (rf() == true) goto L15;
        if (r10 != null) goto L9;
        return;
    L9:
        String r0 = getChannel().e();
        BottomPresenter r2 = (BottomPresenter) getPresenter(BottomPresenter.class);
        if (r2 == null) goto L12;
        RoomTrack.INSTANCE.reportAtPeopleClick(r0, r10.uid + "", "2");
        com.yy.base.featurelog.d.b("FTMention", "showInputDialog, name:%s, uid:%s", new Object[]{r10.nick, Long.valueOf(r10.uid)});
        r2.H9("@" + r10.nick, true, r10.nick, r10.uid, null);
    L12:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.a3();
        return;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p
    public void L0() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (rf() == true) goto L10;
        String r0 = UriProvider.K0(com.yy.appbase.account.b.n(), e());
        WebEnvSettings r1 = new WebEnvSettings();
        r1.url = r0;
        r1.isShowBackBtn = false;
        r1.isFullScreen = true;
        r1.disablePullRefresh = true;
        r1.usePageTitle = false;
        r1.webViewBackgroundColor = x0.b(R.color.transparent);
        r1.webWindowAnimator = false;
        r1.hideLastWindow = false;
        ((com.yy.appbase.service.h0) ServiceManagerProxy.getService(com.yy.appbase.service.h0.class)).loadUrl(r1);
        return;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p
    public void N0(String r3) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (rf() == true) goto L10;
        ((com.yy.appbase.service.i0) ServiceManagerProxy.d().U(com.yy.appbase.service.i0.class)).nO(r3);
        return;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p
    public void Nc(final long r2, final boolean r4) {
        new m0(this, r2, r4).a();
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p
    public void R9(long r5, String r7, long r8, String r10) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (rf() == true) goto L14;
        Message r0 = Message.obtain();
        if (cf().equals("base") == false) goto L10;
        int r1 = com.yy.appbase.a.d.E;
    L11:
        r0.what = r1;
        Bundle r2 = new Bundle();
        r2.putString("currentGroupId", getChannel().e());
        r2.putLong("otherUserUid", r5);
        r2.putString("userGroupId", r7);
        r2.putLong("otherOwnerUid", r8);
        r2.putString("room_source", r10);
        r0.setData(r2);
        com.yy.framework.core.v.r().v(r0);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.J2();
        return;
    L10:
        r1 = com.yy.appbase.a.d.h0;
        goto L11
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p
    public void S0(com.yy.hiyo.channel.component.profile.fanslv.b r6) {
        if (r6.b().f() != null) goto L6;
        return;
    L6:
        if (isDestroyed() == false) goto L8;
        return;
    L8:
        if (rf() == true) goto L13;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.H2(r6.a(), r6.c(), r6.e());
        String r7 = t1.a(r6.b().f().b().a(), "uid", String.valueOf(r6.a()));
        ((com.yy.appbase.service.i0) ServiceManagerProxy.d().U(com.yy.appbase.service.i0.class)).nO(r7);
        return;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p
    public void U(long r4) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (rf() == true) goto L10;
        com.yy.base.logger.m.l("ProfileCardPresenter", "open profile window:%s", new Object[]{getChannel().e()});
        com.yy.hiyo.user.base.b.a(r4, getChannel().e());
        com.yy.hiyo.channel.component.profile.profilecard.helper.b.a.e(getChannel());
        return;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p
    public void U0(long r3) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (rf() == true) goto L10;
        ((com.duowan.hiyo.dress.base.c) ServiceManagerProxy.d().U(com.duowan.hiyo.dress.base.c.class)).mp(r3);
        return;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p
    public void Uc(final long r2, boolean r4) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (rf() == true) goto L13;
        if (r4 == false) goto L9;
        int r5 = R.string.tips_channel_remove_manager;
    L10:
        final String r6 = x0.k(r5);
        new l0(this, r6, r2).a();
        return;
    L9:
        r5 = R.string.tips_channel_remove_member;
        goto L10
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p
    public void Y4(long r4) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (rf() == false) goto L8;
        return;
    L8:
        if (com.yy.base.utils.network.g.N(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext()) == true) goto L11;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
        return;
    L11:
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.relation.base.follow.a.b;
        Bundle r1 = new Bundle();
        r1.putLong("uid", r4);
        r0.setData(r1);
        com.yy.framework.core.v.r().v(r0);
        com.yy.hiyo.channel.base.hiido.b.g();
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.q
    public void e9(long r2, @NotNull b1 r4) {
        if (isDestroyed() == false) goto L5;
    L12:
        r4.a(-1, "page has been destroyed");
        return;
    L5:
        if (rf() == true) goto L12;
        com.yy.hiyo.channel.base.service.l r0 = (com.yy.hiyo.channel.base.service.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.l.class);
        if (r0 != null) goto L10;
        return;
    L10:
        r0.Gm(r2, r4);
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.q
    public void fa(long r2, @NotNull com.yy.hiyo.channel.component.profile.giftwall.c r4) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (rf() == true) goto L10;
        ((GiftWallPresenter) getPresenter(GiftWallPresenter.class)).fa(r2, r4);
        return;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p
    public void l8(long r1, boolean r3) {
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p
    public void ma(long r11, String r13, String r14) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        ((IGamePlayPresenter) getPresenter(IGamePlayPresenter.class)).getRoleState(com.yy.appbase.account.b.n(), r11, new j(this, r13, r14, r11));
    }

    protected n0 qf() {
        return new b(this);
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p
    public boolean r() {
        return ((GameOpenChannelPresenter) getPresenter(GameOpenChannelPresenter.class)).jf();
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.q
    public void sb(long r1, @NotNull com.yy.appbase.callback.b<com.yy.hiyo.channel.component.profile.fanslv.b> r3) {
        if (isDestroyed() == true) goto L6;
        rf();
        return;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p
    public void v5(long r1) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (rf() == false) goto L8;
        return;
    L8:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(IMultiVideoPresenter.class) == false) goto L12;
        ((IMultiVideoPresenter) getPresenter(IMultiVideoPresenter.class)).Ef();
        return;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.q
    public void xd(long r2, @NotNull com.yy.appbase.callback.b<com.yy.hiyo.channel.component.profile.profilecard.b> r4) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (rf() == true) goto L10;
        ((HonorPresenter) getPresenter(HonorPresenter.class)).pf(r2, r4);
        return;
    }

    public void yf(r r1) {
        this.h = r1;
    }
}
