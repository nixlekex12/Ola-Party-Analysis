package com.yy.hiyo.wallet.base.action;

/* JADX INFO: loaded from: classes9.dex */
public class PrivilegeAction extends ActivityAction {
    public PrivilegeAction(ActivityAction r3) {
        if (r3 == null) goto L6;
        this.id = r3.id;
        this.refreshMinutes = r3.refreshMinutes;
        this.iconUrl = r3.iconUrl;
        this.linkType = r3.linkType;
        this.activityType = r3.activityType;
        this.title = r3.title;
        this.linkUrl = r3.linkUrl;
        this.pictureType = r3.pictureType;
        this.responseAt = r3.responseAt;
        this.actExtraInfos = r3.actExtraInfos;
        this.width = r3.width;
        this.height = r3.height;
        this.hasShowRed = r3.hasShowRed;
        this.originType = r3.originType;
        this.windowScale = r3.windowScale;
        this.endTime = r3.endTime;
        this.showLogic = r3.showLogic;
        this.startTime = r3.startTime;
        this.hasRead = true;
        this.lowEndUrl = r3.lowEndUrl;
        return;
    }
}
