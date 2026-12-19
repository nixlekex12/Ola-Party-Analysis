package com.yy.hiyo.channel.base.bean;

import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.i3;
import com.yy.appbase.unifyconfig.config.v2;
import com.yy.appbase.unifyconfig.config.w2;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.channel.srv.mgr.NotifyGlobalLeave;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public class NotifyDataDefine {

    @DontProguardClass
    public static class AbsSignal {
        private String cId;
        private String cName;
        private SignalContext context;
        private String seqId;

        public AbsSignal() {
        }

        public String getChannelId() {
            SignalContext r0 = this.context;
            if (r0 != null) goto L5;
            return "";
        L5:
            return r0.cid;
        }

        public long getChannelOwnerId() {
            SignalContext r0 = this.context;
            if (r0 != null) goto L5;
            return 0;
        L5:
            return r0.channelOwnerId;
        }

        public String getChannelParentId() {
            SignalContext r0 = this.context;
            if (r0 != null) goto L5;
            return "";
        L5:
            return r0.pid;
        }

        public String getChannelSource() {
            SignalContext r0 = this.context;
            if (r0 != null) goto L5;
            return "";
        L5:
            return r0.channelSource;
        }

        public String getCname() {
            SignalContext r0 = this.context;
            if (r0 != null) goto L5;
            return "";
        L5:
            return r0.cname;
        }

        public String getMsgId() {
            SignalContext r0 = this.context;
            if (r0 != null) goto L5;
            return "";
        L5:
            return r0.msgId;
        }

        public String getOperNick() {
            SignalContext r0 = this.context;
            if (r0 != null) goto L5;
            return "";
        L5:
            return r0.operNick;
        }

        public String getPwd() {
            SignalContext r0 = this.context;
            if (r0 != null) goto L5;
            return "";
        L5:
            return r0.pwd;
        }

        public long getSeqId() {
            SignalContext r0 = this.context;
            if (r0 != null) goto L5;
            return 0;
        L5:
            return r0.seqId;
        }

        public long getSignalVer() {
            SignalContext r0 = this.context;
            if (r0 != null) goto L5;
            return -1;
        L5:
            return r0.ver;
        }

        public long getTime() {
            SignalContext r0 = this.context;
            if (r0 != null) goto L5;
            return -1;
        L5:
            return r0.time;
        }

        public long getUid() {
            SignalContext r0 = this.context;
            if (r0 != null) goto L5;
            return -1;
        L5:
            return r0.uid;
        }

        public void updateSignalContext(SignalContext r5) {
            this.context = r5;
            if (r5 == null) goto L5;
            this.cId = r5.cid;
            this.cName = r5.cname;
            String r6 = r5.seqId + "";
        L6:
            this.seqId = r6;
            return;
        L5:
            this.cId = "";
            this.cName = "";
            r6 = "0";
            goto L6
        }
    }

    @DontProguardClass
    public static class AcceptRole extends AbsSignal {
        public boolean accept;

        @SerializedName("ch_notify")
        public boolean chNotify;
        public String channelAvatar;
        public int channelType;

        @SerializedName("invitee_uinfo")
        public NotifyUserInfo inviteeUserInfo;

        @SerializedName("inviter_uinfo")
        public NotifyUserInfo inviterUserInfo;
        public String masterAvatar;
        public String masterNick;
        public long masterUid;
        public String nick;
        public String reason;

        @SerializedName("set_id")
        public String roleSetId;

        @SerializedName("role")
        public int roleType;
        public long uid;
        public int version;

        public AcceptRole() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "NotifyDataDefine.AcceptRole{roleSetId='" + this.roleSetId + "',accept='" + this.accept + "',roleType='" + this.roleType + "',masterUid='" + this.masterUid + "'}";
        }
    }

    @DontProguardClass
    public static class AnchorSitDown extends AbsSignal {

        @SerializedName("cid")
        public String channelId;

        @SerializedName("gid")
        public String gid;

        @SerializedName("pid")
        public String parentId;

        @SerializedName("plugin_type")
        public int pluginType;

        @SerializedName("sit_down_uid")
        public long sitDownUid;

        public AnchorSitDown() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "NotifyDataDefine.AnchorSitDown{parentId='" + this.parentId + "'channelId=" + this.channelId + "'sitDownUid=" + this.sitDownUid + "'gid=" + this.gid + "'pluginType=" + this.pluginType + "'}";
        }
    }

    @DontProguardClass
    public static final class Challenge extends AbsSignal {

        @SerializedName("fNick")
        public String fNick;

        @SerializedName("fUid")
        public long fUid;

        @SerializedName("gid")
        public String gid;

        @SerializedName("nick")
        public String nick;

        @SerializedName("type")
        public int type;

        @SerializedName("uid")
        public long uid;

        public Challenge() {
        }
    }

    @DontProguardClass
    public static class ChannelLightEffect extends AbsSignal {

        @SerializedName("channel_light_effect")
        public String lightValue;

        public ChannelLightEffect() {
        }

        public String toString() {
            return "NotifyDataDefine.ChannelLightEffect{lightValue='" + this.lightValue + '}';
        }
    }

    @DontProguardClass
    public static class ChannelNewMember extends AbsSignal {

        @SerializedName(RemoteMessageConst.Notification.CONTENT)
        public String content;

        @SerializedName("member_uid")
        public long memberID;

        @SerializedName("title")
        public String title;

        public ChannelNewMember() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "ChannelNewMember{memberID=" + this.memberID + ", title='" + this.title + "', content='" + this.content + "'}";
        }
    }

    @DontProguardClass
    public static class ChannelNewPost extends AbsSignal {

        @SerializedName("cid")
        public String channelId;

        @SerializedName("pid")
        public String postId;

        @SerializedName("post_uid")
        public long postUid;

        public ChannelNewPost() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "NotifyDataDefine.ChannelNewPost{postUid='" + this.postUid + "'postId='" + this.postId + "'channelId=" + this.channelId + '}';
        }
    }

    @DontProguardClass
    public static class ChannelRobotAtMsg extends AbsSignal {
        public ChannelRobotAtMsg() {
        }

        public String toString() {
            boolean r0 = ChannelDefine.a;
            return "";
        }
    }

    @DontProguardClass
    public static class ChannelRobotSystemMsg extends AbsSignal {
        public ChannelRobotSystemMsg() {
        }

        public String toString() {
            boolean r0 = ChannelDefine.a;
            return "";
        }
    }

    @DontProguardClass
    public static class ChannelRobotTATMsg extends AbsSignal {
        public ChannelRobotTATMsg() {
        }

        public String toString() {
            boolean r0 = ChannelDefine.a;
            return "";
        }
    }

    @DontProguardClass
    public static class ChannelRobotWelcomeMsg extends AbsSignal {
        public ChannelRobotWelcomeMsg() {
        }

        public String toString() {
            boolean r0 = ChannelDefine.a;
            return "";
        }
    }

    @DontProguardClass
    public static final class ChannelRoomPartyEntry extends AbsSignal {
        public String avatar;
        public String nick;
        public int pluginType;

        public ChannelRoomPartyEntry() {
            this.pluginType = -1;
            this.avatar = "";
            this.nick = "";
        }
    }

    @DontProguardClass
    public static class ChannelShowPermit extends AbsSignal {

        @SerializedName("channel_show_permit")
        public int channelShowPermit;

        public ChannelShowPermit() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "NotifyDataDefine.ChannelShowPermit{channelShowPermit='" + this.channelShowPermit + '}';
        }
    }

    @DontProguardClass
    public static class ClosePlugin extends AbsSignal {
        public String ctx;
        public String ext;

        @SerializedName("type")
        public int mode;

        @SerializedName("pid")
        public String pluginId;
        public long templ;
        public long ver;

        public ClosePlugin() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "NotifyDataDefine.OpenPlugin{pluginId='" + this.pluginId + "',mode='" + this.mode + "',ver='" + this.ver + "',templ='" + this.templ + "',ctx='" + this.ctx + "',ext='" + this.ext + "'}";
        }
    }

    @DontProguardClass
    public static class CreateGroup extends AbsSignal {
        public String cid;

        @SerializedName("is_private")
        public boolean isPrivateMode;
        public String name;

        public CreateGroup() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "NotifyDataDefine.CreateGroup{cid='" + this.cid + "',name='" + this.name + "',privateMode='" + this.isPrivateMode + "'}";
        }
    }

    @DontProguardClass
    public static class DisbandGroup extends AbsSignal {

        @SerializedName("ch_notify")
        public boolean chNotify;
        public String channelAvatar;
        public int channelType;
        public String cid;
        public String fromNick;

        public DisbandGroup() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "NotifyDataDefine.CreateGroup{,cid='" + this.cid + "'}";
        }
    }

    @DontProguardClass
    public static class Extention {

        @SerializedName("cid")
        public String cid;

        @SerializedName("nick")
        public String nick;

        @SerializedName("pid")
        public String pid;

        @SerializedName("uid")
        public long uid;

        @SerializedName("ver")
        public String ver;

        public Extention() {
            this.nick = "";
            this.cid = "";
            this.pid = "";
        }
    }

    @DontProguardClass
    public static final class FamilyShowNotify extends AbsSignal {
        public String cid;
        public long uid;

        public FamilyShowNotify() {
        }

        public String toString() {
            return "FamilyShowNotify{cid='" + this.cid + "', uid=" + this.uid + '}';
        }
    }

    @DontProguardClass
    public static class FreeSitDownApply extends AbsSignal {
        public String avatar;
        public String cid;
        public String nick;
        public int seat;
        public long uid;

        public FreeSitDownApply() {
        }
    }

    @Keep
    public static class GlobalLeaveNotify {
        public String pluginId;
        public int pluginMode;
        public long uid;

        public GlobalLeaveNotify() {
        }

        public static GlobalLeaveNotify from(NotifyGlobalLeave r3) {
            GlobalLeaveNotify r0 = new GlobalLeaveNotify();
            r0.uid = r3.uid.longValue();
            r0.pluginMode = r3.plugin_info.type.intValue();
            r0.pluginId = r3.plugin_info.pid;
            return r0;
        }

        public boolean isForceQuit(int r5, String r6) {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.CROSS_REGION_CONFIG);
            if ((r0 instanceof v2) == false) goto L25;
            w2 r1 = ((v2) r0).a();
            if (r1 == null) goto L25;
            if (r1.a() == null) goto L25;
            List<i3> r2 = r1.a();
            if (com.yy.base.utils.r.f(r2) == true) goto L29;
            Iterator<i3> r3 = r2.iterator();
        L12:
            if (r3.hasNext() == false) goto L32;
            i3 r4 = r3.next();
            if (r4.c() != r5) goto L12;
            if (r4.a() == false) goto L19;
            return true;
        L19:
            if (com.yy.base.utils.r.f(r4.b()) == false) goto L21;
            return false;
        L21:
            if (r4.b().contains(r6) == false) goto L31;
            return true;
        L31:
            return false;
        L32:
            return false;
        L29:
            return false;
        L25:
            return ChannelDefine.e.contains(Integer.valueOf(this.pluginMode));
        }

        @Keep
        public String toString() {
            return "GlobalLeaveNotify{uid=" + this.uid + ", pluginMode=" + this.pluginMode + ", pluginId='" + this.pluginId + "'}";
        }
    }

    @DontProguardClass
    public static class InviteApprove extends AbsSignal {

        @SerializedName("ch_notify")
        public boolean chNotify;
        public String channelAvatar;
        public int channelType;

        @SerializedName("expire_ts")
        public long expireTs;

        @SerializedName("inviter_uinfo")
        public NotifyUserInfo inviteUserInfo;

        @SerializedName("invitee_avatar")
        public String inviteeAvatar;

        @SerializedName("invitee_nick")
        public String inviteeNick;

        @SerializedName("invitee_uinfo")
        public NotifyUserInfo inviteeUserInfo;

        @SerializedName("set_id")
        public String setId;
        public int version;

        public InviteApprove() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "NotifyDataDefine.InviteApprove{setId='" + this.setId + "',expireTs='" + this.expireTs + "'}";
        }
    }

    @DontProguardClass
    public static class InviteApproveStatus extends AbsSignal {

        @SerializedName("accept")
        public boolean accept;

        @SerializedName("ch_notify")
        public boolean chNotify;
        public String channelAvatar;
        public int channelType;

        @SerializedName("expire_ts")
        public long expireTs;

        @SerializedName("invitee_uinfo")
        public NotifyUserInfo inviteeUserInfo;

        @SerializedName("inviter_uinfo")
        public NotifyUserInfo inviterUserInfo;

        @SerializedName("set_id")
        public String setId;
        public int version;

        public InviteApproveStatus() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "NotifyDataDefine.InviteApprove{setId='" + this.setId + "',expireTs='" + this.expireTs + "'}";
        }
    }

    @DontProguardClass
    public static class JoinApply extends AbsSignal {
        public String applyAvatar;

        @SerializedName("apply_id")
        public String applyId;

        @SerializedName("apply_uinfo")
        public NotifyUserInfo applyUserInfo;
        public String applyerNick;
        public long applyerUid;

        @SerializedName("ch_notify")
        public boolean chNotify;
        public String channelAvatar;
        public int channelType;

        @SerializedName("expire_ts")
        public long expireTs;
        public String reason;
        public int version;

        public JoinApply() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "NotifyDataDefine.JoinApply{applyId='" + this.applyId + "',expireTs='" + this.expireTs + "'}";
        }
    }

    @DontProguardClass
    public static class JoinApprove extends AbsSignal {
        public boolean accept;

        @SerializedName("avatar")
        public String applyAvatar;

        @SerializedName("apply_id")
        public String applyId;

        @SerializedName("apply_uinfo")
        public NotifyUserInfo applyUserInfo;

        @SerializedName("nick")
        public String applyerNick;

        @SerializedName("uid")
        public long applyerUid;

        @SerializedName("approve_uinfo")
        public NotifyUserInfo approveUserInfo;

        @SerializedName("ch_notify")
        public boolean chNotify;
        public String channelAvatar;
        public int channelType;
        public String masterAvatar;
        public String masterNick;
        public long masterUid;
        public String reason;

        @SerializedName("role")
        public int roleType;
        public int version;

        public JoinApprove() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "NotifyDataDefine.JoinApprove{applyId='" + this.applyId + "',accept='" + this.accept + "',roleType='" + this.roleType + "'}";
        }
    }

    @DontProguardClass
    public static class JoinNotify {

        @Nullable
        public List<u1> cards;
        public String icon;
        public long iconframeID;
        public boolean isBBSEnter;
        public boolean isGuest;
        public boolean isInUserLabelWhiteList;
        public boolean isNobleEnter;
        public long labelId;
        public int newUserType;
        public String nick;
        public String nobleIcon;
        public long seat;
        public int sex;
        public int source;
        public long user;
        public int userType;

        public JoinNotify() {
            this.sex = 6;
        }
    }

    @DontProguardClass
    public static final class KickOff extends AbsSignal {

        @SerializedName("nick")
        public String nick;

        @SerializedName("uid")
        public long uid;

        public KickOff() {
        }
    }

    @DontProguardClass
    public static class LeaveNotify {
        public long user;

        public LeaveNotify() {
        }
    }

    @DontProguardClass
    public static class NotifyUserInfo {
        public String avatar;
        public int inviteType;
        public String nick;
        public long uid;

        public NotifyUserInfo() {
            this.inviteType = 1;
        }
    }

    @DontProguardClass
    public static class OpenOrCloseVoiceChat extends AbsSignal {
        public boolean open;

        public OpenOrCloseVoiceChat() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "NotifyDataDefine.OpenOrCloseVoiceChat{open='" + this.open + "'}";
        }
    }

    @DontProguardClass
    public static class OpenPlugin extends AbsSignal {
        public String ctx;
        public String ext;

        @SerializedName("type")
        public int mode;

        @SerializedName("pid")
        public String pluginId;
        public long templ;
        public long ver;

        public OpenPlugin() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "NotifyDataDefine.OpenPlugin{pluginId='" + this.pluginId + "',mode='" + this.mode + "',ver='" + this.ver + "',templ='" + this.templ + "',ctx='" + this.ctx + "',ext='" + this.ext + "'}";
        }
    }

    @DontProguardClass
    public static class SeatPattern extends AbsSignal {
        public String pluginId;
        public int seatPattern;

        public SeatPattern() {
        }
    }

    @DontProguardClass
    public static final class SetAllMemeberDistrub extends AbsSignal {
        public String cid;

        @SerializedName("member_count")
        public long memberCount;

        @SerializedName("op_uid")
        public long optUid;

        public SetAllMemeberDistrub() {
        }

        public String toString() {
            return "SetAllMemeberDistrub{cid='" + this.cid + "', memberCount=" + this.memberCount + ", optUid=" + this.optUid + '}';
        }
    }

    @DontProguardClass
    public static class SetAnnouncement extends AbsSignal {

        @SerializedName("bulletin")
        public String announcement;
        public int type;

        public SetAnnouncement() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "NotifyDataDefine.SetAnnouncement{announcement='" + this.announcement + "'type='" + this.type + "'}";
        }
    }

    @DontProguardClass
    public static class SetGuestSpeakLimit extends AbsSignal {

        @SerializedName("guest_speak_limit")
        public int guestSpeakLimit;

        public SetGuestSpeakLimit() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "NotifyDataDefine.SetGuestSpeakLimit{guestSpeakLimit='" + this.guestSpeakLimit + "'}";
        }
    }

    @DontProguardClass
    public static class SetHiddenChannelNick extends AbsSignal {

        @SerializedName("hidden_channel_nick")
        public boolean hiddenChannelNick;

        public SetHiddenChannelNick() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "NotifyDataDefine.SetHiddenChannelNick{hiddenChannelNick='" + this.hiddenChannelNick + '}';
        }
    }

    @DontProguardClass
    public static class SetHiddenChannelTitle extends AbsSignal {

        @SerializedName("show_channel_title")
        public boolean showChannelTitle;

        public SetHiddenChannelTitle() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "NotifyDataDefine.SetHiddenChannelTitle{showChannelTitle='" + this.showChannelTitle + '}';
        }
    }

    @DontProguardClass
    public static class SetJoinChannelMode extends AbsSignal {

        @SerializedName("mode")
        public int mode;

        public SetJoinChannelMode() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "NotifyDataDefine.SetJoinChannelMode{mode='" + this.mode + "'}";
        }
    }

    @DontProguardClass
    public static class SetJoinMode extends AbsSignal {

        @SerializedName("mode")
        public int joinmode;
        public String password;

        @SerializedName("pwd_token")
        public String pwdToken;

        public SetJoinMode() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "NotifyDataDefine.SetJoinMode{joinmode='" + this.joinmode + "'password='" + this.password + "'pwdToken='" + this.pwdToken + "'}";
        }
    }

    @DontProguardClass
    public static class SetName extends AbsSignal {
        public String name;
        public int type;

        public SetName() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "NotifyDataDefine.SetName{name='" + this.name + "'type='" + this.type + "'}";
        }
    }

    @DontProguardClass
    public static class SetPicSendMode extends AbsSignal {

        @SerializedName("pic_send_mod")
        public int picSendMode;

        public SetPicSendMode() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "NotifyDataDefine.SetPicSendMode{picSendMode='" + this.picSendMode + '}';
        }
    }

    @DontProguardClass
    public static class SetPrivacyMode extends AbsSignal {

        @SerializedName("is_private")
        public boolean isPrivateMode;

        public SetPrivacyMode() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "NotifyDataDefine.SetPrivacyMode{privateMode='" + this.isPrivateMode + "'}";
        }
    }

    @DontProguardClass
    public static class SetRemark extends AbsSignal {
        public String remark;

        public SetRemark() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "NotifyDataDefine.SetRemark{remark='" + this.remark + "'}";
        }
    }

    @DontProguardClass
    public static class SetRole extends AbsSignal {

        @SerializedName("ch_notify")
        public boolean chNotify;
        public String channelAvatar;
        public int channelType;

        @SerializedName("expire_ts")
        public long expireTime;

        @SerializedName("inviter_uinfo")
        public NotifyUserInfo inviterUserInfo;
        public String masterAvatar;
        public String masterNick;
        public long masterUid;
        public int role;

        @SerializedName("set_id")
        public String setId;
        public long uid;
        public int version;

        public SetRole() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "SetRole{setId='" + this.setId + "', role=" + this.role + ", uid=" + this.uid + ", masterUid=" + this.masterUid + ", masterNick='" + this.masterNick + "', masterAvatar='" + this.masterAvatar + "'}";
        }
    }

    @DontProguardClass
    public static class SetSpeakMode extends AbsSignal {
        public int mode;

        public SetSpeakMode() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "NotifyDataDefine.SetSpeakMode{mode='" + this.mode + "'}";
        }
    }

    @DontProguardClass
    public static class SetTag extends AbsSignal {
        public String tag;

        public SetTag() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "NotifyDataDefine.SetTag{tag='" + this.tag + "'}";
        }
    }

    @DontProguardClass
    public static final class SetTags extends AbsSignal {

        @Nullable
        public List<String> tags;

        public SetTags() {
        }
    }

    @DontProguardClass
    public static class SetVoiceEnterMode extends AbsSignal {

        @SerializedName("voice_enter_mode")
        public int voiceEnterMode;

        public SetVoiceEnterMode() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "NotifyDataDefine.SetVoiceEnterMode{voiceEnterMode='" + this.voiceEnterMode + "'}";
        }
    }

    @DontProguardClass
    public static class SetVoiceOpenMode extends AbsSignal {

        @SerializedName("mode")
        public int mode;

        public SetVoiceOpenMode() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "NotifyDataDefine.SetVoiceOpenMode{mode='" + this.mode + "'}";
        }
    }

    @DontProguardClass
    public static class SignalContext {
        public long channelOwnerId;
        public String channelSource;
        public String cid;
        public String cname;
        public String msgId;

        @SerializedName("nick")
        public String operNick;
        public String pid;
        public String pwd;
        public long seqId;
        public long time;

        @SerializedName("uid")
        public long uid;
        public long ver;

        public SignalContext() {
        }
    }

    @DontProguardClass
    public static final class SpeakBan extends AbsSignal {

        @SerializedName("banned")
        public boolean banned;

        @SerializedName("nick")
        public String nick;

        @SerializedName("only_this")
        public boolean onlyThis;

        @SerializedName(CrashHianalyticsData.TIME)
        public long time;

        @SerializedName("uid")
        public long uid;

        public SpeakBan() {
        }
    }

    @DontProguardClass
    public static class SubFirstOnline extends AbsSignal {

        @SerializedName("cid")
        public String channelId;

        @SerializedName("online")
        public int online;

        @SerializedName("pid")
        public String parentId;

        public SubFirstOnline() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "NotifyDataDefine.SubFirstOnline{parentId='" + this.parentId + "'channelId=" + this.channelId + "'online=" + this.online + "'}";
        }
    }

    @DontProguardClass
    public static class SubSecondOnline extends AbsSignal {

        @SerializedName("cid")
        public String channelId;

        @SerializedName("online")
        public int online;

        @SerializedName("pid")
        public String parentId;

        public SubSecondOnline() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "NotifyDataDefine.SubSecondOnline{parentId='" + this.parentId + "'channelId=" + this.channelId + "'online=" + this.online + "'}";
        }
    }

    @DontProguardClass
    public static class UserRoleChange extends AbsSignal {

        @SerializedName("auto_approve")
        public boolean autoApprove;

        @SerializedName("ch_notify")
        public boolean chNotify;

        @SerializedName("changed_uinfo")
        public NotifyUserInfo changedUserInfo;
        public String channelAvatar;
        public int channelType;
        public String masterAvatar;
        public String masterNick;

        @SerializedName("oper_muid")
        public long masterUid;
        public String nick;

        @SerializedName("old_role")
        public int oldRoleType;

        @SerializedName("operator_uinfo")
        public NotifyUserInfo operatorUserInfo;

        @SerializedName("role")
        public int roleType;
        public String type;
        public long uid;
        public int version;

        public UserRoleChange() {
        }

        public String toString() {
            if (ChannelDefine.a == false) goto L7;
            return "";
        L7:
            return "NotifyDataDefine.UserRoleChange{type='" + this.type + "',uid='" + this.uid + "',roleType='" + this.roleType + "',masterUid='" + this.masterUid + "'}";
        }
    }

    public static class a {
        public long a;
        public boolean b;
        public boolean c;
        public String d;

        public a() {
        }
    }

    public static class a0 {
        public boolean a;
        public long b;
        public double c;
        public double d;

        public a0() {
        }
    }

    public static class b {
        public boolean a;

        public b() {
        }
    }

    public static class b0 {
        public ChannelPluginData a;

        public b0(ChannelPluginData r1) {
            this.a = r1;
        }
    }

    public static class c {
        public boolean a;
        public String b;

        public c() {
        }
    }

    public static class c0 {
        public int a;

        public c0() {
            this.a = 1;
        }
    }

    public static class d {
        public int a;
        public String b;

        public d() {
        }
    }

    public static class d0 {
        public long a;
        public boolean b;

        public d0() {
        }
    }

    public static class e {
        public e() {
        }
    }

    public static class e0 {
        public long a;
        public int b;
        public int c;

        public e0() {
        }
    }

    public static class f {
        public boolean a;

        public f() {
        }
    }

    public static class f0 {
        public boolean a;
        public boolean b;
        public List<t0> c;
        public String d;

        public f0() {
            this.d = "";
        }
    }

    public static class g {
        public g() {
        }
    }

    public static class h {
        public boolean a;
        public String b;

        public h() {
        }
    }

    public static class i {
        public int a;
        public long b;

        public i() {
            this.a = 1;
            this.b = 2;
        }
    }

    public static class j {
        public ThemeItemBean a;

        public j() {
        }
    }

    public static class k {
        public long a;

        public k() {
        }
    }

    public static class l {
        public long a;
        public String b;
        public String c;

        public l() {
        }
    }

    public static class m {
        public long a;

        public m() {
        }
    }

    public static class n {
        public long a;
        public int b;
        public boolean c;

        public n() {
        }
    }

    public static class o {
        public ChannelPluginData a;
        public long b;

        public o() {
        }
    }

    public static class p {
        public long a;

        public p() {
        }
    }

    public static class q {
        public int a;

        public q() {
        }
    }

    public static class r {
        public List<m1> a;

        public r(List<m1> r2) {
            this.a = new ArrayList(r2);
        }
    }

    public static class s {
        public int a;
        public long b;
        public int c;
        public int d;

        public s() {
        }
    }

    public static class t {
        public String a;
        public ThemeItemBean b;

        public t() {
        }
    }

    public static class u {
        public int a;
        public long b;
        public int c;
        public int d;

        public u() {
        }
    }

    public static class v {
        public long a;
        public int b;

        public v() {
        }
    }

    public static class w {
        public long a;
        public boolean b;
        public int c;

        public w() {
        }
    }

    public static class x {
        public String a;
        public long b;

        public x() {
        }
    }

    public static class y {
        public long a;
        public int b;

        public y() {
        }
    }

    public static class z {
        public z() {
        }
    }

    public NotifyDataDefine() {
    }
}
