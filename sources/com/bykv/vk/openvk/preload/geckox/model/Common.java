package com.bykv.vk.openvk.preload.geckox.model;

import android.os.Build;
import com.bykv.vk.openvk.preload.a.a.c;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;

/* JADX INFO: loaded from: classes.dex */
public class Common {

    @c(a = "ac")
    public String ac;

    @c(a = "aid")
    public long aid;

    @c(a = "app_name")
    public String appName;

    @c(a = "app_version")
    public String appVersion;

    @c(a = "device_id")
    public String deviceId;

    @c(a = "device_model")
    public String deviceModel;

    @c(a = "device_platform")
    public String devicePlatform;

    @c(a = "os")
    public int os;

    @c(a = "os_version")
    public String osVersion;

    @c(a = "region")
    public String region;

    @c(a = HianalyticsBaseData.SDK_VERSION)
    public String sdkVersion;

    @c(a = "uid")
    public String uid;

    public Common(long r3, String r5, String r6, String r7, String r8) {
        StringBuilder r0 = new StringBuilder();
        r0.append(Build.VERSION.SDK_INT);
        this.osVersion = r0.toString();
        this.deviceModel = Build.MODEL;
        this.devicePlatform = "android";
        this.sdkVersion = "2.0.3-rc.9-pangle";
        this.aid = r3;
        this.appVersion = r5;
        this.deviceId = r6;
        this.appName = r7;
        this.ac = r8;
    }

    public Common(long r3, String r5, String r6, String r7, String r8, String r9, String r10) {
        StringBuilder r0 = new StringBuilder();
        r0.append(Build.VERSION.SDK_INT);
        this.osVersion = r0.toString();
        this.deviceModel = Build.MODEL;
        this.devicePlatform = "android";
        this.sdkVersion = "2.0.3-rc.9-pangle";
        this.aid = r3;
        this.appVersion = r5;
        this.deviceId = r6;
        this.appName = r7;
        this.ac = r8;
        this.uid = r9;
        this.region = r10;
    }
}
