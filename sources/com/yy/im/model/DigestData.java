package com.yy.im.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes9.dex */
@Keep
public class DigestData {
    private String avatar;
    private String content;
    private String info;
    private String inviteAvatar;
    private String inviteFriendData;

    @SerializedName("is_batch")
    private boolean isBatch;

    @SerializedName("jump_url")
    private String jumpUrl;
    private String nick;
    private String postid;
    private int posttype;
    private String ppostid;
    private int pposttype;
    private int ptype;
    private String title;
    private long ts;
    private int type;
    private long uid;

    public DigestData() {
    }

    public String getAvatar() {
        return this.avatar;
    }

    public String getContent() {
        return this.content;
    }

    public String getInfo() {
        return this.info;
    }

    public String getInviteAvatar() {
        return this.inviteAvatar;
    }

    public String getInviteFriendData() {
        return this.inviteFriendData;
    }

    public String getJumpUrl() {
        return this.jumpUrl;
    }

    public String getNick() {
        return this.nick;
    }

    public String getPostid() {
        return this.postid;
    }

    public int getPosttype() {
        return this.posttype;
    }

    public String getPpostid() {
        return this.ppostid;
    }

    public int getPposttype() {
        return this.pposttype;
    }

    public int getPtype() {
        return this.ptype;
    }

    public String getTitle() {
        return this.title;
    }

    public long getTs() {
        return this.ts;
    }

    public int getType() {
        return this.type;
    }

    public long getUid() {
        return this.uid;
    }

    public boolean isBatch() {
        return this.isBatch;
    }

    public void setAvatar(String r1) {
        this.avatar = r1;
    }

    public void setBatch(boolean r1) {
        this.isBatch = r1;
    }

    public void setContent(String r1) {
        this.content = r1;
    }

    public void setInfo(String r1) {
        this.info = r1;
    }

    public void setInviteAvatar(String r1) {
        this.inviteAvatar = r1;
    }

    public void setInviteFriendData(String r1) {
        this.inviteFriendData = r1;
    }

    public void setJumpUrl(String r1) {
        this.jumpUrl = r1;
    }

    public void setNick(String r1) {
        this.nick = r1;
    }

    public void setPostid(String r1) {
        this.postid = r1;
    }

    public void setPosttype(int r1) {
        this.posttype = r1;
    }

    public void setPpostid(String r1) {
        this.ppostid = r1;
    }

    public void setPposttype(int r1) {
        this.pposttype = r1;
    }

    public void setPtype(int r1) {
        this.ptype = r1;
    }

    public void setTitle(String r1) {
        this.title = r1;
    }

    public void setTs(long r1) {
        this.ts = r1;
    }

    public void setType(int r1) {
        this.type = r1;
    }

    public void setUid(long r1) {
        this.uid = r1;
    }
}
