package com.yy.hiyo.game.base.bean;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: loaded from: classes8.dex */
public class GameShowUrlData {

    @SerializedName(RemoteMessageConst.Notification.URL)
    public String url;

    public GameShowUrlData() {
    }

    public String getUrl() {
        return this.url;
    }
}
