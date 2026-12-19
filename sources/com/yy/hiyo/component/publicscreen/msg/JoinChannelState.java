package com.yy.hiyo.component.publicscreen.msg;

import com.yy.base.event.kvo.KvoFieldAnnotation;

/* JADX INFO: loaded from: classes5.dex */
public class JoinChannelState extends com.yy.base.event.kvo.e {
    private String cid;
    private String joinChannelFrom;

    @KvoFieldAnnotation(name = "state")
    private int state;

    public JoinChannelState() {
        this.joinChannelFrom = "0";
    }

    public String getCid() {
        return this.cid;
    }

    public String getJoinChannelFrom() {
        return this.joinChannelFrom;
    }

    public int getState() {
        return this.state;
    }

    public void setCid(String r1) {
        this.cid = r1;
    }

    public void setJoinChannelFrom(String r1) {
        this.joinChannelFrom = r1;
    }

    public void setState(int r2) {
        setValue("state", Integer.valueOf(r2));
    }
}
