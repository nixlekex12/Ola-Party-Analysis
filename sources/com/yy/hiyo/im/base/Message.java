package com.yy.hiyo.im.base;

/* JADX INFO: loaded from: classes8.dex */
public class Message extends BaseMessage {
    private String content;
    private int contentType;
    private String extra;
    private int fakeType;
    private int fromType;
    private long id;
    private boolean isRead;
    private boolean isSendByMe;
    private long msgId;
    private String msgText;
    private int msgType;
    private String reserve1;
    private String reserve2;
    private String reserve3;
    private String reserve4;
    private long sendTime;
    private String sessionId;
    private int status;
    private long uid;

    public Message() {
    }

    public String getContent() {
        return this.content;
    }

    public int getContentType() {
        return this.contentType;
    }

    public String getExtra() {
        return this.extra;
    }

    public int getFakeType() {
        return this.fakeType;
    }

    public int getFromType() {
        return this.fromType;
    }

    public long getId() {
        return this.id;
    }

    public long getMsgId() {
        return this.msgId;
    }

    public String getMsgText() {
        return this.msgText;
    }

    public int getMsgType() {
        return this.msgType;
    }

    public String getReserve1() {
        return this.reserve1;
    }

    public String getReserve2() {
        return this.reserve2;
    }

    public String getReserve3() {
        return this.reserve3;
    }

    public String getReserve4() {
        return this.reserve4;
    }

    public long getSendTime() {
        return this.sendTime;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public int getStatus() {
        return this.status;
    }

    public long getUid() {
        return this.uid;
    }

    public boolean isRead() {
        return this.isRead;
    }

    public boolean isSendByMe() {
        return this.isSendByMe;
    }

    public void setContent(String r1) {
        this.content = r1;
    }

    public void setContentType(int r1) {
        this.contentType = r1;
    }

    public void setExtra(String r1) {
        this.extra = r1;
    }

    public void setFakeType(int r1) {
        this.fakeType = r1;
    }

    public void setFromType(int r1) {
        this.fromType = r1;
    }

    public void setId(long r1) {
        this.id = r1;
    }

    public void setMsgId(long r1) {
        this.msgId = r1;
    }

    public void setMsgText(String r1) {
        this.msgText = r1;
    }

    public void setMsgType(int r1) {
        this.msgType = r1;
    }

    public void setRead(boolean r1) {
        this.isRead = r1;
    }

    public void setReserve1(String r1) {
        this.reserve1 = r1;
    }

    public void setReserve2(String r1) {
        this.reserve2 = r1;
    }

    public void setReserve3(String r1) {
        this.reserve3 = r1;
    }

    public void setReserve4(String r1) {
        this.reserve4 = r1;
    }

    public void setSendByMe(boolean r1) {
        this.isSendByMe = r1;
    }

    public void setSendTime(long r1) {
        this.sendTime = r1;
    }

    public void setSessionId(String r1) {
        this.sessionId = r1;
    }

    public void setStatus(int r1) {
        this.status = r1;
    }

    public void setUid(long r1) {
        this.uid = r1;
    }

    public String toString() {
        return "Message{id=" + this.id + ", uid=" + this.uid + ", msgText='" + this.msgText + "', content='" + this.content + "', msgId=" + this.msgId + ", isSendByMe=" + this.isSendByMe + ", sendTime=" + this.sendTime + ", isRead=" + this.isRead + ", status=" + this.status + ", fakeType=" + this.fakeType + ", msgType=" + this.msgType + ", contentType=" + this.contentType + ", extra='" + this.extra + "', reserve1='" + this.reserve1 + "', reserve2='" + this.reserve2 + "', reserve3='" + this.reserve3 + "', reserve4='" + this.reserve4 + "', sessionId='" + this.sessionId + "', fromType=" + this.fromType + '}';
    }
}
