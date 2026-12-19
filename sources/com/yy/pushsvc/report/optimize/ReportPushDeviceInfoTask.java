package com.yy.pushsvc.report.optimize;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.firebase.messaging.FirebaseMessaging;
import com.xiaomi.mipush.sdk.MiPushClient;
import com.yy.hiidostatis.inner.util.hdid.f;
import com.yy.pushsvc.YYPush;
import com.yy.pushsvc.apm.ApmReportTools;
import com.yy.pushsvc.report.PushReporter;
import com.yy.pushsvc.simplify.AppPushInfo;
import com.yy.pushsvc.simplify.TokenStore;
import com.yy.pushsvc.thirdparty.ThirdPartyPushType;
import com.yy.pushsvc.util.AppPackageUtil;
import com.yy.pushsvc.util.PushHttpUtil;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.YYPushConsts;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class ReportPushDeviceInfoTask implements Runnable {
    private String failReason;
    private int reportState;

    public ReportPushDeviceInfoTask() {
    }

    static /* synthetic */ int access$000(ReportPushDeviceInfoTask r0) {
        return r0.reportState;
    }

    static /* synthetic */ int access$002(ReportPushDeviceInfoTask r0, int r1) {
        r0.reportState = r1;
        return r1;
    }

    static /* synthetic */ boolean access$100(ReportPushDeviceInfoTask r0) {
        return r0.doSubmit();
    }

    static /* synthetic */ String access$200(ReportPushDeviceInfoTask r0) {
        return r0.getRequestUrl();
    }

    static /* synthetic */ String access$300(ReportPushDeviceInfoTask r0) {
        return r0.failReason;
    }

    private PushHttpUtil.PushHttpResp buildRequest(JSONArray r7) throws IOException, JSONException {
        JSONObject r0 = new JSONObject();
        Context r1 = YYPush.getInstance().getContext();
        String r2 = f.d(r1);
        PushLog.inst().log("YYPushDeviceInfoHttp.setReportValue hdid:" + r2);
        r0.put("appID", AppPushInfo.getYYKey(r1));
        r0.put("tokenID", TokenStore.getInstance().getTokenID());
        r0.put("ticket", AppPushInfo.getYYAuthTicket(r1));
        r0.put("sdkVer", AppPushInfo.getYYPushVersionNo());
        r0.put("appVer", AppPushInfo.getAppVersion());
        r0.put("sysVer", Build.VERSION.RELEASE);
        r0.put("brand", Build.BRAND);
        r0.put("model", Build.MODEL);
        r0.put("deviceID", f.d(r1));
        r0.put("macAddr", AppPackageUtil.getMac(r1));
        r0.put("hdid", r2);
        r0.put("term", "1");
        r0.put("thirdToken", r7);
        if (TokenStore.getInstance().getTokenID() != null) goto L5;
    L10:
        PushLog.inst().log("ReportPushDeviceInfoTask.doSubmit params=" + r0.toString());
        long r3 = SystemClock.uptimeMillis();
        PushHttpUtil.PushHttpResp r8 = PushHttpUtil.post(getRequestUrl(), r0.toString(), AppPushInfo.isTestEnv());
        ApmReportTools.reportRegToken(SystemClock.uptimeMillis() - r3, r8.statusCode + "");
        return r8;
    L5:
        if (TokenStore.getInstance().getTokenID().equals("") == true) goto L10;
        if (r0.optString("tokenID").equals("") == false) goto L9;
        r0.put("tokenID", TokenStore.getInstance().getTokenID());
    L9:
        PushLog.inst().log("ReportPushDeviceInfoTask.doSubmit yytoken is not null");
        goto L10
    }

    private boolean doSubmit() {
        JSONArray r2 = new JSONArray();     // Catch: Exception -> L39
        Iterator<Map.Entry<String, TokenInfo>> r3 = ReportTokenRequestManager.getInstance().getTokens().entrySet().iterator();     // Catch: Exception -> L39
    L6:
        if (r3.hasNext() == false) goto L12;
        Map.Entry<String, TokenInfo> r4 = r3.next();     // Catch: Exception -> L39
        JSONObject r6 = new JSONObject();     // Catch: Exception -> L39
        r6.putOpt("token", r4.getValue().getToken());     // Catch: Exception -> L39
        r6.putOpt("type", Integer.valueOf(ThirdPartyPushType.toMask(r4.getKey())));     // Catch: Exception -> L39
        if (TextUtils.equals("Xiaomi", r4.getValue().getType()) == false) goto L10;
        r6.put("region", MiPushClient.getAppRegion(YYPush.getInstance().getContext()));     // Catch: Exception -> L39
    L10:
        r2.put(r6);     // Catch: Exception -> L39
        goto L6
    L12:
        if (r2.length() != 0) goto L15;
        PushLog.inst().log("ReportPushDeviceInfoTask.doSubmit has no thirdparty token, do not upload");     // Catch: Exception -> L39
        this.failReason = "has no thirdParty token";     // Catch: Exception -> L39
        return false;
    L15:
        PushHttpUtil.PushHttpResp r5 = buildRequest(r2);     // Catch: Exception -> L39
        int r7 = r5.statusCode;     // Catch: Exception -> L39
        String r8 = r5.result;     // Catch: Exception -> L39
        this.failReason = "httpStatusCode:" + r7 + ", reason:" + r5.reason;     // Catch: Exception -> L39
        if (r7 == 200) goto L42;
        PushLog.inst().log("ReportPushDeviceInfoTask.doSubmit postfrom data error " + r7);     // Catch: Exception -> L39
        ReportTokenRequestManager.getInstance().updateAllTokenState(Boolean.FALSE);     // Catch: Exception -> L39
        return false;
    L42:
        JSONObject r9 = new JSONObject(r8);     // Catch: Throwable -> L28
        if (r9.has("thirdToken") == false) goto L30;
        JSONArray r10 = new JSONArray(r9.getString("thirdToken"));     // Catch: Throwable -> L28
        int r0 = 0;
    L23:
        if (r0 >= r10.length()) goto L30;
        JSONObject r11 = (JSONObject) r10.get(r0);     // Catch: Throwable -> L28
        if (r11.has("type") == false) goto L27;
        int r12 = r11.getInt("type");     // Catch: Throwable -> L28
        ReportTokenRequestManager.getInstance().setTokenState(ThirdPartyPushType.toChannel(r12), Boolean.TRUE);     // Catch: Throwable -> L28
        reportEvent(2, ThirdPartyPushType.toChannel(r12));     // Catch: Throwable -> L28
    L27:
        r0 = r0 + 1;
    L30:
        PushLog.inst().log("ReportPushDeviceInfoTask.doSubmit result content:" + r8);     // Catch: Exception -> L39
        if (r8 != null) goto L33;
    L37:
        this.failReason = "reposeContent is null or empty";     // Catch: Exception -> L39
        return false;
    L33:
        if (r8.isEmpty() == true) goto L37;
        return true;
    L28:
        th = move-exception;
        this.failReason = th.toString();     // Catch: Exception -> L39
    L39:
        e = move-exception;
        this.failReason = e.toString();
        PushLog.inst().log("ReportPushDeviceInfoTask.doSubmit exception:" + e);
        return false;
    }

    private String getRequestUrl() {
        return YYPushConsts.getTokenUrl();
    }

    public static void reportEvent(int r10, String r11) {
        byte r3 = 0;
        String r9 = "";
        if (r10 != 1) goto L28;
        r11.hashCode();
        switch(r11.hashCode()) {
            case -1675632421: goto L20;
            case 69424: goto L16;
            case 2432928: goto L12;
            case 2141820391: goto L8;
            default: goto L6;
        };
    L6:
        r3 = -1;
    L22:
        switch(r3) {
            case 0: goto L27;
            case 1: goto L26;
            case 2: goto L25;
            case 3: goto L24;
            default: goto L78;
        };
    L24:
        r9 = "report_huawei_token";
        goto L78
    L25:
        r9 = "report_oppo_token";
        goto L78
    L26:
        r9 = "report_fcm_token";
        goto L78
    L27:
        r9 = "report_xiaomi_token";
    L78:
        PushReporter.getInstance().reportNotificationEventToHiido(YYPush.getInstance().getContext(), r9, Build.MANUFACTURER, null);
        return;
    L8:
        if (r11.equals("HUAWEI") == false) goto L6;
        r3 = 3;
        goto L22
    L12:
        if (r11.equals("OPPO") == false) goto L6;
        r3 = 2;
        goto L22
    L16:
        if (r11.equals(FirebaseMessaging.INSTANCE_ID_SCOPE) == false) goto L6;
        r3 = 1;
        goto L22
    L20:
        if (r11.equals("Xiaomi") == true) goto L22;
    L28:
        if (r10 != 2) goto L53;
        r11.hashCode();
        switch(r11.hashCode()) {
            case -1675632421: goto L45;
            case 69424: goto L41;
            case 2432928: goto L37;
            case 2141820391: goto L33;
            default: goto L31;
        };
    L31:
        r3 = -1;
    L47:
        switch(r3) {
            case 0: goto L52;
            case 1: goto L51;
            case 2: goto L50;
            case 3: goto L49;
            default: goto L78;
        };
    L49:
        r9 = "report_huawei_token_success";
        goto L78
    L50:
        r9 = "report_oppo_token_success";
        goto L78
    L51:
        r9 = "report_fcm_token_success";
        goto L78
    L52:
        r9 = "report_xiaomi_token_success";
        goto L78
    L33:
        if (r11.equals("HUAWEI") == false) goto L31;
        r3 = 3;
        goto L47
    L37:
        if (r11.equals("OPPO") == false) goto L31;
        r3 = 2;
        goto L47
    L41:
        if (r11.equals(FirebaseMessaging.INSTANCE_ID_SCOPE) == false) goto L31;
        r3 = 1;
        goto L47
    L45:
        if (r11.equals("Xiaomi") == true) goto L47;
    L53:
        if (r10 != 3) goto L78;
        r11.hashCode();
        switch(r11.hashCode()) {
            case -1675632421: goto L70;
            case 69424: goto L66;
            case 2432928: goto L62;
            case 2141820391: goto L58;
            default: goto L56;
        };
    L56:
        r3 = -1;
    L72:
        switch(r3) {
            case 0: goto L77;
            case 1: goto L76;
            case 2: goto L75;
            case 3: goto L74;
            default: goto L78;
        };
    L74:
        r9 = "report_huawei_token_failure";
        goto L78
    L75:
        r9 = "report_oppo_token_failure";
        goto L78
    L76:
        r9 = "report_fcm_token_failure";
        goto L78
    L77:
        r9 = "report_xiaomi_token_failure";
        goto L78
    L58:
        if (r11.equals("HUAWEI") == false) goto L56;
        r3 = 3;
        goto L72
    L62:
        if (r11.equals("OPPO") == false) goto L56;
        r3 = 2;
        goto L72
    L66:
        if (r11.equals(FirebaseMessaging.INSTANCE_ID_SCOPE) == false) goto L56;
        r3 = 1;
        goto L72
    L70:
        if (r11.equals("Xiaomi") == true) goto L72;
        goto L72
    }

    @Override // java.lang.Runnable
    public void run() {
        final AtomicInteger r0 = new AtomicInteger(0);     // Catch: Throwable -> L10
        Iterator<Map.Entry<String, TokenInfo>> r1 = ReportTokenRequestManager.getInstance().getTokens().entrySet().iterator();     // Catch: Throwable -> L10
    L4:
        if (r1.hasNext() == false) goto L8;
        Map.Entry<String, TokenInfo> r2 = r1.next();     // Catch: Throwable -> L10
        if (r2.getValue().isHasUploaded() == true) goto L4;
        reportEvent(1, r2.getValue().getType());     // Catch: Throwable -> L10
        goto L4
    L8:
        ThreadQueueManager.getInstance().post(new AnonymousClass1(this, r0));     // Catch: Throwable -> L10
        return;
    }
}
