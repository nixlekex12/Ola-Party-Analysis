package com.yy.hiyo.channel.base.bean;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.base.ChannelDefine;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public class MsgSection {

    @SerializedName(RemoteMessageConst.Notification.COLOR)
    private String color;

    @SerializedName(RemoteMessageConst.Notification.CONTENT)
    private String content;

    @SerializedName("extention")
    private String extention;

    @SerializedName("jump")
    private String jump;

    @SerializedName("link_security_level")
    private Map<String, Integer> linkMap;

    @SerializedName("trans")
    private String trans;

    @SerializedName("type")
    private int type;

    public MsgSection() {
    }

    public String getColor() {
        return this.color;
    }

    public String getContent() {
        return this.content;
    }

    public String getExtention() {
        return this.extention;
    }

    public String getJump() {
        return this.jump;
    }

    public Map<String, Integer> getLinkMap() {
        return this.linkMap;
    }

    public String getTrans() {
        return this.trans;
    }

    public int getType() {
        return this.type;
    }

    public void setColor(String r1) {
        this.color = r1;
    }

    public void setContent(String r1) {
        this.content = r1;
    }

    public void setExtention(String r1) {
        this.extention = r1;
    }

    public void setJump(String r1) {
        this.jump = r1;
    }

    public void setLinkMap(Map<String, Integer> r1) {
        this.linkMap = r1;
    }

    public void setTrans(String r1) {
        this.trans = r1;
    }

    public void setType(int r1) {
        this.type = r1;
    }

    public String toString() {
        if (ChannelDefine.a == false) goto L7;
        return "";
    L7:
        return "{type=" + this.type + ", color='" + this.color + "', content='" + this.content + "', extention='" + this.extention + "', jump='" + this.jump + "', trans='" + this.trans + "'}";
    }
}
