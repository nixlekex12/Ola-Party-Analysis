package com.yy.hiyo.channel.plugins.micup.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;

/* JADX INFO: loaded from: classes7.dex */
public class PlayerInfo extends com.yy.base.event.kvo.e {

    @KvoFieldAnnotation(name = "avatar")
    private String avatar;

    @KvoFieldAnnotation(name = "index")
    private int index;

    @KvoFieldAnnotation(name = "life")
    private int life;

    @KvoFieldAnnotation(name = "nick")
    private String nick;

    @KvoFieldAnnotation(name = "score")
    private int score;

    @KvoFieldAnnotation(name = "success")
    private int success;

    @KvoFieldAnnotation(name = "total")
    private int total;

    @KvoFieldAnnotation(name = "uid")
    private long uid;

    public PlayerInfo() {
    }

    public String getAvatar() {
        return this.avatar;
    }

    public int getIndex() {
        return this.index;
    }

    public int getLife() {
        return this.life;
    }

    public String getNick() {
        return this.nick;
    }

    public int getScore() {
        return this.score;
    }

    public int getSuccess() {
        return this.success;
    }

    public int getTotal() {
        return this.total;
    }

    public long getUid() {
        return this.uid;
    }

    public void setAvatar(String r2) {
        setValue("avatar", r2);
    }

    public void setIndex(int r2) {
        setValue("index", Integer.valueOf(r2));
    }

    public void setLife(int r2) {
        setValue("life", Integer.valueOf(r2));
    }

    public void setNick(String r2) {
        setValue("nick", r2);
    }

    public void setScore(int r2) {
        setValue("score", Integer.valueOf(r2));
    }

    public void setSuccess(int r2) {
        setValue("success", Integer.valueOf(r2));
    }

    public void setTotal(int r2) {
        setValue("total", Integer.valueOf(r2));
    }

    public void setUid(long r1) {
        setValue("uid", Long.valueOf(r1));
    }

    public String toString() {
        return "PlayerInfo{uid=" + this.uid + ", score=" + this.score + ", life=" + this.life + ", total=" + this.total + ", success=" + this.success + ", avatar='" + this.avatar + "', nick='" + this.nick + "', index=" + this.index + '}';
    }
}
