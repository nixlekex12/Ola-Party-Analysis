package com.yy.hiyo.channel.service.notify;

import biz.IMSecType;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.base.service.v0;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ChallengeStateMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameChallengeMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameInviteCancelMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameInviteMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameLobbyMatchMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameLobbyMatchStateMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.SysTextMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class i extends com.yy.hiyo.channel.service.notify.a {

    class a implements com.yy.hiyo.channel.cbase.publicscreen.callback.e {
        final /* synthetic */ String a;
        final /* synthetic */ i b;

        a(i r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.e
        public boolean a(BaseImMsg r1, int r2) {
            if ((r1 instanceof GameInviteMsg) == false) goto L10;
            String r3 = ((GameInviteMsg) r1).getPkId();
            if (p1.G(r3) == true) goto L7;
            return false;
        L7:
            if (r3.equals(this.a) == false) goto L13;
            return true;
        L13:
            return false;
        L10:
            return false;
        }

        @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.e
        public /* synthetic */ void b(BaseImMsg r1, int r2, int r3) {
            com.yy.hiyo.channel.cbase.publicscreen.callback.d.a(this, r1, r2, r3);
        }
    }

    class b implements v0.c {
        final /* synthetic */ BaseImMsg a;
        final /* synthetic */ i b;

        b(i r1, BaseImMsg r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.v0.c
        public void a(String r2, BaseImMsg r3) {
            if ((r3 instanceof GameInviteMsg) == false) goto L6;
            GameInviteMsg r4 = (GameInviteMsg) r3;
            r4.getGameInviteState().setState(4);
            r4.getGameInviteState().setCancelType(((GameInviteCancelMsg) this.a).getCancelType());
            return;
        }
    }

    class c implements com.yy.hiyo.channel.cbase.publicscreen.callback.e {
        final /* synthetic */ String a;
        final /* synthetic */ i b;

        c(i r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.e
        public boolean a(BaseImMsg r1, int r2) {
            if ((r1 instanceof GameChallengeMsg) == false) goto L10;
            String r3 = ((GameChallengeMsg) r1).getCardId();
            if (p1.G(r3) == true) goto L7;
            return false;
        L7:
            if (r3.equals(this.a) == false) goto L13;
            return true;
        L13:
            return false;
        L10:
            return false;
        }

        @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.e
        public /* synthetic */ void b(BaseImMsg r1, int r2, int r3) {
            com.yy.hiyo.channel.cbase.publicscreen.callback.d.a(this, r1, r2, r3);
        }
    }

    class d implements v0.c {
        final /* synthetic */ BaseImMsg a;
        final /* synthetic */ i b;

        d(i r1, BaseImMsg r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.v0.c
        public void a(String r3, BaseImMsg r4) {
            if ((r4 instanceof GameChallengeMsg) == false) goto L6;
            GameChallengeMsg r5 = (GameChallengeMsg) r4;
            r5.setChallengeState(((ChallengeStateMsg) this.a).getChallengeState());
            r5.setChallengerUid(((ChallengeStateMsg) this.a).getCUid());
            return;
        }
    }

    class e implements com.yy.hiyo.channel.cbase.publicscreen.callback.e {
        final /* synthetic */ String a;
        final /* synthetic */ i b;

        e(i r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.e
        public boolean a(BaseImMsg r1, int r2) {
            if ((r1 instanceof GameLobbyMatchMsg) == false) goto L10;
            String r3 = ((GameLobbyMatchMsg) r1).getTeamId();
            if (p1.G(r3) == true) goto L7;
            return false;
        L7:
            if (r3.equals(this.a) == false) goto L13;
            return true;
        L13:
            return false;
        L10:
            return false;
        }

        @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.e
        public /* synthetic */ void b(BaseImMsg r1, int r2, int r3) {
            com.yy.hiyo.channel.cbase.publicscreen.callback.d.a(this, r1, r2, r3);
        }
    }

    class f implements v0.c {
        final /* synthetic */ BaseImMsg a;
        final /* synthetic */ i b;

        f(i r1, BaseImMsg r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.v0.c
        public void a(String r3, BaseImMsg r4) {
            if ((r4 instanceof GameLobbyMatchMsg) == false) goto L6;
            GameLobbyMatchMsg r5 = (GameLobbyMatchMsg) r4;
            m.l("ChannelNotifyHandler_Signal", "msg:" + r5.hashCode(), new Object[0]);
            r5.setMatchState(((GameLobbyMatchStateMsg) this.a).getMatchState());
            return;
        }
    }

    class g implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ BaseImMsg c;
        final /* synthetic */ Object d;
        final /* synthetic */ Object f;
        final /* synthetic */ i g;

        g(i r1, String r2, int r3, BaseImMsg r4, Object r5, Object r6) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            i.b(this.g, this.a, this.b, this.c, this.d, this.f);
        }
    }

    public i(com.yy.hiyo.channel.service.notify.a.InterfaceC1713a r1) {
        super(r1);
    }

    private void A(String r3, BaseImMsg r4, String r5, NotifyDataDefine.SignalContext r6) {
        this.a.a().b(r3, G(NotifyDataDefine.SetVoiceOpenMode.class, r3, r5, r6, r4));
    }

    private void C(String r3, BaseImMsg r4, String r5, NotifyDataDefine.SignalContext r6) {
        this.a.a().b(r3, G(NotifyDataDefine.SubFirstOnline.class, r3, r5, r6, r4));
    }

    private void D(String r3, BaseImMsg r4, String r5, NotifyDataDefine.SignalContext r6) {
        this.a.a().b(r3, G(NotifyDataDefine.SubSecondOnline.class, r3, r5, r6, r4));
    }

    private void E(String r2, BaseImMsg r3, String r4, NotifyDataDefine.SignalContext r5) {
        q r6 = G(NotifyDataDefine.UserRoleChange.class, r2, r4, r5, r3);
        if (r6 != null) goto L5;
        return;
    L5:
        this.a.a().b(r2, r6);
    }

    private void F(String r12, String r13, BaseImMsg r14, NotifyDataDefine.SignalContext r15) {
        List<MsgSection> r16 = r14.getSections();
        if (r16 != null) goto L5;
        return;
    L5:
        if (r16.isEmpty() == true) goto L61;
        Iterator<MsgSection> r17 = r16.iterator();
    L8:
        if (r17.hasNext() == false) goto L62;
        MsgSection r18 = r17.next();
        if (r18.getType() != IMSecType.IST_WITHDRAW.getValue()) goto L11;
        String r0 = r18.getContent();
        m.l("FTRoomGroupSigNotify", "withdraw content:%s", new Object[]{r0});
        JSONObject r4 = com.yy.base.utils.json.a.f(r0);     // Catch: JSONException -> L36
        r4.optString("sid");     // Catch: JSONException -> L36
        String r5 = r4.optString("msgid");     // Catch: JSONException -> L36
        int r6 = r4.optInt("wtype", 0);     // Catch: JSONException -> L36
        String r8 = "";
        if (r6 != 2) goto L19;
        r8 = r4.optString("nick", "");     // Catch: JSONException -> L36
    L19:
        if (p1.E(r5) == true) goto L20;
        if (r6 == 1) goto L23;
        if (r6 == 0) goto L27;
        if (r6 != 2) goto L8;
        r14.setFlags(1);     // Catch: JSONException -> L36
        r14.setMsgState(1);     // Catch: JSONException -> L36
        SysTextMsg r7 = new SysTextMsg(r14);     // Catch: JSONException -> L36
        r7.setSysMsg(x0.l(R.string.tips_group_user_withdraw_msg, new Object[]{r8}));     // Catch: JSONException -> L36
        r18.setContent(r7.getSysMsg().toString());     // Catch: JSONException -> L36
        r18.setType(IMSecType.IST_TEXT.getValue());     // Catch: JSONException -> L36
        if (this.a.S() == null) goto L8;
        com.yy.hiyo.channel.service.msg.a r19 = this.a.S();     // Catch: JSONException -> L36
    L30:
        r19.n2(r12, r5, r7, r6);     // Catch: JSONException -> L36
        goto L8
    L27:
        r14.setFlags(1);     // Catch: JSONException -> L36
        r14.setMsgState(1);     // Catch: JSONException -> L36
        r7 = new SysTextMsg(r14);     // Catch: JSONException -> L36
        r7.setSysMsg(x0.k(R.string.tips_group_report_withdraw_msg));     // Catch: JSONException -> L36
        r18.setContent(r7.getSysMsg().toString());     // Catch: JSONException -> L36
        r18.setType(IMSecType.IST_TEXT.getValue());     // Catch: JSONException -> L36
        if (this.a.S() == null) goto L8;
        r19 = this.a.S();     // Catch: JSONException -> L36
        goto L30
    L23:
        if (this.a.S() == null) goto L8;
        this.a.S().c2(r12, r5);     // Catch: JSONException -> L36
        goto L8
    L20:
        return;
    L36:
        e = move-exception;
        e.printStackTrace();
        m.d("FTRoomGroupSigNotify", "parse hide msg exception!!!content:%s", new Object[]{r0});
        goto L8
    L11:
        m.l("FTRoomGroupSigNotify", "type is not withdraw!!!", new Object[0]);
        return;
    L62:
        return;
    }

    private static q G(Class r2, String r3, String r4, NotifyDataDefine.SignalContext r5, BaseImMsg r6) {
        if (p1.E(r4) == false) goto L5;
        return null;
    L5:
        Object r7 = com.yy.base.utils.json.a.j(r4, r2);
        if (r7 != null) goto L8;
    L80:
        return null;
    L8:
        if ((r7 instanceof NotifyDataDefine.AbsSignal) == false) goto L80;
        ((NotifyDataDefine.AbsSignal) r7).updateSignalContext(r5);
        q r8 = new q();
        r8.a = r3;
        q.a r9 = new q.a();
        r8.c = r9;
        if ((r7 instanceof NotifyDataDefine.JoinApply) == false) goto L14;
        r8.b = q.b.E;
        NotifyDataDefine.JoinApply r10 = (NotifyDataDefine.JoinApply) r7;
        r9.H = r10;
        r10.applyerUid = r10.getUid();
        NotifyDataDefine.JoinApply r11 = r8.c.H;
        r11.applyerNick = r11.getOperNick();
        NotifyDataDefine.JoinApply r12 = r8.c.H;
        r12.applyAvatar = r6.getAvatarUrl();
        NotifyDataDefine.JoinApply r13 = r8.c.H;
        r13.channelType = r6.getChannelType();
        NotifyDataDefine.JoinApply r14 = r8.c.H;
        r14.channelAvatar = r6.getChannelAvatar();
        NotifyDataDefine.JoinApply r15 = r8.c.H;
        r15.version = r6.getVersion();
    L79:
        return r8;
    L14:
        if ((r7 instanceof NotifyDataDefine.JoinApprove) == false) goto L17;
        r8.b = q.b.F;
        NotifyDataDefine.JoinApprove r16 = (NotifyDataDefine.JoinApprove) r7;
        r9.I = r16;
        r16.masterUid = r16.getUid();
        NotifyDataDefine.JoinApprove r17 = r8.c.I;
        r17.masterNick = r6.getNick();
        NotifyDataDefine.JoinApprove r18 = r8.c.I;
        r18.masterAvatar = r6.getAvatarUrl();
        NotifyDataDefine.JoinApprove r19 = r8.c.I;
        r19.channelType = r6.getChannelType();
        NotifyDataDefine.JoinApprove r20 = r8.c.I;
        r20.channelAvatar = r6.getChannelAvatar();
        NotifyDataDefine.JoinApprove r21 = r8.c.I;
        r21.version = r6.getVersion();
        goto L79
    L17:
        if ((r7 instanceof NotifyDataDefine.SetRole) == false) goto L20;
        r8.b = q.b.H;
        q.a r22 = new q.a();
        r8.c = r22;
        NotifyDataDefine.SetRole r23 = (NotifyDataDefine.SetRole) r7;
        r22.f928J = r23;
        r23.masterNick = r23.getOperNick();
        NotifyDataDefine.SetRole r24 = r8.c.f928J;
        r24.masterUid = r24.getUid();
        NotifyDataDefine.SetRole r25 = r8.c.f928J;
        r25.role = r6.getRole();
        NotifyDataDefine.SetRole r26 = r8.c.f928J;
        r26.uid = r6.getFrom();
        NotifyDataDefine.SetRole r27 = r8.c.f928J;
        r27.masterAvatar = r6.getAvatarUrl();
        NotifyDataDefine.SetRole r28 = r8.c.f928J;
        r28.channelType = r6.getChannelType();
        NotifyDataDefine.SetRole r29 = r8.c.f928J;
        r29.channelAvatar = r6.getChannelAvatar();
        NotifyDataDefine.SetRole r30 = r8.c.f928J;
        r30.version = r6.getVersion();
        goto L79
    L20:
        if ((r7 instanceof NotifyDataDefine.AcceptRole) == false) goto L23;
        r8.b = q.b.G;
        NotifyDataDefine.AcceptRole r31 = (NotifyDataDefine.AcceptRole) r7;
        r9.K = r31;
        r31.masterUid = r6.getFrom();
        NotifyDataDefine.AcceptRole r32 = r8.c.K;
        r32.masterNick = r6.getNick();
        NotifyDataDefine.AcceptRole r33 = r8.c.K;
        r33.masterAvatar = r6.getAvatarUrl();
        NotifyDataDefine.AcceptRole r34 = r8.c.K;
        r34.channelType = r6.getChannelType();
        NotifyDataDefine.AcceptRole r35 = r8.c.K;
        r35.channelAvatar = r6.getChannelAvatar();
        NotifyDataDefine.AcceptRole r36 = r8.c.K;
        r36.version = r6.getVersion();
        goto L79
    L23:
        if ((r7 instanceof NotifyDataDefine.UserRoleChange) == false) goto L26;
        r8.b = q.b.I;
        NotifyDataDefine.UserRoleChange r37 = (NotifyDataDefine.UserRoleChange) r7;
        r9.L = r37;
        r37.masterNick = r6.getNick();
        NotifyDataDefine.UserRoleChange r38 = r8.c.L;
        r38.masterAvatar = r6.getAvatarUrl();
        NotifyDataDefine.UserRoleChange r39 = r8.c.L;
        r39.channelType = r6.getChannelType();
        NotifyDataDefine.UserRoleChange r40 = r8.c.L;
        r40.channelAvatar = r6.getChannelAvatar();
        NotifyDataDefine.UserRoleChange r41 = r8.c.L;
        r41.version = r6.getVersion();
        goto L79
    L26:
        if ((r7 instanceof NotifyDataDefine.SetRemark) == false) goto L29;
        r8.b = q.b.f929J;
        q.a r42 = new q.a();
        r8.c = r42;
        r42.M = (NotifyDataDefine.SetRemark) r7;
        goto L79
    L29:
        if ((r7 instanceof NotifyDataDefine.SetJoinChannelMode) == false) goto L32;
        r8.b = q.b.K;
        q.a r43 = new q.a();
        r8.c = r43;
        r43.N = (NotifyDataDefine.SetJoinChannelMode) r7;
        goto L79
    L32:
        if ((r7 instanceof NotifyDataDefine.SetPrivacyMode) == false) goto L35;
        r8.b = q.b.L;
        q.a r44 = new q.a();
        r8.c = r44;
        r44.O = (NotifyDataDefine.SetPrivacyMode) r7;
        goto L79
    L35:
        if ((r7 instanceof NotifyDataDefine.SetVoiceOpenMode) == false) goto L38;
        r8.b = q.b.M;
        q.a r45 = new q.a();
        r8.c = r45;
        r45.P = (NotifyDataDefine.SetVoiceOpenMode) r7;
        goto L79
    L38:
        if ((r7 instanceof NotifyDataDefine.DisbandGroup) == false) goto L41;
        r8.b = q.b.N;
        NotifyDataDefine.DisbandGroup r46 = (NotifyDataDefine.DisbandGroup) r7;
        r9.Q = r46;
        r46.fromNick = r6.getNick();
        NotifyDataDefine.DisbandGroup r47 = r8.c.Q;
        r47.channelAvatar = r6.getChannelAvatar();
        goto L79
    L41:
        if ((r7 instanceof NotifyDataDefine.ChannelNewPost) == false) goto L44;
        r8.b = q.b.O;
        q.a r48 = new q.a();
        r8.c = r48;
        r48.R = (NotifyDataDefine.ChannelNewPost) r7;
        goto L79
    L44:
        if ((r7 instanceof NotifyDataDefine.ChannelNewMember) == false) goto L47;
        r8.b = q.b.P;
        q.a r49 = new q.a();
        r8.c = r49;
        r49.S = (NotifyDataDefine.ChannelNewMember) r7;
        goto L79
    L47:
        if ((r7 instanceof NotifyDataDefine.AnchorSitDown) == false) goto L50;
        r8.b = q.b.R;
        q.a r50 = new q.a();
        r8.c = r50;
        r50.T = (NotifyDataDefine.AnchorSitDown) r7;
        goto L79
    L50:
        if ((r7 instanceof NotifyDataDefine.SubFirstOnline) == false) goto L53;
        r8.b = q.b.S;
        q.a r51 = new q.a();
        r8.c = r51;
        r51.U = (NotifyDataDefine.SubFirstOnline) r7;
        goto L79
    L53:
        if ((r7 instanceof NotifyDataDefine.SubSecondOnline) == false) goto L56;
        r8.b = q.b.T;
        q.a r52 = new q.a();
        r8.c = r52;
        r52.V = (NotifyDataDefine.SubSecondOnline) r7;
        goto L79
    L56:
        if ((r7 instanceof NotifyDataDefine.SetAllMemeberDistrub) == false) goto L59;
        r8.b = q.b.a0;
        q.a r53 = new q.a();
        r8.c = r53;
        r53.Y = (NotifyDataDefine.SetAllMemeberDistrub) r7;
        goto L79
    L59:
        if ((r7 instanceof NotifyDataDefine.ChannelShowPermit) == false) goto L62;
        r8.b = q.b.b0;
        q.a r54 = new q.a();
        r8.c = r54;
        r54.Z = (NotifyDataDefine.ChannelShowPermit) r7;
        goto L79
    L62:
        if ((r7 instanceof NotifyDataDefine.ChannelLightEffect) == false) goto L65;
        r8.b = q.b.e0;
        q.a r55 = new q.a();
        r8.c = r55;
        r55.a0 = (NotifyDataDefine.ChannelLightEffect) r7;
        goto L79
    L65:
        if ((r7 instanceof NotifyDataDefine.InviteApprove) == false) goto L68;
        r8.b = q.b.c0;
        q.a r56 = new q.a();
        r8.c = r56;
        r56.b0 = (NotifyDataDefine.InviteApprove) r7;
        goto L79
    L68:
        if ((r7 instanceof NotifyDataDefine.InviteApproveStatus) == false) goto L71;
        r8.b = q.b.d0;
        q.a r57 = new q.a();
        r8.c = r57;
        NotifyDataDefine.InviteApproveStatus r58 = (NotifyDataDefine.InviteApproveStatus) r7;
        r57.c0 = r58;
        r58.channelAvatar = r6.getChannelAvatar();
        goto L79
    L71:
        if ((r7 instanceof NotifyDataDefine.SetHiddenChannelNick) == false) goto L74;
        r8.b = q.b.g0;
        q.a r59 = new q.a();
        r8.c = r59;
        r59.d0 = (NotifyDataDefine.SetHiddenChannelNick) r7;
        goto L79
    L74:
        if ((r7 instanceof NotifyDataDefine.SetHiddenChannelTitle) == false) goto L77;
        r8.b = q.b.h0;
        q.a r60 = new q.a();
        r8.c = r60;
        r60.e0 = (NotifyDataDefine.SetHiddenChannelTitle) r7;
        goto L79
    L77:
        if ((r7 instanceof NotifyDataDefine.SetPicSendMode) == false) goto L79;
        r8.b = q.b.o0;
        q.a r61 = new q.a();
        r8.c = r61;
        r61.g0 = (NotifyDataDefine.SetPicSendMode) r7;
        goto L79
    }

    public static void H(String r7, BaseImMsg r8, ArrayList<q> r9) {
        if (r8 != null) goto L4;
        return;
    L4:
        if (com.yy.hiyo.channel.component.textgroup.a.a(r8.getFlags(), 1) == true) goto L6;
        return;
    L6:
        if (com.yy.hiyo.channel.component.textgroup.a.a(r8.getFlags(), 16) == false) goto L88;
        List<MsgSection> r0 = r8.getSections();
        if (r0 != null) goto L11;
        return;
    L11:
        if (r0.isEmpty() == true) goto L89;
        Iterator<MsgSection> r1 = r0.iterator();
    L15:
        if (r1.hasNext() == false) goto L90;
        MsgSection r2 = r1.next();
        if (r2 == null) goto L15;
        NotifyDataDefine.SignalContext r3 = (NotifyDataDefine.SignalContext) com.yy.base.utils.json.a.j(r2.getExtention(), NotifyDataDefine.SignalContext.class);
        if (r3 == null) goto L29;
        r3.cname = r8.getChannelName();
        r3.time = r8.getTs();
        r3.msgId = r8.getMsgId();
        r3.pwd = r8.getPwd();
        r3.seqId = r8.getSeqid();
        r3.channelOwnerId = r8.getChannelOwnerId();
        r3.channelSource = r8.getChannelSource();
        if (p1.E(r3.cid) == false) goto L31;
        if (com.yy.base.g.f == false) goto L31;
        throw new RuntimeException("signalContext error:" + r2.getExtention() + "!");
    L31:
        if (r2.getType() == IMSecType.IST_JOIN_APPLY.getValue()) goto L32;
        if (r2.getType() == IMSecType.IST_JOIN_APPROVE.getValue()) goto L36;
        if (r2.getType() == IMSecType.IST_SET_ROLE.getValue()) goto L39;
        if (r2.getType() == IMSecType.IST_ACCEPT_ROLE.getValue()) goto L42;
        if (r2.getType() == IMSecType.IST_USER_ROLE_CHANGE.getValue()) goto L45;
        if (r2.getType() == IMSecType.IST_DISBAND.getValue()) goto L48;
        if (r2.getType() == IMSecType.IST_MEMBER_INVITE_GUEST.getValue()) goto L51;
        if (r2.getType() == IMSecType.IST_MEMBER_INVITE_GUEST_APPROVE_RESULT.getValue()) goto L54;
        if (r2.getType() == IMSecType.IST_SET_HIDDEN_CHANNEL_NICK.getValue()) goto L57;
        if (r2.getType() == IMSecType.IST_SET_SHOW_CHANNEL_TITLE.getValue()) goto L60;
        if (r2.getType() != IMSecType.IST_SET_PIC_SEND_MOD.getValue()) goto L15;
        Class r4 = NotifyDataDefine.SetPicSendMode.class;
    L33:
        r9.add(G(r4, r7, r2.getContent(), r3, r8));
        goto L15
    L60:
        r4 = NotifyDataDefine.SetHiddenChannelTitle.class;
        goto L33
    L57:
        r4 = NotifyDataDefine.SetHiddenChannelNick.class;
        goto L33
    L54:
        r4 = NotifyDataDefine.InviteApproveStatus.class;
        goto L33
    L51:
        r4 = NotifyDataDefine.InviteApprove.class;
        goto L33
    L48:
        r4 = NotifyDataDefine.DisbandGroup.class;
        goto L33
    L45:
        r4 = NotifyDataDefine.UserRoleChange.class;
        goto L33
    L42:
        r4 = NotifyDataDefine.AcceptRole.class;
        goto L33
    L39:
        r4 = NotifyDataDefine.SetRole.class;
        goto L33
    L36:
        r4 = NotifyDataDefine.JoinApprove.class;
        goto L33
    L32:
        r4 = NotifyDataDefine.JoinApply.class;
        goto L33
    L29:
        if (com.yy.base.g.f == false) goto L31;
        throw new RuntimeException("signalContext error:" + r2.getExtention() + "!");
    L90:
        return;
    L89:
        return;
    }

    static /* synthetic */ void b(i r0, String r1, int r2, BaseImMsg r3, Object r4, Object r5) {
        r0.p(r1, r2, r3, r4, r5);
    }

    private void c(String r2, BaseImMsg r3, String r4, NotifyDataDefine.SignalContext r5) {
        q r6 = G(NotifyDataDefine.AcceptRole.class, r2, r4, r5, r3);
        if (r6 != null) goto L5;
        return;
    L5:
        this.a.a().b(r2, r6);
    }

    private void d(String r3, BaseImMsg r4, String r5, NotifyDataDefine.SignalContext r6) {
        this.a.a().b(r3, G(NotifyDataDefine.AnchorSitDown.class, r3, r5, r6, r4));
    }

    private boolean e(String r16, BaseImMsg r17) {
        if (r17 != null) goto L5;
    L153:
        return false;
    L5:
        if (com.yy.hiyo.channel.component.textgroup.a.a(r17.getFlags(), 1) == false) goto L153;
        if (com.yy.hiyo.channel.component.textgroup.a.a(r17.getFlags(), 16) == false) goto L153;
        List<MsgSection> r0 = r17.getSections();
        if (r0 == null) goto L153;
        if (r0.isEmpty() == true) goto L153;
        Iterator<MsgSection> r14 = r0.iterator();
    L15:
        boolean r1 = false;
    L17:
        if (r14.hasNext() == false) goto L152;
        MsgSection r2 = r14.next();
        if (r2 == null) goto L17;
        NotifyDataDefine.SignalContext r8 = (NotifyDataDefine.SignalContext) com.yy.base.utils.json.a.j(r2.getExtention(), NotifyDataDefine.SignalContext.class);
        if (r8 == null) goto L31;
        r8.cname = r17.getChannelName();
        r8.time = r17.getTs();
        r8.msgId = r17.getMsgId();
        r8.pwd = r17.getPwd();
        r8.seqId = r17.getSeqid();
        r8.channelOwnerId = r17.getChannelOwnerId();
        r8.channelSource = r17.getChannelSource();
        if (p1.E(r8.cid) == false) goto L33;
        if (com.yy.base.g.f == false) goto L33;
        throw new RuntimeException("signalContext error:" + r2.getExtention() + "!");
    L33:
        if (r2.getType() == IMSecType.IST_SET_NAME.getValue()) goto L34;
        if (r2.getType() == IMSecType.IST_SET_BULLETIN.getValue()) goto L38;
        if (r2.getType() == IMSecType.IST_SET_ENTERMODE.getValue()) goto L42;
        if (r2.getType() == IMSecType.IST_SET_SPEAKMODE.getValue()) goto L47;
        if (r2.getType() == IMSecType.IST_SET_GUEST_SPEAK_LIMIT.getValue()) goto L50;
        if (r2.getType() == IMSecType.IST_SET_VOICE_ENTER_MODE.getValue()) goto L53;
        if (r2.getType() == IMSecType.IST_CREATE.getValue()) goto L56;
        if (r2.getType() == IMSecType.IST_DISBAND.getValue()) goto L59;
        if (r2.getType() == IMSecType.IST_WITHDRAW.getValue()) goto L62;
        if (r2.getType() == IMSecType.IST_JOIN_APPLY.getValue()) goto L65;
        if (r2.getType() == IMSecType.IST_JOIN_APPROVE.getValue()) goto L68;
        if (r2.getType() == IMSecType.IST_SET_ROLE.getValue()) goto L71;
        if (r2.getType() == IMSecType.IST_ACCEPT_ROLE.getValue()) goto L74;
        if (r2.getType() == IMSecType.IST_USER_ROLE_CHANGE.getValue()) goto L77;
        if (r2.getType() == IMSecType.IST_SET_REMARK.getValue()) goto L80;
        if (r2.getType() == IMSecType.IST_BANNED.getValue()) goto L83;
        if (r2.getType() == IMSecType.IST_KICKOFF.getValue()) goto L86;
        if (r2.getType() == IMSecType.IST_SET_JOINMODE.getValue()) goto L89;
        if (r2.getType() == IMSecType.IST_SET_PRIVATE.getValue()) goto L92;
        if (r2.getType() == IMSecType.IST_SET_VOICEMODE.getValue()) goto L95;
        if (r2.getType() == IMSecType.IST_SET_TAGS.getValue()) goto L98;
        if (r2.getType() == IMSecType.IST_CHANNEL_NEW_BBS_POST.getValue()) goto L101;
        if (r2.getType() == IMSecType.IST_NEW_MEMBER_WELCOME.getValue()) goto L104;
        if (r2.getType() == IMSecType.IST_ANCHOR_SIT_DOWN.getValue()) goto L107;
        if (r2.getType() == IMSecType.IST_SUB_FIRST_ONLINE.getValue()) goto L110;
        if (r2.getType() == IMSecType.IST_SUB_SECOND_ONLINE.getValue()) goto L113;
        int r3 = r2.getType();
        IMSecType r4 = IMSecType.IST_CHANNEL_MANAGER_ROBOT_WELCOME_MSG;
        if (r3 == r4.getValue()) goto L116;
        if (r2.getType() == IMSecType.IST_CHANNEL_MANAGER_ROBOT_TAT_MSG.getValue()) goto L116;
        int r5 = r2.getType();
        r4 = IMSecType.IST_CHANNEL_ROBOT_SYS_MSG;
        if (r5 == r4.getValue()) goto L116;
        int r6 = r2.getType();
        r4 = IMSecType.IST_CHANNEL_ROBOT_MSG;
        if (r6 == r4.getValue()) goto L116;
        if (r2.getType() == IMSecType.IST_FAMILY_MEMBER_SHOW.getValue()) goto L128;
        if (r2.getType() == IMSecType.IST_SET_ALL_MEMBER_DISTURB.getValue()) goto L131;
        if (r2.getType() == IMSecType.IST_CHANNEL_SHOW_PERMIT.getValue()) goto L134;
        if (r2.getType() == IMSecType.IST_MEMBER_INVITE_GUEST.getValue()) goto L137;
        if (r2.getType() == IMSecType.IST_MEMBER_INVITE_GUEST_APPROVE_RESULT.getValue()) goto L140;
        if (r2.getType() == IMSecType.IST_SET_HIDDEN_CHANNEL_NICK.getValue()) goto L143;
        if (r2.getType() == IMSecType.IST_SET_SHOW_CHANNEL_TITLE.getValue()) goto L146;
        if (r2.getType() != IMSecType.IST_SET_PIC_SEND_MOD.getValue()) goto L17;
        v(r16, r17, r2.getContent(), r8);
        goto L15
    L146:
        z(r16, r17, r2.getContent(), r8);
        goto L15
    L143:
        u(r16, r17, r2.getContent(), r8);
        goto L15
    L140:
        m(r16, r17, r2.getContent(), r8);
        goto L17
    L137:
        l(r16, r17, r2.getContent(), r8);
        goto L17
    L134:
        j(r16, r17, r2.getContent(), r8);
        goto L17
    L131:
        s(r16, r17, r2.getContent(), r8);
        goto L17
    L128:
        int r7 = r2.getType();
        String r9 = r2.getContent();
        Class r10 = NotifyDataDefine.FamilyShowNotify.class;
    L43:
        q(r16, r7, r17, r9, r10, r8);
    L44:
        r1 = true;
    L116:
        i(r16, r17, r2.getContent(), r8, r4.getValue());
        goto L15
    L113:
        D(r16, r17, r2.getContent(), r8);
        goto L15
    L110:
        C(r16, r17, r2.getContent(), r8);
        goto L15
    L107:
        d(r16, r17, r2.getContent(), r8);
        goto L15
    L104:
        g(r16, r17, r2.getContent(), r8);
        goto L15
    L101:
        h(r16, r17, r2.getContent(), r8);
        goto L15
    L98:
        int r11 = r2.getType();
        String r12 = r2.getContent();
        Class r13 = NotifyDataDefine.SetTags.class;
    L35:
        q(r16, r11, r17, r12, r13, r8);
        goto L15
    L95:
        A(r16, r17, r2.getContent(), r8);
        goto L44
    L92:
        w(r16, r17, r2.getContent(), r8);
        goto L44
    L89:
        t(r16, r17, r2.getContent(), r8);
        goto L15
    L86:
        r11 = r2.getType();
        r12 = r2.getContent();
        r13 = NotifyDataDefine.KickOff.class;
        goto L35
    L83:
        int r15 = r2.getType();
        String r18 = r2.getContent();
        Class r19 = NotifyDataDefine.SpeakBan.class;
    L39:
        r(r16, r15, r17, r18, r19, r2.getExtention(), NotifyDataDefine.Extention.class, r8);
        goto L15
    L80:
        x(r16, r17, r2.getContent(), r8);
        goto L44
    L77:
        E(r16, r17, r2.getContent(), r8);
        goto L15
    L74:
        c(r16, r17, r2.getContent(), r8);
        goto L44
    L71:
        y(r16, r17, r2.getContent(), r8);
        goto L15
    L68:
        o(r16, r17, r2.getContent(), r8);
        goto L15
    L65:
        n(r16, r17, r2.getContent(), r8);
        goto L15
    L62:
        F(r16, r17.getMsgId(), r17, r8);
        goto L44
    L59:
        r7 = r2.getType();
        r9 = r2.getContent();
        r10 = NotifyDataDefine.DisbandGroup.class;
        goto L43
    L56:
        r7 = r2.getType();
        r9 = r2.getContent();
        r10 = NotifyDataDefine.CreateGroup.class;
        goto L43
    L53:
        r15 = r2.getType();
        r18 = r2.getContent();
        r19 = NotifyDataDefine.SetVoiceEnterMode.class;
        goto L39
    L50:
        r15 = r2.getType();
        r18 = r2.getContent();
        r19 = NotifyDataDefine.SetGuestSpeakLimit.class;
        goto L39
    L47:
        r15 = r2.getType();
        r18 = r2.getContent();
        r19 = NotifyDataDefine.SetSpeakMode.class;
        goto L39
    L42:
        r7 = r2.getType();
        r9 = r2.getContent();
        r10 = NotifyDataDefine.SetJoinMode.class;
        goto L43
    L38:
        r15 = r2.getType();
        r18 = r2.getContent();
        r19 = NotifyDataDefine.SetAnnouncement.class;
        goto L39
    L34:
        r11 = r2.getType();
        r12 = r2.getContent();
        r13 = NotifyDataDefine.SetName.class;
        goto L35
    L31:
        if (com.yy.base.g.f == false) goto L33;
        throw new RuntimeException("signalContext error:" + r2.getExtention() + "!");
    L152:
        return r1;
    }

    private void f(String r3, BaseImMsg r4, String r5, NotifyDataDefine.SignalContext r6) {
        this.a.a().b(r3, G(NotifyDataDefine.ChannelLightEffect.class, r3, r5, r6, r4));
    }

    private void g(String r3, BaseImMsg r4, String r5, NotifyDataDefine.SignalContext r6) {
        this.a.a().b(r3, G(NotifyDataDefine.ChannelNewMember.class, r3, r5, r6, r4));
    }

    private void h(String r3, BaseImMsg r4, String r5, NotifyDataDefine.SignalContext r6) {
        this.a.a().b(r3, G(NotifyDataDefine.ChannelNewPost.class, r3, r5, r6, r4));
    }

    private void i(String r2, BaseImMsg r3, String r4, NotifyDataDefine.SignalContext r5, int r6) {
        if (r6 != IMSecType.IST_CHANNEL_MANAGER_ROBOT_WELCOME_MSG.getValue()) goto L7;
        com.yy.hiyo.channel.service.notify.g r7 = this.a.a();
        Class r0 = NotifyDataDefine.ChannelRobotWelcomeMsg.class;
    L5:
        r7.b(r2, G(r0, r2, r4, r5, r3));
        return;
    L7:
        if (r6 != IMSecType.IST_CHANNEL_MANAGER_ROBOT_TAT_MSG.getValue()) goto L10;
        r7 = this.a.a();
        r0 = NotifyDataDefine.ChannelRobotTATMsg.class;
        goto L5
    L10:
        if (r6 != IMSecType.IST_CHANNEL_ROBOT_SYS_MSG.getValue()) goto L13;
        r7 = this.a.a();
        r0 = NotifyDataDefine.ChannelRobotSystemMsg.class;
        goto L5
    L13:
        if (r6 != IMSecType.IST_CHANNEL_ROBOT_MSG.getValue()) goto L16;
        r7 = this.a.a();
        r0 = NotifyDataDefine.ChannelRobotAtMsg.class;
        goto L5
    }

    private void j(String r3, BaseImMsg r4, String r5, NotifyDataDefine.SignalContext r6) {
        this.a.a().b(r3, G(NotifyDataDefine.ChannelShowPermit.class, r3, r5, r6, r4));
    }

    private boolean k(String r8, BaseImMsg r9) {
        if (r9 != null) goto L5;
        return false;
    L5:
        List<MsgSection> r1 = r9.getSections();
        if (r1 != null) goto L8;
    L64:
        return false;
    L8:
        if (r1.isEmpty() == true) goto L64;
        Iterator<MsgSection> r2 = r1.iterator();
        boolean r3 = false;
    L12:
        if (r2.hasNext() == false) goto L63;
        MsgSection r4 = r2.next();
        if (r4 == null) goto L12;
        if ((r9 instanceof GameInviteMsg) == true) goto L18;
        if ((r9 instanceof GameInviteCancelMsg) == false) goto L39;
        com.yy.hiyo.channel.service.notify.a.InterfaceC1713a r5 = this.a;
        if (r5 == null) goto L39;
        com.yy.hiyo.channel.service.msg.a r6 = r5.S();
        if (r6 == null) goto L12;
        String r7 = ((GameInviteCancelMsg) r9).getPkId();
        if (p1.E(r7) == true) goto L12;
        String r10 = r9.getCid();
        com.yy.hiyo.channel.cbase.publicscreen.callback.e r11 = new a(this, r7);
        v0.c r12 = new b(this, r9);
    L37:
        r6.i2(r10, r11, r12);
    L39:
        if ((r9 instanceof ChallengeStateMsg) == false) goto L50;
        com.yy.hiyo.channel.service.notify.a.InterfaceC1713a r13 = this.a;
        if (r13 == null) goto L50;
        r6 = r13.S();
        if (r6 == null) goto L12;
        String r14 = ((ChallengeStateMsg) r9).getCardId();
        if (p1.E(r14) == true) goto L12;
        r10 = r9.getCid();
        r11 = new c(this, r14);
        r12 = new d(this, r9);
    L50:
        if ((r9 instanceof GameLobbyMatchStateMsg) == false) goto L61;
        com.yy.hiyo.channel.service.notify.a.InterfaceC1713a r15 = this.a;
        if (r15 == null) goto L61;
        r6 = r15.S();
        if (r6 == null) goto L12;
        String r16 = ((GameLobbyMatchStateMsg) r9).getTeamId();
        if (p1.E(r16) == true) goto L12;
        r10 = r9.getCid();
        r11 = new e(this, r16);
        r12 = new f(this, r9);
    L61:
        if (r4.getType() != IMSecType.IST_CHANNEL_LIGHT_EFFECT.getValue()) goto L12;
        NotifyDataDefine.SignalContext r17 = (NotifyDataDefine.SignalContext) com.yy.base.utils.json.a.j(r4.getExtention(), NotifyDataDefine.SignalContext.class);
        f(r8, r9, r4.getContent(), r17);
        goto L12
    L18:
        GameInviteMsg r18 = (GameInviteMsg) r9;
        String r19 = r18.getGameInviteState().getGameId();
        if (p1.G(r19) == false) goto L12;
        GameInfo r20 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r19);
        if (r20 == null) goto L22;
        if (r18.getGameInviteState().getGameInfo() != null) goto L12;
        r18.getGameInviteState().setGameInfo(r20);
        goto L12
    L22:
        m.l("ChannelNotifyHandler_Signal", "GameInviteMsg game id:%s with no game info null!!!", new Object[0]);
        r3 = true;
        goto L12
    L63:
        return r3;
    }

    private void l(String r3, BaseImMsg r4, String r5, NotifyDataDefine.SignalContext r6) {
        this.a.a().b(r3, G(NotifyDataDefine.InviteApprove.class, r3, r5, r6, r4));
    }

    private void m(String r3, BaseImMsg r4, String r5, NotifyDataDefine.SignalContext r6) {
        this.a.a().b(r3, G(NotifyDataDefine.InviteApproveStatus.class, r3, r5, r6, r4));
    }

    private void n(String r3, BaseImMsg r4, String r5, NotifyDataDefine.SignalContext r6) {
        this.a.a().b(r3, G(NotifyDataDefine.JoinApply.class, r3, r5, r6, r4));
    }

    private void o(String r3, BaseImMsg r4, String r5, NotifyDataDefine.SignalContext r6) {
        this.a.a().b(r3, G(NotifyDataDefine.JoinApprove.class, r3, r5, r6, r4));
    }

    private void p(String r5, int r6, BaseImMsg r7, Object r8, Object r9) {
        ArrayList<WeakReference<com.yy.hiyo.channel.base.callback.f>> r10 = this.a.b();
        if (r10 != null) goto L5;
        return;
    L5:
        if (r10.size() == 0) goto L143;
        Iterator<WeakReference<com.yy.hiyo.channel.base.callback.f>> r11 = r10.iterator();
    L9:
        if (r11.hasNext() == false) goto L144;
        WeakReference<com.yy.hiyo.channel.base.callback.f> r0 = r11.next();
        if (r0 == null) goto L9;
        com.yy.hiyo.channel.base.callback.f r1 = r0.get();
        if (r1 == null) goto L9;
        if (r6 == IMSecType.IST_SET_ROLE.getValue()) goto L18;
        if (r6 == IMSecType.IST_SET_NAME.getValue()) goto L21;
        if (r6 == IMSecType.IST_SET_BULLETIN.getValue()) goto L24;
        if (r6 == IMSecType.IST_SET_ENTERMODE.getValue()) goto L27;
        if (r6 == IMSecType.IST_SET_SPEAKMODE.getValue()) goto L30;
        if (r6 == IMSecType.IST_SET_VOICE_ENTER_MODE.getValue()) goto L33;
        if (r6 == IMSecType.IST_SET_GUEST_SPEAK_LIMIT.getValue()) goto L36;
        if (r6 == IMSecType.IST_CREATE.getValue()) goto L39;
        if (r6 == IMSecType.IST_DISBAND.getValue()) goto L42;
        if (r6 == IMSecType.IST_SET_TAGS.getValue()) goto L48;
        if (r6 == IMSecType.IST_CHANNEL_NEW_BBS_POST.getValue()) goto L55;
        if (r6 == IMSecType.IST_NEW_MEMBER_WELCOME.getValue()) goto L9;
        if (r6 == IMSecType.IST_ANCHOR_SIT_DOWN.getValue()) goto L61;
        if (r6 == IMSecType.IST_FAMILY_MEMBER_SHOW.getValue()) goto L64;
        if (r6 == IMSecType.IST_MEMBER_INVITE_GUEST.getValue()) goto L67;
        if (r6 == IMSecType.IST_MEMBER_INVITE_GUEST_APPROVE_RESULT.getValue()) goto L70;
        if (r6 == IMSecType.IST_SET_HIDDEN_CHANNEL_NICK.getValue()) goto L73;
        if (r6 == IMSecType.IST_SET_SHOW_CHANNEL_TITLE.getValue()) goto L76;
        if (r6 != IMSecType.IST_SET_PIC_SEND_MOD.getValue()) goto L9;
        r1.j(r5, (NotifyDataDefine.SetPicSendMode) r8);
        goto L9
    L76:
        r1.r(r5, (NotifyDataDefine.SetHiddenChannelTitle) r8);
        goto L9
    L73:
        r1.C(r5, (NotifyDataDefine.SetHiddenChannelNick) r8);
        goto L9
    L70:
        r1.m(r5, (NotifyDataDefine.InviteApproveStatus) r8);
        goto L9
    L67:
        r1.G(r5, (NotifyDataDefine.InviteApprove) r8);
        goto L9
    L64:
        r1.h(r5, (NotifyDataDefine.FamilyShowNotify) r8);
        goto L9
    L61:
        r1.w(r5, (NotifyDataDefine.ChannelNewPost) r8);
        goto L9
    L55:
        r1.f(r5, (NotifyDataDefine.ChannelNewPost) r8);
        goto L9
    L48:
        NotifyDataDefine.SetTags r2 = (NotifyDataDefine.SetTags) r8;
        if (r2 == null) goto L51;
        List<String> r3 = r2.tags;
    L52:
        r1.A(r5, r3);
        goto L9
    L51:
        r3 = Collections.emptyList();
        goto L52
    L42:
        NotifyDataDefine.DisbandGroup r4 = (NotifyDataDefine.DisbandGroup) r8;
        r1.D(r5, r4);
        q r12 = new q();
        r12.a = r5;
        r12.b = q.b.N;
        q.a r13 = new q.a();
        r12.c = r13;
        r13.Q = r4;
        if (r7 == null) goto L45;
        r4.fromNick = r7.getNick();
    L45:
        r1.b(r5, r12);
        goto L9
    L39:
        r1.g(r5, (NotifyDataDefine.CreateGroup) r8);
        goto L9
    L36:
        r1.c(r5, (NotifyDataDefine.SetGuestSpeakLimit) r8);
        goto L9
    L33:
        r1.o(r5, (NotifyDataDefine.SetVoiceEnterMode) r8);
        goto L9
    L30:
        r1.n(r5, (NotifyDataDefine.SetSpeakMode) r8);
        goto L9
    L27:
        r1.k(r5, (NotifyDataDefine.SetJoinMode) r8);
        goto L9
    L24:
        r1.E(r5, (NotifyDataDefine.SetAnnouncement) r8);
        goto L9
    L21:
        r1.i(r5, (NotifyDataDefine.SetName) r8);
        goto L9
    L18:
        r1.p(r5, (NotifyDataDefine.SetRole) r8);
        goto L9
    L144:
        return;
    }

    private void q(String r10, int r11, BaseImMsg r12, String r13, Class r14, NotifyDataDefine.SignalContext r15) {
        r(r10, r11, r12, r13, r14, null, null, r15);
    }

    private void r(String r10, int r11, BaseImMsg r12, String r13, Class r14, String r15, Class r16, NotifyDataDefine.SignalContext r17) {
        if (ChannelDefine.a == true) goto L6;
        m.l("FTRoomGroupSigNotify", "cid:%s, type:%d, content:%s!", new Object[]{r10, Integer.valueOf(r11), r13});
    L6:
        if (p1.E(r13) == false) goto L8;
        return;
    L8:
        Object r7 = com.yy.base.utils.json.a.j(r13, r14);
        if (r7 != null) goto L11;
        return;
    L11:
        if ((r7 instanceof NotifyDataDefine.AbsSignal) == false) goto L20;
        Object r0 = null;
        if (p1.G(r15) == false) goto L17;
        if (r16 == null) goto L17;
        r0 = com.yy.base.utils.json.a.j(r15, r16);
    L17:
        ((NotifyDataDefine.AbsSignal) r7).updateSignalContext(r17);
        u.W(new g(this, r10, r11, r12, r7, r0));
        return;
    }

    private void s(String r3, BaseImMsg r4, String r5, NotifyDataDefine.SignalContext r6) {
        this.a.a().b(r3, G(NotifyDataDefine.SetAllMemeberDistrub.class, r3, r5, r6, r4));
    }

    private void t(String r3, BaseImMsg r4, String r5, NotifyDataDefine.SignalContext r6) {
        this.a.a().b(r3, G(NotifyDataDefine.SetJoinChannelMode.class, r3, r5, r6, r4));
    }

    private void u(String r3, BaseImMsg r4, String r5, NotifyDataDefine.SignalContext r6) {
        this.a.a().b(r3, G(NotifyDataDefine.SetHiddenChannelNick.class, r3, r5, r6, r4));
    }

    private void v(String r3, BaseImMsg r4, String r5, NotifyDataDefine.SignalContext r6) {
        this.a.a().b(r3, G(NotifyDataDefine.SetPicSendMode.class, r3, r5, r6, r4));
    }

    private void w(String r3, BaseImMsg r4, String r5, NotifyDataDefine.SignalContext r6) {
        this.a.a().b(r3, G(NotifyDataDefine.SetPrivacyMode.class, r3, r5, r6, r4));
    }

    private void x(String r3, BaseImMsg r4, String r5, NotifyDataDefine.SignalContext r6) {
        this.a.a().b(r3, G(NotifyDataDefine.SetRemark.class, r3, r5, r6, r4));
    }

    private void y(String r3, BaseImMsg r4, String r5, NotifyDataDefine.SignalContext r6) {
        this.a.a().b(r3, G(NotifyDataDefine.SetRole.class, r3, r5, r6, r4));
    }

    private void z(String r3, BaseImMsg r4, String r5, NotifyDataDefine.SignalContext r6) {
        this.a.a().b(r3, G(NotifyDataDefine.SetHiddenChannelTitle.class, r3, r5, r6, r4));
    }

    public boolean B(String r10, BaseImMsg r11) {
        if (com.yy.base.g.f == false) goto L5;
        m.l("ChannelNotifyHandler_Signal", "handleSignalMsg cid:%s,msgItem:%s", new Object[]{r10, r11.toString()});
    L5:
        boolean r0 = e(r10, r11);
        if (r0 == true) goto L8;
        boolean r1 = k(r10, r11);
        if (com.yy.base.g.f == true) goto L14;
        m.l("ChannelNotifyHandler_Signal", "handleSignalMsg cid:%s,msgItem id:%s,type:%d, handled:%d by inner", new Object[]{r10, r11.getMsgId(), Integer.valueOf(r11.getMsgType()), 0});
    L14:
        return r1;
    L8:
        if (com.yy.base.g.f == true) goto L10;
        m.l("ChannelNotifyHandler_Signal", "handleSignalMsg cid:%s,msgItem id:%s,type:%d, handled:%d by inner", new Object[]{r10, r11.getMsgId(), Integer.valueOf(r11.getMsgType()), 1});
    L10:
        return r0;
    }
}
