package com.huawei.hms.common.api;

import android.content.Context;
import com.huawei.hms.api.Api;
import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes4.dex */
public class AvailabilityException extends Exception {
    private String TAG;
    private String message;

    public AvailabilityException() {
        this.TAG = "AvailabilityException";
        this.message = null;
    }

    private ConnectionResult generateConnectionResult(int r4) {
        HMSLog.i(this.TAG, "The availability check result is: " + r4);
        setMessage(r4);
        return new ConnectionResult(r4);
    }

    private void setMessage(int r2) {
        if (r2 == 21) goto L16;
        if (r2 != 0) goto L6;
        String r3 = "success";
    L17:
        this.message = r3;
        return;
    L6:
        if (r2 != 1) goto L8;
        r3 = "SERVICE_MISSING";
        goto L17
    L8:
        if (r2 != 2) goto L10;
        r3 = "SERVICE_VERSION_UPDATE_REQUIRED";
        goto L17
    L10:
        if (r2 == 3) goto L12;
        r3 = "INTERNAL_ERROR";
        goto L17
    L12:
        r3 = "SERVICE_DISABLED";
        goto L17
    L16:
        r3 = "ANDROID_VERSION_UNSUPPORT";
        goto L17
    }

    public ConnectionResult getConnectionResult(HuaweiApi<? extends Api.ApiOptions> r3) {
        if (r3 != null) goto L6;
        HMSLog.e(this.TAG, "The huaweiApi is null.");
        int r4 = 8;
    L5:
        return generateConnectionResult(r4);
    L6:
        Context r5 = r3.getContext();
        r4 = HuaweiApiAvailability.getInstance().isHuaweiMobileServicesAvailable(r5, 30000000);
        goto L5
    }

    public ConnectionResult getConnectionResult(HuaweiApiCallable r3) {
        if (r3 != null) goto L4;
    L9:
        HMSLog.e(this.TAG, "The huaweiApi is null.");
        int r4 = 8;
    L8:
        return generateConnectionResult(r4);
    L4:
        if (r3.getHuaweiApi() == null) goto L9;
        Context r5 = r3.getHuaweiApi().getContext();
        r4 = HuaweiApiAvailability.getInstance().isHuaweiMobileServicesAvailable(r5, 30000000);
        goto L8
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }
}
