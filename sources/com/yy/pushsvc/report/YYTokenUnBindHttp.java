package com.yy.pushsvc.report;

import android.content.Context;
import android.os.Message;
import android.os.SystemClock;
import com.inmobi.commons.core.configs.AdConfig;
import com.yy.pushsvc.apm.ApmReportTools;
import com.yy.pushsvc.receiver.YYPushKitErrorCodes;
import com.yy.pushsvc.simplify.AppPushInfo;
import com.yy.pushsvc.simplify.TokenStore;
import com.yy.pushsvc.util.PushHttpUtil;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.PushThreadPool;
import com.yy.pushsvc.util.YYPushConsts;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class YYTokenUnBindHttp {
    private static int REPORT_FAILED;
    private static int REPORT_SUCCESS;
    private static int REPORT_TIMEOUT;
    private static final YYTokenUnBindHttp instance = null;
    public static String tag;
    private static volatile String uploadFailReason;
    private volatile Boolean isRunning;
    private volatile JSONObject mJsonData;
    private volatile String mUnBindFailedAccount;
    private String mUrl;

    private class ReportTask implements Runnable {
        private Context mContext;
        private String reposeContent;
        private JSONObject responseJsonObject;
        final /* synthetic */ YYTokenUnBindHttp this$0;

        ReportTask(YYTokenUnBindHttp r1, Context r2) {
            this.this$0 = r1;
            this.mContext = r2;
            YYTokenUnBindHttp.access$002("uploadInitState");
        }

        private boolean doSubmit() {
        L27:
            e = move-exception;
            e.printStackTrace();
            YYTokenUnBindHttp.access$002(e.toString());
            PushLog.inst().log(YYTokenUnBindHttp.tag + ".doSubmit, post failed " + e.toString());
            return false;
        L4:
            if (TokenStore.getInstance().getTokenID() != null) goto L6;
        L25:
            PushLog.inst().log(YYTokenUnBindHttp.tag + ".doSubmit yytoken is null");     // Catch: Exception -> L27
            YYTokenUnBindHttp.access$002("yyToken is null");     // Catch: Exception -> L27
            return false;
        L6:
            if (TokenStore.getInstance().getTokenID().equals("") == true) goto L25;
            if (YYTokenUnBindHttp.access$400(this.this$0).getString("tokenID") != null) goto L10;
        L11:
            YYTokenUnBindHttp.access$400(this.this$0).put("tokenID", TokenStore.getInstance().getTokenID());     // Catch: Exception -> L27
        L12:
            PushLog.inst().log(YYTokenUnBindHttp.tag + ".doSubmit yytoken is not null");     // Catch: Exception -> L27
            PushLog.inst().log(YYTokenUnBindHttp.tag + ".doSubmit start to upload");     // Catch: Exception -> L27
            long r3 = SystemClock.uptimeMillis();     // Catch: Exception -> L27
            PushHttpUtil.PushHttpResp r0 = PushHttpUtil.post(YYTokenUnBindHttp.access$500(this.this$0), YYTokenUnBindHttp.access$400(this.this$0).toString(), AppPushInfo.isTestEnv());     // Catch: Exception -> L27
            ApmReportTools.reportUnBindUid(SystemClock.uptimeMillis() - r3, r0.statusCode + "");     // Catch: Exception -> L27
            int r1 = r0.statusCode;     // Catch: Exception -> L27
            YYTokenUnBindHttp.access$002("httpStatusCode:" + r1 + ",reason:" + r0.reason);     // Catch: Exception -> L27
            if (r1 == 200) goto L16;
            PushLog.inst().log(YYTokenUnBindHttp.tag + ".doSubmit postfrom data error " + YYTokenUnBindHttp.access$000());     // Catch: Exception -> L27
            return false;
        L16:
            this.reposeContent = r0.result;     // Catch: Exception -> L27
            PushLog.inst().log(YYTokenUnBindHttp.tag + ".doSubmit, mResult.content = " + this.reposeContent);     // Catch: Exception -> L27
            String r2 = this.reposeContent;     // Catch: Exception -> L27
            if (r2 != null) goto L19;
        L23:
            YYTokenUnBindHttp.access$002("reposeContent is null or empty statusCode:" + r1);     // Catch: Exception -> L27
            return false;
        L19:
            if (r2.isEmpty() == true) goto L23;
            return true;
        L10:
            if (YYTokenUnBindHttp.access$400(this.this$0).getString("tokenID").equals("") == false) goto L12;
            goto L11
        }

        @Override // java.lang.Runnable
        public void run() {
            TokenStore.getInstance().removeBindInfo();
            Message r0 = new Message();
            r0.what = YYTokenUnBindHttp.access$100();
            int r1 = 5;
        L3:
            int r2 = -1;
            r1 = r1 - 1;
            if (r1 > 0) goto L6;
        L41:
        L29:
            e = move-exception;
            e.printStackTrace();
        L31:
            Boolean r3 = YYTokenUnBindHttp.access$700(this.this$0);
            monitor-enter(r3);
            YYTokenUnBindHttp.access$702(this.this$0, Boolean.FALSE);     // Catch: Throwable -> L36
            monitor-exit(r3);     // Catch: Throwable -> L36
            return;
        L36:
            th = move-exception;
            throw th;
        L13:
            if (r0.what == YYTokenUnBindHttp.access$200()) goto L15;
            YYTokenUnBindHttp r4 = this.this$0;     // Catch: Exception -> L29
            r4.saveUnBindFailedAccount(YYTokenUnBindHttp.access$400(r4).getString("account"));     // Catch: Exception -> L29
        L15:
            PushReporter.getInstance().uploadHttpResponseToHiido(this.mContext, r0.what, "AppUnBindResByHttpEventId", YYTokenUnBindHttp.access$000());     // Catch: Exception -> L29
            PushReporter r5 = PushReporter.getInstance();     // Catch: Exception -> L29
            Context r6 = this.mContext;     // Catch: Exception -> L29
            String r7 = YYTokenUnBindHttp.access$500(this.this$0);     // Catch: Exception -> L29
            if (r0.what != YYTokenUnBindHttp.access$200()) goto L18;
            boolean r8 = true;
        L19:
            r5.statHttpResponse(r6, r7, r8, YYTokenUnBindHttp.access$000());     // Catch: Exception -> L29
            if (r0.what != YYTokenUnBindHttp.access$200()) goto L22;
            this.responseJsonObject = new JSONObject(this.reposeContent);     // Catch: Exception -> L29
            YYTokenUnBindHttp.access$602(this.this$0, "");     // Catch: Exception -> L29
        L22:
            JSONObject r9 = this.responseJsonObject;     // Catch: Exception -> L29
            if (r9 != null) goto L25;
        L27:
            TokenStore.getInstance().dispatchUnBindRes(this.mContext, YYTokenUnBindHttp.access$400(this.this$0).getInt("appID"), YYTokenUnBindHttp.access$400(this.this$0).getString("account"), r2);     // Catch: Exception -> L29
            goto L31
        L25:
            if (r9.has("resCode") == false) goto L27;
            r2 = this.responseJsonObject.getInt("resCode");     // Catch: Exception -> L29
            goto L27
        L18:
            r8 = false;
            goto L19
        L6:
            if (doSubmit() == true) goto L7;
            r0.what = YYTokenUnBindHttp.access$300();     // Catch: InterruptedException -> L10
            Thread.sleep(((5 - r1) * 500) + AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);     // Catch: InterruptedException -> L10
        L10:
            e = move-exception;
            YYTokenUnBindHttp.access$002(e.getMessage());
            PushLog.inst().log(YYTokenUnBindHttp.tag + ".run sleep exception " + e.getMessage());
            goto L41
        L7:
            r0.what = YYTokenUnBindHttp.access$200();
            r0.obj = this.reposeContent;
            goto L41
        }
    }

    static {
        instance = new YYTokenUnBindHttp();
        tag = "YYTokenUnBindHttp";
        REPORT_SUCCESS = 0;
        REPORT_FAILED = 1;
        REPORT_TIMEOUT = 2;
    }

    private YYTokenUnBindHttp() {
        this.isRunning = Boolean.FALSE;
        this.mUnBindFailedAccount = "";
        this.mJsonData = new JSONObject();
    }

    static /* synthetic */ String access$000() {
        return uploadFailReason;
    }

    static /* synthetic */ String access$002(String r0) {
        uploadFailReason = r0;
        return r0;
    }

    static /* synthetic */ int access$100() {
        return REPORT_TIMEOUT;
    }

    static /* synthetic */ int access$200() {
        return REPORT_SUCCESS;
    }

    static /* synthetic */ int access$300() {
        return REPORT_FAILED;
    }

    static /* synthetic */ JSONObject access$400(YYTokenUnBindHttp r0) {
        return r0.mJsonData;
    }

    static /* synthetic */ String access$500(YYTokenUnBindHttp r0) {
        return r0.mUrl;
    }

    static /* synthetic */ String access$602(YYTokenUnBindHttp r0, String r1) {
        r0.mUnBindFailedAccount = r1;
        return r1;
    }

    static /* synthetic */ Boolean access$700(YYTokenUnBindHttp r0) {
        return r0.isRunning;
    }

    static /* synthetic */ Boolean access$702(YYTokenUnBindHttp r0, Boolean r1) {
        r0.isRunning = r1;
        return r1;
    }

    public static YYTokenUnBindHttp getinstance() {
        return instance;
    }

    private void setReportValue(Context r4, String r5) {
        PushLog.inst().log("YYTokenUnBindHttp.setReportValue, uid:" + r5);     // Catch: JSONException -> L4
        this.mJsonData.put("appID", AppPushInfo.getYYKey(r4));     // Catch: JSONException -> L4
        this.mJsonData.put("account", r5);     // Catch: JSONException -> L4
        this.mJsonData.put("ticket", AppPushInfo.getYYAuthTicket(r4));     // Catch: JSONException -> L4
        this.mJsonData.put("term", "1");     // Catch: JSONException -> L4
        this.mJsonData.put("multiBind", false);     // Catch: JSONException -> L4
        this.mJsonData.put("tokenID", TokenStore.getInstance().getTokenID());     // Catch: JSONException -> L4
        this.mJsonData.put("deviceID", com.yy.hiidostatis.inner.util.hdid.f.d(r4));     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        PushLog.inst().log("YYTokenUnBindHttp.setReportValue set json data exception " + e.getMessage());
    }

    private void setRequstUrl() {
        this.mUrl = YYPushConsts.getUnbindUrl();
    }

    public void asyncSubmitFrom(Context r3) {
        if (this.isRunning.booleanValue() == true) goto L6;
        PushThreadPool.getPool().execute(new ReportTask(this, r3));
        this.isRunning = Boolean.valueOf(!this.isRunning.booleanValue());
        return;
    }

    public String getUnBindFailedAccount() {
        return this.mUnBindFailedAccount;
    }

    public void saveUnBindFailedAccount(String r1) {
        this.mUnBindFailedAccount = r1;
    }

    public YYPushKitErrorCodes unBindAccount(Context r4, String r5) {
        if (r5 != null) goto L4;
    L14:
        PushLog.inst().log("YYTokenUnBindHttp.unBindAccount, can't bind null account");
        return YYPushKitErrorCodes.PARAM_ERROR;
    L4:
        if (r5.length() == 0) goto L14;
        if ("0".equals(r5) == true) goto L14;
        if (this.isRunning.booleanValue() == true) goto L11;
        setRequstUrl();
        setReportValue(r4, r5);
        getinstance().asyncSubmitFrom(r4);
        PushLog.inst().log("YYTokenUnBindHttp.unBindAccount, call asyncSubmitFrom, appid = " + AppPushInfo.getYYKey(r4) + ", account = " + r5);
        return YYPushKitErrorCodes.SUCCESS;
    L11:
        return YYPushKitErrorCodes.ON_PENDING;
    }
}
