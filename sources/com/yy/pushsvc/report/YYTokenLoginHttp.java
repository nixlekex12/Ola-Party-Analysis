package com.yy.pushsvc.report;

import android.content.Context;
import android.os.Build;
import android.os.Message;
import android.os.SystemClock;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.inmobi.commons.core.configs.AdConfig;
import com.yy.pushsvc.apm.ApmReportTools;
import com.yy.pushsvc.simplify.AppPushInfo;
import com.yy.pushsvc.simplify.TokenStore;
import com.yy.pushsvc.util.AppPackageUtil;
import com.yy.pushsvc.util.PushHttpUtil;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.PushThreadPool;
import com.yy.pushsvc.util.YYPushConsts;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class YYTokenLoginHttp {
    private static int REPORT_FAILED = 0;
    private static int REPORT_SUCCESS = 0;
    private static int REPORT_TIMEOUT = 0;
    private static String TAG = "YYTokenLoginHttp";
    private static final YYTokenLoginHttp instance = null;
    private static volatile String uploadFailReason;
    private volatile boolean isRunning;
    private volatile JSONObject mJsonData;
    private String mUrl;
    private String reposeContent;

    static {
        instance = new YYTokenLoginHttp();
        REPORT_SUCCESS = 0;
        REPORT_FAILED = 1;
        REPORT_TIMEOUT = 2;
    }

    private YYTokenLoginHttp() {
        this.mJsonData = new JSONObject();
    }

    private boolean doSubmit() {
        PushLog.inst().log(TAG + ".doSubmit start to upload");     // Catch: Exception -> L24
        long r2 = SystemClock.uptimeMillis();     // Catch: Exception -> L24
        PushHttpUtil.PushHttpResp r4 = PushHttpUtil.post(this.mUrl, this.mJsonData.toString(), AppPushInfo.isTestEnv());     // Catch: Exception -> L24
        ApmReportTools.reportLogin(SystemClock.uptimeMillis() - r2, r4.statusCode + "");     // Catch: Exception -> L24
        int r3 = r4.statusCode;     // Catch: Exception -> L24
        uploadFailReason = "httpStatusCode:" + r3 + ", reason:" + r4.reason;     // Catch: Exception -> L24
        if (r3 == 200) goto L7;
        PushLog.inst().log(TAG + ".doSubmit postfrom data error " + r3);     // Catch: Exception -> L24
        return false;
    L7:
        this.reposeContent = r4.result;     // Catch: Exception -> L24
        PushLog.inst().log(TAG + ".doSubmit, mResult.content = " + this.reposeContent);     // Catch: Exception -> L24
        String r5 = this.reposeContent;     // Catch: Exception -> L24
        if (r5 != null) goto L10;
    L22:
        uploadFailReason = "reposeContent is null or empty statusCode:" + r3;     // Catch: Exception -> L24
        return false;
    L10:
        if (r5.isEmpty() == true) goto L22;
        JSONObject r6 = new JSONObject(this.reposeContent);     // Catch: Exception -> L24
        if (r6.has("resCode") == false) goto L20;
        int r0 = r6.getInt("resCode");     // Catch: Exception -> L24
        if (r0 == 200) goto L28;
        PushLog.inst().log(TAG + ".doSubmit post from push server resCode:" + r0);     // Catch: Exception -> L24
        StringBuilder r7 = new StringBuilder();     // Catch: Exception -> L24
        r7.append("push server return resCode:");     // Catch: Exception -> L24
        r7.append(r0);     // Catch: Exception -> L24
        uploadFailReason = r7.toString();     // Catch: Exception -> L24
        if (r0 != 401) goto L19;
        PushLog.inst().log(TAG + ".doSubmit post from data errorcode is 401, remove yyToken from db");     // Catch: Exception -> L24
        TokenStore.getInstance().removeDeviceinfo();     // Catch: Exception -> L24
    L19:
        return false;
    L28:
        return true;
    L20:
        return true;
    L24:
        e = move-exception;
        uploadFailReason = e.toString();
        e.printStackTrace();
        PushLog.inst().log(TAG + ".doSubmit, post failed " + e.toString());
        return false;
    }

    public static YYTokenLoginHttp getinstance() {
        return instance;
    }

    private void setReportValue(Context r5) {
        PushLog.inst().log("YYTokenLoginHttp.setReportValue");     // Catch: JSONException -> L4
        JSONObject r0 = new JSONObject();     // Catch: JSONException -> L4
        r0.put("brand", Build.BRAND);     // Catch: JSONException -> L4
        r0.put("model", Build.MODEL);     // Catch: JSONException -> L4
        r0.put("android_sdk_ver", Build.VERSION.SDK);     // Catch: JSONException -> L4
        r0.put("sys_ver", Build.VERSION.RELEASE);     // Catch: JSONException -> L4
        r0.put("app_ver", AppPushInfo.getAppVersion());     // Catch: JSONException -> L4
        this.mJsonData.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, AppPushInfo.getYYKey(r5));     // Catch: JSONException -> L4
        this.mJsonData.put("sdkVer", AppPushInfo.getYYPushVersionNo());     // Catch: JSONException -> L4
        this.mJsonData.put("verify", "");     // Catch: JSONException -> L4
        this.mJsonData.put("hdid", com.yy.hiidostatis.inner.util.hdid.f.d(r5));     // Catch: JSONException -> L4
        this.mJsonData.put("macAddr", AppPackageUtil.getMac(r5));     // Catch: JSONException -> L4
        this.mJsonData.put("cliType", 0);     // Catch: JSONException -> L4
        this.mJsonData.put("tokenID", TokenStore.getInstance().getTokenID());     // Catch: JSONException -> L4
        this.mJsonData.put("deviceID", com.yy.hiidostatis.inner.util.hdid.f.d(r5));     // Catch: JSONException -> L4
        this.mJsonData.put("thirdtokenMask", String.valueOf(TokenStore.getInstance().getTokenMask()));     // Catch: JSONException -> L4
        this.mJsonData.put("deviceInfo", r0);     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        PushLog.inst().log("YYTokenLoginHttp.setReportValue set json data exception " + e.getMessage());
    }

    private void setRequstUrl() {
        this.mUrl = YYPushConsts.getLoginUrl();
    }

    public synchronized void registerYYPush(final Context r4) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.isRunning == false) goto L8;
        PushLog.inst().log(TAG + ".registerYYPush, has already registerYYPush.");     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L8:
        PushLog.inst().log(TAG + ".registerYYPush, begin to registerYYPush.");     // Catch: Throwable -> L11
        setRequstUrl();     // Catch: Throwable -> L11
        setReportValue(r4);     // Catch: Throwable -> L11
        PushLog.inst().log("YYTokenLoginHttp.registerYYPush, call syncSubmitFrom, appid = " + AppPushInfo.getYYKey(r4));     // Catch: Throwable -> L11
        PushThreadPool.getPool().execute(new AnonymousClass1(this, r4));     // Catch: Throwable -> L11
        monitor-exit(this);
    }

    public void syncSubmitFrom(Context r12) {
        if (this.isRunning == true) goto L55;
        boolean r3 = true;
        this.isRunning = true;
        uploadFailReason = "uploadInitState";
        Message r4 = new Message();
        r4.what = REPORT_TIMEOUT;
        int r5 = 5;
    L5:
        r5 = r5 - 1;
        if (r5 <= 0) goto L14;
        if (doSubmit() == true) goto L9;
        r4.what = REPORT_FAILED;     // Catch: InterruptedException -> L12
        Thread.sleep(((5 - r5) * 500) + AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);     // Catch: InterruptedException -> L12
    L12:
        e = move-exception;
        PushLog.inst().log(TAG + ".run sleep exception " + e.getMessage());
        goto L14
    L9:
        r4.what = REPORT_SUCCESS;
        r4.obj = this.reposeContent;
    L14:
        this.isRunning = false;
    L46:
        e = move-exception;
        e.printStackTrace();
        return;
    L16:
        if (this.reposeContent != null) goto L18;
        JSONObject r6 = this.mJsonData;     // Catch: Exception -> L46
    L20:
        if (r4.what == REPORT_SUCCESS) goto L22;
    L33:
        PushReporter.getInstance().uploadHttpResponseToHiido(r12, r4.what, "YyTokenResByHttpEventId", uploadFailReason);     // Catch: Exception -> L46
        PushReporter r2 = PushReporter.getInstance();     // Catch: Exception -> L46
        String r7 = this.mUrl;     // Catch: Exception -> L46
        if (r4.what == REPORT_SUCCESS) goto L37;
        r3 = false;
    L37:
        r2.statHttpResponse(r12, r7, r3, uploadFailReason);     // Catch: Exception -> L46
        if (r6.has("ctrlPolicy") == false) goto L44;
        JSONObject r1 = r6.getJSONObject("ctrlPolicy");     // Catch: Exception -> L46
        if (r1.has("JiGuangPushSwitch") == false) goto L42;
        String r0 = String.valueOf(r1.getBoolean("JiGuangPushSwitch"));     // Catch: Exception -> L46
        PushLog.inst().log(TAG + ".syncSubmitFrom JiGuangPushSwitch:" + r0);     // Catch: Exception -> L46
        TokenStore.getInstance().saveJiGuangPushSwitchToDb(r12, r0);     // Catch: Exception -> L46
        return;
    L42:
        PushLog r13 = PushLog.inst();     // Catch: Exception -> L46
        String r8 = TAG + ".syncSubmitFrom jsonData ctrlPolicy has no JiGuangPushSwitch";     // Catch: Exception -> L46
    L43:
        r13.log(r8);     // Catch: Exception -> L46
        return;
    L44:
        r13 = PushLog.inst();     // Catch: Exception -> L46
        r8 = TAG + ".syncSubmitFrom jsonData  has no ctrlPolicy";     // Catch: Exception -> L46
        goto L43
    L22:
        if (YYSetTagHttp.getInstance().getPostFailTag() == null) goto L25;
        YYSetTagHttp.getInstance().setTag(r12.getApplicationContext(), YYSetTagHttp.getInstance().getPostFailTag(), YYSetTagHttp.getInstance().getAppendValue());     // Catch: Exception -> L46
    L25:
        if (YYDelTagHttp.getInstance().getPostFailTag() == null) goto L27;
        YYDelTagHttp.getInstance().delTag(r12.getApplicationContext(), YYDelTagHttp.getInstance().getPostFailTag());     // Catch: Exception -> L46
    L27:
        TokenStore.getInstance().dispatchToken(r12, "yypush", r6.getString("tokenID"));     // Catch: Exception -> L46
        if (r6.has("tokenID") == true) goto L30;
    L32:
        PushLog.inst().log(TAG + ".syncSubmitFrom do not need save yyToken");     // Catch: Exception -> L46
        goto L33
    L30:
        if (TokenStore.getInstance().getTokenID().equals(r6.getString("tokenID")) == true) goto L32;
        TokenStore.getInstance().saveYYTokenToDb(r12, r6.getString("tokenID"));     // Catch: Exception -> L46
        goto L33
    L18:
        r6 = new JSONObject(this.reposeContent);     // Catch: Exception -> L46
        goto L20
    }
}
