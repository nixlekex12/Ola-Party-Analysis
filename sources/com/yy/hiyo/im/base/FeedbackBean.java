package com.yy.hiyo.im.base;

import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
public class FeedbackBean implements Serializable {
    private String contact;
    private String content;
    private String country;
    private String logUrl;
    private String phoneType;
    private String picUrl;
    private String platform;
    private String system;
    private int type;
    private long uid;
    private String version;

    public FeedbackBean() {
    }

    public String getContact() {
        return this.contact;
    }

    public String getContent() {
        return this.content;
    }

    public String getCountry() {
        return this.country;
    }

    public String getLogUrl() {
        return this.logUrl;
    }

    public String getPhoneType() {
        return this.phoneType;
    }

    public String getPicUrl() {
        return this.picUrl;
    }

    public String getPlatform() {
        return this.platform;
    }

    public String getSystem() {
        return this.system;
    }

    public int getType() {
        return this.type;
    }

    public long getUid() {
        return this.uid;
    }

    public String getVersion() {
        return this.version;
    }

    public void setContact(String r1) {
        this.contact = r1;
    }

    public void setContent(String r1) {
        this.content = r1;
    }

    public void setCountry(String r1) {
        this.country = r1;
    }

    public void setLogUrl(String r1) {
        this.logUrl = r1;
    }

    public void setPhoneType(String r1) {
        this.phoneType = r1;
    }

    public void setPicUrl(String r1) {
        this.picUrl = r1;
    }

    public void setPlatform(String r1) {
        this.platform = r1;
    }

    public void setSystem(String r1) {
        this.system = r1;
    }

    public void setType(int r1) {
        this.type = r1;
    }

    public void setUid(long r1) {
        this.uid = r1;
    }

    public void setVersion(String r1) {
        this.version = r1;
    }
}
