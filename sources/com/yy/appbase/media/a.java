package com.yy.appbase.media;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    @SerializedName("eventId")
    private int a;

    @SerializedName(RemoteMessageConst.DATA)
    private String b;

    public a() {
    }

    public String a() {
        return this.b;
    }

    public int b() {
        return this.a;
    }

    public void c(String r1) {
        this.b = r1;
    }

    public void d(int r1) {
        this.a = r1;
    }
}
