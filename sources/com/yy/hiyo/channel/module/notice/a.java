package com.yy.hiyo.channel.module.notice;

import android.text.Spanned;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.util.x;
import com.yy.base.featurelog.d;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.s1;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.im.base.ChannelNoticeMessage;

/* JADX INFO: loaded from: classes7.dex */
public class a {
    public static ChannelNoticeMessage a(NotifyDataDefine.AcceptRole r12) {
        Spanned r0 = null;
        if (r12 != null) goto L7;
        d.b("FTChannelNotice", "createAcceptRoleMsg null", new Object[0]);
        return null;
    L7:
        if (r12.chNotify == true) goto L11;
        d.b("FTChannelNotice", "createAcceptRoleMsg not ch", new Object[]{r12.getMsgId()});
        return null;
    L11:
        if (r12.inviteeUserInfo != null) goto L13;
    L45:
        d.b("FTChannelNotice", "createAcceptRoleMsg userInfo null, msgId:%s", new Object[]{r12.getMsgId()});
        return null;
    L13:
        if (r12.inviterUserInfo == null) goto L45;
        ChannelNoticeMessage r3 = b(r12);
        int r5 = r12.channelType;
        if (r5 != 0) goto L18;
        r3.setChannelType(1);
    L20:
        if (r12.accept == false) goto L22;
        int r6 = 2;
    L23:
        r3.setStatus(r6);
        r3.setType(4);
        r3.setFromAvatar(r12.inviteeUserInfo.avatar);
        r3.setFromNick(r12.inviteeUserInfo.nick);
        r3.setFromUid(r12.inviteeUserInfo.uid);
        r3.setSetId(r12.roleSetId);
        r3.setChannelAvatar(r12.channelAvatar);
        r3.setVersion(r12.version);
        if (r12.inviterUserInfo.uid != com.yy.appbase.account.b.n()) goto L31;
        r3.setShowChannelHeader(false);
        if (r12.accept == false) goto L28;
        Spanned r13 = p1.v(R.string.tips_channel_accept_join_notice_new, new Object[]{r12.getCname()});
    L29:
        r3.setRolePerspectiveType(1);
    L43:
        r3.setContent(r13);
        d.b("FTChannelNotice", "createAcceptRoleMsg:%s", new Object[]{r3.toString()});
        return r3;
    L28:
        r13 = p1.v(R.string.tips_channel_refuse_join_notice_new, new Object[]{r12.getCname()});
        goto L29
    L31:
        if (r12.inviteeUserInfo.uid != com.yy.appbase.account.b.n()) goto L42;
        r3.setShowChannelHeader(true);
        if (r12.accept == false) goto L36;
        r3.setNeedJump(true);
    L36:
        if (r3.getChannelType() != 2) goto L39;
        r3.setNeedLarge(false);
        r0 = p1.v(R.string.tips_room_invite_notice, new Object[]{x.b(r12.inviterUserInfo.nick, 15)});
    L41:
        r3.setRolePerspectiveType(2);
        r13 = r0;
        goto L43
    L39:
        if (r3.getChannelType() != 1) goto L41;
        r3.setNeedLarge(true);
        r0 = p1.v(R.string.tips_channel_invite_notice, new Object[]{x.b(r12.inviterUserInfo.nick, 15)});
        goto L41
    L42:
        r3.setNeedLarge(true);
        r3.setShowChannelHeader(false);
        r13 = p1.v(R.string.tips_channel_accept_join_notice_new, new Object[]{r12.getCname()});
        r3.setRolePerspectiveType(3);
        goto L43
    L22:
        r6 = 1;
        goto L23
    L18:
        r3.setChannelType(r5);
        goto L20
    }

    private static ChannelNoticeMessage b(NotifyDataDefine.AbsSignal r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        ChannelNoticeMessage r0 = new ChannelNoticeMessage();
        r0.setMsgId(r3.getMsgId());
        r0.setTs(r3.getTime());
        r0.setChannelId(r3.getChannelId());
        r0.setChannelName(r3.getCname());
        r0.setChannelPwd(r3.getPwd());
        r0.setSeqId(r3.getSeqId());
        r0.setChannelOwnerId(r3.getChannelOwnerId());
        r0.setChannelSource(r3.getChannelSource());
        return r0;
    }

    public static ChannelNoticeMessage c(NotifyDataDefine.DisbandGroup r10) {
        if (r10 != null) goto L7;
        d.b("FTChannelNotice", "createDisbandChannelMsg null", new Object[0]);
        return null;
    L7:
        if (r10.chNotify == true) goto L10;
        d.b("FTChannelNotice", "createDisbandChannelMsg not ch", new Object[]{r10.getMsgId()});
        return null;
    L10:
        ChannelNoticeMessage r0 = b(r10);
        r0.setNeedJump(false);
        if (r10.channelType != 0) goto L13;
        r0.setChannelType(1);
    L14:
        r0.setShowChannelHeader(true);
        r0.setType(6);
        r0.setChannelAvatar(r10.channelAvatar);
        if (r0.getChannelOwnerId() != com.yy.appbase.account.b.n()) goto L17;
        int r3 = R.string.tips_delete_room_notice_new_self;
        r0.setRolePerspectiveType(1);
    L18:
        r0.setContent(p1.v(r3, new Object[]{x.b(r10.fromNick, 15)}));
        r0.setNeedLarge(false);
        d.b("FTChannelNotice", "createDisbandChannelMsg:%s", new Object[]{r0.toString()});
        return r0;
    L17:
        r3 = R.string.tips_delete_room_notice_new;
        r0.setRolePerspectiveType(2);
        goto L18
    L13:
        r0.setChannelType(2);
        goto L14
    }

    public static ChannelNoticeMessage d(NotifyDataDefine.InviteApprove r9) {
        if (r9 != null) goto L7;
        d.b("FTChannelNotice", "createInviteApproveMsg null", new Object[0]);
        return null;
    L7:
        if (r9.chNotify == true) goto L10;
        d.b("FTChannelNotice", "createInviteApproveMsg not ch", new Object[]{r9.getMsgId()});
        return null;
    L10:
        ChannelNoticeMessage r0 = b(r9);
        r0.setNeedJump(false);
        if (r9.channelType != 0) goto L13;
        r0.setChannelType(1);
    L15:
        if (((s1.k() / 1000) - r9.expireTs) <= 0) goto L17;
        r0.setStatus(3);
    L17:
        r0.setSetId(r9.setId);
        r0.setNeedLarge(true);
        r0.setShowChannelHeader(true);
        r0.setType(7);
        NotifyDataDefine.NotifyUserInfo r3 = r9.inviteeUserInfo;
        if (r3 == null) goto L20;
        r0.setFromNick(r3.nick);
        r0.setFromUid(r9.inviteeUserInfo.uid);
        r0.setFromAvatar(r9.inviteeUserInfo.avatar);
    L20:
        r0.setInviteAvatar(r9.inviteUserInfo.avatar);
        r0.setInviteNick(r9.inviteUserInfo.nick);
        r0.setContent(p1.v(R.string.tips_channel_apply_notice_tips, new Object[]{r9.getCname()}));
        r0.setRolePerspectiveType(1);
        d.b("FTChannelNotice", "createInviteApproveMsg:%s", new Object[]{r0.toString()});
        return r0;
    L13:
        r0.setChannelType(2);
        goto L15
    }

    public static ChannelNoticeMessage e(NotifyDataDefine.InviteApproveStatus r11) {
        if (r11 != null) goto L7;
        d.b("FTChannelNotice", "createInviteApproveStatusMsg null", new Object[0]);
        return null;
    L7:
        if (r11.chNotify == true) goto L10;
        d.b("FTChannelNotice", "createInviteApproveStatusMsg not ch", new Object[]{r11.getMsgId()});
        return null;
    L10:
        ChannelNoticeMessage r0 = b(r11);
        r0.setNeedJump(false);
        if (r11.channelType != 0) goto L13;
        r0.setChannelType(1);
    L15:
        if (((s1.k() / 1000) - r11.expireTs) <= 0) goto L17;
        r0.setStatus(3);
    L17:
        r0.setChannelAvatar(r11.channelAvatar);
        r0.setSetId(r11.setId);
        r0.setNeedLarge(true);
        if (r11.accept == false) goto L20;
        int r6 = 2;
    L21:
        r0.setStatus(r6);
        r0.setShowChannelHeader(true);
        r0.setType(8);
        if (r11.inviterUserInfo.uid != com.yy.appbase.account.b.n()) goto L24;
        r0.setRolePerspectiveType(1);
    L25:
        r0.setContent(p1.v(R.string.tips_channel_invite_approve, new Object[]{x.b(r11.inviterUserInfo.nick, 15), x.b(r11.inviteeUserInfo.nick, 15), r11.getCname()}));
        d.b("FTChannelNotice", "createInviteApproveStatusMsg:%s", new Object[]{r0.toString()});
        return r0;
    L24:
        r0.setRolePerspectiveType(3);
        goto L25
    L20:
        r6 = 1;
        goto L21
    L13:
        r0.setChannelType(2);
        goto L15
    }

    public static ChannelNoticeMessage f(NotifyDataDefine.JoinApply r9) {
        if (r9 != null) goto L7;
        d.b("FTChannelNotice", "createJoinApplyMsg null", new Object[0]);
        return null;
    L7:
        if (r9.chNotify == true) goto L10;
        d.b("FTChannelNotice", "createJoinApplyMsg not ch", new Object[]{r9.getMsgId()});
        return null;
    L10:
        NotifyDataDefine.NotifyUserInfo r3 = r9.applyUserInfo;
        if (r3 != null) goto L15;
        d.b("FTChannelNotice", "createJoinApplyMsg userInfo null, msgId:%s", new Object[]{r9.getMsgId()});
        return null;
    L15:
        if (r3.uid != com.yy.appbase.account.b.n()) goto L18;
        d.b("FTChannelNotice", "createJoinApplyMsg self, msgId:%s", new Object[]{r9.getMsgId()});
        return null;
    L18:
        ChannelNoticeMessage r0 = b(r9);
        int r4 = r9.channelType;
        if (r4 != 0) goto L21;
        r0.setChannelType(1);
    L23:
        if (((s1.k() / 1000) - r9.expireTs) <= 0) goto L25;
        r0.setStatus(3);
    L25:
        r0.setType(2);
        r0.setFromAvatar(r9.applyUserInfo.avatar);
        r0.setFromNick(r9.applyUserInfo.nick);
        r0.setFromUid(r9.applyUserInfo.uid);
        r0.setApplyId(r9.applyId);
        r0.setChannelAvatar(r9.channelAvatar);
        r0.setVersion(r9.version);
        r0.setContent(p1.v(R.string.tips_channel_apply_notice_tips, new Object[]{r9.getCname()}));
        r0.setNeedLarge(true);
        r0.setRolePerspectiveType(1);
        r0.setReason(r9.reason);
        d.b("FTChannelNotice", "createJoinApplyMsg:%s", new Object[]{r0.toString()});
        return r0;
    L21:
        r0.setChannelType(r4);
        goto L23
    }

    public static ChannelNoticeMessage g(NotifyDataDefine.JoinApprove r12) {
        if (r12 != null) goto L7;
        d.b("FTChannelNotice", "createJoinApproveMsg null", new Object[0]);
        return null;
    L7:
        if (r12.chNotify == true) goto L11;
        d.b("FTChannelNotice", "createJoinApproveMsg not ch", new Object[]{r12.getMsgId()});
        return null;
    L11:
        if (r12.applyUserInfo != null) goto L13;
    L44:
        d.b("FTChannelNotice", "createJoinApproveMsg userInfo null, msgId:%s", new Object[]{r12.getMsgId()});
        return null;
    L13:
        if (r12.approveUserInfo == null) goto L44;
        ChannelNoticeMessage r0 = b(r12);
        int r3 = r12.channelType;
        if (r3 != 0) goto L18;
        r0.setChannelType(1);
    L19:
        r0.setFromAvatar(r12.applyUserInfo.avatar);
        r0.setFromNick("");
        r0.setFromUid(r12.applyUserInfo.uid);
        r0.setNeedLarge(true);
        r0.setShowChannelHeader(false);
        r0.setChannelAvatar(r12.channelAvatar);
        r0.setVersion(r12.version);
        if (r12.accept == false) goto L22;
        int r4 = 2;
    L23:
        r0.setStatus(r4);
        boolean r5 = r12.accept;
        long r8 = r12.applyerUid;
        long r10 = com.yy.appbase.account.b.n();
        if (r5 == false) goto L33;
        if (r8 != r10) goto L29;
        r0.setShowChannelHeader(true);
        r0.setNeedJump(true);
        Spanned r6 = p1.v(R.string.tips_channel_admin_agree_notice_new, new Object[]{x.b(r12.approveUserInfo.nick, 15)});
    L35:
        r0.setRolePerspectiveType(2);
    L42:
        r0.setContent(r6);
        r0.setApplyId(r12.applyId);
        r0.setType(3);
        r0.setOperatorName(r12.approveUserInfo.nick);
        d.b("FTChannelNotice", "createJoinApproveMsg:%s", new Object[]{r0.toString()});
        return r0;
    L29:
        if (r12.approveUserInfo.uid != com.yy.appbase.account.b.n()) goto L31;
        r6 = p1.v(R.string.tips_channel_apply_self_agree_notice, new Object[]{x.b(r12.applyUserInfo.nick, 15)});
    L39:
        r0.setRolePerspectiveType(1);
        goto L42
    L31:
        r6 = p1.v(R.string.tips_channel_apply_other_agree_notice, new Object[]{x.b(r12.approveUserInfo.nick, 15), x.b(r12.applyUserInfo.nick, 15)});
    L41:
        r0.setRolePerspectiveType(3);
        goto L42
    L33:
        if (r8 != r10) goto L37;
        r0.setShowChannelHeader(true);
        r6 = p1.v(R.string.tips_channel_refuse_notice_new, new Object[]{x.b(r12.approveUserInfo.nick, 15)});
        goto L35
    L37:
        if (r12.approveUserInfo.uid != com.yy.appbase.account.b.n()) goto L40;
        r6 = p1.v(R.string.tips_channel_apply_self_refuse_notice, new Object[]{x.b(r12.applyUserInfo.nick, 15)});
        goto L39
    L40:
        r6 = p1.v(R.string.tips_channel_apply_other_refuse_notice, new Object[]{x.b(r12.approveUserInfo.nick, 15), x.b(r12.applyUserInfo.nick, 15)});
        goto L41
    L22:
        r4 = 1;
        goto L23
    L18:
        r0.setChannelType(r3);
        goto L19
    }

    @Nullable
    public static ChannelNoticeMessage h(q r3, boolean r4) {
        int r0 = r3.b;
        if (r0 != q.b.E) goto L6;
        ChannelNoticeMessage r5 = f(r3.c.H);
    L27:
        if (r4 == false) goto L33;
        if (r5 == null) goto L33;
        if (r.k("hago.game", r5.getChannelSource()) == false) goto L33;
        return null;
    L33:
        return r5;
    L6:
        if (r0 != q.b.F) goto L9;
        r5 = g(r3.c.I);
        goto L27
    L9:
        if (r0 != q.b.H) goto L12;
        r5 = i(r3.c.f928J);
        goto L27
    L12:
        if (r0 != q.b.I) goto L15;
        r5 = j(r3.c.L);
        goto L27
    L15:
        if (r0 != q.b.G) goto L18;
        r5 = a(r3.c.K);
        goto L27
    L18:
        if (r0 != q.b.N) goto L21;
        r5 = c(r3.c.Q);
        goto L27
    L21:
        if (r0 != q.b.c0) goto L24;
        r5 = d(r3.c.b0);
        goto L27
    L24:
        if (r0 != q.b.d0) goto L26;
        r5 = e(r3.c.c0);
        goto L27
    L26:
        r5 = null;
        goto L27
    }

    public static ChannelNoticeMessage i(NotifyDataDefine.SetRole r9) {
        if (r9 != null) goto L7;
        d.b("FTChannelNotice", "createSetRoleMsg null", new Object[0]);
        return null;
    L7:
        if (r9.chNotify == true) goto L10;
        d.b("FTChannelNotice", "createSetRoleMsg not ch", new Object[]{r9.getMsgId()});
        return null;
    L10:
        NotifyDataDefine.NotifyUserInfo r3 = r9.inviterUserInfo;
        if (r3 == null) goto L30;
        if (r3 == null) goto L30;
        ChannelNoticeMessage r0 = b(r9);
        int r4 = r9.channelType;
        if (r4 != 0) goto L17;
        r0.setChannelType(1);
    L18:
        r0.setNeedJump(true);
        if (((s1.k() / 1000) - r9.expireTime) <= 0) goto L21;
        r0.setStatus(3);
        r0.setNeedJump(false);
    L21:
        r0.setShowChannelHeader(true);
        r0.setChannelAvatar(r9.channelAvatar);
        r0.setVersion(r9.version);
        r0.setType(1);
        r0.setFromAvatar(r9.inviterUserInfo.avatar);
        r0.setFromNick(r9.inviterUserInfo.nick);
        r0.setFromUid(r9.inviterUserInfo.uid);
        r0.setSetId(r9.setId);
        if (r0.getChannelType() != 1) goto L26;
        r0.setNeedLarge(true);
        Spanned r10 = p1.v(R.string.tips_channel_invite_notice, new Object[]{x.b(r0.getFromNick(), 15)});
    L24:
        r0.setContent(r10);
    L28:
        r0.setRolePerspectiveType(2);
        d.b("FTChannelNotice", "createSetRoleMsg:%s", new Object[]{r0.toString()});
        return r0;
    L26:
        if (r0.getChannelType() != 2) goto L28;
        r0.setNeedLarge(false);
        r10 = p1.v(R.string.tips_room_invite_notice, new Object[]{x.b(r0.getFromNick(), 15)});
        goto L24
    L17:
        r0.setChannelType(r4);
    L30:
        d.b("FTChannelNotice", "createSetRoleMsg userInfo null, msgId:%s", new Object[]{r9.getMsgId()});
        return null;
    }

    public static ChannelNoticeMessage j(NotifyDataDefine.UserRoleChange r14) {
        Spanned r0 = null;
        if (r14 != null) goto L7;
        d.b("FTChannelNotice", "createUserRoleChangeMsg null", new Object[0]);
        return null;
    L7:
        if (r14.chNotify == true) goto L11;
        d.b("FTChannelNotice", "createUserRoleChangeMsg not ch", new Object[]{r14.getMsgId()});
        return null;
    L11:
        if (r14.changedUserInfo != null) goto L13;
    L59:
        d.b("FTChannelNotice", "createUserRoleChangeMsg userInfo null, msgId:%s", new Object[]{r14.getMsgId()});
        return null;
    L13:
        if (r14.operatorUserInfo == null) goto L59;
        if (r14.autoApprove == false) goto L19;
        d.b("FTChannelNotice", "createUserRoleChangeMsg autoApprove", new Object[0]);
        return null;
    L19:
        ChannelNoticeMessage r3 = b(r14);
        r3.setFromAvatar(r14.operatorUserInfo.avatar);
        r3.setFromNick(r14.operatorUserInfo.nick);
        r3.setFromUid(r14.operatorUserInfo.uid);
        r3.setNeedJump(true);
        r3.setShowChannelHeader(true);
        r3.setChannelAvatar(r14.channelAvatar);
        r3.setVersion(r14.version);
        int r5 = r14.channelType;
        if (r5 != 0) goto L22;
        r3.setChannelType(1);
    L23:
        int r6 = r14.roleType;
        if (r6 == 10) goto L26;
        if (r6 == 5) goto L36;
        if (r6 != 1) goto L57;
        r3.setNeedJump(false);
        r3.setFromNick("");
        long r7 = r14.operatorUserInfo.uid;
        if (r7 != r14.changedUserInfo.uid) goto L51;
        r3.setShowChannelHeader(false);
        if (r14.uid != com.yy.appbase.account.b.n()) goto L49;
        r0 = p1.v(R.string.tips_channel_self_remove_self, new Object[0]);
    L38:
        r3.setRolePerspectiveType(1);
        goto L57
    L49:
        r0 = p1.v(R.string.tips_channel_self_remove_new, new Object[]{r14.operatorUserInfo.nick});
    L30:
        r3.setRolePerspectiveType(3);
        goto L57
    L51:
        if (r7 != com.yy.appbase.account.b.n()) goto L54;
        r0 = p1.v(R.string.tips_channel_leave_notice, new Object[]{x.b(r14.operatorUserInfo.nick, 15), x.b(r14.changedUserInfo.nick, 15)});
        goto L38
    L54:
        if (r14.changedUserInfo.uid != com.yy.appbase.account.b.n()) goto L56;
        r0 = p1.v(R.string.tips_channel_leave_you_notice, new Object[0]);
    L33:
        r3.setRolePerspectiveType(2);
        goto L57
    L56:
        r0 = p1.v(R.string.tips_channel_leave_notice, new Object[]{x.b(r14.operatorUserInfo.nick, 15), x.b(r14.changedUserInfo.nick, 15)});
    L57:
        r3.setContent(r0);
        r3.setType(5);
        r3.setOperatorName(r14.operatorUserInfo.nick);
        r3.setNeedLarge(false);
        d.b("FTChannelNotice", "createUserRoleChangeMsg:%s", new Object[]{r3.toString()});
        return r3;
    L36:
        if (r14.operatorUserInfo.uid != com.yy.appbase.account.b.n()) goto L40;
        r0 = p1.v(R.string.tips_channel_cancel_admi_notice_new_self, new Object[]{x.b(r14.operatorUserInfo.nick, 15), x.b(r14.changedUserInfo.nick, 15)});
        goto L38
    L40:
        if (r14.uid != com.yy.appbase.account.b.n()) goto L42;
        r0 = p1.v(R.string.tips_channel_cancel_you_admi_notice_new, new Object[]{x.b(r14.operatorUserInfo.nick, 15)});
        goto L33
    L42:
        r0 = p1.v(R.string.tips_channel_cancel_admi_notice_new, new Object[]{x.b(r14.operatorUserInfo.nick, 15), x.b(r14.changedUserInfo.nick, 15)});
        goto L30
    L26:
        if (r14.uid != com.yy.appbase.account.b.n()) goto L28;
        r0 = p1.v(R.string.tips_channel_set_you_admi_notice_new, new Object[]{x.b(r14.operatorUserInfo.nick, 15)});
        goto L33
    L28:
        if (r14.operatorUserInfo.uid == com.yy.appbase.account.b.n()) goto L31;
        r0 = p1.v(R.string.tips_channel_set_admi_notice_new, new Object[]{x.b(r14.operatorUserInfo.nick, 15), x.b(r14.changedUserInfo.nick, 15)});
        goto L30
    L31:
        r0 = p1.v(R.string.tips_channel_self_set_admi_notice_new, new Object[]{x.b(r14.changedUserInfo.nick, 15)});
        goto L38
    L22:
        r3.setChannelType(r5);
        goto L23
    }
}
