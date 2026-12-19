package com.huawei.hms.activity;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.huawei.hms.activity.internal.BusResponseCallback;
import com.huawei.hms.activity.internal.BusResponseResult;
import com.huawei.hms.activity.internal.ForegroundBusResponseMgr;
import com.huawei.hms.activity.internal.ForegroundInnerHeader;
import com.huawei.hms.adapter.AvailableAdapter;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.common.internal.RequestHeader;
import com.huawei.hms.common.internal.ResponseHeader;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtil;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.JsonUtil;
import com.huawei.hms.utils.UIUtil;
import com.huawei.hms.utils.Util;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ForegroundBusDelegate implements IBridgeActivityDelegate {
    private static final String EXTRA_DELEGATE_NAME = "intent.extra.hms.core.DELEGATE_NAME";
    private static final String EXTRA_DELEGATE_VALUE = "com.huawei.hms.core.activity.ForegroundBus";
    public static final String HMS_FOREGROUND_REQ_BODY = "HMS_FOREGROUND_REQ_BODY";
    public static final String HMS_FOREGROUND_REQ_HEADER = "HMS_FOREGROUND_REQ_HEADER";
    public static final String HMS_FOREGROUND_REQ_INNER = "HMS_FOREGROUND_REQ_INNER";
    public static final String HMS_FOREGROUND_RESP_HEADER = "HMS_FOREGROUND_RESP_HEADER";
    public static final String INNER_PKG_NAME = "INNER_PACKAGE_NAME";
    private static final int REQUEST_CODE_BUS = 431057;
    private static final String TAG = "ForegroundBusDelegate";
    private static final String UI_JUMP_ACTIVITY_NAME = "com.huawei.hms.core.activity.UiJumpActivity";
    private String foregroundBody;
    private RequestHeader foregroundHeader;
    private ForegroundInnerHeader innerHeader;
    private boolean isUseInnerHms;
    private WeakReference<Activity> mThisWeakRef;
    private ResponseHeader responseHeader;

    /* JADX INFO: renamed from: com.huawei.hms.activity.ForegroundBusDelegate$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private class MyAvailableCallBack implements AvailableAdapter.AvailableCallBack {
        final /* synthetic */ ForegroundBusDelegate this$0;

        private MyAvailableCallBack(ForegroundBusDelegate r1) {
            this.this$0 = r1;
        }

        /* synthetic */ MyAvailableCallBack(ForegroundBusDelegate r1, AnonymousClass1 r2) {
            this(r1);
        }

        @Override // com.huawei.hms.adapter.AvailableAdapter.AvailableCallBack
        public void onComplete(int r3) {
            if (r3 != 0) goto L4;
            ForegroundBusDelegate.access$100(this.this$0);
            return;
        L4:
            HMSLog.i(ForegroundBusDelegate.TAG, "version check failed");
            ForegroundBusDelegate.access$200(this.this$0, 0, "apk version is invalid");
        }
    }

    public ForegroundBusDelegate() {
        this.innerHeader = new ForegroundInnerHeader();
    }

    static /* synthetic */ void access$100(ForegroundBusDelegate r0) {
        r0.startApkHubActivity();
    }

    static /* synthetic */ void access$200(ForegroundBusDelegate r0, int r1, String r2) {
        r0.errorReturn(r1, r2);
    }

    private void biReportRequestEntryForegroundBus() {
        Map<String, String> r0 = HiAnalyticsUtil.getInstance().getMapFromForegroundRequestHeader(this.foregroundHeader);
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, HiAnalyticsConstant.Direction.REQUEST);
        r0.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(this.foregroundHeader.getKitSdkVersion())));
        if (getActivity() == null) goto L6;
        HiAnalyticsUtil.getInstance().onNewEvent(getActivity().getApplicationContext(), HiAnalyticsConstant.HMS_SDK_BASE_ACTIVITY_STARTED, r0);
        return;
    }

    private void biReportRequestEntryStartCore() {
        Map<String, String> r0 = HiAnalyticsUtil.getInstance().getMapFromForegroundRequestHeader(this.foregroundHeader);
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, HiAnalyticsConstant.Direction.REQUEST);
        r0.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(this.foregroundHeader.getKitSdkVersion())));
        if (getActivity() == null) goto L6;
        HiAnalyticsUtil.getInstance().onNewEvent(getActivity().getApplicationContext(), HiAnalyticsConstant.HMS_SDK_BASE_START_CORE_ACTIVITY, r0);
        return;
    }

    private void biReportRequestReturnForegroundBus() {
        if (this.foregroundHeader == null) goto L11;
        Map<String, String> r0 = HiAnalyticsUtil.getInstance().getMapFromForegroundRequestHeader(this.foregroundHeader);
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, HiAnalyticsConstant.Direction.RESPONSE);
        r0.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(this.foregroundHeader.getKitSdkVersion())));
        ResponseHeader r1 = this.responseHeader;
        if (r1 == null) goto L8;
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_RESULT, String.valueOf(r1.getStatusCode()));
        r0.put("result", String.valueOf(this.responseHeader.getErrorCode()));
    L8:
        if (getActivity() == null) goto L12;
        HiAnalyticsUtil.getInstance().onNewEvent(getActivity().getApplicationContext(), HiAnalyticsConstant.HMS_SDK_BASE_ACTIVITY_STARTED, r0);
        return;
    L12:
        return;
    }

    private void biReportRequestReturnStartCore() {
        Map<String, String> r0 = HiAnalyticsUtil.getInstance().getMapFromForegroundRequestHeader(this.foregroundHeader);
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, HiAnalyticsConstant.Direction.RESPONSE);
        r0.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(this.foregroundHeader.getKitSdkVersion())));
        ResponseHeader r1 = this.responseHeader;
        if (r1 == null) goto L6;
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_RESULT, String.valueOf(r1.getStatusCode()));
        r0.put("result", String.valueOf(this.responseHeader.getErrorCode()));
    L6:
        if (getActivity() == null) goto L9;
        HiAnalyticsUtil.getInstance().onNewEvent(getActivity().getApplicationContext(), HiAnalyticsConstant.HMS_SDK_BASE_START_CORE_ACTIVITY, r0);
        return;
    }

    private void checkMinVersion() {
        if (getActivity() != null) goto L8;
        String r0 = "checkMinVersion failed, activity must not be null.";
    L5:
        HMSLog.e(TAG, r0);
        return;
    L8:
        if (this.isUseInnerHms == false) goto L12;
        startApkHubActivity();
        return;
    L12:
        if (Util.isAvailableLibExist(getActivity().getApplicationContext()) == false) goto L14;
        MyAvailableCallBack r1 = new MyAvailableCallBack(this, null);
        AvailableAdapter r2 = new AvailableAdapter(this.innerHeader.getApkVersion());
        int r3 = r2.isHuaweiMobileServicesAvailable(getActivity());
        if (r3 != 0) goto L21;
    L19:
        r1.onComplete(r3);
        return;
    L21:
        if (r2.isUserResolvableError(r3) == false) goto L19;
        resolution(getActivity(), r2, r1);
        return;
    L14:
        if (HuaweiApiAvailability.getInstance().isHuaweiMobileServicesAvailable(getActivity().getApplicationContext(), this.innerHeader.getApkVersion()) == 0) goto L16;
        r0 = "checkMinVersion failed, and no available lib exists.";
        goto L5
    L16:
        startApkHubActivity();
    }

    private void errorReturn(int r5, String r6) {
        HMSLog.e(TAG, r6);
        Activity r0 = getActivity();
        if (r0 != null) goto L5;
        return;
    L5:
        BusResponseCallback r1 = getResponseCallback(this.innerHeader.getResponseCallbackKey());
        if (r1 == null) goto L11;
        BusResponseResult r7 = r1.innerError(this.mThisWeakRef.get(), r5, r6);
        if (r7 == null) goto L11;
        r0.setResult(r7.getCode(), r7.getIntent());
    L12:
        finishBridgeActivity();
        return;
    L11:
        r0.setResult(0);
        goto L12
    }

    private void finishBridgeActivity() {
        Activity r0 = getActivity();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isFinishing() == true) goto L10;
        r0.finish();
        return;
    }

    private Activity getActivity() {
        WeakReference<Activity> r0 = this.mThisWeakRef;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
    }

    private BusResponseCallback getResponseCallback(String r2) {
        return ForegroundBusResponseMgr.getInstance().get(r2);
    }

    private static void resolution(Activity r2, AvailableAdapter r3, AvailableAdapter.AvailableCallBack r4) {
        if (r2 != null) goto L4;
        HMSLog.i(TAG, "null activity, could not start resolution intent");
    L4:
        r3.startResolution(r2, r4);
    }

    private void startApkHubActivity() {
        HMSLog.i(TAG, "startApkHubActivity");
        Activity r1 = getActivity();
        if (r1 != null) goto L7;
        HMSLog.e(TAG, "startApkHubActivity but activity is null");
        return;
    L7:
        if (this.isUseInnerHms == false) goto L9;
        String r2 = r1.getPackageName();
    L10:
        Intent r3 = new Intent(this.innerHeader.getAction());
        r3.putExtra(HMS_FOREGROUND_REQ_BODY, this.foregroundBody);
        r3.setPackage(r2);     // Catch: IllegalArgumentException -> L13
    L14:
        r3.putExtra(BridgeActivity.EXTRA_IS_FULLSCREEN, UIUtil.isActivityFullscreen(r1));
        r3.setClassName(r2, UI_JUMP_ACTIVITY_NAME);
        r3.putExtra(HMS_FOREGROUND_REQ_HEADER, this.foregroundHeader.toJson());
        r3.putExtra(EXTRA_DELEGATE_NAME, EXTRA_DELEGATE_VALUE);
        biReportRequestEntryStartCore();     // Catch: ActivityNotFoundException -> L17
        r1.startActivityForResult(r3, REQUEST_CODE_BUS);     // Catch: ActivityNotFoundException -> L17
        return;
    L17:
        e = move-exception;
        HMSLog.e(TAG, "Launch sign in Intent failed. hms is probably being updated：", e);
        errorReturn(0, "launch bus intent failed");
        return;
    L13:
        HMSLog.e(TAG, "IllegalArgumentException when startApkHubActivity intent.setPackage");
        goto L14
    L9:
        r2 = HMSPackageManager.getInstance(r1.getApplicationContext()).getHMSPackageNameForMultiService();
        goto L10
    }

    private void succeedReturn(int r3, Intent r4) {
        HMSLog.i(TAG, "succeedReturn");
        Activity r0 = getActivity();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setResult(r3, r4);
        finishBridgeActivity();
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public int getRequestCode() {
        return REQUEST_CODE_BUS;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityCreate(Activity r4) {
        this.mThisWeakRef = new WeakReference(r4);
        Intent r5 = r4.getIntent();
        String r0 = r5.getStringExtra(HMS_FOREGROUND_REQ_HEADER);
        RequestHeader r1 = new RequestHeader();
        this.foregroundHeader = r1;
        if (r1.fromJson(r0) == true) goto L7;
        String r6 = "header is invalid";
    L5:
        errorReturn(0, r6);
        return;
    L7:
        this.foregroundBody = r5.getStringExtra(HMS_FOREGROUND_REQ_BODY);
        ForegroundInnerHeader r2 = this.innerHeader;
        if (r2 != null) goto L10;
        r6 = "inner header is invalid";
        goto L5
    L10:
        r2.fromJson(r5.getStringExtra(HMS_FOREGROUND_REQ_INNER));
        if (TextUtils.isEmpty(this.foregroundHeader.getApiName()) == false) goto L13;
        r6 = "action is invalid";
        goto L5
    L13:
        biReportRequestEntryForegroundBus();
        if (TextUtils.isEmpty(r5.getStringExtra(INNER_PKG_NAME)) == true) goto L16;
        HMSLog.i(TAG, "isUseInnerHms: true");
        this.isUseInnerHms = true;
    L16:
        checkMinVersion();
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityDestroy() {
        biReportRequestReturnForegroundBus();
        this.mThisWeakRef = null;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public boolean onBridgeActivityResult(int r2, int r3, Intent r4) {
        if (r2 != REQUEST_CODE_BUS) goto L17;
        if (r4 != null) goto L6;
    L8:
        biReportRequestReturnStartCore();
        BusResponseCallback r5 = getResponseCallback(this.innerHeader.getResponseCallbackKey());
        if (r5 != null) goto L11;
    L10:
        succeedReturn(r3, r4);
        return true;
    L11:
        BusResponseResult r6 = r5.succeedReturn(this.mThisWeakRef.get(), r3, r4);
        if (r6 == null) goto L10;
        succeedReturn(r6.getCode(), r6.getIntent());
        return true;
    L6:
        if (r4.hasExtra(HMS_FOREGROUND_RESP_HEADER) == false) goto L8;
        String r7 = r4.getStringExtra(HMS_FOREGROUND_RESP_HEADER);
        ResponseHeader r0 = new ResponseHeader();
        this.responseHeader = r0;
        JsonUtil.jsonToEntity(r7, r0);
        goto L8
    L17:
        return false;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeConfigurationChanged() {
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onKeyUp(int r1, KeyEvent r2) {
    }
}
