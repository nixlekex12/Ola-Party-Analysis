package com.yy.hiyo.channel.base.bean;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public class ChannelPushContent {
    private String mAvatar;
    private String mContent;
    private byte[] mPayload;
    private String mPayloadString;
    private String mTitle;

    public ChannelPushContent() {
    }

    public String getAvatar() {
        return this.mAvatar;
    }

    public String getContent() {
        return this.mContent;
    }

    public byte[] getPayload() {
        return this.mPayload;
    }

    public String getPayloadString() {
        return this.mPayloadString;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public void setAvatar(String r1) {
        this.mAvatar = r1;
    }

    public void setContent(String r1) {
        this.mContent = r1;
    }

    public void setPayload(byte[] r1) {
        this.mPayload = r1;
    }

    public void setPayloadString(String r1) {
        this.mPayloadString = r1;
    }

    public void setTitle(String r1) {
        this.mTitle = r1;
    }
}
