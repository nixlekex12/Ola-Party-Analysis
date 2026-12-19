package com.yy.appbase.data;

import com.yy.base.utils.DontProguardClass;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
@Entity
public class PushDBBean implements b {
    String channelType;

    @Id
    long id;
    String payload;
    String pushContent;

    @Index
    long pushId;
    String pushTitle;
    long receivedTime;

    public PushDBBean() {
    }

    public PushDBBean(long r1, String r3, String r4, String r5, long r6, String r8) {
        this.pushId = r1;
        this.pushTitle = r3;
        this.pushContent = r4;
        this.channelType = r8;
        this.payload = r5;
        this.receivedTime = r6;
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ boolean canDelete() {
        return a.a(this);
    }

    public String getChannelType() {
        return this.channelType;
    }

    @Override // com.yy.appbase.data.b
    public long getId() {
        return this.id;
    }

    @Override // com.yy.appbase.data.b
    public Object getIndex() {
        return Long.valueOf(this.pushId);
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ long getLongIndex() {
        return a.b(this);
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ int getMaxStoreNum() {
        return a.c(this);
    }

    public String getPayload() {
        return this.payload;
    }

    public String getPushContent() {
        return this.pushContent;
    }

    public long getPushId() {
        return this.pushId;
    }

    public String getPushTitle() {
        return this.pushTitle;
    }

    public long getReceivedTime() {
        return this.receivedTime;
    }

    public void setChannelType(String r1) {
        this.channelType = r1;
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }

    public void setPayload(String r1) {
        this.payload = r1;
    }

    public void setPushContent(String r1) {
        this.pushContent = r1;
    }

    public void setPushId(long r1) {
        this.pushId = r1;
    }

    public void setPushTitle(String r1) {
        this.pushTitle = r1;
    }

    public void setReceivedTime(long r1) {
        this.receivedTime = r1;
    }

    public String toString() {
        return "PushDBBean{id=" + this.id + ", pushId=" + this.pushId + ", pushTitle='" + this.pushTitle + "', pushContent='" + this.pushContent + "', channelType='" + this.channelType + "', payload='" + this.payload + "', receivedTime=" + this.receivedTime + '}';
    }
}
