package com.huawei.hms.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.huawei.hms.activity.internal.BusResponseCallback;
import com.huawei.hms.activity.internal.ForegroundBusResponseMgr;
import com.huawei.hms.activity.internal.ForegroundInnerHeader;
import com.huawei.hms.common.internal.RequestHeader;
import com.huawei.hms.common.internal.TransactionIdCreater;
import com.huawei.hms.support.api.entity.core.CoreNaming;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.utils.Util;

/* JADX INFO: loaded from: classes4.dex */
public class ForegroundIntentBuilder {
    private Activity activity;
    private String foregroundBody;
    private RequestHeader foregroundHeader;
    private ForegroundInnerHeader innerHeader;
    private String innerPkgName;
    private Context mHostContext;

    public ForegroundIntentBuilder(Activity r2) throws IllegalArgumentException {
        if (r2 == null) goto L7;
        this.activity = r2;
        RequestHeader r3 = new RequestHeader();
        this.foregroundHeader = r3;
        r3.setSdkVersion(60500300);
        this.foregroundBody = "";
        ForegroundInnerHeader r4 = new ForegroundInnerHeader();
        this.innerHeader = r4;
        r4.setApkVersion(30000000);
        return;
    L7:
        throw new IllegalArgumentException("listener must not be null.");
    }

    public static void registerResponseCallback(String r1, BusResponseCallback r2) {
        ForegroundBusResponseMgr.getInstance().registerObserver(r1, r2);
    }

    public static void unregisterResponseCallback(String r1) {
        ForegroundBusResponseMgr.getInstance().unRegisterObserver(r1);
    }

    public Intent build() {
        Intent r0 = BridgeActivity.getIntentStartBridgeActivity(this.activity, ForegroundBusDelegate.class.getName());
        Context r1 = this.mHostContext;
        if (r1 == null) goto L5;
        String r2 = r1.getPackageName();
        Context r3 = this.mHostContext;
    L6:
        String r4 = Util.getAppId(r3);
        if (this.foregroundHeader.getAppID() != null) goto L9;
        RequestHeader r5 = this.foregroundHeader;
        StringBuilder r6 = new StringBuilder();
        r6.append(r4);
        r6.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
    L10:
        r5.setAppID(r6.toString());
        if (TextUtils.isEmpty(this.foregroundHeader.getTransactionId()) == false) goto L13;
        RequestHeader r7 = this.foregroundHeader;
        r7.setTransactionId(TransactionIdCreater.getId(r7.getAppID(), CoreNaming.HUBREQUEST));
    L13:
        this.foregroundHeader.setPkgName(r2);
        r0.putExtra(ForegroundBusDelegate.HMS_FOREGROUND_REQ_HEADER, this.foregroundHeader.toJson());
        r0.putExtra(ForegroundBusDelegate.HMS_FOREGROUND_REQ_BODY, this.foregroundBody);
        r0.putExtra(ForegroundBusDelegate.HMS_FOREGROUND_REQ_INNER, this.innerHeader.toJson());
        if (TextUtils.isEmpty(this.innerPkgName) == true) goto L16;
        r0.putExtra(ForegroundBusDelegate.INNER_PKG_NAME, this.innerPkgName);
    L16:
        return r0;
    L9:
        r5 = this.foregroundHeader;
        r6 = new StringBuilder();
        r6.append(r4);
        r6.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        r6.append(this.foregroundHeader.getAppID());
        goto L10
    L5:
        r2 = this.activity.getPackageName();
        r3 = this.activity;
        goto L6
    }

    public ForegroundIntentBuilder setAction(String r2) {
        this.foregroundHeader.setApiName(r2);
        return this;
    }

    public ForegroundIntentBuilder setApiLevel(int r2) {
        this.foregroundHeader.setApiLevel(r2);
        return this;
    }

    public ForegroundIntentBuilder setApplicationContext(Context r1) {
        this.mHostContext = r1;
        return this;
    }

    public ForegroundIntentBuilder setInnerHms() {
        this.innerPkgName = this.activity.getPackageName();
        return this;
    }

    public ForegroundIntentBuilder setKitSdkVersion(int r2) {
        this.foregroundHeader.setKitSdkVersion(r2);
        return this;
    }

    public ForegroundIntentBuilder setMinApkVersion(int r2) {
        this.innerHeader.setApkVersion(r2);
        return this;
    }

    public ForegroundIntentBuilder setRequestBody(String r1) {
        this.foregroundBody = r1;
        return this;
    }

    public ForegroundIntentBuilder setResponseCallback(String r2) {
        this.innerHeader.setResponseCallbackKey(r2);
        return this;
    }

    public ForegroundIntentBuilder setResponseCallback(String r2, BusResponseCallback r3) {
        this.innerHeader.setResponseCallbackKey(r2);
        ForegroundBusResponseMgr.getInstance().registerObserver(r2, r3);
        return this;
    }

    public ForegroundIntentBuilder setServiceName(String r2) {
        this.foregroundHeader.setSrvName(r2);
        return this;
    }

    public ForegroundIntentBuilder setSubAppId(String r2) {
        this.foregroundHeader.setAppID(r2);
        return this;
    }

    public ForegroundIntentBuilder setTransactionId(String r2) {
        this.foregroundHeader.setTransactionId(r2);
        return this;
    }
}
