package com.yy.hiyo.channel.publicscreen;

import android.os.Message;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import biz.IMSecType;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.ChannelPushContent;
import com.yy.hiyo.channel.base.bean.MsgBizExt;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.base.bean.fansgroup.FansBadgeBean;
import com.yy.hiyo.channel.base.bean.r;
import com.yy.hiyo.channel.base.bean.u1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
public class BaseImMsg extends e {
    private String avatar;
    private String channelAvatar;
    private String channelNick;
    private String channelSource;
    private int channelTitle;
    private String channelTitleBg;
    private String channelTitleName;
    private int channelType;

    @SerializedName("cid")
    private String cid;
    private transient long clientTime;
    private String cname;

    @SerializedName("cseq")
    private String cseq;
    private FansBadgeBean fansBadge;

    @SerializedName("flags")
    private long flags;

    @SerializedName(RemoteMessageConst.FROM)
    private long from;

    @SerializedName("pushContent")
    private ChannelPushContent groupPushContent;
    private boolean hasPartyLabel;
    private String highActiveTitle;

    @SerializedName("honerIds")
    @KvoFieldAnnotation(name = "honerIds")
    private List<Integer> honerIds;
    private transient long id;
    private boolean isAtMeMsg;

    @KvoFieldAnnotation(name = "isFirstCharge")
    private boolean isFirstCharge;
    private boolean isLocalMsg;
    private boolean isNewComer;
    private boolean isShowChannelNick;
    private boolean isShowChannelTitle;
    private boolean isValid;
    private String log;
    private String lowActiveTitle;
    private long mChannelOwnerId;
    private r mChannelRobotInfo;
    private WeakReference<b> mIFuncBridge;
    private t<List<Integer>> mMedalList;
    private final MsgBizExt mMsgBizExt;
    private int mRobotMsgType;
    private t<List<u1>> mUserTagInfos;
    private String midActiveTitle;

    @SerializedName(RemoteMessageConst.MSGID)
    private String msgId;

    @KvoFieldAnnotation(name = "msgState")
    private transient int msgState;
    private String nick;
    private String pid;
    private String pwd;
    protected String quoteId;

    @KvoFieldAnnotation(name = "kvo_quote_revoked")
    private boolean quoteRevoked;

    @KvoFieldAnnotation(name = "kvo_reply_count")
    private int replyCount;

    @SerializedName("role")
    @KvoFieldAnnotation(name = "role")
    private int role;

    @SerializedName("sections")
    private List<MsgSection> sections;
    private boolean sensitiveRevoked;

    @SerializedName("seqid")
    private long seqid;

    @SerializedName("ts")
    private long serverTime;
    private int sex;
    private long upgradeLabelId;
    private int version;

    public static class a implements Comparator<BaseImMsg> {
        public a() {
        }

        public int a(BaseImMsg r3, BaseImMsg r4) {
            return (int) (BaseImMsg.access$000(r3) - BaseImMsg.access$000(r4));
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(BaseImMsg r1, BaseImMsg r2) {
            return a(r1, r2);
        }
    }

    public interface b {
        void a(Message r1);

        void b(long r1, BaseImMsg r3);
    }

    public BaseImMsg() {
        this.role = 1;
        this.honerIds = new ArrayList();
        this.mUserTagInfos = new com.yy.appbase.safelivedata.a();
        this.mMedalList = new t();
        this.sections = new ArrayList();
        this.channelType = 1;
        this.isAtMeMsg = false;
        this.mRobotMsgType = 0;
        this.mMsgBizExt = new MsgBizExt();
        this.channelSource = "";
        this.channelNick = "";
        this.channelTitle = 0;
        this.highActiveTitle = "";
        this.midActiveTitle = "";
        this.lowActiveTitle = "";
        this.isShowChannelNick = true;
        this.isShowChannelTitle = true;
        this.channelTitleName = "";
        this.channelTitleBg = "";
        this.log = null;
        this.isLocalMsg = false;
        this.isFirstCharge = false;
        this.quoteId = "";
        this.msgState = 0;
        this.clientTime = -1;
        this.id = -1;
        this.isValid = true;
    }

    public BaseImMsg(BaseImMsg r5) {
        this.role = 1;
        this.honerIds = new ArrayList();
        this.mUserTagInfos = new com.yy.appbase.safelivedata.a();
        this.mMedalList = new t();
        this.sections = new ArrayList();
        this.channelType = 1;
        this.isAtMeMsg = false;
        this.mRobotMsgType = 0;
        this.mMsgBizExt = new MsgBizExt();
        this.channelSource = "";
        this.channelNick = "";
        this.channelTitle = 0;
        this.highActiveTitle = "";
        this.midActiveTitle = "";
        this.lowActiveTitle = "";
        this.isShowChannelNick = true;
        this.isShowChannelTitle = true;
        this.channelTitleName = "";
        this.channelTitleBg = "";
        this.log = null;
        this.isLocalMsg = false;
        this.isFirstCharge = false;
        this.quoteId = "";
        this.msgState = 0;
        this.clientTime = -1;
        this.id = -1;
        this.isValid = true;
        this.from = r5.from;
        this.role = r5.role;
        this.serverTime = r5.serverTime;
        this.msgId = r5.msgId;
        this.flags = r5.flags;
        this.cid = r5.cid;
        this.cseq = r5.cseq;
        this.sections = r5.sections;
        this.msgState = r5.msgState;
        this.groupPushContent = r5.groupPushContent;
        this.nick = r5.nick;
        this.avatar = r5.avatar;
        this.pid = r5.pid;
        this.cname = r5.cname;
        this.sex = r5.sex;
        this.pwd = r5.pwd;
        this.seqid = r5.seqid;
        this.honerIds = r5.honerIds;
        this.mUserTagInfos = r5.mUserTagInfos;
        this.mMedalList = r5.mMedalList;
        this.fansBadge = r5.fansBadge;
        this.mChannelOwnerId = r5.getChannelOwnerId();
        this.channelType = r5.channelType;
        this.channelAvatar = r5.channelAvatar;
        this.isAtMeMsg = r5.isAtMeMsg;
        this.mRobotMsgType = r5.mRobotMsgType;
        this.mChannelRobotInfo = r5.mChannelRobotInfo;
        this.channelSource = r5.channelSource;
        this.channelNick = r5.channelNick;
        this.channelTitle = r5.channelTitle;
        this.isShowChannelNick = r5.isShowChannelNick;
        this.isNewComer = r5.isNewComer;
        this.isShowChannelTitle = r5.isShowChannelTitle;
        this.highActiveTitle = r5.highActiveTitle;
        this.lowActiveTitle = r5.lowActiveTitle;
        this.midActiveTitle = r5.midActiveTitle;
        this.channelTitleName = r5.channelTitleName;
        this.channelTitleBg = r5.channelTitleBg;
        this.isLocalMsg = r5.isLocalMsg;
        this.isFirstCharge = r5.isFirstCharge;
        this.hasPartyLabel = r5.hasPartyLabel;
        this.upgradeLabelId = r5.upgradeLabelId;
        this.replyCount = r5.replyCount;
        this.quoteRevoked = r5.quoteRevoked;
    }

    static /* synthetic */ long access$000(BaseImMsg r2) {
        return r2.serverTime;
    }

    public String getAvatarUrl() {
        return this.avatar;
    }

    public String getChannelAvatar() {
        return this.channelAvatar;
    }

    public String getChannelName() {
        return this.cname;
    }

    public String getChannelNick() {
        return this.channelNick;
    }

    public long getChannelOwnerId() {
        return this.mChannelOwnerId;
    }

    public r getChannelRobotInfo() {
        return this.mChannelRobotInfo;
    }

    public String getChannelSource() {
        return this.channelSource;
    }

    public int getChannelTitle() {
        return this.channelTitle;
    }

    public String getChannelTitleBg() {
        return this.channelTitleBg;
    }

    public String getChannelTitleName() {
        return this.channelTitleName;
    }

    public int getChannelType() {
        return this.channelType;
    }

    public String getCid() {
        return this.cid;
    }

    public String getCseq() {
        return this.cseq;
    }

    public long getDBId() {
        return this.id;
    }

    public FansBadgeBean getFansBadge() {
        return this.fansBadge;
    }

    public long getFlags() {
        return this.flags;
    }

    public long getFrom() {
        return this.from;
    }

    public ChannelPushContent getGroupPushContent() {
        return this.groupPushContent;
    }

    public String getHighActiveTitle() {
        return this.highActiveTitle;
    }

    public List<Integer> getHonerIds() {
        return this.honerIds;
    }

    public b getIFuncBridge() {
        WeakReference<b> r0 = this.mIFuncBridge;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
    }

    public String getLowActiveTitle() {
        return this.lowActiveTitle;
    }

    public t<List<Integer>> getMedalList() {
        return this.mMedalList;
    }

    public String getMidActiveTitle() {
        return this.midActiveTitle;
    }

    public MsgBizExt getMsgBizExt() {
        return this.mMsgBizExt;
    }

    public String getMsgId() {
        return this.msgId;
    }

    public int getMsgState() {
        return this.msgState;
    }

    public int getMsgType() {
        if (com.yy.base.utils.r.f(this.sections) == true) goto L9;
        if (this.sections.get(0) == null) goto L9;
        return this.sections.get(0).getType();
    L9:
        return IMSecType.IM_SEC_TYPE_NONE.getValue();
    }

    public String getNick() {
        String r0 = this.nick;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    public String getPid() {
        return this.pid;
    }

    public String getPwd() {
        return this.pwd;
    }

    public String getQuoteId() {
        return this.quoteId;
    }

    public int getReplyCount() {
        return this.replyCount;
    }

    public int getRobotMsgType() {
        return this.mRobotMsgType;
    }

    public int getRole() {
        return this.role;
    }

    public List<MsgSection> getSections() {
        return this.sections;
    }

    public long getSendTime() {
        return this.clientTime;
    }

    public long getSeqid() {
        return this.seqid;
    }

    public CharSequence getSessionTips() {
        if (isRevokeMsg() == true) goto L5;
        return null;
    L5:
        if (com.yy.appbase.account.b.n() != getFrom()) goto L9;
        return x0.k(R.string.im_revoked_msg_by_me);
    L9:
        return p1.o(x0.k(R.string.im_revoked_msg_by_other), new Object[]{getNick()});
    }

    public int getSex() {
        return this.sex;
    }

    public long getTs() {
        return this.serverTime;
    }

    public long getUpgradeLabelId() {
        return this.upgradeLabelId;
    }

    public LiveData<List<u1>> getUserTagInfos() {
        return this.mUserTagInfos;
    }

    public int getVersion() {
        return this.version;
    }

    public boolean hasPartyLabel() {
        return this.hasPartyLabel;
    }

    public boolean isAtMeMsg() {
        return this.isAtMeMsg;
    }

    public boolean isDisposable(boolean r1) {
        return false;
    }

    public boolean isFirstCharge() {
        if (g.e() == false) goto L11;
        if (this.isFirstCharge == true) goto L7;
        return false;
    L7:
        if (d1.g("debug_first_charge_tag", false) == true) goto L13;
        return true;
    L13:
        return false;
    L11:
        return this.isFirstCharge;
    }

    public boolean isLocalMsg() {
        return this.isLocalMsg;
    }

    public boolean isNewComer() {
        return this.isNewComer;
    }

    public boolean isOfficial() {
        long r0 = this.from;
        if (r0 != 10) goto L5;
    L8:
        return true;
    L5:
        if (r0 == 14) goto L8;
        return false;
    }

    public boolean isQuoteRevoked() {
        return this.quoteRevoked;
    }

    public boolean isReplyMsg() {
        if (getMsgType() != IMSecType.IST_CHANNEL_IM_REPLY.getValue()) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isRevokeMsg() {
        if (getMsgType() != IMSecType.IST_REVOKE_MSG.getValue()) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isSensitiveRevoked() {
        return this.sensitiveRevoked;
    }

    public boolean isShowChannelNick() {
        return this.isShowChannelNick;
    }

    public boolean isShowChannelTitle() {
        return this.isShowChannelTitle;
    }

    public boolean isValid() {
        return this.isValid;
    }

    public void onUpdate(BaseImMsg r3) {
        String r0 = this.cseq;
        if (r0 != null) goto L5;
    L6:
        setCseq(r3.cseq);
    L8:
        if (p1.G(r3.getMsgId()) == true) goto L10;
        return;
    L10:
        if (r3.getMsgId().equals(this.msgId) == true) goto L14;
        setMsgId(r3.getMsgId());
        return;
    L14:
        return;
    L5:
        if (r0.equals(r3.getCseq()) == true) goto L8;
        goto L6
    }

    public void setAtMeMsg(boolean r1) {
        this.isAtMeMsg = r1;
    }

    public void setAvatarUrl(String r1) {
        this.avatar = r1;
    }

    public void setChannelAvatar(String r1) {
        this.channelAvatar = r1;
    }

    public void setChannelName(String r1) {
        this.cname = r1;
    }

    public void setChannelNick(String r1) {
        this.channelNick = r1;
    }

    public void setChannelOwnerId(long r1) {
        this.mChannelOwnerId = r1;
    }

    public void setChannelRobotInfo(r r1) {
        this.mChannelRobotInfo = r1;
    }

    public void setChannelSource(String r1) {
        this.channelSource = r1;
    }

    public void setChannelTitle(int r1) {
        this.channelTitle = r1;
    }

    public void setChannelTitleBg(String r1) {
        this.channelTitleBg = r1;
    }

    public void setChannelTitleName(String r1) {
        this.channelTitleName = r1;
    }

    public void setChannelType(int r1) {
        this.channelType = r1;
    }

    public void setCid(String r1) {
        this.cid = r1;
    }

    public void setCseq(String r1) {
        this.cseq = r1;
    }

    public void setFansBadge(FansBadgeBean r1) {
        this.fansBadge = r1;
    }

    public void setFirstCharge(boolean r2) {
        setValue("isFirstCharge", Boolean.valueOf(r2));
    }

    public void setFlags(long r1) {
        this.flags = r1;
    }

    public void setFrom(long r1) {
        this.from = r1;
    }

    public void setGroupPushContent(ChannelPushContent r1) {
        this.groupPushContent = r1;
    }

    public void setHasPartyLabel(boolean r1) {
        this.hasPartyLabel = r1;
    }

    public void setHighActiveTitle(String r1) {
        this.highActiveTitle = r1;
    }

    public void setHonerIds(List<Integer> r2) {
        setValue("honerIds", r2);
    }

    public void setIFuncBridge(b r2) {
        if (r2 == null) goto L4;
        this.mIFuncBridge = new WeakReference(r2);
        return;
    L4:
        this.mIFuncBridge = null;
    }

    public void setId(long r1) {
        this.id = r1;
    }

    public void setIsNewComer(boolean r1) {
        this.isNewComer = r1;
    }

    public void setLocalMsg(boolean r1) {
        this.isLocalMsg = r1;
    }

    public void setLowActiveTitle(String r1) {
        this.lowActiveTitle = r1;
    }

    public void setMidActiveTitle(String r1) {
        this.midActiveTitle = r1;
    }

    public void setMsgId(String r1) {
        this.msgId = r1;
    }

    public void setMsgState(int r2) {
        setValue("msgState", Integer.valueOf(r2));
    }

    public void setMsgStateUnbind(int r1) {
        this.msgState = r1;
    }

    public void setNick(String r1) {
        this.nick = r1;
    }

    public void setPid(String r1) {
        this.pid = r1;
    }

    public void setPwd(String r1) {
        this.pwd = r1;
    }

    public void setQuoteId(String r1) {
        this.quoteId = r1;
    }

    public void setQuoteRevoked(boolean r2) {
        setValue("kvo_quote_revoked", Boolean.valueOf(r2));
    }

    public void setReplyCount(int r2) {
        setValue("kvo_reply_count", Integer.valueOf(r2));
    }

    public void setRobotMsgType(int r1) {
        this.mRobotMsgType = r1;
    }

    public void setRole(int r2) {
        setValue("role", Integer.valueOf(r2));
    }

    public void setRoleUnbind(int r1) {
        this.role = r1;
    }

    public void setSections(List<MsgSection> r2) {
        this.sections.clear();
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.isEmpty() == true) goto L9;
        this.sections.addAll(r2);
        return;
    }

    public void setSendTime(long r1) {
        this.clientTime = r1;
    }

    public void setSensitiveRevoked(boolean r1) {
        this.sensitiveRevoked = r1;
    }

    public void setSeqid(long r1) {
        this.seqid = r1;
    }

    public void setSex(int r1) {
        this.sex = r1;
    }

    public void setShowChannelNick(boolean r1) {
        this.isShowChannelNick = r1;
    }

    public void setShowChannelTitle(boolean r1) {
        this.isShowChannelTitle = r1;
    }

    public void setTs(long r1) {
        this.serverTime = r1;
    }

    public void setUpgradeLabelId(long r1) {
        this.upgradeLabelId = r1;
    }

    public void setValid(boolean r1) {
        this.isValid = r1;
    }

    public void setVersion(int r1) {
        this.version = r1;
    }

    public String toString() {
        if (ChannelDefine.a == false) goto L7;
        return "msgId:" + this.msgId + ", msgType:" + getMsgType();
    L7:
        if (p1.G(this.log) == true) goto L9;
        StringBuilder r0 = new StringBuilder();
        r0.append("BaseImMsg{from='");
        r0.append(this.from);
        r0.append('\'');
        r0.append("role='");
        r0.append(this.role);
        r0.append('\'');
        r0.append("ts='");
        r0.append(this.serverTime);
        r0.append('\'');
        r0.append("msgId='");
        r0.append(this.msgId);
        r0.append('\'');
        r0.append("flags='");
        r0.append(this.flags);
        r0.append('\'');
        r0.append("cid='");
        r0.append(this.cid);
        r0.append('\'');
        r0.append("cseq='");
        r0.append(this.cseq);
        r0.append('\'');
        r0.append("isAtMeMsg='");
        r0.append(this.isAtMeMsg);
        r0.append('\'');
        r0.append("sections='");
        List<MsgSection> r2 = this.sections;
        String r3 = "";
        if (r2 == null) goto L13;
        String r4 = r2.toString();
    L14:
        r0.append(r4);
        r0.append('\'');
        r0.append("isRobotMsg=");
        r0.append(this.mRobotMsgType);
        r0.append('\'');
        r0.append("robotInfo=");
        r r5 = this.mChannelRobotInfo;
        if (r5 == null) goto L17;
        r3 = r5.toString();
    L17:
        r0.append(r3);
        r0.append('\'');
        r0.append("isShowChannelNick=");
        r0.append(this.isShowChannelNick);
        r0.append('\'');
        r0.append("isShowChannelTitle=");
        r0.append(this.isShowChannelTitle);
        r0.append('\'');
        r0.append('}');
        String r1 = r0.toString();
        this.log = r1;
        return r1;
    L13:
        r4 = "";
        goto L14
    L9:
        return this.log;
    }

    public void updateUserCards(List<u1> r2) {
        this.mUserTagInfos.n(r2);
    }
}
