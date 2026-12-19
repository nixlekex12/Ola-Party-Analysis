package com.bykv.vk.openvk.preload.falconx.statistic;

import android.os.SystemClock;
import com.bykv.vk.openvk.preload.a.a.c;

/* JADX INFO: loaded from: classes.dex */
public class InterceptorModel {

    @c(a = "ac")
    public String ac;

    @c(a = "access_key")
    public String accessKey;

    @c(a = "channel")
    public String channel;

    @c(a = "err_code")
    public String errCode;

    @c(a = "err_msg")
    public String errMsg;

    @c(a = "log_id")
    public String logId;

    @c(a = "mime_type")
    public String mimeType;

    @c(a = "offline_duration")
    public Long offlineDuration;

    @c(a = "offline_rule")
    public String offlineRule;

    @c(a = "offline_status")
    public Integer offlineStatus;

    @c(a = "online_duration")
    public Long onlineDuration;

    @c(a = "page_url")
    public String pageUrl;

    @c(a = "pkg_version")
    public Long pkgVersion;

    @c(a = "res_root_dir")
    public String resRootDir;
    public Long startTime;

    @c(a = "resource_url")
    public String url;

    public InterceptorModel() {
        this.startTime = Long.valueOf(SystemClock.uptimeMillis());
    }

    public void loadFinish(boolean r5) {
        if (r5 == false) goto L6;
        this.offlineDuration = Long.valueOf(SystemClock.uptimeMillis() - this.startTime.longValue());
        int r6 = 1;
    L4:
        this.offlineStatus = Integer.valueOf(r6);
        return;
    L6:
        r6 = 0;
        goto L4
    }

    public void setErrorCode(String r1) {
        this.errCode = r1;
    }

    public void setErrorMsg(String r1) {
        this.errMsg = r1;
    }
}
