package com.yy.hiyo.game.framework.bean;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class GameResultExtBean {
    private int matchMode;
    private String reason;

    public GameResultExtBean() {
    }

    public int getMatchMode() {
        return this.matchMode;
    }

    public String getReason() {
        return this.reason;
    }

    public void setMatchMode(int r1) {
        this.matchMode = r1;
    }

    public void setReason(String r1) {
        this.reason = r1;
    }

    public String toString() {
        return "GameResultExtBean{reason='" + this.reason + "'}";
    }
}
