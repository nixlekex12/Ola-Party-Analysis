package com.yy.hiyo.im.session.model;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.databinding.Bindable;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.m0;
import com.yy.appbase.unifyconfig.config.y0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.k1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import java.util.HashMap;
import java.util.Random;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class ChannelEntranceSession extends ChatSession<e> {
    private static final int[] g0 = null;
    public boolean V;
    private MsgStyle W;
    public CharSequence X;
    public boolean Y;
    public String Z;
    public String a0;
    public boolean b0;
    public String c0;
    private String d0;
    private int e0;
    private Function1<Boolean, Unit> f0;

    public static final enum MsgStyle extends Enum<MsgStyle> {
        private static final /* synthetic */ MsgStyle[] $VALUES = null;
        public static final MsgStyle ACTIVITY = null;
        public static final MsgStyle ANNOUNCEMENT = null;
        public static final MsgStyle AT_ME = null;
        public static final MsgStyle CHANNEL_STATE = null;
        public static final MsgStyle NONE = null;

        static {
            MsgStyle r0 = new MsgStyle("NONE", 0);
            NONE = r0;
            MsgStyle r1 = new MsgStyle("AT_ME", 1);
            AT_ME = r1;
            MsgStyle r3 = new MsgStyle("ACTIVITY", 2);
            ACTIVITY = r3;
            MsgStyle r5 = new MsgStyle("ANNOUNCEMENT", 3);
            ANNOUNCEMENT = r5;
            MsgStyle r7 = new MsgStyle("CHANNEL_STATE", 4);
            CHANNEL_STATE = r7;
            $VALUES = new MsgStyle[]{r0, r1, r3, r5, r7};
        }

        private MsgStyle(String r1, int r2) {
            super(r1, r2);
        }

        public static MsgStyle valueOf(String r1) {
            return (MsgStyle) Enum.valueOf(MsgStyle.class, r1);
        }

        public static MsgStyle[] values() {
            return (MsgStyle[]) $VALUES.clone();
        }
    }

    class a implements com.yy.im.model.g {
        final /* synthetic */ ChannelEntranceSession a;

        a(ChannelEntranceSession r1) {
            this.a = r1;
        }

        @Override // com.yy.im.model.g
        public void a(@NotNull CharSequence r2) {
            this.a.t0(r2);
        }
    }

    static {
        g0 = new int[]{R.drawable.bg_im_tab_random_blue, R.drawable.bg_im_tab_random_green, R.drawable.bg_im_tab_random_org, R.drawable.bg_im_tab_random_pink, R.drawable.bg_im_tab_random_purple, R.drawable.bg_im_tab_random_yellow};
    }

    public ChannelEntranceSession(e r6) {
        super(9, r6);
        this.W = MsgStyle.NONE;
        this.X = "";
        this.c0 = "";
        this.d0 = "";
        if (r6.a() == null) goto L5;
        long r3 = r6.a().ownerUid;
    L7:
        if (r3 <= 0) goto L10;
        UserInfoKS r7 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(r3);
        z0(r7);
        com.yy.base.event.kvo.a.a(r7, this, "onUserInfoLoaded");
        return;
    L10:
        return;
    L5:
        r3 = 0;
        goto L7
    }

    public static /* synthetic */ Unit E0(ChannelEntranceSession r0, MyJoinChannelItem r1, Boolean r2) {
        return r0.V0(r1, r2);
    }

    public static /* synthetic */ void F0(ChannelEntranceSession r0, com.yy.hiyo.channel.base.service.f0 r1) {
        r0.U0(r1);
    }

    public static /* synthetic */ void G0(ChannelEntranceSession r0, MyJoinChannelItem r1) {
        r0.W0(r1);
    }

    public static /* synthetic */ void H0(ChannelEntranceSession r0, String r1, long r2, boolean r4) {
        r0.T0(r1, r2, r4);
    }

    private void I0(MyJoinChannelItem r4) {
        if (ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class) == null) goto L10;
        com.yy.hiyo.channel.base.service.j r5 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r4.cid);
        if (r5 != null) goto L7;
        return;
    L7:
        if (r5.u3() == null) goto L12;
        r5.u3().u2(com.yy.appbase.account.b.n(), new i(this));
        return;
    L12:
        return;
    }

    private int J0() {
        if (this.e0 != 0) goto L6;
        int[] r0 = g0;
        this.e0 = r0[new Random().nextInt(r0.length)];
    L6:
        return this.e0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    private /* synthetic */ void T0(String r1, long r2, boolean r4) {
        if (r4 == false) goto L4;
        ?? r3 = 1;
    L5:
        y0(r3);
        p0(r3);
        return;
    L4:
        r3 = 0;
        goto L5
    }

    private /* synthetic */ void U0(com.yy.hiyo.channel.base.service.f0 r1) {
        this.V = r1.Kd();
        h0(true);
        g0(false);
    }

    private /* synthetic */ Unit V0(MyJoinChannelItem r4, Boolean r5) {
        if (r5.booleanValue() == true) goto L5;
    L7:
        boolean r6 = false;
    L8:
        q0(r6);
        return Unit.a;
    L5:
        if (r4.unreadMsgNum > 0) goto L7;
        r6 = true;
        goto L8
    }

    private /* synthetic */ void W0(MyJoinChannelItem r1) {
        I0(r1);
    }

    @Override // com.yy.hiyo.im.session.model.ChatSession
    public CharSequence B() {
        if (z() == true) goto L5;
    L8:
        MsgStyle r0 = this.W;
        if (r0 != MsgStyle.AT_ME) goto L13;
        return k1.a(new k1.b[]{new k1.c("[@" + x0.k(R.string.im_channel_at_you_tip) + "] ", -46483), new k1.c(this.X, -6710887)});
    L13:
        if (r0 != MsgStyle.ANNOUNCEMENT) goto L17;
        return k1.a(new k1.b[]{new k1.c(x0.k(R.string.im_entrance_session_prefix), -16126), new k1.c(super.B(), -6710887)});
    L17:
        if (r0 != MsgStyle.ACTIVITY) goto L21;
        return k1.a(new k1.b[]{new k1.c("[" + x0.k(R.string.im_channel_activity_tips) + "] ", -16126), new k1.c(this.Z, -6710887)});
    L21:
        if (this.V == false) goto L25;
        return k1.a(new k1.b[]{new k1.c(x0.k(R.string.im_family_lucky_bag_activity_tips), -24832), new k1.c(super.B(), -6710887)});
    L25:
        if (p1.G(this.d0) == false) goto L48;
        if (this.W != MsgStyle.CHANNEL_STATE) goto L48;
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.BASE_ROOM_STATUS_CONFIG);
        if ((r1 instanceof com.yy.appbase.unifyconfig.config.l0) == false) goto L48;
        HashMap<String, m0> r2 = ((com.yy.appbase.unifyconfig.config.l0) r1).a().a();
        if (com.yy.base.utils.r.g(r2) == true) goto L48;
        m0 r3 = r2.get(this.d0);
        if (r3 != null) goto L36;
        com.yy.base.logger.m.d("ChannelEntranceSession", "pid = %s room status is null, check bss code base_room_status_config has ready", new Object[0]);
        return super.B();
    L36:
        int r7 = r3.b();
        if (r7 == 1) goto L44;
        if (r7 == 2) goto L42;
        if (r7 != 3) goto L44;
        int r8 = R.drawable.im_ico_party_entrance;
    L43:
        Drawable r9 = x0.e(r8);
    L46:
        return k1.a(new k1.b[]{new k1.c("[", x0.b(R.color.color_00C96A)), new k1.c(r9), new k1.c(r3.a() + "] ", x0.b(R.color.color_00C96A)), new k1.c(super.B(), -6710887)});
    L42:
        r8 = R.drawable.im_game_span_ic;
    L44:
        r9 = x0.e(R.drawable.im_chat_span_ic);
    L48:
        return super.B();
    L5:
        if (E() <= 0) goto L8;
        return k1.a(new k1.b[]{new k1.c("[" + x0.l(R.string.im_channel_un_read_msg_count, new Object[]{Integer.valueOf(E())}) + "] ", -6710887), new k1.c(super.B(), -6710887)});
    }

    @Override // com.yy.hiyo.im.session.model.ChatSession
    public void I() {
        e r0 = q();
        if (r0 == null) goto L8;
        MyJoinChannelItem r1 = r0.a();
        if (r1 == null) goto L9;
        o0(r1.cid);
        setUid(r1.ownerUid);
        v0(r1.name);
        X(r1.channelAvatar);
        Q0(r1);
        S0(r1);
        R0(r1);
        O0(r1);
        P0(r1);
        M0(r1);
        N0(r1);
        return;
    L9:
        return;
    }

    @Bindable
    public MsgStyle K0() {
        return this.W;
    }

    public String L0() {
        return this.d0;
    }

    public void M0(final MyJoinChannelItem r4) {
        if ("hago.family".equals(r4.source) == false) goto L7;
        ServiceManagerProxy.c().d(com.yy.hiyo.channel.base.service.f0.class, new f(this));
        if (this.f0 != null) goto L9;
        this.f0 = new g(this, r4);
        ((com.yy.hiyo.channel.plugins.family.base.n) ServiceManagerProxy.c().U(com.yy.hiyo.channel.plugins.family.base.n.class)).qd(this.f0);
        return;
    L9:
        return;
    L7:
        h0(false);
    }

    public void N0(MyJoinChannelItem r5) {
        if ("hago.game".equals(r5.source) == true) goto L5;
    L12:
        c0(null);
        return;
    L5:
        if (TextUtils.isEmpty(r5.indieGameName) == true) goto L12;
        if (r5.myRoleData.roleType != 15) goto L10;
        String r6 = x0.l(R.string.tag_channel_game_group_create, new Object[]{r5.indieGameName});
    L11:
        c0(r6);
        return;
    L10:
        r6 = x0.l(R.string.tag_channel_game_group_join, new Object[]{r5.indieGameName});
        goto L11
    }

    public void O0(MyJoinChannelItem r4) {
        CharSequence r0 = r4.getLastMsgTips();
        if ((r0 instanceof String) == false) goto L8;
        com.yy.im.model.e r1 = com.yy.im.model.e.a;
        String r2 = (String) r0;
        CharSequence r3 = r1.f(r4.cid, r2);
        if (r3 == null) goto L7;
        t0(r3);
        return;
    L7:
        r1.c(r4.cid, r2, new a(this));
        return;
    L8:
        t0(r0);
    }

    public void P0(MyJoinChannelItem r4) {
        int r0 = r4.version;
        if (r0 != 1) goto L10;
        f0(false);
        setAvatarUrl(r4.channelAvatar);
        if (com.yy.base.utils.r.e(r4.channelAvatar) == false) goto L7;
    L9:
        g0(true);
        Z(J0());
        return;
    L7:
        if ("https://o-static.ihago.net/ikxd/22e01f3a0ae739ace0d43f4216037839/groupframe.png".equals(r4.channelAvatar) == true) goto L9;
    L12:
        g0(false);
        return;
    L10:
        if (r0 != 0) goto L15;
        f0(true);
        goto L12
    }

    public void Q0(MyJoinChannelItem r1) {
        ChannelPluginData r2 = r1.mPluginData;
        if (r2 != null) goto L5;
        int r3 = -1;
    L6:
        Y(r3);
        return;
    L5:
        r3 = r2.mode;
        goto L6
    }

    public void R0(MyJoinChannelItem r6) {
        long r0 = r6.lastestUnReadMsgTs;
        if (r0 <= 0) goto L6;
        u0(r0);
        long r1 = r6.lastestUnReadMsgTs;
    L5:
        l0(r1);
        return;
    L6:
        long r2 = r6.lastReadMsgTime;
        if (r2 <= 0) goto L10;
        u0(r2);
        r1 = r6.lastReadMsgTime;
        goto L5
    L10:
        if (C() == 0) goto L12;
        u0(C());
        r1 = C();
        goto L5
    L12:
        u0(System.currentTimeMillis());
        r1 = System.currentTimeMillis();
        goto L5
    }

    public void S0(final MyJoinChannelItem r4) {
        ChannelUser r0 = r4.myRoleData;
        if (r0 != null) goto L5;
    L7:
        y0(0);
        p0(false);
    L9:
        if (y0.d() == false) goto L14;
        com.yy.base.logger.m.d("ChannelEntranceSession", "isChannelSessionDisturbOptOff!", new Object[0]);
        if (com.yy.base.taskexecutor.u.O() == true) goto L13;
        com.yy.base.taskexecutor.u.W(new h(this, r4));
        goto L14
    L13:
        I0(r4);
    L14:
        x0((int) r4.unreadMsgNum);
        return;
    L5:
        if (r0.msgReceiveMode != 2) goto L7;
        y0(1);
        p0(true);
        goto L9
    }

    public void X0(MsgStyle r1) {
        this.W = r1;
        notifyPropertyChanged(27);
        notifyPropertyChanged(48);
    }

    public void Y0(String r1) {
        this.d0 = r1;
    }

    public boolean Z0(MyJoinChannelItem r7) {
        if (r7 != null) goto L4;
        return false;
    L4:
        if (p1.k(r7.cid, getSessionId()) == true) goto L7;
        return true;
    L7:
        if (r7.ownerUid == getUid()) goto L10;
        return true;
    L10:
        if (p1.k(r7.name, getTitle()) == true) goto L13;
        return true;
    L13:
        if (r7.unreadMsgNum == E()) goto L15;
        return true;
    L15:
        long r2 = r7.lastestUnReadMsgTs;
        if (r2 != 0) goto L18;
    L22:
        ChannelUser r0 = r7.myRoleData;
        if (r0 == null) goto L35;
        if (r0.msgReceiveMode != 2) goto L30;
        if (F() != 0) goto L30;
        return true;
    L30:
        if (r7.myRoleData.msgReceiveMode != 1) goto L35;
        if (F() != 1) goto L35;
        return true;
    L35:
        if (r7.getLastMsgTips() != null) goto L37;
        return false;
    L37:
        if (r7.getLastMsgTips().equals(B()) == true) goto L42;
        return true;
    L42:
        return false;
    L18:
        if (r2 == C()) goto L22;
        if ((System.currentTimeMillis() - r7.lastestUnReadMsgTs) > 1209600000) goto L22;
        return true;
    }

    @Override // com.yy.hiyo.im.session.model.ChatSession, com.yy.hiyo.im.session.ui.adapter.e
    public int getListViewType() {
        return 2;
    }

    @KvoMethodAnnotation(name = "finishAll", sourceClass = UserInfoKS.class, thread = 1)
    public void onUserInfoLoaded(com.yy.base.event.kvo.b r3) {
        e r4 = q();
        if (r4 == null) goto L11;
        MyJoinChannelItem r5 = r4.a();
        if (r5 == null) goto L11;
        if (r5.version != 1) goto L11;
        if (com.yy.base.utils.r.e(r5.channelAvatar) == true) goto L11;
        return;
    L11:
        setAvatarUrl(this.s.avatar);
    }
}
