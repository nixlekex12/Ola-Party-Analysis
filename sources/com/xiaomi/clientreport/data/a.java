package com.xiaomi.clientreport.data;

import com.xiaomi.channel.commonutils.android.f;
import com.xiaomi.push.ae;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public String clientInterfaceId;
    private String miuiVersion;
    private String os;
    private String pkgName;
    public int production;
    public int reportType;
    private String sdkVersion;

    public a() {
        this.os = ae.a();
        this.miuiVersion = f.m176a();
    }

    public String getPackageName() {
        return this.pkgName;
    }

    public void setAppPackageName(String r1) {
        this.pkgName = r1;
    }

    public void setSdkVersion(String r1) {
        this.sdkVersion = r1;
    }

    public JSONObject toJson() {
        return new JSONObject();
    }

    public String toJsonString() {
        return null;
    }
}
