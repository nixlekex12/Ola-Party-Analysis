package com.yy.pushsvc.report;

import android.content.Context;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.inmobi.commons.core.configs.AdConfig;
import com.xiaomi.mipush.sdk.MiPushClient;
import com.yy.pushsvc.YYPush;
import com.yy.pushsvc.apm.ApmReportTools;
import com.yy.pushsvc.receiver.YYPushKitErrorCodes;
import com.yy.pushsvc.simplify.AppPushInfo;
import com.yy.pushsvc.simplify.PushDBHelper;
import com.yy.pushsvc.simplify.TokenStore;
import com.yy.pushsvc.thirdparty.ThirdPartyPushType;
import com.yy.pushsvc.util.PushHttpUtil;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.PushThreadPool;
import com.yy.pushsvc.util.YYPushConsts;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class YYTokenBindHttp {
    private static int REPORT_FAILED;
    private static int REPORT_SUCCESS;
    private static int REPORT_TIMEOUT;
    private static final YYTokenBindHttp instance = null;
    public static String tag;
    private static volatile String uploadFailReason;
    private Boolean isRunning;
    private volatile String mBindFailedAccount;
    private volatile JSONObject mJsonData;
    private String mUrl;

    private class ReportTask implements Runnable {
        private PushDBHelper.PushAccountInfo mAccountInfo;
        private Context mContext;
        private String reposeContent;
        private JSONObject responseJsonObject;
        final /* synthetic */ YYTokenBindHttp this$0;

        ReportTask(YYTokenBindHttp r1, Context r2, PushDBHelper.PushAccountInfo r3) {
            this.this$0 = r1;
            new PushDBHelper.PushAccountInfo();
            this.mContext = r2;
            this.mAccountInfo = r3;
            YYTokenBindHttp.access$002("uploadInitState");
        }

        private boolean doSubmit() {
        L19:
            e = move-exception;
            YYTokenBindHttp.access$002(e.toString());
            e.printStackTrace();
            PushLog.inst().log(YYTokenBindHttp.tag + ".doSubmit, post failed " + e.toString());
            return false;
        L4:
            if (YYTokenBindHttp.access$800(this.this$0) == true) goto L6;
            return false;
        L6:
            PushLog.inst().log(YYTokenBindHttp.tag + ".doSubmit start to upload");     // Catch: Exception -> L19
            long r1 = SystemClock.uptimeMillis();     // Catch: Exception -> L19
            PushHttpUtil.PushHttpResp r3 = PushHttpUtil.post(YYTokenBindHttp.access$500(this.this$0), YYTokenBindHttp.access$400(this.this$0).toString(), AppPushInfo.isTestEnv());     // Catch: Exception -> L19
            ApmReportTools.reportBindUid(SystemClock.uptimeMillis() - r1, r3.statusCode + "");     // Catch: Exception -> L19
            int r2 = r3.statusCode;     // Catch: Exception -> L19
            YYTokenBindHttp.access$002("httpStatusCode:" + r2 + ", reason:" + r3.reason);     // Catch: Exception -> L19
            if (r2 == 200) goto L10;
            PushLog.inst().log(YYTokenBindHttp.tag + ".doSubmit postfrom data error " + YYTokenBindHttp.access$000());     // Catch: Exception -> L19
            return false;
        L10:
            this.reposeContent = r3.result;     // Catch: Exception -> L19
            PushLog.inst().log(YYTokenBindHttp.tag + ".doSubmit, mResult.content = " + this.reposeContent);     // Catch: Exception -> L19
            String r4 = this.reposeContent;     // Catch: Exception -> L19
            if (r4 != null) goto L13;
        L17:
            YYTokenBindHttp.access$002("reposeContent is null or empty statusCode:" + r2);     // Catch: Exception -> L19
            return false;
        L13:
            if (r4.isEmpty() == true) goto L17;
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            TokenStore.getInstance().saveBindInfo(this.mAccountInfo);
            Message r0 = new Message();
            r0.what = YYTokenBindHttp.access$100();
            int r1 = 5;
        L3:
            int r2 = -1;
            r1 = r1 - 1;
            if (r1 > 0) goto L6;
        L53:
        L39:
            e = move-exception;
            e.printStackTrace();
        L41:
            Boolean r3 = YYTokenBindHttp.access$700(this.this$0);
            monitor-enter(r3);
            YYTokenBindHttp.access$702(this.this$0, Boolean.FALSE);     // Catch: Throwable -> L46
            monitor-exit(r3);     // Catch: Throwable -> L46
            return;
        L46:
            th = move-exception;
            throw th;
        L13:
            if (r0.what == YYTokenBindHttp.access$200()) goto L15;
            YYTokenBindHttp r4 = this.this$0;     // Catch: Exception -> L39
            r4.saveBindFailedAccount(YYTokenBindHttp.access$400(r4).getString("account"));     // Catch: Exception -> L39
        L15:
            PushReporter.getInstance().uploadHttpResponseToHiido(this.mContext, r0.what, "AppBindResByHttpEventId", YYTokenBindHttp.access$000());     // Catch: Exception -> L39
            PushReporter r5 = PushReporter.getInstance();     // Catch: Exception -> L39
            Context r6 = this.mContext;     // Catch: Exception -> L39
            String r7 = YYTokenBindHttp.access$500(this.this$0);     // Catch: Exception -> L39
            if (r0.what != YYTokenBindHttp.access$200()) goto L18;
            boolean r8 = true;
        L19:
            r5.statHttpResponse(r6, r7, r8, YYTokenBindHttp.access$000());     // Catch: Exception -> L39
            if (r0.what != YYTokenBindHttp.access$200()) goto L22;
            this.responseJsonObject = new JSONObject(this.reposeContent);     // Catch: Exception -> L39
            YYTokenBindHttp.access$602(this.this$0, "");     // Catch: Exception -> L39
        L22:
            JSONObject r9 = this.responseJsonObject;     // Catch: Exception -> L39
            if (r9 != null) goto L25;
        L27:
            JSONObject r10 = this.responseJsonObject;     // Catch: Exception -> L39
            if (r10 != null) goto L30;
        L37:
            TokenStore.getInstance().dispatchBindRes(this.mContext, YYTokenBindHttp.access$400(this.this$0).getInt("appID"), YYTokenBindHttp.access$400(this.this$0).getString("account"), r2);     // Catch: Exception -> L39
            goto L41
        L30:
            if (r10.has("tokenID") == false) goto L37;
            String r11 = this.responseJsonObject.getString("tokenID");     // Catch: Exception -> L39
            if (TextUtils.isEmpty(r11) == false) goto L34;
        L36:
            PushLog.inst().log("YYTokenBindHttp.run has already got yyToken do not need save yyToken");     // Catch: Exception -> L39
            goto L37
        L34:
            if (r11.equals(TokenStore.getInstance().getTokenID()) == true) goto L36;
            TokenStore.getInstance().saveYYTokenToDb(this.mContext, r11);     // Catch: Exception -> L39
            goto L37
        L25:
            if (r9.has("resCode") == false) goto L27;
            r2 = this.responseJsonObject.getInt("resCode");     // Catch: Exception -> L39
            goto L27
        L18:
            r8 = false;
            goto L19
        L6:
            if (doSubmit() == true) goto L7;
            r0.what = YYTokenBindHttp.access$300();     // Catch: InterruptedException -> L10
            Thread.sleep(((5 - r1) * 500) + AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);     // Catch: InterruptedException -> L10
        L10:
            e = move-exception;
            YYTokenBindHttp.access$002(e.getMessage());
            PushLog.inst().log(YYTokenBindHttp.tag + ".run sleep exception " + e.getMessage());
            goto L53
        L7:
            r0.what = YYTokenBindHttp.access$200();
            r0.obj = this.reposeContent;
            goto L53
        }
    }

    static {
        instance = new YYTokenBindHttp();
        tag = "YYTokenBindHttp";
        REPORT_SUCCESS = 0;
        REPORT_FAILED = 1;
        REPORT_TIMEOUT = 2;
    }

    private YYTokenBindHttp() {
        this.isRunning = Boolean.FALSE;
        this.mBindFailedAccount = "";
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

    static /* synthetic */ JSONObject access$400(YYTokenBindHttp r0) {
        return r0.mJsonData;
    }

    static /* synthetic */ String access$500(YYTokenBindHttp r0) {
        return r0.mUrl;
    }

    static /* synthetic */ String access$602(YYTokenBindHttp r0, String r1) {
        r0.mBindFailedAccount = r1;
        return r1;
    }

    static /* synthetic */ Boolean access$700(YYTokenBindHttp r0) {
        return r0.isRunning;
    }

    static /* synthetic */ Boolean access$702(YYTokenBindHttp r0, Boolean r1) {
        r0.isRunning = r1;
        return r1;
    }

    static /* synthetic */ boolean access$800(YYTokenBindHttp r0) {
        return r0.isTokenValid();
    }

    private PushDBHelper.PushAccountInfo getBindInfo(Context r3, String r4, String r5, String r6) {
        PushDBHelper.PushAccountInfo r0 = new PushDBHelper.PushAccountInfo();
        r0.mAppID = AppPushInfo.getYYKey(r3);
        r0.mAppver = AppPushInfo.getAppVersion();
        r0.mTicket = AppPushInfo.getYYAuthTicket(r3).getBytes();
        r0.mMulti = false;
        r0.mSysToken = r5.getBytes();
        r0.mThirdToken = r6.getBytes();
        r0.mAccount = r4;
        return r0;
    }

    public static YYTokenBindHttp getinstance() {
        return instance;
    }

    private boolean isTokenValid() {
    L32:
        e = move-exception;
        PushLog.inst().log(tag + ".isTokenValid exception:" + e.toString());
        return false;
    L5:
        if (TokenStore.getInstance().getTokenID() != null) goto L7;
    L15:
        PushLog r2 = PushLog.inst();     // Catch: Exception -> L32
        String r4 = tag + ".isTokenValid yytoken is null";     // Catch: Exception -> L32
    L14:
        r2.log(r4);     // Catch: Exception -> L32
        if (TokenStore.getInstance().getFcmToken().equals("") == true) goto L24;
        if (this.mJsonData.getString("thirdtokenNonSys").equals("") == false) goto L21;
        this.mJsonData.put("thirdtokenNonSys", TokenStore.getInstance().getFcmToken());     // Catch: Exception -> L32
    L21:
        PushLog.inst().log(tag + ".isTokenValid fcmToken is not empty");     // Catch: Exception -> L32
        return true;
    L24:
        if (TokenStore.getInstance().getSysToken().equals("") == false) goto L26;
        PushLog.inst().log(tag + ".isTokenValid fcm token and sysToken are empty");     // Catch: Exception -> L32
        uploadFailReason = "sysToken and fcmToken are empty";     // Catch: Exception -> L32
        return false;
    L26:
        if (this.mJsonData.getString("thirdtokenSys").equals("") == false) goto L28;
        this.mJsonData.put("thirdtokenSys", TokenStore.getInstance().getSysToken());     // Catch: Exception -> L32
    L28:
        PushLog.inst().log(tag + ".isTokenValid fcm token is empty and sysToken is not empty");     // Catch: Exception -> L32
        return true;
    L7:
        if (TokenStore.getInstance().getTokenID().equals("") == true) goto L15;
        if (this.mJsonData.getString("tokenID") != null) goto L11;
    L12:
        this.mJsonData.put("tokenID", TokenStore.getInstance().getTokenID());     // Catch: Exception -> L32
    L13:
        r2 = PushLog.inst();     // Catch: Exception -> L32
        r4 = tag + ".isTokenValid yytoken is not null";     // Catch: Exception -> L32
        goto L14
    L11:
        if (this.mJsonData.getString("tokenID").equals("") == false) goto L13;
        goto L12
    }

    private void setRequstUrl() {
        this.mUrl = YYPushConsts.getBindUrl();
    }

    public void asyncSubmitFrom(Context r4, PushDBHelper.PushAccountInfo r5) {
        Boolean r0 = this.isRunning;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.isRunning.booleanValue() == true) goto L11;
        PushThreadPool.getPool().execute(new ReportTask(this, r4, r5));     // Catch: Throwable -> L13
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

    public YYPushKitErrorCodes bindAccount(Context r4, String r5) {
        Boolean r0 = this.isRunning;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.isRunning.booleanValue() == false) goto L9;
        YYPushKitErrorCodes r6 = YYPushKitErrorCodes.ON_PENDING;     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r6;
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L12
        String r1 = TokenStore.getInstance().getSysToken();
        String r2 = TokenStore.getInstance().getFcmToken();
        getinstance().setRequstUrl();
        setReportValue(r4, r5, r1, r2);
        asyncSubmitFrom(r4, getBindInfo(r4, r5, r1, r2));
        PushLog.inst().log("YYTokenBindHttp.bindAccount, call asyncSubmitFrom, appid = " + AppPushInfo.getYYKey(r4) + ", account = " + r5);
        return YYPushKitErrorCodes.SUCCESS;
    }

    public String getBindFailedAccount() {
        return this.mBindFailedAccount;
    }

    public void saveBindFailedAccount(String r1) {
        this.mBindFailedAccount = r1;
    }

    public void setReportValue(Context r4, String r5, String r6, String r7) {
        PushLog.inst().log("YYTokenBindHttp.setReportValue, uid:" + r5);     // Catch: JSONException -> L11
        this.mJsonData.put("appID", AppPushInfo.getYYKey(r4));     // Catch: JSONException -> L11
        this.mJsonData.put("account", r5);     // Catch: JSONException -> L11
        this.mJsonData.put("ticket", AppPushInfo.getYYAuthTicket(r4));     // Catch: JSONException -> L11
        this.mJsonData.put("sdkVer", String.valueOf(AppPushInfo.getYYPushVersionNo()));     // Catch: JSONException -> L11
        this.mJsonData.put("appVer", AppPushInfo.getAppVersion());     // Catch: JSONException -> L11
        this.mJsonData.put("term", "1");     // Catch: JSONException -> L11
        this.mJsonData.put("multiBind", false);     // Catch: JSONException -> L11
        this.mJsonData.put("tokenID", TokenStore.getInstance().getTokenID());     // Catch: JSONException -> L11
        this.mJsonData.put("deviceID", com.yy.hiidostatis.inner.util.hdid.f.d(r4));     // Catch: JSONException -> L11
        this.mJsonData.put("hdid", com.yy.hiidostatis.inner.util.hdid.f.d(r4));     // Catch: JSONException -> L11
        this.mJsonData.put("macAddr", TokenStore.getInstance().getMacAddr());     // Catch: JSONException -> L11
        this.mJsonData.put("thirdtokenSys", r6);     // Catch: JSONException -> L11
        this.mJsonData.put("thirdtokenNonSys", r7);     // Catch: JSONException -> L11
        this.mJsonData.put("thirdtokenMask", String.valueOf(TokenStore.getInstance().getTokenMask()));     // Catch: JSONException -> L11
        Map<String, String> r8 = TokenStore.getInstance().getTokens();     // Catch: JSONException -> L11
        JSONArray r9 = new JSONArray();     // Catch: JSONException -> L11
        Iterator<Map.Entry<String, String>> r10 = r8.entrySet().iterator();     // Catch: JSONException -> L11
    L4:
        if (r10.hasNext() == false) goto L9;
        Map.Entry<String, String> r11 = r10.next();     // Catch: JSONException -> L11
        JSONObject r12 = new JSONObject();     // Catch: JSONException -> L11
        r12.put("type", ThirdPartyPushType.toMask(r11.getKey()));     // Catch: JSONException -> L11
        r12.put("token", r11.getValue());     // Catch: JSONException -> L11
        if (TextUtils.equals(r11.getKey(), "Xiaomi") == false) goto L8;
        r12.put("region", MiPushClient.getAppRegion(YYPush.getInstance().getContext()));     // Catch: JSONException -> L11
    L8:
        r9.put(r12);     // Catch: JSONException -> L11
        goto L4
    L9:
        this.mJsonData.put("thirdToken", r9);     // Catch: JSONException -> L11
        return;
    L11:
        e = move-exception;
        PushLog.inst().log("YYTokenBindHttp.setReportValue set json data exception " + e.getMessage());
    }
}
