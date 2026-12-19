package com.yy.hiyo.game.framework.bean;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class GameMatchSourceBean {
    private String id;
    private String src;

    public GameMatchSourceBean(String r1, String r2) {
        this.src = r1;
        this.id = r2;
    }

    public String getId() {
        return this.id;
    }

    public String getSrc() {
        return this.src;
    }

    public void setId(String r1) {
        this.id = r1;
    }

    public void setSrc(String r1) {
        this.src = r1;
    }
}
