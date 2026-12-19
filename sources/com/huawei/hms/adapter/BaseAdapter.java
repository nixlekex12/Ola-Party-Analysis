package com.huawei.hms.adapter;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.huawei.hms.activity.BridgeActivity;
import com.huawei.hms.adapter.sysobs.SystemManager;
import com.huawei.hms.adapter.sysobs.SystemObserver;
import com.huawei.hms.adapter.ui.BaseResolutionAdapter;
import com.huawei.hms.common.internal.RequestHeader;
import com.huawei.hms.common.internal.ResponseHeader;
import com.huawei.hms.common.internal.ResponseWrap;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.framework.common.ExceptionCode;
import com.huawei.hms.support.api.PendingResultImpl;
import com.huawei.hms.support.api.ResolveResult;
import com.huawei.hms.support.api.client.ApiClient;
import com.huawei.hms.support.api.client.PendingResult;
import com.huawei.hms.support.api.client.Result;
import com.huawei.hms.support.api.client.ResultCallback;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtil;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.update.kpms.KpmsConstant;
import com.huawei.hms.utils.JsonUtil;
import com.huawei.hms.utils.Util;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class BaseAdapter {
    private static final String HMS_SESSION_INVALID = "com.huawei.hms.core.action.SESSION_INVALID";
    private static final String TAG = "BaseAdapter";
    private WeakReference<Activity> activityWeakReference;
    private WeakReference<ApiClient> api;
    private Context appContext;
    private BaseCallBack baseCallBackReplay;
    private BaseCallBack callback;
    private String jsonHeaderReplay;
    private String jsonObjectReplay;
    private SystemObserver observer;
    private Parcelable parcelableReplay;
    private RequestHeader requestHeader;
    private ResponseHeader responseHeader;
    private String transactionId;

    public interface BaseCallBack {
        void onComplete(String r1, String r2, Parcelable r3);

        void onError(String r1);
    }

    public class BaseRequestResultCallback implements ResultCallback<ResolveResult<CoreBaseResponse>> {
        private AtomicBoolean isFirstRsp;
        final /* synthetic */ BaseAdapter this$0;

        public BaseRequestResultCallback(BaseAdapter r2) {
            this.this$0 = r2;
            this.isFirstRsp = new AtomicBoolean(true);
        }

        private void handleSolutionForHms(final BaseCallBack r4) {
            if (Util.isAvailableLibExist(BaseAdapter.access$300(this.this$0)) == true) goto L6;
            HMSLog.i(BaseAdapter.TAG, "handleSolutionForHms: no Available lib exist");
            r4.onError(BaseAdapter.access$100(this.this$0, -9));
            return;
        L6:
            Activity r0 = BaseAdapter.access$500(this.this$0);
            if (r0 != null) goto L9;
        L13:
            HMSLog.e(BaseAdapter.TAG, "activity is null");
            BaseAdapter r1 = this.this$0;
            r4.onError(BaseAdapter.access$800(r1, -3, BaseAdapter.access$700(r1, -3)).toJson());
            return;
        L9:
            if (r0.isFinishing() == true) goto L13;
            HMSLog.i(BaseAdapter.TAG, "start handleSolutionForHMS");
            AvailableAdapter r2 = new AvailableAdapter(ExceptionCode.CRASH_EXCEPTION);
            r2.setCalledBySolutionInstallHms(true);
            r2.startResolution(r0, new AnonymousClass1(this, r4));
        }

        private void handleSolutionIntent(BaseCallBack r3, CoreBaseResponse r4) {
            HMSLog.i(BaseAdapter.TAG, "baseCallBack.onComplete");
            PendingIntent r0 = r4.getPendingIntent();
            if (r0 == null) goto L6;
            r3.onComplete(r4.getJsonHeader(), r4.getJsonBody(), r0);
            return;
        L6:
            Intent r1 = r4.getIntent();
            if (r1 == null) goto L10;
            r3.onComplete(r4.getJsonHeader(), r4.getJsonBody(), r1);
            return;
        L10:
            r3.onComplete(r4.getJsonHeader(), r4.getJsonBody(), null);
        }

        private void resolutionResult(String r4, BaseCallBack r5, CoreBaseResponse r6, int r7) {
            if (CommonCode.Resolution.HAS_RESOLUTION_FROM_APK.equals(r4) == false) goto L31;
            Activity r8 = BaseAdapter.access$500(this.this$0);
            HMSLog.i(BaseAdapter.TAG, "activity is: " + r8);
            if (r8 != null) goto L7;
        L28:
            HMSLog.e(BaseAdapter.TAG, "activity null");
            handleSolutionIntent(r5, r6);
            return;
        L7:
            if (r8.isFinishing() == true) goto L28;
            PendingIntent r0 = r6.getPendingIntent();
            if (r0 != null) goto L12;
            Intent r9 = r6.getIntent();
            if (r9 == null) goto L24;
            if (Util.isAvailableLibExist(BaseAdapter.access$300(this.this$0)) == false) goto L21;
            BaseAdapter.access$600(this.this$0, r8, r9);
            return;
        L21:
            r5.onError(BaseAdapter.access$100(this.this$0, -9));
            return;
        L24:
            if (r7 != 2) goto L26;
            BaseAdapter r10 = this.this$0;
            int r11 = BaseAdapter.access$200(r10).getErrorCode();
        L27:
            r5.onError(BaseAdapter.access$100(r10, r11));
            return;
        L26:
            HMSLog.e(BaseAdapter.TAG, "hasResolution is true but NO_SOLUTION");
            r10 = this.this$0;
            r11 = -4;
            goto L27
        L12:
            if (Util.isAvailableLibExist(BaseAdapter.access$300(this.this$0)) == false) goto L14;
            BaseAdapter.access$600(this.this$0, r8, r0);
            return;
        L14:
            r5.onError(BaseAdapter.access$100(this.this$0, -9));
            return;
        L31:
            if ("installHMS".equals(r4) == false) goto L33;
            HMSLog.i(BaseAdapter.TAG, "has resolutin: installHMS, but base-sdk can't support to install HMS");
            handleSolutionForHms(r5);
            return;
        L33:
            handleSolutionIntent(r5, r6);
        }

        /* JADX INFO: renamed from: onResult, reason: avoid collision after fix types in other method */
        public void onResult2(ResolveResult<CoreBaseResponse> r7) {
            BaseCallBack r0 = BaseAdapter.access$000(this.this$0);
            if (r0 != null) goto L7;
            HMSLog.e(BaseAdapter.TAG, "onResult baseCallBack null");
            return;
        L7:
            if (r7 != null) goto L10;
            HMSLog.e(BaseAdapter.TAG, "result null");
            r0.onError(BaseAdapter.access$100(this.this$0, -1));
            return;
        L10:
            CoreBaseResponse r8 = r7.getValue();
            if (r8 != null) goto L15;
            HMSLog.e(BaseAdapter.TAG, "response null");
            r0.onError(BaseAdapter.access$100(this.this$0, -1));
            return;
        L15:
            if (TextUtils.isEmpty(r8.getJsonHeader()) == false) goto L18;
            HMSLog.e(BaseAdapter.TAG, "jsonHeader null");
            r0.onError(BaseAdapter.access$100(this.this$0, -1));
            return;
        L18:
            JsonUtil.jsonToEntity(r8.getJsonHeader(), BaseAdapter.access$200(this.this$0));
            if (this.isFirstRsp.compareAndSet(true, false) == false) goto L21;
            BaseAdapter r2 = this.this$0;
            BaseAdapter.access$400(r2, BaseAdapter.access$300(r2), BaseAdapter.access$200(this.this$0));
        L21:
            String r3 = BaseAdapter.access$200(this.this$0).getResolution();
            int r4 = BaseAdapter.access$200(this.this$0).getStatusCode();
            HMSLog.i(BaseAdapter.TAG, "api is: " + BaseAdapter.access$200(this.this$0).getApiName() + ", resolution: " + r3 + ", status_code: " + r4);
            resolutionResult(r3, r0, r8, r4);
        }

        @Override // com.huawei.hms.support.api.client.ResultCallback
        public /* bridge */ /* synthetic */ void onResult(ResolveResult<CoreBaseResponse> r1) {
            onResult2(r1);
        }
    }

    private static class MPendingResultImpl extends PendingResultImpl<ResolveResult<CoreBaseResponse>, CoreBaseResponse> {
        public MPendingResultImpl(ApiClient r1, String r2, IMessageEntity r3) {
            super(r1, r2, r3);
        }

        public ResolveResult<CoreBaseResponse> onComplete(CoreBaseResponse r2) {
            ResolveResult<CoreBaseResponse> r0 = new ResolveResult(r2);
            r0.setStatus(Status.SUCCESS);
            return r0;
        }

        @Override // com.huawei.hms.support.api.PendingResultImpl
        public /* bridge */ /* synthetic */ Result onComplete(IMessageEntity r1) {
            return onComplete((CoreBaseResponse) r1);
        }
    }

    public BaseAdapter(ApiClient r2) {
        this.requestHeader = new RequestHeader();
        this.responseHeader = new ResponseHeader();
        this.api = new WeakReference(r2);
        this.appContext = r2.getContext().getApplicationContext();
        HMSLog.i(TAG, "In constructor, WeakReference is " + this.api);
    }

    public BaseAdapter(ApiClient r2, Activity r3) {
        this.requestHeader = new RequestHeader();
        this.responseHeader = new ResponseHeader();
        this.api = new WeakReference(r2);
        this.activityWeakReference = new WeakReference(r3);
        this.appContext = r3.getApplicationContext();
        HMSLog.i(TAG, "In constructor, activityWeakReference is " + this.activityWeakReference + ", activity is " + this.activityWeakReference.get());
    }

    static /* synthetic */ BaseCallBack access$000(BaseAdapter r0) {
        return r0.getCallBack();
    }

    static /* synthetic */ String access$100(BaseAdapter r0, int r1) {
        return r0.getResponseHeaderForError(r1);
    }

    static /* synthetic */ String access$1000(BaseAdapter r0) {
        return r0.transactionId;
    }

    static /* synthetic */ void access$1100(BaseAdapter r0, Context r1, ResponseHeader r2, long r3) {
        r0.biReportRequestReturnSolution(r1, r2, r3);
    }

    static /* synthetic */ boolean access$1200(BaseAdapter r0, Intent r1, BaseCallBack r2) {
        return r0.hasExtraUpdateResult(r1, r2);
    }

    static /* synthetic */ boolean access$1300(BaseAdapter r0, Intent r1, BaseCallBack r2) {
        return r0.hasExtraPrivacyResult(r1, r2);
    }

    static /* synthetic */ void access$1400(BaseAdapter r0, Intent r1, BaseCallBack r2) {
        r0.onCompleteResult(r1, r2);
    }

    static /* synthetic */ ResponseHeader access$200(BaseAdapter r0) {
        return r0.responseHeader;
    }

    static /* synthetic */ Context access$300(BaseAdapter r0) {
        return r0.appContext;
    }

    static /* synthetic */ void access$400(BaseAdapter r0, Context r1, ResponseHeader r2) {
        r0.biReportRequestReturnIpc(r1, r2);
    }

    static /* synthetic */ Activity access$500(BaseAdapter r0) {
        return r0.getCpActivity();
    }

    static /* synthetic */ void access$600(BaseAdapter r0, Activity r1, Parcelable r2) {
        r0.startResolution(r1, r2);
    }

    static /* synthetic */ String access$700(BaseAdapter r0, int r1) {
        return r0.buildBodyStr(r1);
    }

    static /* synthetic */ ResponseWrap access$800(BaseAdapter r0, int r1, String r2) {
        return r0.buildResponseWrap(r1, r2);
    }

    static /* synthetic */ void access$900(BaseAdapter r0) {
        r0.sendBroadcastAfterResolutionHms();
    }

    private PendingResult<ResolveResult<CoreBaseResponse>> baseRequest(ApiClient r2, String r3, CoreBaseRequest r4) {
        return new MPendingResultImpl(r2, r3, r4);
    }

    private void biReportRequestEntryIpc(Context r4, RequestHeader r5) {
        Map<String, String> r0 = HiAnalyticsUtil.getInstance().getMapFromRequestHeader(r5);
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, HiAnalyticsConstant.Direction.REQUEST);
        r0.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(r5.getKitSdkVersion())));
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, Util.getSystemProperties("ro.logsystem.usertype", ""));
        HiAnalyticsUtil.getInstance().onNewEvent(r4, HiAnalyticsConstant.HMS_SDK_BASE_CALL_AIDL, r0);
    }

    private void biReportRequestEntrySolution(Context r4, RequestHeader r5) {
        Map<String, String> r0 = HiAnalyticsUtil.getInstance().getMapFromRequestHeader(r5);
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, HiAnalyticsConstant.Direction.REQUEST);
        r0.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(r5.getKitSdkVersion())));
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, Util.getSystemProperties("ro.logsystem.usertype", ""));
        HiAnalyticsUtil.getInstance().onNewEvent(r4, HiAnalyticsConstant.HMS_SDK_BASE_START_RESOLUTION, r0);
    }

    private void biReportRequestReturnIpc(Context r3, ResponseHeader r4) {
        HiAnalyticsUtil.getInstance();
        Map<String, String> r5 = HiAnalyticsUtil.getMapFromRequestHeader(r4);
        r5.put(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, HiAnalyticsConstant.Direction.RESPONSE);
        r5.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(this.requestHeader.getKitSdkVersion())));
        r5.put(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, Util.getSystemProperties("ro.logsystem.usertype", ""));
        HiAnalyticsUtil.getInstance().onNewEvent(r3, HiAnalyticsConstant.HMS_SDK_BASE_CALL_AIDL, r5);
    }

    private void biReportRequestReturnSolution(Context r3, ResponseHeader r4, long r5) {
        HiAnalyticsUtil.getInstance();
        Map<String, String> r6 = HiAnalyticsUtil.getMapFromRequestHeader(r4);
        r6.put(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, HiAnalyticsConstant.Direction.RESPONSE);
        r6.put(HiAnalyticsConstant.HaKey.BI_KEY_WAITTIME, String.valueOf(r5));
        r6.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(this.requestHeader.getKitSdkVersion())));
        r6.put(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, Util.getSystemProperties("ro.logsystem.usertype", ""));
        HiAnalyticsUtil.getInstance().onNewEvent(r3, HiAnalyticsConstant.HMS_SDK_BASE_START_RESOLUTION, r6);
    }

    private String buildBodyStr(int r4) {
        JSONObject r0 = new JSONObject();
        r0.put("errorCode", r4);     // Catch: JSONException -> L5
    L8:
        return r0.toString();
    L5:
        e = move-exception;
        HMSLog.e(TAG, "buildBodyStr failed: " + e.getMessage());
        goto L8
    }

    private ResponseWrap buildResponseWrap(int r2, String r3) {
        setResponseHeader(r2);
        ResponseWrap r4 = new ResponseWrap(this.responseHeader);
        r4.setBody(r3);
        return r4;
    }

    private BaseCallBack getBaseCallBackReplay() {
        return this.baseCallBackReplay;
    }

    private BaseCallBack getCallBack() {
        BaseCallBack r0 = this.callback;
        if (r0 != null) goto L6;
        HMSLog.e(TAG, "callback null");
        return null;
    L6:
        return r0;
    }

    private Activity getCpActivity() {
        if (this.activityWeakReference != null) goto L7;
        String r0 = "activityWeakReference is " + this.activityWeakReference;
    L5:
        HMSLog.i(TAG, r0);
        return null;
    L7:
        ApiClient r1 = this.api.get();
        if (r1 != null) goto L10;
        r0 = "tmpApi is null";
        goto L5
    L10:
        HMSLog.i(TAG, "activityWeakReference has " + this.activityWeakReference.get());
        return Util.getActiveActivity(this.activityWeakReference.get(), r1.getContext());
    }

    private String getJsonHeaderReplay() {
        return this.jsonHeaderReplay;
    }

    private String getJsonObjectReplay() {
        return this.jsonObjectReplay;
    }

    private Parcelable getParcelableReplay() {
        return this.parcelableReplay;
    }

    private String getResponseHeaderForError(int r1) {
        setResponseHeader(r1);
        return this.responseHeader.toJson();
    }

    private boolean hasExtraPrivacyResult(Intent r3, BaseCallBack r4) {
        if (r3.hasExtra(com.huawei.hms.adapter.internal.CommonCode.MapKey.PRIVACY_STATEMENT_CONFIRM_RESULT) == true) goto L5;
        return false;
    L5:
        if (r3.getIntExtra(com.huawei.hms.adapter.internal.CommonCode.MapKey.PRIVACY_STATEMENT_CONFIRM_RESULT, 1001) != 1001) goto L7;
        HMSLog.i(TAG, "privacy_statement_confirm_result agreed, replay request");
        replayRequest();
        return true;
    L7:
        HMSLog.i(TAG, "privacy_statement_confirm_result rejected");
        r4.onError(buildResponseWrap(com.huawei.hms.adapter.internal.CommonCode.BusInterceptor.PRIVACY_CNCEL_ERROR_CODE, buildBodyStr(com.huawei.hms.adapter.internal.CommonCode.BusInterceptor.PRIVACY_CNCEL_ERROR_CODE)).toJson());
        return true;
    }

    private boolean hasExtraUpdateResult(Intent r4, BaseCallBack r5) {
        if (r4.hasExtra(KpmsConstant.KIT_UPDATE_RESULT) == false) goto L9;
        int r6 = r4.getIntExtra(KpmsConstant.KIT_UPDATE_RESULT, 0);
        HMSLog.i(TAG, "kit_update_result is " + r6);
        if (r6 != 1) goto L7;
        HMSLog.e(TAG, "kit update success,replay request");
        replayRequest();
    L8:
        return true;
    L7:
        HMSLog.e(TAG, "kit update failed");
        r5.onError(buildResponseWrap(-10, buildBodyStr(r6)).toJson());
        goto L8
    L9:
        return false;
    }

    private void initObserver() {
        this.observer = new AnonymousClass1(this);
    }

    private void onCompleteResult(Intent r7, BaseCallBack r8) {
        String r0 = r7.getStringExtra(com.huawei.hms.adapter.internal.CommonCode.MapKey.JSON_HEADER);
        String r1 = r7.getStringExtra(com.huawei.hms.adapter.internal.CommonCode.MapKey.JSON_BODY);
        Object r2 = JsonUtil.getInfoFromJsonobject(r0, "status_code");
        Object r3 = JsonUtil.getInfoFromJsonobject(r0, "error_code");
        if (r7.hasExtra(com.huawei.hms.adapter.internal.CommonCode.MapKey.HMS_FOREGROUND_RES_UI) == false) goto L7;
        Object r9 = JsonUtil.getInfoFromJsonobject(r7.getStringExtra(com.huawei.hms.adapter.internal.CommonCode.MapKey.HMS_FOREGROUND_RES_UI), "uiDuration");
        if ((r9 instanceof Long) == false) goto L7;
        long r4 = ((Long) r9).longValue();
    L9:
        if ((r2 instanceof Integer) == true) goto L11;
    L13:
        getResponseHeaderForError(-8);
    L14:
        biReportRequestReturnSolution(this.appContext, this.responseHeader, r4);
        r8.onComplete(r0, r1, null);
        return;
    L11:
        if ((r3 instanceof Integer) == false) goto L13;
        int r10 = ((Integer) r2).intValue();
        getResponseHeaderForError(((Integer) r3).intValue());
        this.responseHeader.setStatusCode(r10);
    L7:
        r4 = 0;
        goto L9
    }

    private void replayRequest() {
        if (this.jsonHeaderReplay != null) goto L5;
        return;
    L5:
        if (this.baseCallBackReplay == null) goto L10;
        this.responseHeader = null;
        this.responseHeader = new ResponseHeader();
        baseRequest(getJsonHeaderReplay(), getJsonObjectReplay(), getParcelableReplay(), getBaseCallBackReplay());
        return;
    }

    private void sendBroadcastAfterResolutionHms() {
        if (this.appContext != null) goto L6;
        HMSLog.e(TAG, "sendBroadcastAfterResolutionHms, context is null");
        return;
    L6:
        Intent r0 = new Intent(HMS_SESSION_INVALID);
        r0.setPackage(this.appContext.getPackageName());
        this.appContext.sendBroadcast(r0);
    }

    private void setBaseCallBackReplay(BaseCallBack r1) {
        this.baseCallBackReplay = r1;
    }

    private void setJsonHeaderReplay(String r1) {
        this.jsonHeaderReplay = r1;
    }

    private void setJsonObjectReplay(String r1) {
        this.jsonObjectReplay = r1;
    }

    private void setParcelableReplay(Parcelable r1) {
        this.parcelableReplay = r1;
    }

    private void setReplayData(String r1, String r2, Parcelable r3, BaseCallBack r4) {
        setJsonHeaderReplay(r1);
        setJsonObjectReplay(r2);
        setParcelableReplay(r3);
        setBaseCallBackReplay(r4);
    }

    private void setResponseHeader(int r3) {
        this.responseHeader.setTransactionId(this.requestHeader.getTransactionId());
        this.responseHeader.setAppID(this.requestHeader.getAppID());
        this.responseHeader.setApiName(this.requestHeader.getApiName());
        this.responseHeader.setSrvName(this.requestHeader.getSrvName());
        this.responseHeader.setPkgName(this.requestHeader.getPkgName());
        this.responseHeader.setStatusCode(1);
        this.responseHeader.setErrorCode(r3);
        this.responseHeader.setErrorReason("Core error");
    }

    private void startResolution(Activity r4, Parcelable r5) {
        HMSLog.i(TAG, "startResolution");
        RequestHeader r0 = this.requestHeader;
        if (r0 == null) goto L6;
        biReportRequestEntrySolution(this.appContext, r0);
    L6:
        if (this.observer != null) goto L8;
        initObserver();
    L8:
        SystemManager.getSystemNotifier().registerObserver(this.observer);
        Intent r1 = BridgeActivity.getIntentStartBridgeActivity(r4, BaseResolutionAdapter.class.getName());
        Bundle r2 = new Bundle();
        r2.putParcelable(com.huawei.hms.adapter.internal.CommonCode.MapKey.HAS_RESOLUTION, r5);
        r1.putExtras(r2);
        r1.putExtra(com.huawei.hms.adapter.internal.CommonCode.MapKey.TRANSACTION_ID, this.transactionId);
        r4.startActivity(r1);
    }

    public void baseRequest(String r3, String r4, Parcelable r5, BaseCallBack r6) {
        setReplayData(r3, r4, r5, r6);
        if (this.api != null) goto L6;
        HMSLog.e(TAG, "client is null");
        r6.onError(getResponseHeaderForError(-2));
        return;
    L6:
        this.callback = r6;
        JsonUtil.jsonToEntity(r3, this.requestHeader);
        CoreBaseRequest r0 = new CoreBaseRequest();
        r0.setJsonObject(r4);
        r0.setJsonHeader(r3);
        r0.setParcelable(r5);
        String r7 = this.requestHeader.getApiName();
        if (TextUtils.isEmpty(r7) == false) goto L10;
        HMSLog.e(TAG, "get uri null");
        r6.onError(getResponseHeaderForError(-5));
        return;
    L10:
        String r8 = this.requestHeader.getTransactionId();
        this.transactionId = r8;
        if (TextUtils.isEmpty(r8) == false) goto L14;
        HMSLog.e(TAG, "get transactionId null");
        r6.onError(getResponseHeaderForError(-6));
        return;
    L14:
        HMSLog.i(TAG, "in baseRequest + uri is :" + r7 + ", transactionId is : " + this.transactionId);
        biReportRequestEntryIpc(this.appContext, this.requestHeader);
        baseRequest(this.api.get(), r7, r0).setResultCallback(new BaseRequestResultCallback(this));
    }
}
