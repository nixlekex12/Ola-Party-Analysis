package com.yy.hiyo.channel.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;

/* JADX INFO: loaded from: classes6.dex */
public class ChannelTagData extends com.yy.base.event.kvo.e {

    @KvoFieldAnnotation(name = "enableSwitchMode")
    public boolean enableSwitchMode;

    @KvoFieldAnnotation(name = "tagInfo")
    public ChannelTagItem tagInfo;

    public ChannelTagData() {
        this.enableSwitchMode = true;
    }
}
