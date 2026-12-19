package com.zing.zalo.zalosdk.oauth;

import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class FeedData {
    private String a;
    private String b;
    private String c;
    private Map<String, String> d;
    private String e;
    private String f;
    private String[] g;
    private String h;

    public FeedData() {
        this.a = "";
        this.b = "";
        this.e = "";
        this.f = "";
        this.h = "";
    }

    public String getAppName() {
        return this.b;
    }

    public String getLink() {
        return this.c;
    }

    public String getLinkDesc() {
        return this.f;
    }

    public String getLinkSource() {
        return this.h;
    }

    public String[] getLinkThumb() {
        return this.g;
    }

    public String getLinkTitle() {
        return this.e;
    }

    public String getMsg() {
        return this.a;
    }

    public Map<String, String> getParams() {
        return this.d;
    }

    public void setAppName(String r1) {
        this.b = r1;
    }

    public void setLink(String r1) {
        this.c = r1;
    }

    public void setLinkDesc(String r1) {
        this.f = r1;
    }

    public void setLinkSource(String r1) {
        this.h = r1;
    }

    public void setLinkThumb(String[] r1) {
        this.g = r1;
    }

    public void setLinkTitle(String r1) {
        this.e = r1;
    }

    public void setMsg(String r1) {
        this.a = r1;
    }

    public void setParams(Map<String, String> r1) {
        this.d = r1;
    }
}
