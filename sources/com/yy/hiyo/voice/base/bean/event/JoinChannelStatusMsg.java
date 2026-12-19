package com.yy.hiyo.voice.base.bean.event;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class JoinChannelStatusMsg {

    @SerializedName("channel_id")
    private String mChannelId;
    private long uid;

    public JoinChannelStatusMsg() {
    }

    public String getChannelId() {
        return this.mChannelId;
    }

    public long getUid() {
        return this.uid;
    }

    public void setChannelId(String r1) {
        this.mChannelId = r1;
    }

    public void setUid(long r1) {
        this.uid = r1;
    }
}
