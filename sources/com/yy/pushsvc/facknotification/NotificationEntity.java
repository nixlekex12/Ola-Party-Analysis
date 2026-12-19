package com.yy.pushsvc.facknotification;

import java.io.Serializable;

/* JADX INFO: loaded from: classes10.dex */
public class NotificationEntity implements Serializable {
    public String channelType;
    public String desc;
    public boolean hasLarge;
    public int largePushModel;
    public long msgId;
    public int notificationId;
    public String payload;
    public String pushId;
    public int pushModel;
    public int pushType;
    public String title;

    public NotificationEntity(int r1, String r2, int r3, int r4, boolean r5, long r6, int r8, String r9, String r10, String r11, String r12) {
        this.pushModel = r1;
        this.payload = r2;
        this.largePushModel = r3;
        this.notificationId = r4;
        this.hasLarge = r5;
        this.msgId = r6;
        this.pushType = r8;
        this.channelType = r9;
        this.title = r10;
        this.desc = r11;
        this.pushId = r12;
    }

    public String toString() {
        return "NotificationEntity{pushModel='" + this.pushModel + "', payload='" + this.payload + "', largePushModel='" + this.largePushModel + "', notificationId=" + this.notificationId + ", hasLarge=" + this.hasLarge + ", msgId=" + this.msgId + ", pushType=" + this.pushType + ", channelType='" + this.channelType + "', title='" + this.title + "', desc='" + this.desc + "', pushId='" + this.pushId + "'}";
    }
}
