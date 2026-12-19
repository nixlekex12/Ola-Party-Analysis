package com.yy.hiyo.game.base.gamemode;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: loaded from: classes8.dex */
public class GameRule {

    @SerializedName("bgUrl")
    String bgUrl;

    @SerializedName(RemoteMessageConst.Notification.CONTENT)
    String content;

    @SerializedName("title")
    String title;

    public GameRule() {
    }

    public String getBgUrl() {
        return this.bgUrl;
    }

    public String getContent() {
        return this.content;
    }

    public String getTitle() {
        return this.title;
    }

    public void setBgUrl(String r1) {
        this.bgUrl = r1;
    }

    public void setContent(String r1) {
        this.content = r1;
    }

    public void setTitle(String r1) {
        this.title = r1;
    }
}
