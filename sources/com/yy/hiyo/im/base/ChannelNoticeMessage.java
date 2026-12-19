package com.yy.hiyo.im.base;

import android.text.Spanned;
import com.google.gson.annotations.SerializedName;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes8.dex */
public class ChannelNoticeMessage extends BaseMessage {
    private String applyId;
    private String channelAvatar;
    private String channelId;
    private String channelName;
    private String channelOwnerAvatar;
    private long channelOwnerId;
    private String channelPwd;
    private String channelSource;
    private int channelType;
    private transient Spanned content;
    private int extCounts;
    private Object extObj;
    private String fromAvatar;
    private String fromNick;
    private long fromUid;
    private String inviteAvatar;
    private String inviteNick;
    private boolean isNeedJump;
    private boolean isNeedLarge;
    private boolean isShowChannelHeader;

    @SerializedName("ts")
    private long mTs;
    private String msgId;
    private String operatorName;
    private String reason;
    private int role;
    private int rolePerspectiveType;
    private long seqId;

    @SerializedName("session_id")
    private String sessionId;
    private String setId;
    private int status;
    private int type;
    private int version;
    private boolean whetherRequest;

    @Retention(RetentionPolicy.SOURCE)
    @interface ChannelNoticeRolePerspectiveType {
    }

    @Retention(RetentionPolicy.SOURCE)
    @interface ChannelNoticeStatus {
    }

    @Retention(RetentionPolicy.SOURCE)
    @interface ChannelNoticeType {
    }

    @Retention(RetentionPolicy.SOURCE)
    @interface ChannelType {
    }

    public ChannelNoticeMessage() {
        this.sessionId = "-5";
        this.mTs = System.currentTimeMillis();
    }

    public boolean equals(Object r2) {
        if (this != r2) goto L6;
        return true;
    L6:
        if ((r2 instanceof ChannelNoticeMessage) == true) goto L10;
        return false;
    L10:
        return this.msgId.equals(((ChannelNoticeMessage) r2).getMsgId());
    }

    public String getApplyId() {
        return this.applyId;
    }

    public String getChannelAvatar() {
        return this.channelAvatar;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public String getChannelName() {
        return this.channelName;
    }

    public String getChannelOwnerAvatar() {
        return this.channelOwnerAvatar;
    }

    public long getChannelOwnerId() {
        return this.channelOwnerId;
    }

    public String getChannelPwd() {
        return this.channelPwd;
    }

    public String getChannelSource() {
        return this.channelSource;
    }

    public int getChannelType() {
        return this.channelType;
    }

    public Spanned getContent() {
        return this.content;
    }

    public int getExtCounts() {
        return this.extCounts;
    }

    public Object getExtObj() {
        return this.extObj;
    }

    public String getFromAvatar() {
        return this.fromAvatar;
    }

    public String getFromNick() {
        return this.fromNick;
    }

    public long getFromUid() {
        return this.fromUid;
    }

    public String getInviteAvatar() {
        return this.inviteAvatar;
    }

    public String getInviteNick() {
        return this.inviteNick;
    }

    public String getMsgId() {
        return this.msgId;
    }

    public String getOperatorName() {
        return this.operatorName;
    }

    public String getReason() {
        return this.reason;
    }

    public int getRole() {
        return this.role;
    }

    public int getRolePerspectiveType() {
        return this.rolePerspectiveType;
    }

    public long getSeqId() {
        return this.seqId;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public String getSetId() {
        return this.setId;
    }

    public int getStatus() {
        return this.status;
    }

    public long getTs() {
        return this.mTs;
    }

    public int getType() {
        return this.type;
    }

    public int getVersion() {
        return this.version;
    }

    public boolean getWhetherRequest() {
        return this.whetherRequest;
    }

    public boolean isNeedJump() {
        return this.isNeedJump;
    }

    public boolean isNeedLarge() {
        return this.isNeedLarge;
    }

    public boolean isShowChannelHeader() {
        return this.isShowChannelHeader;
    }

    public void setApplyId(String r1) {
        this.applyId = r1;
    }

    public void setChannelAvatar(String r1) {
        this.channelAvatar = r1;
    }

    public void setChannelId(String r1) {
        this.channelId = r1;
    }

    public void setChannelName(String r1) {
        this.channelName = r1;
    }

    public void setChannelOwnerAvatar(String r1) {
        this.channelOwnerAvatar = r1;
    }

    public void setChannelOwnerId(long r1) {
        this.channelOwnerId = r1;
    }

    public void setChannelPwd(String r1) {
        this.channelPwd = r1;
    }

    public void setChannelSource(String r1) {
        this.channelSource = r1;
    }

    public void setChannelType(int r1) {
        this.channelType = r1;
    }

    public void setContent(Spanned r1) {
        this.content = r1;
    }

    public void setExtCounts(int r1) {
        this.extCounts = r1;
    }

    public void setExtObj(Object r1) {
        this.extObj = r1;
    }

    public void setFromAvatar(String r1) {
        this.fromAvatar = r1;
    }

    public void setFromNick(String r1) {
        this.fromNick = r1;
    }

    public void setFromUid(long r1) {
        this.fromUid = r1;
    }

    public void setInviteAvatar(String r1) {
        this.inviteAvatar = r1;
    }

    public void setInviteNick(String r1) {
        this.inviteNick = r1;
    }

    public void setMsgId(String r1) {
        this.msgId = r1;
    }

    public void setNeedJump(boolean r1) {
        this.isNeedJump = r1;
    }

    public void setNeedLarge(boolean r1) {
        this.isNeedLarge = r1;
    }

    public void setOperatorName(String r1) {
        this.operatorName = r1;
    }

    public void setReason(String r1) {
        this.reason = r1;
    }

    public void setRole(int r1) {
        this.role = r1;
    }

    public void setRolePerspectiveType(int r1) {
        this.rolePerspectiveType = r1;
    }

    public void setSeqId(long r1) {
        this.seqId = r1;
    }

    public void setSessionId(String r1) {
        this.sessionId = r1;
    }

    public void setSetId(String r1) {
        this.setId = r1;
    }

    public void setShowChannelHeader(boolean r1) {
        this.isShowChannelHeader = r1;
    }

    public void setStatus(int r1) {
        this.status = r1;
    }

    public void setTs(long r1) {
        this.mTs = r1;
    }

    public void setType(int r1) {
        this.type = r1;
    }

    public void setVersion(int r1) {
        this.version = r1;
    }

    public void setWhetherRequest(boolean r1) {
        this.whetherRequest = r1;
    }

    public String toString() {
        return "ChannelNoticeMessage{sessionId='" + this.sessionId + "', mTs=" + this.mTs + ", content=" + this.content + ", extCounts=" + this.extCounts + ", msgId='" + this.msgId + "', channelId='" + this.channelId + "', fromUid=" + this.fromUid + ", fromAvatar='" + this.fromAvatar + "', fromNick='" + this.fromNick + "', role=" + this.role + ", channelName='" + this.channelName + "', channelPwd='" + this.channelPwd + "', setId='" + this.setId + "', applyId='" + this.applyId + "', type=" + this.type + ", status=" + this.status + ", isNeedLarge=" + this.isNeedLarge + ", operatorName='" + this.operatorName + "', seqId=" + this.seqId + ", isNeedJump=" + this.isNeedJump + '}';
    }
}
