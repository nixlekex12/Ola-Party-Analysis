package com.yy.hiyo.game.framework.bean;

import com.yy.base.utils.DontProguardClass;
import ikxd.apigateway.UserInfo;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class FriendBean {
    private String alias;
    private String avatar;
    private float dist;
    private String nick;
    private long onlineStatus;
    private int sex;
    private long type;
    private long uid;

    public FriendBean(UserInfo r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        this.uid = r3.uid.longValue();
        this.nick = r3.nick;
        this.avatar = r3.avatar;
        this.type = r3.type.longValue();
        this.onlineStatus = r3.online_status.longValue();
        this.dist = r3.dist.floatValue();
        this.alias = r3.alias;
        this.sex = com.yy.base.utils.r.p(r3.sex);
    }

    public String getAlias() {
        return this.alias;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public float getDist() {
        return this.dist;
    }

    public String getNick() {
        return this.nick;
    }

    public long getOnlineStatus() {
        return this.onlineStatus;
    }

    public int getSex() {
        return this.sex;
    }

    public long getType() {
        return this.type;
    }

    public long getUid() {
        return this.uid;
    }

    public void setAlias(String r1) {
        this.alias = r1;
    }

    public void setAvatar(String r1) {
        this.avatar = r1;
    }

    public void setDist(float r1) {
        this.dist = r1;
    }

    public void setNick(String r1) {
        this.nick = r1;
    }

    public void setOnlineStatus(long r1) {
        this.onlineStatus = r1;
    }

    public void setSex(int r1) {
        this.sex = r1;
    }

    public void setType(long r1) {
        this.type = r1;
    }

    public void setUid(long r1) {
        this.uid = r1;
    }
}
