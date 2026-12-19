package com.yy.framework.core;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class ReportAppealBean {
    public String describe;

    @SerializedName("room_id")
    public String mRoomId;
    public String phone;
    public String picture;
    public String serial;
    public String token;
    public int type;
    public boolean vip;

    public ReportAppealBean() {
    }

    public ReportAppealBean(int r1, String r2, String r3) {
        this.type = r1;
        this.serial = r3;
        this.describe = r2;
    }

    public ReportAppealBean(String r1, String r2, String r3, int r4, String r5) {
        this.phone = r1;
        this.describe = r2;
        this.picture = r3;
        this.type = r4;
        this.mRoomId = r5;
    }

    public String getToken() {
        return this.token;
    }

    public void setToken(String r1) {
        this.token = r1;
    }
}
