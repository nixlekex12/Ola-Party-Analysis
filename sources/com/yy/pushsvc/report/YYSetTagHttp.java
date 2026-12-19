package com.yy.pushsvc.report;

import android.content.Context;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.AdConfig;
import com.yy.pushsvc.receiver.YYPushKitErrorCodes;
import com.yy.pushsvc.simplify.AppPushInfo;
import com.yy.pushsvc.simplify.TokenStore;
import com.yy.pushsvc.util.PushHttpUtil;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.PushThreadPool;
import com.yy.pushsvc.util.YYPushConsts;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class YYSetTagHttp {
    private static final YYSetTagHttp instance = null;
    private static boolean mIsAppendTag;
    private static String m_url;
    private static volatile JSONArray postTag;
    private static volatile String uploadFailReason;
    private Boolean isRunning;
    private volatile JSONObject mJsonData;

    /* JADX INFO: renamed from: com.yy.pushsvc.report.YYSetTagHttp$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private class ReportTask implements Runnable {
        private Context mContext;
        private String responseContent;
        private JSONObject responseJsonObject;
        final /* synthetic */ YYSetTagHttp this$0;

        private ReportTask(YYSetTagHttp r1, Context r2) {
            this.this$0 = r1;
            this.mContext = r2;
            YYSetTagHttp.access$002("uploadInitState");
        }

        /* synthetic */ ReportTask(YYSetTagHttp r1, Context r2, AnonymousClass1 r3) {
            this(r1, r2);
        }

        private boolean doSubmit() {
        L27:
            e = move-exception;
            YYSetTagHttp.access$002(e.toString());
            PushLog.inst().log("YYSetTagHttp.doSubmit post failed exception:" + e);
            return false;
        L4:
            if (TokenStore.getInstance().getTokenID() != null) goto L6;
        L25:
            PushLog.inst().log("YYSetTagHttp.doSubmit yytoken is null");     // Catch: Exception -> L27
            YYSetTagHttp.access$002("yyToken is null");     // Catch: Exception -> L27
            return false;
        L6:
            if (TokenStore.getInstance().getTokenID().equals("") == true) goto L25;
            if (YYSetTagHttp.access$100(this.this$0).getString("tokenID") != null) goto L10;
        L11:
            YYSetTagHttp.access$100(this.this$0).put("tokenID", TokenStore.getInstance().getTokenID());     // Catch: Exception -> L27
        L12:
            PushLog.inst().log("YYSetTagHttp.doSubmit yytoken is not null");     // Catch: Exception -> L27
            PushLog.inst().log("YYSetTagHttp.doSubmit start to upload");     // Catch: Exception -> L27
            PushHttpUtil.PushHttpResp r0 = PushHttpUtil.post(YYSetTagHttp.access$300(), YYSetTagHttp.access$100(this.this$0).toString(), AppPushInfo.isTestEnv());     // Catch: Exception -> L27
            int r1 = r0.statusCode;     // Catch: Exception -> L27
            YYSetTagHttp.access$002("httpStatusCode:" + r1 + ", reason:" + r0.reason);     // Catch: Exception -> L27
            if (r1 == 200) goto L16;
            PushLog.inst().log("YYSetTagHttp.doSubmit post from data error" + YYSetTagHttp.access$000());     // Catch: Exception -> L27
            return false;
        L16:
            this.responseContent = r0.result;     // Catch: Exception -> L27
            PushLog.inst().log("YYSetTagHttp.doSubmit mResult content:" + this.responseContent);     // Catch: Exception -> L27
            String r2 = this.responseContent;     // Catch: Exception -> L27
            if (r2 != null) goto L19;
        L23:
            YYSetTagHttp.access$002("reposeContent is null or empty statusCode:" + r1);     // Catch: Exception -> L27
            return false;
        L19:
            if (r2.isEmpty() == true) goto L23;
            return true;
        L10:
            if (YYSetTagHttp.access$100(this.this$0).getString("tokenID").equals("") == false) goto L12;
            goto L11
        }

        @Override // java.lang.Runnable
        public void run() {
            Message r0 = new Message();
            r0.what = 2;
            int r1 = 5;
        L3:
            int r2 = -1;
            r1 = r1 - 1;
            boolean r3 = false;
            if (r1 > 0) goto L6;
        L44:
        L32:
            e = move-exception;
            e.printStackTrace();
        L34:
            Boolean r4 = YYSetTagHttp.access$400(this.this$0);
            monitor-enter(r4);
            YYSetTagHttp.access$402(this.this$0, Boolean.FALSE);     // Catch: Throwable -> L39
            monitor-exit(r4);     // Catch: Throwable -> L39
            return;
        L39:
            th = move-exception;
            throw th;
        L13:
            if (TokenStore.getInstance().getTokenID() == null) goto L17;
            if (TokenStore.getInstance().getTokenID().equals("") == true) goto L17;
        L19:
            PushReporter.getInstance().uploadHttpResponseToHiido(this.mContext, r0.what, "SetTagResEventId", YYSetTagHttp.access$000());     // Catch: Exception -> L32
            PushReporter r5 = PushReporter.getInstance();     // Catch: Exception -> L32
            Context r6 = this.mContext;     // Catch: Exception -> L32
            String r7 = YYSetTagHttp.access$300();     // Catch: Exception -> L32
            if (r0.what != 0) goto L22;
            r3 = true;
        L22:
            r5.statHttpResponse(r6, r7, r3, YYSetTagHttp.access$000());     // Catch: Exception -> L32
            if (r0.what != 0) goto L25;
            this.responseJsonObject = new JSONObject(this.responseContent);     // Catch: Exception -> L32
            YYSetTagHttp.access$202(null);     // Catch: Exception -> L32
        L25:
            JSONObject r8 = this.responseJsonObject;     // Catch: Exception -> L32
            if (r8 != null) goto L28;
        L30:
            TokenStore.getInstance().dispatchSetTagRes(this.mContext, YYSetTagHttp.access$100(this.this$0).getInt("appID"), r2);     // Catch: Exception -> L32
            goto L34
        L28:
            if (r8.has("resCode") == false) goto L30;
            r2 = this.responseJsonObject.getInt("resCode");     // Catch: Exception -> L32
        L17:
            if (YYSetTagHttp.access$100(this.this$0).has(RemoteMessageConst.Notification.TAG) == false) goto L19;
            YYSetTagHttp.access$202(YYSetTagHttp.access$100(this.this$0).getJSONArray(RemoteMessageConst.Notification.TAG));     // Catch: Exception -> L32
            goto L19
        L6:
            if (doSubmit() == true) goto L7;
            r0.what = 1;     // Catch: InterruptedException -> L10
            Thread.sleep(((5 - r1) * 500) + AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);     // Catch: InterruptedException -> L10
        L10:
            e = move-exception;
            YYSetTagHttp.access$002(e.getMessage());
            PushLog.inst().log("YYSetTagHttp.run sleep exception " + e.getMessage());
            goto L44
        L7:
            r0.what = 0;
            r0.obj = this.responseContent;
            goto L44
        }
    }

    static {
        instance = new YYSetTagHttp();
        postTag = null;
        mIsAppendTag = false;
    }

    private YYSetTagHttp() {
        this.isRunning = Boolean.FALSE;
        this.mJsonData = new JSONObject();
    }

    static /* synthetic */ String access$000() {
        return uploadFailReason;
    }

    static /* synthetic */ String access$002(String r0) {
        uploadFailReason = r0;
        return r0;
    }

    static /* synthetic */ JSONObject access$100(YYSetTagHttp r0) {
        return r0.mJsonData;
    }

    static /* synthetic */ JSONArray access$202(JSONArray r0) {
        postTag = r0;
        return r0;
    }

    static /* synthetic */ String access$300() {
        return m_url;
    }

    static /* synthetic */ Boolean access$400(YYSetTagHttp r0) {
        return r0.isRunning;
    }

    static /* synthetic */ Boolean access$402(YYSetTagHttp r0, Boolean r1) {
        r0.isRunning = r1;
        return r1;
    }

    private void asynSubmit(Context r5) {
        Boolean r0 = this.isRunning;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.isRunning.booleanValue() == true) goto L11;
        PushThreadPool.getPool().execute(new ReportTask(this, r5, null));     // Catch: Throwable -> L13
        if (this.isRunning.booleanValue() == true) goto L9;
        boolean r6 = true;
    L10:
        this.isRunning = Boolean.valueOf(r6);     // Catch: Throwable -> L13
        goto L11
    L9:
        r6 = false;
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
    }

    public static YYSetTagHttp getInstance() {
        return instance;
    }

    private void setReportValue(Context r4, JSONArray r5, boolean r6) {
        PushLog.inst().log("YYSetTagHttp.setReportValue append = " + r6);     // Catch: JSONException -> L4
        this.mJsonData.put("tokenID", TokenStore.getInstance().getTokenID());     // Catch: JSONException -> L4
        this.mJsonData.put("appID", AppPushInfo.getYYKey(r4));     // Catch: JSONException -> L4
        this.mJsonData.put(RemoteMessageConst.Notification.TAG, r5);     // Catch: JSONException -> L4
        this.mJsonData.put("ticket", AppPushInfo.getYYAuthTicket(r4));     // Catch: JSONException -> L4
        this.mJsonData.put("term", 1);     // Catch: JSONException -> L4
        this.mJsonData.put("app_ver", AppPushInfo.getAppVersion());     // Catch: JSONException -> L4
        this.mJsonData.put("append", r6);     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        PushLog.inst().log("YYSetTagHttp.setReportValue exception:" + e.getMessage());
        e.printStackTrace();
    }

    private void setRequestUrl() {
        m_url = YYPushConsts.getSetTagUrl();
    }

    public boolean getAppendValue() {
        return mIsAppendTag;
    }

    public JSONArray getPostFailTag() {
        return postTag;
    }

    public YYPushKitErrorCodes setTag(Context r4, JSONArray r5, boolean r6) {
        PushLog.inst().log("YYSetTagHttp.setTag, append:" + r6);
        if (r4 == null) goto L21;
        if (r5 == null) goto L21;
        if (r5.length() == 0) goto L21;
        Boolean r0 = this.isRunning;
        monitor-enter(r0);
    L18:
        th = move-exception;
        throw th;
    L11:
        if (this.isRunning.booleanValue() == false) goto L15;
        YYPushKitErrorCodes r7 = YYPushKitErrorCodes.ON_PENDING;     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        return r7;
    L15:
        monitor-exit(r0);     // Catch: Throwable -> L18
        mIsAppendTag = r6;
        setRequestUrl();
        setReportValue(r4, r5, r6);
        asynSubmit(r4);
        return YYPushKitErrorCodes.SUCCESS;
    L21:
        PushLog.inst().log("YYSetTagHttp.setTag, param error!");
        return YYPushKitErrorCodes.PARAM_ERROR;
    }
}
