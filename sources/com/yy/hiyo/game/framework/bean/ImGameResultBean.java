package com.yy.hiyo.game.framework.bean;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class ImGameResultBean {
    private String text;
    private String url;

    public ImGameResultBean() {
        this.text = "";
        this.url = "";
    }

    public String getText() {
        return this.text;
    }

    public String getUrl() {
        return this.url;
    }

    public void setText(String r1) {
        this.text = r1;
    }

    public void setUrl(String r1) {
        this.url = r1;
    }
}
