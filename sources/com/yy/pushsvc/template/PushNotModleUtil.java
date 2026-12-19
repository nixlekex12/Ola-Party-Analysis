package com.yy.pushsvc.template;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.pushsvc.BuildConfig;
import com.yy.pushsvc.apm.ApmReportTools;
import com.yy.pushsvc.report.PushReporter;
import com.yy.pushsvc.simplify.AppPushInfo;
import com.yy.pushsvc.util.NetUtil;
import com.yy.pushsvc.util.PushHttpUtil;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.PushThreadPool;
import com.yy.pushsvc.util.YYPushConsts;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class PushNotModleUtil {
    private static volatile PushNotModleUtil instance;
    private Context context;
    private String mUrl;
    private String uploadFailReason;

    /* JADX INFO: renamed from: com.yy.pushsvc.template.PushNotModleUtil$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private class ModleRunnable implements Runnable {
        final /* synthetic */ PushNotModleUtil this$0;

        private ModleRunnable(PushNotModleUtil r1) {
            this.this$0 = r1;
        }

        /* synthetic */ ModleRunnable(PushNotModleUtil r1, AnonymousClass1 r2) {
            this(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean r0 = true;
            boolean r1 = false;
            PushNotModleUtil.access$100(this.this$0);     // Catch: Throwable -> L34 Exception -> L36
            if (NetUtil.isNetworkAvailable(PushNotModleUtil.access$200(this.this$0)) == true) goto L8;
            PushNotModleUtil.access$302(this.this$0, "network is disable");     // Catch: Exception -> L36 Throwable -> L40
        L6:
            PushReporter.getInstance().statHttpResponse(PushNotModleUtil.access$200(this.this$0), PushNotModleUtil.access$400(this.this$0), false, PushNotModleUtil.access$300(this.this$0));
            return;
        L8:
            boolean r2 = AppPushInfo.isTestEnv();     // Catch: Throwable -> L34 Exception -> L36
            PushNotModleUtil.access$402(this.this$0, PushNotModleUtil.access$400(this.this$0) + "?appId=" + TemplateManager.getInstance().getConfig().getEfoxAppid() + "&version=1&sdkver=" + BuildConfig.VERSION_NAME);     // Catch: Throwable -> L34 Exception -> L36
            PushLog.inst().log("PushNotModleUtilModleRunnable,mUrl = " + PushNotModleUtil.access$400(this.this$0) + ",isTest = " + r2);     // Catch: Throwable -> L34 Exception -> L36
            long r3 = SystemClock.uptimeMillis();     // Catch: Throwable -> L34 Exception -> L36
            PushHttpUtil.PushHttpResp r4 = PushHttpUtil.get(PushNotModleUtil.access$400(this.this$0), r2);     // Catch: Throwable -> L34 Exception -> L36
            ApmReportTools.reportTemplate(SystemClock.uptimeMillis() - r3, r4.statusCode + "");     // Catch: Throwable -> L34 Exception -> L36
            int r5 = r4.statusCode;     // Catch: Throwable -> L34 Exception -> L36
            PushNotModleUtil.access$302(this.this$0, "httpStatusCode:" + r5 + ", reason:" + r4.reason);     // Catch: Throwable -> L34 Exception -> L36
            if (r4.isSucceed() == true) goto L12;
            PushLog.inst().log("PushNotModleUtil.ModleRunnable getAppTemplatesInfo  error " + r5);     // Catch: Exception -> L36 Throwable -> L40
            goto L6
        L12:
            String r6 = r4.result;     // Catch: Throwable -> L34 Exception -> L36
            PushLog.inst().log("PushNotModleUtil.ModleRunnable, mResult.content = " + r6);     // Catch: Throwable -> L34 Exception -> L36
            if (r6 != null) goto L15;
        L31:
            PushNotModleUtil.access$302(this.this$0, "reposeContent is null or empty statusCode:" + r5);     // Catch: Exception -> L36 Throwable -> L40
            r0 = false;
        L33:
            PushReporter.getInstance().statHttpResponse(PushNotModleUtil.access$200(this.this$0), PushNotModleUtil.access$400(this.this$0), r0, PushNotModleUtil.access$300(this.this$0));
            return;
        L15:
            if (r6.isEmpty() == true) goto L31;
            JSONObject r7 = new JSONObject(r6);     // Catch: Throwable -> L34 Exception -> L36
            int r8 = r7.getInt("code");     // Catch: Throwable -> L34 Exception -> L36
            String r9 = r7.getString(RemoteMessageConst.MessageBody.MSG);     // Catch: Throwable -> L34 Exception -> L36
            if (r8 != 0) goto L29;
            JSONObject r10 = r7.optJSONObject(RemoteMessageConst.DATA);     // Catch: Throwable -> L34 Exception -> L36
            if (r10 == null) goto L33;
            JSONArray r11 = r10.optJSONArray("templates");     // Catch: Throwable -> L34 Exception -> L36
            if (r11 == null) goto L33;
            if (r11.length() <= 0) goto L33;
            SharedPreferences r12 = PushNotModleUtil.access$500(this.this$0);     // Catch: Throwable -> L34 Exception -> L36
            r12.edit().clear().apply();     // Catch: Throwable -> L34 Exception -> L36
            int r13 = 0;
        L27:
            if (r13 >= r11.length()) goto L33;
            JSONObject r14 = r11.getJSONObject(r13);     // Catch: Throwable -> L34 Exception -> L36
            r12.edit().putString(r14.optString("templateId"), r14.optString(RemoteMessageConst.Notification.CONTENT)).apply();     // Catch: Throwable -> L34 Exception -> L36
            r13 = r13 + 1;     // Catch: Throwable -> L34 Exception -> L36
            goto L27
        L29:
            PushNotModleUtil.access$302(this.this$0, " statusCode:" + r8 + "and msg:" + r9);     // Catch: Throwable -> L34 Exception -> L36
        L34:
            th = move-exception;
            th = th;
            r1 = true;
        L41:
            PushReporter.getInstance().statHttpResponse(PushNotModleUtil.access$200(this.this$0), PushNotModleUtil.access$400(this.this$0), r1, PushNotModleUtil.access$300(this.this$0));
            throw th;
        L36:
            e = move-exception;
            PushNotModleUtil.access$302(this.this$0, e.toString());     // Catch: Throwable -> L40
            PushLog.inst().e("PushNotModleUtil", "ModleRunnable, post failed", e);     // Catch: Throwable -> L40
            PushReporter.getInstance().statHttpResponse(PushNotModleUtil.access$200(this.this$0), PushNotModleUtil.access$400(this.this$0), false, PushNotModleUtil.access$300(this.this$0));
            return;
        L40:
            th = th;
            goto L41
        }
    }

    public static class SyncModelException extends Exception {
        public SyncModelException(String r1) {
            super(r1);
        }
    }

    private PushNotModleUtil(Context r1) {
        setRequestUrl();
        this.context = r1;
    }

    static /* synthetic */ void access$100(PushNotModleUtil r0) {
        r0.setRequestUrl();
    }

    static /* synthetic */ Context access$200(PushNotModleUtil r0) {
        return r0.context;
    }

    static /* synthetic */ String access$300(PushNotModleUtil r0) {
        return r0.uploadFailReason;
    }

    static /* synthetic */ String access$302(PushNotModleUtil r0, String r1) {
        r0.uploadFailReason = r1;
        return r1;
    }

    static /* synthetic */ String access$400(PushNotModleUtil r0) {
        return r0.mUrl;
    }

    static /* synthetic */ String access$402(PushNotModleUtil r0, String r1) {
        r0.mUrl = r1;
        return r1;
    }

    static /* synthetic */ SharedPreferences access$500(PushNotModleUtil r0) {
        return r0.getSP();
    }

    public static PushNotModleUtil getInstance(Context r2) {
        if (instance != null) goto L15;
        monitor-enter(PushNotModleUtil.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (instance != null) goto L9;
        instance = new PushNotModleUtil(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(PushNotModleUtil.class);     // Catch: Throwable -> L11
    L15:
        return instance;
    }

    private SharedPreferences getSP() {
        return this.context.getSharedPreferences("PushNotModleUtil", 0);
    }

    private void setRequestUrl() {
        this.mUrl = YYPushConsts.getTemplateUrl();
    }

    void asyncInitModleJson() {
        PushThreadPool.getPool().execute(new ModleRunnable(this, null));
    }

    public String getFromData(String r3) {
        return getSP().getString(r3, null);
    }

    public String getSyncModleJson(String r21) throws SyncModelException {
        String r4 = RemoteMessageConst.Notification.CONTENT;
        SharedPreferences r7 = getSP();
        boolean r10 = true;
    L63:
        th = th;
    L73:
        Throwable r2 = th;
        boolean r9 = false;
    L74:
        if (r9 == false) goto L86;
        PushReporter.getInstance().statHttpResponse(this.context, this.mUrl, true, "");
        throw r2;
    L86:
        throw r2;
    L65:
        e = move-exception;
        JSONException r3 = e;
        String r8 = null;
    L78:
        PushReporter.getInstance().statHttpResponse(this.context, this.mUrl, false, r3.getMessage());     // Catch: Throwable -> L63
        return r8;
    L71:
        th = th;
    L59:
        e = move-exception;
        PushReporter.getInstance().statHttpResponse(this.context, this.mUrl, false, e.getMessage());     // Catch: Throwable -> L63
        throw e;     // Catch: Throwable -> L63
    L57:
        th = move-exception;
        r2 = th;
        r9 = true;
        goto L74
    L4:
        if (NetUtil.isNetworkAvailable(this.context) == false) goto L56;
        setRequestUrl();     // Catch: Throwable -> L57 Exception -> L59 JSONException -> L65
        boolean r11 = AppPushInfo.isTestEnv();     // Catch: Throwable -> L57 Exception -> L59 JSONException -> L65
        this.mUrl += "?appId=" + TemplateManager.getInstance().getConfig().getEfoxAppid() + "&version=1&sdkver=" + BuildConfig.VERSION_NAME;     // Catch: Throwable -> L57 Exception -> L59 JSONException -> L65
        PushLog.inst().log("PushNotModleUtilgetSyncModleJson,mUrl = " + this.mUrl + ",isTest = " + r11);     // Catch: Throwable -> L57 Exception -> L59 JSONException -> L65
        long r12 = SystemClock.uptimeMillis();     // Catch: Throwable -> L57 Exception -> L59 JSONException -> L65
        PushHttpUtil.PushHttpResp r14 = PushHttpUtil.get(this.mUrl, r11);     // Catch: Throwable -> L57 Exception -> L59 JSONException -> L65
        ApmReportTools.reportTemplate(SystemClock.uptimeMillis() - r12, r14.getStatusCode() + "");     // Catch: Throwable -> L57 Exception -> L59 JSONException -> L65
        if (r14.isSucceed() == false) goto L53;
        r8 = r14.getResult();     // Catch: Throwable -> L57 Exception -> L59 JSONException -> L65
        PushLog.inst().log("PushNotModleUtil.getSyncModleJson, mResult.content = " + r8);     // Catch: JSONException -> L51 Throwable -> L57 Exception -> L59
        if (r8 == null) goto L50;
        if (r8.isEmpty() == true) goto L50;
        JSONObject r13 = new JSONObject(r8);     // Catch: JSONException -> L51 Throwable -> L57 Exception -> L59
        int r15 = r13.getInt("code");     // Catch: JSONException -> L51 Throwable -> L57 Exception -> L59
        String r16 = r13.getString(RemoteMessageConst.MessageBody.MSG);     // Catch: JSONException -> L51 Throwable -> L57 Exception -> L59
        if (r15 != 0) goto L48;
        JSONObject r17 = r13.optJSONObject(RemoteMessageConst.DATA);     // Catch: JSONException -> L51 Throwable -> L57 Exception -> L59
        if (r17 == null) goto L46;
        JSONArray r18 = r17.optJSONArray("templates");     // Catch: JSONException -> L51 Throwable -> L57 Exception -> L59
        if (r18 == null) goto L46;
        if (r18.length() <= 0) goto L46;
        int r19 = 0;
    L22:
        if (r19 >= r18.length()) goto L46;
        JSONObject r110 = r18.getJSONObject(r19);     // Catch: JSONException -> L51 Throwable -> L57 Exception -> L59
        String r111 = r110.getString("templateId");     // Catch: JSONException -> L51 Throwable -> L57 Exception -> L59
        if (TextUtils.isEmpty(r21) == true) goto L44;
        if (TextUtils.isEmpty(r111) == true) goto L44;
        if (r21.equals(r111) == false) goto L44;
        if (r110.has(r4) == false) goto L32;
        String r112 = r110.getString(r4);     // Catch: JSONException -> L51 Throwable -> L57 Exception -> L59
    L34:
        if (TextUtils.isEmpty(r112) == false) goto L35;
        String r20 = r110.getString(RemoteMessageConst.Notification.URL);     // Catch: JSONException -> L51 Throwable -> L57 Exception -> L59
        PushHttpUtil.PushHttpResp r113 = PushHttpUtil.get(r20, r11);     // Catch: JSONException -> L51 Throwable -> L57 Exception -> L59
        PushLog.inst().log("PushNotModleUtilgetSyncModleJson, modelUrl = " + r20 + ",isTest = " + r11);     // Catch: JSONException -> L51 Throwable -> L57 Exception -> L59
        if (TextUtils.isEmpty(r113.result) == true) goto L44;
        PushLog.inst().log("PushNotModleUtilgetSyncModleJson, modelUrl = " + r20 + ",isTest = " + r11 + "/resultData=" + r113.result);     // Catch: JSONException -> L51 Throwable -> L57 Exception -> L59
        r7.edit().putString(r111, r113.result).apply();     // Catch: JSONException -> L51 Throwable -> L57 Exception -> L59
        String r5 = r113.result;     // Catch: JSONException -> L51 Throwable -> L57 Exception -> L59
        PushReporter.getInstance().statHttpResponse(this.context, this.mUrl, true, "");
        return r5;
    L35:
        String r6 = r112;
        r7.edit().putString(r111, r6).apply();     // Catch: JSONException -> L51 Throwable -> L57 Exception -> L59
        PushReporter.getInstance().statHttpResponse(this.context, this.mUrl, r10, "");
        return r6;
    L32:
        r112 = null;
    L44:
        r19 = r19 + 1;
        r4 = r4;
        r10 = true;
    L46:
        throw new SyncModelException(r21 + "无法找到对应模板");     // Catch: JSONException -> L51 Throwable -> L57 Exception -> L59
    L48:
        throw new SyncModelException(" statusCode:" + r15 + "and msg:" + r16);     // Catch: JSONException -> L51 Throwable -> L57 Exception -> L59
    L50:
        throw new SyncModelException("reposeContent is null or empty statusCode:" + r14.statusCode);     // Catch: JSONException -> L51 Throwable -> L57 Exception -> L59
    L51:
        e = move-exception;
        r3 = e;
        goto L78
    L53:
        String r22 = "httpStatusCode:" + r14.getStatusCode() + ", reason:" + r14.reason;     // Catch: Throwable -> L57 Exception -> L59 JSONException -> L65
        PushLog.inst().log("PushNotModleUtil.getSyncModleJson postfrom data error " + r14.getStatusCode());     // Catch: Throwable -> L57 Exception -> L59 JSONException -> L65
        throw new SyncModelException(r22);     // Catch: Throwable -> L57 Exception -> L59 JSONException -> L65
    L56:
        throw new SyncModelException("network is disable");     // Catch: Throwable -> L57 Exception -> L59 JSONException -> L65
    }

    public PushNotModleUtil initContext(Context r2) {
        if (this.context != null) goto L5;
        this.context = r2;
    L5:
        return this;
    }
}
