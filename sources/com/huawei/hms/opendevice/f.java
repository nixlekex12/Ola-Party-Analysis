package com.huawei.hms.opendevice;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Util;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class f implements Runnable {
    public Context a;

    public f(Context r1) {
        this.a = r1;
    }

    @Override // java.lang.Runnable
    public void run() {
        int r2 = ErrorEnum.SUCCESS.getInternalCode();     // Catch: Exception -> L43
        ApiException r3 = null;
        String r4 = HmsInstanceId.getInstance(this.a).getToken(Util.getAppId(this.a), null);     // Catch: ApiException -> L12 Exception -> L43
        HMSLog.i("AutoInit", "Push init succeed");     // Catch: ApiException -> L10 Exception -> L43
        if (TextUtils.isEmpty(r4) == false) goto L46;
        return;
    L46:
        Bundle r5 = this.a.getPackageManager().getApplicationInfo(this.a.getPackageName(), TJ.FLAG_FORCESSE3).metaData;     // Catch: PackageManager.NameNotFoundException -> L41 Exception -> L43
        if (r5 != null) goto L22;
    L39:
        HMSLog.i("AutoInit", "push kit sdk not exists");     // Catch: PackageManager.NameNotFoundException -> L41 Exception -> L43
        return;
    L22:
        if (r5.getString("com.huawei.hms.client.service.name:push") == null) goto L39;
        Intent r6 = new Intent("com.huawei.push.action.MESSAGING_EVENT");     // Catch: PackageManager.NameNotFoundException -> L41 Exception -> L43
        r6.setPackage(this.a.getPackageName());     // Catch: PackageManager.NameNotFoundException -> L41 Exception -> L43
        Bundle r7 = new Bundle();     // Catch: PackageManager.NameNotFoundException -> L41 Exception -> L43
        r7.putString(RemoteMessageConst.MSGTYPE, "new_token");     // Catch: PackageManager.NameNotFoundException -> L41 Exception -> L43
        r7.putString(RemoteMessageConst.DEVICE_TOKEN, r4);     // Catch: PackageManager.NameNotFoundException -> L41 Exception -> L43
        r7.putInt("error", r2);     // Catch: PackageManager.NameNotFoundException -> L41 Exception -> L43
        if (r3 == null) goto L36;
        r7.putSerializable("exception_key", r3);     // Catch: PackageManager.NameNotFoundException -> L41 Exception -> L43
    L36:
        if (new h().a(this.a, r7, r6) == false) goto L38;
        return;
    L38:
        HMSLog.e("AutoInit", "start service failed");     // Catch: PackageManager.NameNotFoundException -> L41 Exception -> L43
        return;
    L41:
        HMSLog.i("AutoInit", "push kit sdk not exists");     // Catch: Exception -> L43
        return;
    L10:
        e = e;
    L14:
        r3 = e;
        r2 = r3.getStatusCode();     // Catch: Exception -> L43
        HMSLog.e("AutoInit", "new Push init failed");     // Catch: Exception -> L43
    L12:
        e = e;
        r4 = null;
    L43:
        e = move-exception;
        HMSLog.e("AutoInit", "Push init failed", e);
    }
}
