package com.yy.hiyo.channel.module.main;

import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.appbase.ui.dialog.e0;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.unifyconfig.config.ec;
import com.yy.appbase.unifyconfig.config.r1;
import com.yy.appbase.unifyconfig.config.y0;
import com.yy.base.event.fw.FWEventActionKey;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.TeamUpInfoBean;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.q0;
import com.yy.hiyo.channel.component.music.MusicHelper;
import com.yy.hiyo.channel.module.main.enter.ChannelKeepAliveService;
import com.yy.hiyo.channel.module.main.enter.gameenter.GameEnterDispatchController;
import com.yy.hiyo.channel.service.ChannelRecover;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.invitation.code.base.bean.InternalTestStatusKvoData;
import com.yy.hiyo.proto.GlobalBanInterface;
import com.yy.mediaservice.PlayerStatus;
import com.yy.mediaservice.c0;
import com.yy.mediaservice.n0;
import java.util.HashMap;
import java.util.Map;
import net.ihago.channel.srv.mgr.ECode;
import net.ihago.channel.srv.mgr.KickOffType;

/* JADX INFO: loaded from: classes7.dex */
public class m extends com.yy.hiyo.mvp.base.r implements r.o {
    private z b;
    private z c;
    private GameEnterDispatchController d;

    @NonNull
    private final com.yy.hiyo.channel.module.main.enter.d f;
    private final ChannelRecover g;
    private final com.yy.hiyo.channel.module.main.enter.tips.a h;
    private final com.yy.hiyo.channel.module.main.game.m i;
    private EnterParam j;
    private boolean k;
    private volatile Runnable l;
    com.yy.base.event.kvo.helper.a m;
    private com.yy.hiyo.channel.base.i n;

    class a implements com.yy.hiyo.channel.base.l.j<MyJoinChannelItem, Boolean> {
        private boolean a;
        final /* synthetic */ String b;
        final /* synthetic */ m c;

        a(m r1, String r2) {
            this.c = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.l.j
        public boolean a() {
            return this.a;
        }

        @Override // androidx.arch.core.util.a
        public /* bridge */ /* synthetic */ Object apply(Object r1) {
            return b((MyJoinChannelItem) r1);
        }

        public Boolean b(MyJoinChannelItem r3) {
            if (r3.cid.equals(this.b) == false) goto L15;
            boolean r0 = true;
            this.a = true;
            ChannelUser r4 = r3.myRoleData;
            if (r4 == null) goto L15;
            int r5 = r4.roleType;
            if (r5 == 15) goto L13;
            if (r5 == 10) goto L13;
            r0 = false;
        L13:
            return Boolean.valueOf(r0);
        L15:
            return Boolean.FALSE;
        }
    }

    class b implements com.yy.hiyo.channel.module.main.enter.f.c {
        final /* synthetic */ Runnable a;
        final /* synthetic */ EnterParam b;
        final /* synthetic */ m c;

        b(m r1, Runnable r2, EnterParam r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.module.main.enter.f.c
        public void a() {
            com.yy.base.logger.m.l("ChannelController", "HomeMainController 协议弹窗点击agree", new Object[0]);
            d1.u("key_voice_room_agreement_showed", true);
            this.a.run();
        }

        @Override // com.yy.hiyo.channel.module.main.enter.f.c
        public void onCancel() {
            EnterParam r0 = this.b;
            if (r0 == null) goto L6;
            r0.callbackOnError(1000001, "cancel agree privacy");
            return;
        }
    }

    class c implements com.yy.appbase.ui.dialog.x {
        final /* synthetic */ long a;
        final /* synthetic */ String b;
        final /* synthetic */ m c;

        c(m r1, long r2, String r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            String r0 = UriProvider.z0();
            ((i0) ServiceManagerProxy.d().U(i0.class)).nO(r0);
            com.yy.hiyo.channel.cbase.channelhiido.b.a.j(this.a, this.b);
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
            com.yy.base.logger.m.l("ChannelController", "showConfirmDialog cancel", new Object[0]);
            com.yy.hiyo.channel.cbase.channelhiido.b.a.g(this.a, this.b);
        }
    }

    class d implements h0 {
        final /* synthetic */ com.yy.hiyo.channel.base.w a;
        final /* synthetic */ m b;

        d(m r1, com.yy.hiyo.channel.base.w r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            m.IO(this.b, this.a.a(), this.a.b());
        }
    }

    class e implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ m b;

        e(m r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.JO(this.b, null);
            z r1 = m.KO(this.b);
            if ((m.KO(this.b) instanceof com.yy.hiyo.channel.module.main.a) == false) goto L5;
            return;
        L5:
            if (r1 == null) goto L33;
            String r0 = r1.getChannel().R2().yf().getPluginId();
            ec.a r2 = ec.c;
            if (r2.a(r0) == true) goto L10;
            return;
        L10:
            if (r2.b() == false) goto L15;
            if (this.a == true) goto L15;
            return;
        L15:
            if (r1.getChannel().s3().Wd().g() == false) goto L18;
            return;
        L18:
            if (r1.getChannel().s3().Wd().d() == true) goto L20;
        L22:
            m.MO(this.b, r1.qL());
            boolean r3 = true;
            m.LO(this.b).savingStatesForTeamUp = true;
            com.yy.base.env.l.z0 = true;
            if (TextUtils.isEmpty(m.LO(this.b).roomId) == false) goto L25;
            m.LO(this.b).setExtra("key_cache_channel_id", r1.e());
        L25:
            Object r4 = this.b.sendMessageSync(com.yy.hiyo.channel.b.t);
            m r5 = this.b;
            if ((r4 instanceof Boolean) == true) goto L28;
        L30:
            r3 = false;
        L31:
            m.NO(r5, r3);
            com.yy.base.logger.m.l("ChannelController", "destroy window for team up", new Object[0]);
            r1.cz(false, null, null, true, null, 0);
            return;
        L28:
            if (((Boolean) r4).booleanValue() == false) goto L30;
        L20:
            if (this.a == true) goto L22;
            return;
        }
    }

    public m(com.yy.framework.core.m r4) {
        super(r4);
        this.i = new com.yy.hiyo.channel.module.main.game.m();
        this.j = null;
        this.k = false;
        this.l = null;
        this.m = new com.yy.base.event.kvo.helper.a(this);
        this.n = null;
        com.yy.hiyo.channel.module.main.enter.d r5 = new com.yy.hiyo.channel.module.main.enter.d(getEnvironment());
        this.f = r5;
        this.g = new ChannelRecover(r5);
        this.h = new com.yy.hiyo.channel.module.main.enter.tips.a(this.mContext, this);
        registerMessage(com.yy.appbase.a.d.i);
        registerMessage(com.yy.hiyo.channel.b.e);
        registerMessage(com.yy.hiyo.channel.b.f);
        registerMessage(com.yy.hiyo.channel.b.o);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.r, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.q, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.e, this);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.F, this);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.b0, this);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.Q, this);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.w, this);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.v, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.i, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.a0.s0, this);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.d0, this);
        if (com.yy.base.utils.g.e() == true) goto L5;
    L7:
        com.yy.base.logger.m.l("ChannelController", "not start channel task monitor!", new Object[0]);
    L9:
        if (com.yy.base.g.p == false) goto L12;
        dP();
        return;
    L12:
        return;
    L5:
        if (d1.g("channel_opt_switch", false) == false) goto L7;
        com.yy.base.logger.m.l("ChannelController", "start channel task monitor!", new Object[0]);
        com.yy.base.logger.perf.a.b("ChannelOptPerfActionLog", "end last!", new Object[0]);
        com.yy.base.logger.perf.a.d("ChannelOptPerfActionLog", "", new Object[0]);
        goto L9
    }

    public static /* synthetic */ void AO(m r0, Message r1, EnterParam r2, boolean r3, boolean r4) {
        r0.mP(r1, r2, r3, r4);
    }

    private void AP(q0 r6) {
        if (r6.d == KickOffType.KOT_GAMBLING_NOT_PERMIT.getValue()) goto L5;
    L7:
        String r0 = x0.k(R.string.tips_channel_be_kick_off);
        if (TextUtils.isEmpty(r6.f) == true) goto L10;
        r0 = r6.f;
    L10:
        boolean r1 = false;
        com.yy.appbase.ui.toast.h.c(r0, 0);
        com.yy.base.logger.m.l("ChannelController", "showKickoffTipsView reason:" + r6.d, new Object[0]);
        if (r6.d != KickOffType.KOT_UNFRIENDLY.getValue()) goto L16;
        int r2 = R.string.kick_off_dialog_tip_content1;
    L13:
        String r3 = x0.k(r2);
    L14:
        r1 = true;
    L25:
        if (r1 == false) goto L32;
        com.yy.hiyo.channel.component.profile.profilecard.kickoff.j r4 = new com.yy.hiyo.channel.component.profile.profilecard.kickoff.j();
        r4.d(r3);
        if (this.mDialogLinkManager != null) goto L29;
        this.mDialogLinkManager = new com.yy.framework.core.ui.dialog.frame.h(getContext());
    L29:
        this.mDialogLinkManager.x(r4);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").e("kickedout_popup").p("kickout_type", r6.d + ""));
        return;
    L32:
        return;
    L16:
        if (r6.d != KickOffType.KOT_NON_INTERACTION.getValue()) goto L19;
        r2 = R.string.kick_off_dialog_tip_content2;
        goto L13
    L19:
        if (r6.d != KickOffType.KOT_STRANGER.getValue()) goto L22;
        r2 = R.string.kick_off_dialog_tip_content3;
        goto L13
    L22:
        if (r6.d != KickOffType.KOT_GROUNDLESS.getValue()) goto L24;
        r3 = "";
        goto L14
    L24:
        r3 = "";
        goto L25
    L5:
        if (TextUtils.isEmpty(r6.f) == true) goto L7;
        yP(r6.b, r6.e, r6.f);
    }

    public static /* synthetic */ void BO(Message r0, com.yy.hiyo.channel.base.t r1) {
        nP(r0, r1);
    }

    private void BP(com.yy.hiyo.channel.base.w r9) {
        f0 r7 = new f0(r9.c(), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, true, new d(this, r9));
        getDialogLinkManager().x(r7);
    }

    public static /* synthetic */ void CO(Runnable r0, boolean r1) {
        rP(r0, r1);
    }

    private void CP(String r5, int r6) {
        if (com.yy.base.utils.network.g.N(getContext()) == true) goto L6;
        com.yy.base.logger.m.l("ChannelController", "vip seat, Network error!", new Object[0]);
        return;
    L6:
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 != null) goto L10;
        com.yy.base.logger.m.l("ChannelController", "vip seat, sitDown getIChannelCenterService is null", new Object[0]);
        return;
    L10:
        com.yy.hiyo.channel.base.service.j r1 = r0.T0();
        if (r1 != null) goto L13;
    L20:
        com.yy.base.logger.m.l("ChannelController", "vip seat, cur channel error", new Object[0]);
        return;
    L13:
        if (p1.k(r1.e(), r5) == false) goto L20;
        if (r1.T2().Fa(com.yy.appbase.account.b.n()) == false) goto L18;
        r1.T2().B4(r6, null);
        return;
    L18:
        r1.T2().zc(r6, null);
    }

    public static /* synthetic */ void DO(Runnable r0, boolean r1) {
        qP(r0, r1);
    }

    public static /* synthetic */ void EO(m r0, EnterParam r1) {
        r0.pP(r1);
    }

    public static /* synthetic */ void FO(m r0) {
        r0.lP();
    }

    public static /* synthetic */ void GO(m r0, String r1) {
        r0.jP(r1);
    }

    public static /* synthetic */ void HO(m r0, EnterParam r1) {
        r0.hP(r1);
    }

    static /* synthetic */ void IO(m r0, String r1, int r2) {
        r0.CP(r1, r2);
    }

    static /* synthetic */ Runnable JO(m r0, Runnable r1) {
        r0.l = r1;
        return r1;
    }

    static /* synthetic */ z KO(m r0) {
        return r0.b;
    }

    static /* synthetic */ EnterParam LO(m r0) {
        return r0.j;
    }

    static /* synthetic */ EnterParam MO(m r0, EnterParam r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ boolean NO(m r0, boolean r1) {
        r0.k = r1;
        return r1;
    }

    private void OO(com.yy.hiyo.channel.base.bean.j r5) {
        z r0 = this.b;
        if (r0 != null) goto L5;
    L7:
        bP(r5.a);
        z r1 = this.c;
        if (r1 != null) goto L10;
        return;
    L10:
        if (p1.k(r1.e(), r5.a) == true) goto L12;
        return;
    L12:
        if (this.b != null) goto L14;
        boolean r6 = true;
    L15:
        UO(r6);
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.tips_group_banned), 0);
        return;
    L14:
        r6 = false;
        goto L15
    L5:
        if (p1.k(r0.e(), r5.a) == false) goto L7;
        RO();
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.tips_group_banned), 0);
        goto L7
    }

    private void PO(String r3) {
        z r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (p1.k(r0.e(), r3) == true) goto L7;
        return;
    L7:
        if (this.b.getChannel() != null) goto L9;
    L13:
        RO();
        bP(r3);
        return;
    L9:
        if (this.b.getChannel().t3() == null) goto L13;
        if (this.b.getChannel().t3().d4() == 15) goto L13;
        ToastUtils.l(com.yy.base.g.b, R.string.tip_completed_close_room);
        goto L13
    }

    private void QO() {
        RO();
        UO(false);
        bP(null);
    }

    private void RO() {
        SO(null, null, 0);
    }

    private void SO(com.yy.appbase.callback.c r7, String r8, int r9) {
        TO(false, r7, null, r8, r9);
    }

    private void TO(boolean r9, com.yy.appbase.callback.c r10, Map<String, Object> r11, String r12, int r13) {
        z r0 = this.b;
        boolean r4 = true;
        if (r0 != null) goto L5;
    L17:
        boolean r1 = false;
    L18:
        if (r1 == false) goto L22;
        if (r10 == null) goto L43;
        r10.a(true);
        return;
    L43:
        return;
    L22:
        z r6 = this.b;
        if (r6 == null) goto L40;
        Object[] r7 = new Object[1];
        if (r6.qL() == null) goto L27;
        String r8 = this.b.qL().toString();
    L28:
        r7[0] = r8;
        com.yy.base.logger.m.l("ChannelController", "curJoinedChannel destroy :%s", r7);
        xP(this.b);
        if (p1.G(r12) == true) goto L31;
    L33:
        boolean r2 = false;
    L34:
        z r14 = this.b;
        if (r2 == true) goto L39;
        if (r1 == true) goto L39;
        r4 = false;
    L39:
        r14.cz(r9, r10, r11, r4, r12, r13);
        return;
    L31:
        if (p1.k(this.b.e(), r12) == false) goto L33;
        r2 = true;
        goto L34
    L27:
        r8 = this.b.e();
        goto L28
    L40:
        if (r10 == null) goto L45;
        r10.a(true);
        return;
    L45:
        return;
    L5:
        if (this.c == null) goto L17;
        com.yy.base.logger.m.l("ChannelController", "nextJoinSuccessChannel:%s,curJoinedChannel:%s,curJoiningChannel:%s,curJoiningSubChannel:%s", new Object[]{r12, r0.e(), this.c.e(), this.c.mj()});
        if (r12 == null) goto L17;
        if (p1.k(this.b.e(), r12) == true) goto L17;
        if (p1.k(this.c.e(), r12) == false) goto L17;
        if (p1.G(this.c.mj()) == false) goto L17;
        if (p1.k(this.b.e(), this.c.mj()) == false) goto L17;
        r1 = true;
        goto L18
    }

    private void UO(boolean r4) {
        z r0 = this.c;
        if (r0 == null) goto L10;
        Object[] r1 = new Object[1];
        if (r0.qL() == null) goto L7;
        String r2 = this.c.qL().toString();
    L8:
        r1[0] = r2;
        com.yy.base.logger.m.l("ChannelController", "destroy curJoiningChannel:%s", r1);
        this.c.rE(r4);
        return;
    L7:
        r2 = this.c.e();
        goto L8
    }

    private void VO(EnterParam r11) {
        boolean r3 = false;
        com.yy.base.logger.m.l("ChannelController", "enterChannelNow params:%s", new Object[]{r11.toString()});
        dP();
        sendMessageSync(com.yy.framework.core.d.ENTER_VOICE_ROOM_CLOSE_IM_MIC);
        if (this.c != null) goto L5;
    L9:
        boolean r1 = false;
    L10:
        if (r1 == true) goto L15;
        UO(false);
        com.yy.hiyo.channel.module.main.enter.a.a(null);
        if (p1.G(r11.roomId) == false) goto L15;
        com.yy.hiyo.channel.base.utils.c.c(r11.roomId).a("enterChannel", new Object[0]);
    L15:
        if (this.b != null) goto L17;
        com.yy.hiyo.channel.base.utils.c.d(r11.roomId);
        if (u.hP() == false) goto L70;
        z r2 = new u(getEnvironment(), this);
    L71:
        this.c = r2;
        this.c.mA(r11, com.yy.hiyo.channel.base.j.a(r11), true ^ r11.savingStatesForTeamUp);
        r11.enterStartTime = System.currentTimeMillis();
        return;
    L70:
        r2 = new r(getEnvironment(), this);
        goto L71
    L17:
        if (p1.E(r11.roomId) == true) goto L23;
        if (p1.k(r11.roomId, this.b.e()) == false) goto L23;
        this.b.tI(r11);
        r11.callbackOnError(1000015, "in same channel");
        return;
    L23:
        if (u.hP() == false) goto L26;
        u r4 = new u(getEnvironment(), this);
        this.c = r4;
        r4.mA(r11, true, !r11.savingStatesForTeamUp);
        r11.enterStartTime = System.currentTimeMillis();
        Runnable r0 = new com.yy.hiyo.channel.module.main.e(this);
    L25:
        com.yy.base.taskexecutor.u.W(r0);
    L66:
        com.yy.hiyo.channel.base.utils.c.d(r11.roomId);
        return;
    L26:
        final String r6 = "";
        if (r11.entry != 24) goto L29;
    L45:
        String r5 = "";
    L46:
        Boolean r7 = (Boolean) r11.getExtra("shouldexitCurChannel", Boolean.FALSE);
        if (EnterParam.useTextChannelAndVoiceCoexistence() == false) goto L54;
        if (p1.G(r11.roomId) == false) goto L54;
        if (p1.k(r11.roomId, this.b.mj()) == false) goto L54;
        this.b.tI(r11);
        r11.callbackOnError(1000015, "in same channel");
    L64:
        if (p1.G(r6) == false) goto L66;
        r0 = new f(this, r6);
    L54:
        if (EnterParam.useTextChannelAndVoiceCoexistence() == true) goto L56;
    L61:
        r r8 = new r(getEnvironment(), this);
        this.c = r8;
        r8.mA(r11, com.yy.hiyo.channel.base.j.a(r11), true ^ r11.savingStatesForTeamUp);
    L62:
        r11.enterStartTime = System.currentTimeMillis();
        r6 = r5;
        goto L64
    L56:
        if (p1.G(r11.roomId) == false) goto L61;
        if (r3 == false) goto L61;
        if (r7.booleanValue() == true) goto L61;
        com.yy.hiyo.channel.module.main.a r9 = new com.yy.hiyo.channel.module.main.a(getEnvironment(), this, this.b);
        this.c = r9;
        r9.mA(r11, true, !r11.savingStatesForTeamUp);
        goto L62
    L29:
        if (this.b.getChannel() == null) goto L45;
        if (this.b.getChannel().R2().yf() == null) goto L45;
        if (this.b.getChannel().R2().yf().mode == 1) goto L35;
        boolean r10 = true;
    L36:
        int r12 = ((Integer) r11.getExtra("pluginType", 0)).intValue();
        if (r12 <= 0) goto L44;
        if (r12 == 1) goto L44;
        if (this.b.getChannel().R2().yf().isVideoMode() == false) goto L42;
        String r13 = this.b.e();
    L43:
        String r14 = r13;
        r3 = r10;
        r5 = r14;
        goto L46
    L42:
        r13 = "";
    L44:
        r3 = r10;
        goto L45
    L35:
        r10 = false;
        goto L36
    L5:
        if (p1.G(r11.roomId) == false) goto L9;
        if (p1.k(r11.roomId, this.c.e()) == false) goto L9;
        r1 = true;
        goto L10
    }

    private void WO(final Message r2) {
        if (zP() == true) goto L6;
        fP(new l(this, r2), null);
        return;
    }

    private void XO(boolean r14, String r15, com.yy.appbase.callback.c r16, Map<String, Object> r17) {
        if (this.b == null) goto L5;
        com.yy.base.logger.m.l("ChannelController", "exitCurChannel ani:%b, exitChanel:%s, callback:%s, map:%s,curJoinedChannel:%s,curJoinedSubChannel:%s", new Object[]{Boolean.valueOf(r14), r15, r16, r17, this.b.e(), this.b.mj()});
    L6:
        z r0 = this.b;
        if (r0 != null) goto L9;
    L25:
        z r1 = this.b;
        if (r1 != null) goto L28;
    L33:
        if (p1.E(r15) == false) goto L36;
        UO(false);
        TO(r14, r16, r17, null, 0);
        return;
    L36:
        return;
    L28:
        if (p1.k(r15, r1.mj()) == false) goto L33;
        if (p1.G(r15) == false) goto L33;
        xP(this.b.Y3());
        this.b.x4(r14);
        goto L33
    L9:
        if (p1.k(r15, r0.e()) == false) goto L25;
        if (p1.G(r15) == false) goto L25;
        z r2 = this.b;
        if ((r2 instanceof com.yy.hiyo.channel.module.main.a) == true) goto L15;
    L19:
        z r3 = this.b;
        if ((r3 instanceof com.yy.hiyo.channel.module.main.a) == true) goto L22;
    L24:
        TO(r14, r16, r17, null, 0);
        goto L33
    L22:
        if (p1.G(r3.mj()) == false) goto L24;
        ((com.yy.hiyo.channel.module.main.a) this.b).MO(r14, r16, r17);
        goto L33
    L15:
        if (r2.tB() == null) goto L19;
        if (this.b.tB().isFromChannelParty() == false) goto L19;
        com.yy.base.logger.m.l("ChannelController", "exitCurChannel joinedSubChannel isFromChannelParty, subChannelId:%s", new Object[]{this.b.mj()});
        goto L24
    L5:
        com.yy.base.logger.m.l("ChannelController", "exitCurChannel ani:%b, exitChanel:%s, callback:%s, map:%s", new Object[]{Boolean.valueOf(r14), r15, r16, r17});
        goto L6
    }

    private void YO(String r3) {
        z r0 = this.b;
        if (r0 != null) goto L5;
    L7:
        z r1 = this.c;
        if (r1 != null) goto L10;
        return;
    L10:
        if (p1.k(r1.e(), r3) == true) goto L12;
        return;
    L12:
        if (this.b != null) goto L14;
        boolean r4 = true;
    L15:
        UO(r4);
        return;
    L14:
        r4 = false;
        goto L15
    L5:
        if (p1.k(r0.e(), r3) == false) goto L7;
        RO();
        bP(r3);
        com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.view.b r2 = new com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.view.b();
        r2.c(new g(this));
        getDialogLinkManager().x(r2);
        goto L7
    }

    private void a4(final EnterParam r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (zP() == false) goto L8;
        r3.callbackOnError(1000000, "guest need login");
        return;
    L8:
        if (com.yy.hiyo.proto.r.o().v() == false) goto L10;
    L13:
        fP(new com.yy.hiyo.channel.module.main.c(this, r3), r3);
        return;
    L10:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L13;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.str_network_not_capable), 0);
        r3.callbackOnError(1000014, "network invalid");
    }

    private void aP() {
        z r0 = this.b;
        if ((r0 instanceof com.yy.hiyo.channel.module.main.a) == false) goto L5;
        return;
    L5:
        if (r0 == null) goto L22;
        String r1 = r0.getChannel().R2().yf().getPluginId();
        boolean r2 = r0.getChannel().T2().W8();
        ec.a r3 = ec.c;
        if (r3.a(r1) == true) goto L10;
        return;
    L10:
        if (r3.b() == false) goto L14;
        if (r2 == true) goto L14;
        return;
    L14:
        if (r0.getChannel().s3().Wd().g() == false) goto L17;
        return;
    L17:
        if (r0.getChannel().s3().Wd().d() == false) goto L20;
        if (r2 == true) goto L20;
        return;
    L20:
        this.l = new e(this, r2);
        com.yy.base.taskexecutor.u.X(this.l, r3.d());
        return;
    }

    private void bP(String r5) {
        EnterParam r0 = this.j;
        if (r0 == null) goto L22;
        String r1 = r0.roomId;
        r0.savingStatesForTeamUp = false;
        com.yy.base.env.l.z0 = false;
        if (p1.E(r1) == false) goto L8;
        r1 = (String) this.j.getExtra("key_cache_channel_id", "");
    L8:
        if (p1.E(r5) == false) goto L10;
    L12:
        com.yy.mediaservice.x r6 = (com.yy.mediaservice.x) ServiceManagerProxy.getService(com.yy.mediaservice.x.class);
        if (r6 == null) goto L17;
        com.yy.mediaservice.room.a r7 = r6.SE(this.j.roomId, false);
        if (r7 == null) goto L17;
        r7.exit();
    L17:
        com.yy.hiyo.channel.base.service.j r8 = ((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).tm(r1);
        if (r8 == null) goto L20;
        r8.Z2(null);
        com.yy.hiyo.channel.base.utils.l.a.m(r8);
        ChannelKeepAliveService.k(r1);
        com.yy.hiyo.channel.module.main.enter.h.i(r8, this.j);
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.framework.core.a0.q0));
    L20:
        this.j = null;
        return;
    L10:
        if (TextUtils.equals(r5, r1) == true) goto L12;
        return;
    }

    private void cP() {
        d1.u("key_send_location_permission_msg", true);
    }

    private void dP() {
    }

    private boolean eP(EnterParam r13) {
        if (TextUtils.isEmpty(r13.roomId) == false) goto L5;
        return false;
    L5:
        long r2 = SystemClock.elapsedRealtime();
        com.yy.hiyo.channel.base.i r0 = this.n;
        if (r0 != null) goto L8;
    L25:
        this.n = new com.yy.hiyo.channel.base.i(r13.roomId, r2);
        return false;
    L8:
        if (p1.k(r13.roomId, r0.a()) == false) goto L25;
        long r4 = this.n.b();
        this.n = new com.yy.hiyo.channel.base.i(r13.roomId, r2);
        long r3 = r2 - r4;
        if (r3 >= 0) goto L14;
        com.yy.base.logger.m.d("ChannelController", "isSameChannelMultiEntryChannel error return, cid:%s, interval:%d", new Object[]{r13.roomId, Long.valueOf(r3)});
        return false;
    L14:
        com.yy.hiyo.channel.base.bean.l.a r8 = com.yy.hiyo.channel.base.bean.l.b;
        if (r3 < r8.l()) goto L17;
        return false;
    L17:
        vP(r13, r3);
        long r9 = r8.j();
        if (r3 >= r9) goto L22;
        com.yy.base.logger.m.d("ChannelController", "isSameChannelMultiEntryChannel cid:%s, config:%d, interval:%d", new Object[]{r13.roomId, Long.valueOf(r9), Long.valueOf(r3)});
        return true;
    L22:
        if (r9 > 0) goto L24;
        com.yy.base.logger.m.l("ChannelController", "isSameChannelMultiEntryChannel cid:%s, return, minInterval is %d", new Object[]{r13.roomId, Long.valueOf(r9)});
    L24:
        return false;
    }

    private void fP(Runnable r4, EnterParam r5) {
        if (com.yy.hiyo.channel.module.main.enter.f.d(this.mContext, getCurrentWindow().getName(), new b(this, r4, r5)) == true) goto L6;
        r4.run();
        return;
    }

    private void gP(q0 r4) {
        z r0 = this.b;
        if (r0 != null) goto L5;
    L7:
        bP(r4.a);
        z r1 = this.b;
        boolean r2 = false;
        if (r1 != null) goto L10;
    L12:
        z r3 = this.c;
        if (r3 != null) goto L15;
        return;
    L15:
        if (p1.k(r3.e(), r4.a) == true) goto L17;
        return;
    L17:
        if (this.b != null) goto L19;
        r2 = true;
    L19:
        UO(r2);
        return;
    L10:
        if (p1.k(r1.mj(), r4.a) == false) goto L12;
        xP(this.b.Y3());
        this.b.x4(false);
        AP(r4);
        goto L12
    L5:
        if (p1.k(r0.e(), r4.a) == false) goto L7;
        RO();
        AP(r4);
        goto L7
    }

    private /* synthetic */ void hP(EnterParam r1) {
        VO(r1);
    }

    private /* synthetic */ void iP() {
        XO(false, this.b.e(), null, null);
    }

    private /* synthetic */ void jP(String r3) {
        XO(false, r3, null, null);
    }

    private /* synthetic */ void kP(Message r3) {
        if (this.d != null) goto L5;
        this.d = new GameEnterDispatchController(this.mEnvironment);
    L5:
        this.d.handleMessage(r3);
    }

    private /* synthetic */ void lP() {
        getDialogLinkManager().a();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045047").p("function_id", "room_enter_click"));
        EnterParam r0 = EnterParam.of("multivideo", -1, null).Z(66).a0(new EntryInfo(FirstEntType.SUB_WINDOW, "3", null)).V();
        ((com.yy.hiyo.channel.base.t) getServiceManager().U(com.yy.hiyo.channel.base.t.class)).zd(r0);
    }

    private /* synthetic */ void mP(Message r1, EnterParam r2, boolean r3, boolean r4) {
        if (r3 == true) goto L4;
    L6:
        r2.callbackOnError(1000012, "no exit cur min channel");
        return;
    L4:
        if ((r1.obj instanceof EnterParam) == false) goto L6;
        tP(r2, r4);
        this.h.h();
    }

    private static /* synthetic */ void nP(Message r1, com.yy.hiyo.channel.base.t r2) {
        if ((r2 instanceof com.yy.hiyo.channel.cbase.h) == false) goto L6;
        ((com.yy.hiyo.channel.cbase.h) r2).AO(r1.peekData());
        return;
    }

    private static /* synthetic */ void oP(Message r2, com.yy.hiyo.channel.base.t r3) {
        if ((r3 instanceof com.yy.hiyo.channel.cbase.h) == false) goto L8;
        Object r0 = r2.obj;
        if ((r0 instanceof GameInfo) == false) goto L9;
        ((com.yy.hiyo.channel.cbase.h) r3).zO((GameInfo) r0, r2.getData());
        return;
    L9:
        return;
    }

    private /* synthetic */ void pP(EnterParam r1) {
        a4(r1);
    }

    private static /* synthetic */ void qP(Runnable r0, boolean r1) {
        r0.run();
    }

    private static /* synthetic */ void rP(Runnable r0, boolean r1) {
        r0.run();
    }

    private void sP(z r2) {
        this.g.d(r2.e());
    }

    private void tP(final EnterParam r2, boolean r3) {
        r2.setExtra("shouldexitCurChannel", Boolean.valueOf(r3));
        this.i.c(r2, new k(this, r2));
    }

    private void uP() {
        ((com.yy.hiyo.mixmodule.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.mixmodule.base.a.class)).qB(System.currentTimeMillis());
    }

    private void vP(EnterParam r4, long r5) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "channel/multiEntry");
        r0.f("ifield", r4.entry);
        r0.h("sfield", r4.roomId);
        r0.h("sfieldtwo", String.valueOf(r5));
        com.yy.yylite.commonbase.hiido.i.M(r0);
    }

    private void wP(String r3) {
        z r0 = this.b;
        if (r0 != null) goto L5;
    L10:
        z r1 = this.b;
        if (r1 != null) goto L13;
        return;
    L13:
        if (p1.k(r3, r1.mj()) == false) goto L17;
        EnterParam r2 = new EnterParam();
        r2.roomId = r3;
        z r4 = this.b;
    L9:
        r4.tI(r2);
        return;
    L17:
        return;
    L5:
        if (p1.k(r3, r0.e()) == false) goto L7;
    L8:
        com.yy.base.logger.m.l("ChannelController", "resumeChannel:%s", new Object[]{this.b.e()});
        r4 = this.b;
        r2 = r4.qL();
        goto L9
    L7:
        if (p1.E(r3) == false) goto L10;
        goto L8
    }

    public static /* synthetic */ void xO(Message r0, com.yy.hiyo.channel.base.t r1) {
        oP(r0, r1);
    }

    private void xP(z r7) {
        if (r7 != null) goto L5;
    L24:
        if (r7 == null) goto L30;
        boolean r1 = r7.getChannel().t3().S1();
        int r2 = r7.getChannel().R2().yf().mode;
        if (r1 == false) goto L31;
        if (r2 != 1) goto L32;
        d1.y("key_last_enter_self_channel_id", r7.e());
        return;
    L32:
        return;
    L31:
        return;
    L30:
        return;
    L5:
        if (r7.qL() == null) goto L24;
        if (r7.qL().showInfo == null) goto L24;
        ChannelDetailInfo r3 = r7.getChannel().x().a1();
        if (r3 == null) goto L11;
        String r4 = r3.baseInfo.name;
    L13:
        if (TextUtils.isEmpty(r4) == false) goto L15;
        r4 = r7.qL().showInfo.name;
    L15:
        int r5 = r7.getChannel().R2().yf().mode;
        boolean r6 = r7.getChannel().R2().yf().isVideoMode();
        if (r7.qL().showInfo.show_type.intValue() != 1) goto L21;
        if (r7.getChannel().R2().yf() == null) goto L24;
        d1.y("key_exit_channel_name", r4);
        d1.w("key_exit_channel_mode", r5);
        String r8 = "key_exit_channel_radio_video_mode";
    L23:
        d1.u(r8, r6);
        goto L24
    L21:
        if (r7.qL().showInfo.show_type.intValue() != 2) goto L24;
        d1.y("key_exit_group_channel_name", r4);
        d1.w("key_exit_group_channel_mode", r5);
        r8 = "key_exit_group_channel_radio_video_mode";
        goto L23
    L11:
        r4 = "";
        goto L13
    }

    public static /* synthetic */ void yO(m r0, Message r1) {
        r0.kP(r1);
    }

    private void yP(String r3, long r4, String r6) {
        e0 r0 = new e0();
        r0.w(x0.k(R.string.bocai_tips_refuse_dialog_title));
        r0.q(r6);
        r0.s(x0.k(R.string.bocai_tips_refuse_dialog_btn));
        r0.o(x0.k(R.string.dialog_ok));
        r0.n(new c(this, r4, r3));
        getDialogLinkManager().x(r0);
        com.yy.hiyo.channel.cbase.channelhiido.b.a.q(r4, r3);
    }

    public static /* synthetic */ void zO(m r0) {
        r0.iP();
    }

    private boolean zP() {
        return com.yy.hiyo.channel.module.main.enter.f.c();
    }

    @Override // com.yy.hiyo.channel.module.main.r.o
    public void Hj(EnterParam r2, com.yy.hiyo.channel.base.bean.x r3, z r4) {
        pu(r2, r3, r4, false);
    }

    @Override // com.yy.hiyo.channel.module.main.r.o
    public com.yy.hiyo.channel.base.service.j.c T2(EnterParam r1) {
        return this.f;
    }

    @Override // com.yy.hiyo.channel.module.main.r.o
    public void Tj(z r9, final Runnable r10, String r11) {
        z r0 = this.b;
        if (r0 == null) goto L12;
        if (p1.k(r0.e(), r11) == false) goto L12;
        if (r9 != this.c) goto L9;
        UO(false);
    L9:
        z r12 = this.b;
        r12.tI(r12.qL());
        return;
    L12:
        if (r9.qL() == null) goto L14;
        int r7 = r9.qL().entry;
    L15:
        z r13 = this.b;
        if (r13 != null) goto L18;
    L20:
        com.yy.base.logger.m.l("ChannelController", "preJoinSuccess id:%s, entry:%d", new Object[]{r11, Integer.valueOf(r7)});
        SO(new com.yy.hiyo.channel.module.main.d(r10), r11, r7);
        return;
    L18:
        if (p1.k(r13.mj(), r11) == false) goto L20;
        com.yy.base.logger.m.l("ChannelController", "preJoinSuccess channelId:%s, entry:%d, subChannelOfCurJoinedChannel:%s", new Object[]{r11, Integer.valueOf(r7), this.b.mj()});
        TO(true, new com.yy.hiyo.channel.module.main.b(r10), null, r11, r7);
        return;
    L14:
        r7 = 0;
        goto L15
    }

    @Override // com.yy.hiyo.channel.module.main.r.o
    public void Uy(z r5, int r6) {
        z r7 = this.c;
        boolean r1 = true;
        if (r7 != null) goto L5;
    L11:
        boolean r8 = false;
    L13:
        if (r6 != ECode.ONLY_ARROW_MEMBER_ENTER.getValue()) goto L15;
    L24:
        boolean r9 = true;
    L25:
        if (r8 == false) goto L30;
        if (r9 == false) goto L30;
        if (this.b == null) goto L41;
    L40:
        r1 = false;
    L41:
        UO(r1);
        return;
    L30:
        z r10 = this.c;
        if (r10 == null) goto L38;
        if (r10.qL() == null) goto L38;
        if (this.c.qL().entry != 24) goto L38;
        QO();
        return;
    L38:
        if (this.b != null) goto L40;
    L15:
        if (r6 == ECode.LOCKED.getValue()) goto L24;
        if (r6 == ECode.PRIVATE.getValue()) goto L24;
        if (r6 == ECode.PASSWORD_ERROR.getValue()) goto L24;
        if (r6 == ECode.KICK_OFF_FROZE.getValue()) goto L24;
        r9 = false;
        goto L25
    L5:
        if (r7.qL() == null) goto L11;
        if (this.c.qL().entry != 24) goto L11;
        if ((((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).oj().s() instanceof com.yy.hiyo.channel.component.channelswipe.g) == false) goto L11;
        r8 = true;
        goto L13
    }

    public String ZO() {
        z r0 = this.b;
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0.e();
    }

    @Override // com.yy.hiyo.channel.module.main.r.o
    public void Zc(z r7) {
        z r0 = this.c;
        if (r0 != r7) goto L10;
        com.yy.base.logger.m.l("ChannelController", "onChannelDestroyed, curJoiningChannel cid:%s", new Object[]{r0.e()});
        com.yy.hiyo.channel.base.i r1 = this.n;
        if (r1 != null) goto L7;
    L9:
        this.c = null;
        goto L10
    L7:
        if (p1.k(r1.a(), this.c.e()) == false) goto L9;
        this.n = null;
    L10:
        z r2 = this.b;
        if (r2 != r7) goto L21;
        com.yy.base.logger.m.l("ChannelController", "onChannelDestroyed, curJoinedChannel cid:%s", new Object[]{r2.e()});
        com.yy.hiyo.channel.base.i r8 = this.n;
        if (r8 != null) goto L15;
    L17:
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.appbase.notify.a.I, this.b.e()));
        if (y0.f() == false) goto L20;
        com.yy.hiyo.proto.r.o().R(1);
    L20:
        com.yy.base.event.fw.b.l(this, FWEventActionKey.FWAction_On_ChannelExit, new Object[]{this.b.e()});
        com.yy.hiyo.channel.module.main.enter.h.i(this.b.getChannel(), this.b.qL());
        this.b = null;
        return;
    L15:
        if (p1.k(r8.a(), this.b.e()) == false) goto L17;
        this.n = null;
        goto L17
    L21:
        if (r7 == null) goto L25;
        com.yy.hiyo.channel.module.main.enter.h.i(r7.getChannel(), r7.qL());
        return;
    }

    @Override // com.yy.hiyo.channel.module.main.r.o
    public void dn(z r1) {
        if (r1 == null) goto L5;
        sP(r1);
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(final Message r14) {
        super.handleMessage(r14);
        int r3 = r14.what;
        String r6 = null;
        boolean r7 = true;
        if (r3 != com.yy.appbase.a.d.f) goto L97;
        Object r1 = r14.obj;
        if ((r1 instanceof EnterParam) == true) goto L11;
        com.yy.base.logger.m.d("ChannelController", "msg.obj is not EnterParam", new Object[0]);
        if (com.yy.base.utils.g.e() == true) goto L10;
        return;
    L10:
        throw new IllegalArgumentException("msg.obj is not EnterParam");
    L11:
        final EnterParam r2 = (EnterParam) r1;
        r2.callBack = new EnterChannelCallbackWrap(r2, r2.callBack);
        if (eP(r2) == false) goto L17;
        int r15 = 1000010;
        String r0 = "quick click same";
    L14:
        r2.callbackOnError(r15, r0);
        return;
    L17:
        if ((r14.obj instanceof EnterParam) == true) goto L19;
    L21:
        com.yy.framework.core.v.r().a(com.yy.framework.core.d.MSG_ENTER_CHANNEL);
        Object r4 = r14.obj;
        int r9 = -1;
        if ((r4 instanceof EnterParam) == false) goto L76;
        EnterParam r5 = (EnterParam) r4;
        r5.setMsgEnterTime(System.currentTimeMillis());
        GlobalBanInterface r8 = GlobalBanInterface.f;
        if (r8.l() == false) goto L28;
        String r10 = r5.roomId;
        if (com.yy.base.utils.r.f(((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).zu(null, false, new a(this, r10))) == true) goto L28;
        com.yy.base.logger.m.d("ChannelController", "enter my join channel with baned!!! id:%s", new Object[]{r10});
        r8.o();
        r15 = 1000016;
        r0 = "had been ban";
    L28:
        EntryInfo r11 = r5.entryInfo;
        if (r11 == null) goto L33;
        if (r11.getFirstEntType() == FirstEntType.UNKNOWN) goto L33;
    L42:
        int r12 = ((Integer) r5.getExtra("pluginType", -1)).intValue();
        com.yy.base.logger.m.l("ChannelController", "prefetchVideo before", new Object[0]);
        if (com.yy.appbase.account.b.n() > 0) goto L45;
    L75:
        r9 = r12;
        goto L76
    L45:
        if (p1.G(r5.roomId) == false) goto L75;
        if (Boolean.TRUE.equals((Boolean) r5.getExtra("is_live", Boolean.FALSE)) == false) goto L66;
        String r13 = (String) r5.getExtra("middle_ware_info", "");
        if (p1.E(r13) == false) goto L53;
        String r16 = com.yy.hiyo.channel.service.media.l.d(r5.roomId);
        if (p1.G(r16) == false) goto L53;
        r13 = r16;
    L53:
        String r17 = com.yy.hiyo.channel.cbase.module.common.d.a.b(com.yy.hiyo.channel.cbase.module.radio.config.d.a.a(false));
        com.yy.mediaservice.room.a r18 = ((com.yy.mediaservice.x) ServiceManagerProxy.c().U(com.yy.mediaservice.x.class)).SE(r5.roomId, false);
        if (r18 == null) goto L60;
        com.yy.mediaservice.d r19 = r18.t();
        if (r19 == null) goto L60;
        if (r19.k() != PlayerStatus.PLAYED) goto L60;
        boolean r110 = true;
    L61:
        if (r110 == true) goto L66;
        c0 r20 = ((com.yy.mediaservice.x) ServiceManagerProxy.c().U(com.yy.mediaservice.x.class)).Y8(r5.roomId, true);
        if (r20 == null) goto L66;
        r20.b(new n0.a().b(r17).d(r13).c(com.yy.hiyo.voice.base.mediav1.protocal.a.a()).a());
    L60:
        r110 = false;
    L66:
        if (((Integer) r5.getExtra("pluginType", -1)).intValue() != 19) goto L68;
        boolean r21 = true;
    L69:
        boolean r22 = d1.g("virtualscene_pre_join", false);
        if (r21 == false) goto L75;
        if (r22 == false) goto L75;
        if (p1.G(r5.inGameId) == false) goto L75;
        ((com.duowan.hiyo.virtualscene.base.d) ServiceManagerProxy.getService(com.duowan.hiyo.virtualscene.base.d.class)).Ds(r5.inGameId, r5.roomId + r5.inGameId, r5.roomId);
        goto L75
    L68:
        r21 = false;
    L33:
        if (com.yy.base.g.f == false) goto L35;
    L36:
        String r23 = r14.getData().getString("thread_stack");
        StatisContent r24 = new StatisContent();
        r24.h("act", "hagoperf");
        r24.h("sfieldfive", r23);
        r24.h("perftype", "entry_info_stat");
        com.yy.yylite.commonbase.hiido.i.M(r24);
        com.yy.base.logger.m.l("EntryInfoTag", r23, new Object[0]);
        boolean r25 = d1.g("pageautoswitch", false);
        boolean r26 = d1.g("pageautovoiceswitch", false);
        if (r25 == true) goto L42;
        if (r26 == true) goto L42;
        throw new RuntimeException("进房入口没有加埋点，请联系郑焕军询问相关信息或过滤EntryInfoTag查看相关堆栈");
    L35:
        if (com.yy.base.utils.g.e() == false) goto L42;
    L76:
        com.yy.hiyo.channel.secretcall.a r27 = (com.yy.hiyo.channel.secretcall.a) getServiceManager().U(com.yy.hiyo.channel.secretcall.a.class);
        if (r27 != null) goto L79;
    L81:
        boolean r28 = false;
    L82:
        if (r9 == 1) goto L84;
    L87:
        com.yy.hiyo.channel.base.callback.d r29 = new h(this, r14, r2);
        Message r30 = Message.obtain();
        r30.what = com.yy.framework.core.d.SHOW_MINI_EXIT_CHANNEL_DIALOG;
        r30.obj = r29;
        if ((r14.obj instanceof EnterParam) == false) goto L90;
        Bundle r111 = new Bundle();
        r111.putSerializable("enter_param", r2);
        r30.setData(r111);
    L90:
        sendMessage(r30);
        if (r9 != 14) goto L93;
        String r112 = "key_last_time_live_active";
    L94:
        d1.x(r112, System.currentTimeMillis());
    L95:
        uP();
        return;
    L93:
        r112 = "key_last_time_party_active";
        goto L94
    L84:
        if (EnterParam.useTextChannelAndVoiceCoexistence() == false) goto L87;
        if (r28 == true) goto L87;
        tP(r2, false);
        this.h.h();
        goto L95
    L79:
        if (r27.XK() == false) goto L81;
        r28 = true;
        goto L82
    L19:
        if (r2.checkChannelLegality() == true) goto L21;
        r15 = 1000011;
        r0 = "illegal channel id: " + r2.roomId;
        goto L14
    L97:
        if (r3 != com.yy.hiyo.channel.b.a) goto L102;
        if ((r14.obj instanceof Runnable) == false) goto L165;
        com.yy.hiyo.channel.module.main.enter.f.b(this.mContext, getCurrentWindow().getName(), (Runnable) r14.obj);
        return;
    L165:
        return;
    L102:
        if (r3 != com.yy.appbase.a.d.h) goto L105;
        WO(r14);
        return;
    L105:
        if (r3 != com.yy.appbase.a.d.a) goto L119;
        EnterParam r31 = this.j;
        if (r31 == null) goto L109;
        VO(r31);
        this.j = null;
    L109:
        z r32 = this.b;
        if (r32 != null) goto L112;
    L114:
        Object r113 = r14.obj;
        if ((r113 instanceof String) == false) goto L117;
        r6 = (String) r113;
    L117:
        wP(r6);
        return;
    L112:
        if (r32.getChannel() == null) goto L114;
        this.b.handleMessage(r14);
        goto L114
    L119:
        if (r3 != com.yy.appbase.a.d.g) goto L137;
        HashMap r33 = new HashMap();
        if (r14.getData() == null) goto L123;
        r33.put("channel_exit_type", Integer.valueOf(r14.getData().getInt("channel_exit_type")));
    L123:
        Object r34 = r14.obj;
        boolean r35 = r34 instanceof com.yy.appbase.callback.c;
        int r114 = r14.arg1;
        if (r35 == false) goto L129;
        if (r114 == 1) goto L128;
        r7 = false;
    L128:
        XO(r7, null, (com.yy.appbase.callback.c) r34, r33);
        return;
    L129:
        if (r114 == 1) goto L132;
        r7 = false;
    L132:
        if (r34 == null) goto L134;
        String r36 = (String) r34;
    L135:
        XO(r7, r36, null, r33);
        return;
    L134:
        r36 = null;
        goto L135
    L137:
        if (r3 != com.yy.hiyo.channel.cbase.d.a) goto L140;
        com.yy.hiyo.channel.module.main.enter.a.a(null);
        return;
    L140:
        if (r3 != com.yy.framework.core.d.OPEN_VOICE_ROOM_BY_DEEPLINK) goto L144;
        com.yy.appbase.service.c0 r37 = getServiceManager();
        com.yy.base.callback.a r38 = new i(r14);
    L142:
        r37.d(com.yy.hiyo.channel.base.t.class, r38);
        return;
    L144:
        if (r3 != com.yy.framework.core.d.SHOW_VOICE_ROOM_NO_MATCH_FROM_LINK) goto L147;
        r37 = getServiceManager();
        r38 = new j(r14);
        goto L142
    L147:
        if (r3 == com.yy.appbase.a.d.F0) goto L149;
        z r39 = this.b;
        if (r39 == null) goto L178;
    L162:
        r39.handleMessage(r14);
        return;
    L178:
        return;
    L149:
        if (this.j == null) goto L157;
        Object r115 = r14.obj;
        com.yy.hiyo.channel.base.l r40 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r40 == null) goto L173;
        com.yy.hiyo.channel.base.service.j r41 = r40.T0();
        if (r41 == null) goto L174;
        com.yy.base.logger.m.l("ChannelController", "send TEAM_UP_GAME_BACK_CHANNEL for " + r41.e(), new Object[0]);
        com.yy.hiyo.channel.base.service.p1 r42 = r41.s3();
        if ((r115 instanceof TeamUpInfoBean) == false) goto L175;
        r42.c1((TeamUpInfoBean) r115);
        return;
    L175:
        return;
    L174:
        return;
    L173:
        return;
    L157:
        r39 = this.b;
        if (r39 != null) goto L162;
    }

    @Override // com.yy.framework.core.b
    public final Object handleMessageSync(Message r4) {
        if (r4 != null) goto L5;
    L11:
        if (r4 != null) goto L13;
    L20:
        if (r4 != null) goto L22;
    L28:
        z r0 = this.b;
        if (r0 == null) goto L33;
        return r0.handleMessageSync(r4);
    L33:
        return super.handleMessageSync(r4);
    L22:
        if (r4.what != com.yy.appbase.a.d.j) goto L28;
        z r5 = this.b;
        if (r5 != null) goto L26;
        return "";
    L26:
        return r5.mj();
    L13:
        if (r4.what != com.yy.appbase.a.d.k) goto L20;
        boolean r1 = true;
        if (MusicHelper.c() == 1) goto L19;
        r1 = false;
    L19:
        return Boolean.valueOf(r1);
    L5:
        if (r4.what != com.yy.appbase.a.d.i) goto L11;
        z r6 = this.b;
        if (r6 != null) goto L9;
        return "";
    L9:
        return r6.e();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public final void notify(com.yy.framework.core.y r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        int r0 = r6.a;
        if (r0 != com.yy.framework.core.e.r) goto L7;
        QO();
        this.g.b();
        this.h.i();
        return;
    L7:
        boolean r3 = true;
        if (r0 != com.yy.framework.core.e.q) goto L15;
        if (r1.c() == false) goto L92;
        com.duowan.hago.virtualscenelist.base.d r7 = (com.duowan.hago.virtualscenelist.base.d) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.d.class);
        if (r7 == null) goto L93;
        r7.oa("", true);
        return;
    L93:
        return;
    L92:
        return;
    L15:
        if (r0 != com.yy.appbase.notify.a.F) goto L18;
        gP((q0) r6.b);
        return;
    L18:
        if (r0 != com.yy.appbase.notify.a.b0) goto L21;
        PO((String) r6.b);
        return;
    L21:
        if (r0 != com.yy.appbase.notify.a.G) goto L26;
        Object r8 = r6.b;
        if ((r8 instanceof com.yy.hiyo.channel.base.bean.j) == false) goto L97;
        OO((com.yy.hiyo.channel.base.bean.j) r8);
        return;
    L97:
        return;
    L26:
        if (r0 != com.yy.appbase.notify.a.Q) goto L29;
        YO((String) r6.b);
        return;
    L29:
        if (r0 != com.yy.framework.core.e.j) goto L39;
        if (this.b == null) goto L33;
    L37:
        cP();
        return;
    L33:
        if (this.c != null) goto L37;
        if (com.yy.hiyo.proto.r.o().v() == false) goto L37;
        com.yy.hiyo.channel.service.request.join.e.c0();
        com.yy.hiyo.channel.service.request.join.e.b0();
        com.yy.hiyo.channel.service.request.join.e.G();
        goto L37
    L39:
        if (r0 != com.yy.appbase.notify.a.w) goto L41;
    L77:
        ChannelRecover r1 = this.g;
        int r2 = com.yy.appbase.notify.a.v;
        if (r0 == r2) goto L81;
        r3 = false;
    L81:
        r1.e(r3);
        if (r6.a == r2) goto L84;
        return;
    L84:
        if (this.b == null) goto L86;
        return;
    L86:
        if (this.c == null) goto L88;
        return;
    L88:
        if (com.yy.hiyo.proto.r.o().v() == false) goto L109;
        com.yy.hiyo.channel.service.request.join.e.c0();
        com.yy.hiyo.channel.service.request.join.e.b0();
        com.yy.hiyo.channel.service.request.join.e.G();
        return;
    L109:
        return;
    L41:
        if (r0 == com.yy.appbase.notify.a.v) goto L77;
        if (r0 != com.yy.framework.core.e.i) goto L47;
    L45:
        dP();
        return;
    L47:
        if (r0 == com.yy.framework.core.e.k) goto L45;
        if (r0 != com.yy.appbase.notify.a.d0) goto L53;
        BP((com.yy.hiyo.channel.base.w) r6.b);
        return;
    L53:
        if (r0 != com.yy.framework.core.a0.s0) goto L56;
        this.k = true;
        return;
    L56:
        if (r0 != com.yy.framework.core.e.e) goto L74;
        Object r4 = r6.b;
        if ((r4 instanceof Boolean) == false) goto L74;
        if (((Boolean) r4).booleanValue() == true) goto L62;
        aP();
        goto L74
    L62:
        if (this.l == null) goto L64;
        com.yy.base.taskexecutor.u.Y(this.l);
        this.l = null;
    L64:
        EnterParam r5 = this.j;
        if (r5 == null) goto L74;
        if (this.k == false) goto L72;
        String r9 = r5.roomId;
        if (p1.E(r9) == false) goto L71;
        r9 = (String) this.j.getExtra("key_cache_channel_id", "");
    L71:
        sendMessage(com.yy.hiyo.channel.cbase.d.u, -1, -1, r9);
        this.k = false;
        goto L74
    L72:
        com.yy.base.logger.m.l("ChannelController", "restore window for team up", new Object[0]);
        VO(this.j);
        this.j = null;
    L74:
        z r10 = this.b;
        if (r10 == null) goto L104;
        r10.notify(r6);
        return;
    }

    @KvoMethodAnnotation(name = "status_data", sourceClass = InternalTestStatusKvoData.class, thread = 1)
    void onInternalTestStatus(com.yy.base.event.kvo.b r3) {
        InternalTestStatusKvoData r4 = (InternalTestStatusKvoData) r3.t();
        com.yy.base.logger.m.l("cpt", "onInternalTestStatus: " + r4.getStatusData().a() + " " + r4.getStatusData().b(), new Object[0]);
    }

    @Override // com.yy.hiyo.channel.module.main.r.o
    public void pu(EnterParam r10, com.yy.hiyo.channel.base.bean.x r11, z r12, boolean r13) {
        z r0 = this.c;
        if (r0 == r12) goto L6;
        if (r13 == true) goto L6;
        return;
    L6:
        if (r0 == null) goto L9;
        if (r0 == r12) goto L9;
        r0.rE(false);
    L9:
        this.b = r12;
        com.yy.base.logger.m.l("ChannelController", "onJoinSuccess curJoinedChannel:%s, curJoinedSubChannel:%s", new Object[]{r12.e(), this.b.mj()});
        if (r13 == true) goto L12;
        com.yy.yylite.commonbase.hiido.i.D(5000);
    L12:
        ChannelPluginData r14 = r11.b;
        if (r14 == null) goto L15;
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.appbase.notify.a.V, Integer.valueOf(r14.mode)));
    L15:
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.appbase.notify.a.H, this.b.e()));
        if (y0.f() == false) goto L18;
        com.yy.hiyo.proto.r.o().R(1);
    L18:
        this.g.c(this.b.e(), r11, r10, this.b.mj(), this.b.tB());
        com.yy.hiyo.channel.base.service.j r15 = this.b.getChannel();
        if (r15 == null) goto L24;
        if (r15.R2().yf().mode != 1) goto L24;
        r15.Q().a9(null);
    L24:
        if (r11.i == false) goto L27;
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.appbase.notify.a.O, this.b.e()));
    L27:
        if (this.b.qL() == null) goto L29;
        this.b.qL().savingStatesForTeamUp = false;
    L29:
        com.yy.base.env.l.z0 = false;
        this.c = null;
    }
}
