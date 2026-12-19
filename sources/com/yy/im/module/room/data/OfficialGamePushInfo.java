package com.yy.im.module.room.data;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class OfficialGamePushInfo {
    public String callback;

    @SerializedName(RemoteMessageConst.Notification.CONTENT)
    public String content;

    @SerializedName(RemoteMessageConst.Notification.URL)
    public String contentImageUrl;

    @SerializedName("gid")
    public String gid;

    @SerializedName("jump_url")
    public String jumpUrl;

    @SerializedName("title")
    public String title;

    public OfficialGamePushInfo() {
    }

    public String toString() {
        return "OfficialGamePushInfo{gid='" + this.gid + "', title='" + this.title + "', content='" + this.content + "', contentImageUrl='" + this.contentImageUrl + "', jumpUrl='" + this.jumpUrl + "', callback='" + this.callback + "'}";
    }
}
