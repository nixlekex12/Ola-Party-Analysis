package com.bykv.vk.openvk.preload.falconx.statistic;

import android.os.Build;
import com.bykv.vk.openvk.preload.a.a.c;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;

/* JADX INFO: loaded from: classes.dex */
public class Common {

    @c(a = "app_version")
    public String appVersion;

    @c(a = "device_id")
    public String deviceId;

    @c(a = "device_model")
    public String deviceModel;

    @c(a = "os")
    public int os;

    @c(a = "region")
    public String region;

    @c(a = HianalyticsBaseData.SDK_VERSION)
    public String sdkVersion;

    public Common() {
        this.sdkVersion = "2.0.3-rc.9-pangle";
        this.deviceModel = Build.MODEL;
    }
}
