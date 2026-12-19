package com.yy.hiyo.component.publicscreen.msg;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;

/* JADX INFO: loaded from: classes5.dex */
public class GangupMsg extends BaseImMsg implements com.yy.hiyo.channel.cbase.publicscreen.msg.d {
    private String contentHead;
    private String contentSub;
    private String contentTitle;
    private String contentUrl;
    private String ext;
    private String keyword;
    private UserInfoKS mUserInfoKS;
    private String packageName;

    public GangupMsg() {
    }

    public String getContentHead() {
        return this.contentHead;
    }

    public String getContentSub() {
        return this.contentSub;
    }

    public String getContentTitle() {
        return this.contentTitle;
    }

    public String getContentUrl() {
        return this.contentUrl;
    }

    public String getExt() {
        return this.ext;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return com.yy.hiyo.channel.cbase.publicscreen.msg.c.a(this);
    }

    public String getPackageName() {
        return this.packageName;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public CharSequence getSessionTips() {
        return null;
    }

    public UserInfoKS getUserInfoKS() {
        return this.mUserInfoKS;
    }

    public void setContentHead(String r1) {
        this.contentHead = r1;
    }

    public void setContentSub(String r1) {
        this.contentSub = r1;
    }

    public void setContentTitle(String r1) {
        this.contentTitle = r1;
    }

    public void setContentUrl(String r1) {
        this.contentUrl = r1;
    }

    public void setExt(String r1) {
        this.ext = r1;
    }

    public void setKeyword(String r1) {
        this.keyword = r1;
    }

    public void setPackageName(String r1) {
        this.packageName = r1;
    }

    public void setUserInfoKS(UserInfoKS r1) {
        this.mUserInfoKS = r1;
    }
}
