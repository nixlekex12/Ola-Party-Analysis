package com.yy.game.main.model;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
class RedDotFlag {

    @SerializedName("flag")
    private int flag;

    @SerializedName("flagUrl")
    private String flagUrl;

    public RedDotFlag(int r1, String r2) {
        this.flag = r1;
        this.flagUrl = r2;
    }

    public int getFlag() {
        return this.flag;
    }

    public String getFlagUrl() {
        return this.flagUrl;
    }

    public void setFlag(int r1) {
        this.flag = r1;
    }

    public void setFlagUrl(String r1) {
        this.flagUrl = r1;
    }
}
