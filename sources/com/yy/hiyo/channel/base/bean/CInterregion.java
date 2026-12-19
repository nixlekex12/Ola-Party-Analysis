package com.yy.hiyo.channel.base.bean;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public class CInterregion {
    public String countryCode;
    public String region;

    public CInterregion() {
        this.region = "";
        this.countryCode = "";
    }

    public CInterregion(String r1, String r2) {
        this.region = r1;
        this.countryCode = r2;
    }
}
