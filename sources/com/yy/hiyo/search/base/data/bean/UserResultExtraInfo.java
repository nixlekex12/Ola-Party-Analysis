package com.yy.hiyo.search.base.data.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;

/* JADX INFO: loaded from: classes9.dex */
public class UserResultExtraInfo extends e {

    @KvoFieldAnnotation(name = "in_channel_id")
    public String inChannel;

    @KvoFieldAnnotation(name = "online_status")
    public boolean online;

    @KvoFieldAnnotation(name = "uid")
    public long uid;

    public UserResultExtraInfo() {
    }
}
