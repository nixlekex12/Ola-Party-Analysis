package com.yy.pushsvc.report;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;
import com.xiaomi.mipush.sdk.MiPushClient;
import com.yy.pushsvc.YYPush;
import com.yy.pushsvc.apm.ApmReportTools;
import com.yy.pushsvc.report.optimize.IReportThirdToken;
import com.yy.pushsvc.report.optimize.YYPushDeviceInfoHttpOptimize;
import com.yy.pushsvc.simplify.AppPushInfo;
import com.yy.pushsvc.simplify.TokenStore;
import com.yy.pushsvc.util.AppPackageUtil;
import com.yy.pushsvc.util.PushHttpUtil;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.PushThreadPool;
import com.yy.pushsvc.util.SystemUtil;
import com.yy.pushsvc.util.TokenUploadState;
import com.yy.pushsvc.util.YYPushConsts;
import java.util.Iterator;
import java.util.Map;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
public class YYPushDeviceInfoHttp implements IReportThirdToken {
    private static volatile boolean isUploadDeviceInfo;
    private static String m_url;
    private final JSONObject mJsonData;
    private ConcurrentHashMap<String, Integer> mKeymap;
    private ConcurrentHashMap<Integer, TokenUploadState> mThirdPartyTokenMap;

    /* JADX INFO: renamed from: com.yy.pushsvc.report.YYPushDeviceInfoHttp$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class OptimizeHolder {
        private static final YYPushDeviceInfoHttpOptimize sInstance = null;

        static {
            sInstance = new YYPushDeviceInfoHttpOptimize();
        }

        private OptimizeHolder() {
        }

        static /* synthetic */ YYPushDeviceInfoHttpOptimize access$100() {
            return sInstance;
        }
    }

    private static class OriginHolder {
        private static final YYPushDeviceInfoHttp sInstance = null;

        static {
            sInstance = new YYPushDeviceInfoHttp(null);
        }

        private OriginHolder() {
        }

        static /* synthetic */ YYPushDeviceInfoHttp access$200() {
            return sInstance;
        }
    }

    public class ReporPushDeviceInfoTask extends TimerTask {
        private int mReportState;
        private JSONObject mResponseContent;
        private ConcurrentHashMap<Integer, TokenUploadState> needReportThirdPartyTokenMap;
        private String responseContent;
        final /* synthetic */ YYPushDeviceInfoHttp this$0;
        private String uploadFailReason;

        public ReporPushDeviceInfoTask(YYPushDeviceInfoHttp r1) {
            this.this$0 = r1;
            this.needReportThirdPartyTokenMap = new ConcurrentHashMap();
        }

        private boolean doSubmit() {
            String r4 = "YYPushDeviceInfoHttp.doSubmit exception:";
            Context r7 = YYPush.getInstance().getContext();     // Catch: Exception -> L93
            JSONArray r8 = new JSONArray();     // Catch: Exception -> L93
            Iterator r9 = YYPushDeviceInfoHttp.access$500(this.this$0).entrySet().iterator();     // Catch: Exception -> L93
        L4:
            if (r9.hasNext() == false) goto L27;
            Map.Entry r10 = (Map.Entry) r9.next();     // Catch: Exception -> L93
            JSONObject r6 = new JSONObject();     // Catch: Exception -> L93
            if (((TokenUploadState) r10.getValue()).getIsUploaded() == true) goto L25;
            r6.put("token", ((TokenUploadState) r10.getValue()).getToken());     // Catch: Exception -> L93
            r6.put("type", r10.getKey());     // Catch: Exception -> L93
            if (((Integer) r10.getKey()).intValue() != 1) goto L12;
            r6.put("region", MiPushClient.getAppRegion(YYPush.getInstance().getContext()));     // Catch: Exception -> L93
        L12:
            r8.put(r6);     // Catch: Exception -> L93
            ConcurrentHashMap<Integer, TokenUploadState> r11 = this.needReportThirdPartyTokenMap;     // Catch: Exception -> L93
            String r17 = r4;
            r11.put((Integer) r10.getKey(), new TokenUploadState(((TokenUploadState) r10.getValue()).getToken(), false));     // Catch: Exception -> L91
            if (((Integer) YYPushDeviceInfoHttp.access$300(this.this$0).get(FirebaseMessaging.INSTANCE_ID_SCOPE)).equals(r10.getKey()) == false) goto L19;
            PushReporter r5 = PushReporter.getInstance();     // Catch: Exception -> L91
            String r12 = "report_fcm_token";
        L17:
            r5.reportEvent(r7, r12);     // Catch: Exception -> L91
        L26:
            r4 = r17;
            r9 = r9;
            goto L4
        L19:
            if (((Integer) YYPushDeviceInfoHttp.access$300(this.this$0).get("Xiaomi")).equals(r10.getKey()) == false) goto L22;
            r5 = PushReporter.getInstance();     // Catch: Exception -> L91
            r12 = "report_xiaomi_token";
            goto L17
        L22:
            if (((Integer) YYPushDeviceInfoHttp.access$300(this.this$0).get("OPPO")).equals(r10.getKey()) == false) goto L24;
            r5 = PushReporter.getInstance();     // Catch: Exception -> L91
            r12 = "report_oppo_token";
            goto L17
        L24:
            r5 = PushReporter.getInstance();     // Catch: Exception -> L91
            r12 = "report_huawei_token";
        L91:
            e = e;
            String r3 = r17;
        L95:
            this.uploadFailReason = "YYPushDeviceInfoHttp.dosubmit final exception:" + e.toString();
            PushLog.inst().log(r3 + e);
            return false;
        L25:
            r17 = r4;
            goto L26
        L27:
            r17 = r4;
            if (r8.length() == 0) goto L30;
            YYPushDeviceInfoHttp.access$600(this.this$0).put("thirdToken", r8);     // Catch: Exception -> L91
            PushLog.inst().log("YYPushDeviceInfoHttp.doSubmit start to upload deviceinfo by http tokenSize:" + r8.length());     // Catch: Exception -> L91
            long r13 = SystemClock.uptimeMillis();     // Catch: Exception -> L91
            PushHttpUtil.PushHttpResp r14 = PushHttpUtil.post(YYPushDeviceInfoHttp.access$400(), YYPushDeviceInfoHttp.access$600(this.this$0).toString(), AppPushInfo.isTestEnv());     // Catch: Exception -> L91
            ApmReportTools.reportRegToken(SystemClock.uptimeMillis() - r13, r14.statusCode + "");     // Catch: Exception -> L91
            int r15 = r14.statusCode;     // Catch: Exception -> L91
            this.uploadFailReason = "httpStatusCode:" + r15 + ", reason:" + r14.reason;     // Catch: Exception -> L91
            if (r15 == 200) goto L39;
            PushLog.inst().log("YYPushDeviceInfoHttp.doSubmit post from data error:" + r15 + ", reason:" + r14.reason);     // Catch: Exception -> L91
            return false;
        L39:
            this.responseContent = r14.result;     // Catch: Exception -> L91
            JSONObject r16 = new JSONObject(this.responseContent);     // Catch: Exception -> L75
            this.mResponseContent = r16;     // Catch: Exception -> L75
            if (r16.has("thirdToken") == false) goto L61;
            JSONArray r18 = new JSONArray(this.mResponseContent.getString("thirdToken"));     // Catch: Exception -> L75
            int r19 = 0;
        L44:
            if (r19 >= r18.length()) goto L61;
            JSONObject r20 = (JSONObject) r18.get(r19);     // Catch: Exception -> L75
            if (r20.has("type") == false) goto L59;
            int r21 = r20.getInt("type");     // Catch: Exception -> L75
            String r22 = ((TokenUploadState) YYPushDeviceInfoHttp.access$500(this.this$0).get(Integer.valueOf(r21))).getToken();     // Catch: Exception -> L75
            YYPushDeviceInfoHttp.access$500(this.this$0).remove(Integer.valueOf(r21));     // Catch: Exception -> L75
            YYPushDeviceInfoHttp.access$500(this.this$0).put(Integer.valueOf(r21), new TokenUploadState(r22, true));     // Catch: Exception -> L75
            this.needReportThirdPartyTokenMap.remove(Integer.valueOf(r21));     // Catch: Exception -> L75
            this.needReportThirdPartyTokenMap.put(Integer.valueOf(r21), new TokenUploadState(r22, true));     // Catch: Exception -> L75
            if (((Integer) YYPushDeviceInfoHttp.access$300(this.this$0).get(FirebaseMessaging.INSTANCE_ID_SCOPE)).equals(Integer.valueOf(r21)) == false) goto L52;
            PushReporter r23 = PushReporter.getInstance();     // Catch: Exception -> L75
            String r24 = "report_fcm_token_success";
        L50:
            r23.reportEvent(r7, r24);     // Catch: Exception -> L75
            goto L59
        L52:
            if (((Integer) YYPushDeviceInfoHttp.access$300(this.this$0).get("Xiaomi")).equals(Integer.valueOf(r21)) == false) goto L55;
            r23 = PushReporter.getInstance();     // Catch: Exception -> L75
            r24 = "report_xiaomi_token_success";
            goto L50
        L55:
            if (((Integer) YYPushDeviceInfoHttp.access$300(this.this$0).get("OPPO")).equals(Integer.valueOf(r21)) == false) goto L57;
            r23 = PushReporter.getInstance();     // Catch: Exception -> L75
            r24 = "report_oppo_token_success";
            goto L50
        L57:
            r23 = PushReporter.getInstance();     // Catch: Exception -> L75
            r24 = "report_huawei_token_success";
        L59:
            r19 = r19 + 1;     // Catch: Exception -> L75
            r18 = r18;
        L61:
            if (this.mResponseContent.has("resCode") == false) goto L67;
            int r2 = this.mResponseContent.getInt("resCode");     // Catch: Exception -> L75
            if (r2 == 200) goto L67;
            this.uploadFailReason = "push server resCode:" + r2;     // Catch: Exception -> L75
            return false;
        L67:
            if (this.mResponseContent.has("tokenID") == false) goto L74;
            String r0 = this.mResponseContent.getString("tokenID");     // Catch: Exception -> L75
            if (TextUtils.isEmpty(r0) == false) goto L71;
        L73:
            PushLog.inst().log("YYPushDeviceInfoHttp.doSubmit has already got yyToken do not need save yyToken");     // Catch: Exception -> L75
            goto L74
        L71:
            if (r0.equals(TokenStore.getInstance().getTokenID()) == true) goto L73;
            PushLog.inst().log("YYPushDeviceInfoHttp.doSubmit got yyToken save yyToken to db");     // Catch: Exception -> L75
            TokenStore.getInstance().saveYYTokenToDb(YYPush.getInstance().getContext(), r0);     // Catch: Exception -> L75
        L74:
            r3 = r17;
        L79:
            PushLog.inst().log("YYPushDeviceInfoHttp.doSubmit result content:" + this.responseContent);     // Catch: Exception -> L89
            String r1 = this.responseContent;     // Catch: Exception -> L89
            if (r1 != null) goto L82;
        L86:
            this.uploadFailReason = "responseContent is null or empty mStatusCode:" + r15;     // Catch: Exception -> L89
            return false;
        L89:
            e = e;
            goto L95
        L82:
            if (r1.isEmpty() == true) goto L86;
            return true;
        L75:
            e = move-exception;
            Log.e("YYPushDeviceInfoHttp", "doSubmit exception:" + e.getMessage());     // Catch: Exception -> L91
            StringBuilder r25 = new StringBuilder();     // Catch: Exception -> L91
            r3 = r17;
            r25.append(r3);     // Catch: Exception -> L89
            r25.append(e.getMessage());     // Catch: Exception -> L89
            this.uploadFailReason = r25.toString();     // Catch: Exception -> L89
            goto L79
        L30:
            if (YYPushDeviceInfoHttp.access$500(this.this$0).size() != 0) goto L33;
            this.uploadFailReason = "db has no thirdParty token";     // Catch: Exception -> L91
            return false;
        L33:
            PushLog.inst().log("YYPushDeviceInfoHttp.doSubmit all token already uploaded");     // Catch: Exception -> L91
            return true;
        L93:
            e = e;
            r3 = r4;
            goto L95
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.uploadFailReason = "uploadInitState";
            this.mReportState = 2;
            int r1 = 5;
        L3:
            r1 = r1 - 1;
            boolean r2 = false;
            if (r1 <= 0) goto L14;
            if (doSubmit() == true) goto L7;
            this.mReportState = 1;
            Thread.sleep(3000);     // Catch: InterruptedException -> L11
        L11:
            e = move-exception;
            this.uploadFailReason = e.getMessage();
            PushLog.inst().log("YYPushDeviceInfoHttp.run sleep exception " + e.getMessage());
            goto L14
        L7:
            this.mReportState = 0;
        L14:
            if (this.uploadFailReason.equals("httpStatusCode:200, reason:OK") == false) goto L18;
            StringBuilder r0 = new StringBuilder();
        L16:
            r0.append(this.uploadFailReason);
            r0.append(" ");
            r0.append(this.responseContent);
            this.uploadFailReason = r0.toString();
        L20:
            Context r3 = YYPush.getInstance().getContext();
            Iterator<Map.Entry<Integer, TokenUploadState>> r4 = this.needReportThirdPartyTokenMap.entrySet().iterator();
        L22:
            if (r4.hasNext() == false) goto L36;
            Map.Entry<Integer, TokenUploadState> r5 = r4.next();
            if (r5.getValue().getIsUploaded() == true) goto L22;
            if (((Integer) YYPushDeviceInfoHttp.access$300(this.this$0).get(FirebaseMessaging.INSTANCE_ID_SCOPE)).equals(r5.getKey()) == false) goto L30;
            PushReporter r6 = PushReporter.getInstance();
            String r7 = this.uploadFailReason;
            String r8 = "report_fcm_token_failure";
        L28:
            r6.reportEvent(r3, r8, r7);
            goto L22
        L30:
            if (((Integer) YYPushDeviceInfoHttp.access$300(this.this$0).get("Xiaomi")).equals(r5.getKey()) == false) goto L33;
            r6 = PushReporter.getInstance();
            r7 = this.uploadFailReason;
            r8 = "report_xiaomi_token_failure";
            goto L28
        L33:
            if (((Integer) YYPushDeviceInfoHttp.access$300(this.this$0).get("OPPO")).equals(r5.getKey()) == false) goto L35;
            r6 = PushReporter.getInstance();
            r7 = this.uploadFailReason;
            r8 = "report_oppo_token_failure";
            goto L28
        L35:
            r6 = PushReporter.getInstance();
            r7 = this.uploadFailReason;
            r8 = "report_huawei_token_failure";
            goto L28
        L36:
            PushReporter.getInstance().uploadHttpResponseToHiido(r3, this.mReportState, "PushDeviceinfoResByHttpEventId", this.uploadFailReason);
            PushReporter r9 = PushReporter.getInstance();
            String r10 = YYPushDeviceInfoHttp.access$400();
            if (this.mReportState != 0) goto L39;
            r2 = true;
        L39:
            r9.statHttpResponse(r3, r10, r2, this.uploadFailReason);
            return;
        L18:
            if (this.uploadFailReason.equals("uploadInitState") == false) goto L20;
            r0 = new StringBuilder();
            goto L16
        }
    }

    static {
    }

    private YYPushDeviceInfoHttp() {
        this.mThirdPartyTokenMap = new ConcurrentHashMap();
        ConcurrentHashMap<String, Integer> r0 = new ConcurrentHashMap();
        this.mKeymap = r0;
        r0.put("Xiaomi", 1);
        this.mKeymap.put("HUAWEI", 2);
        this.mKeymap.put(FirebaseMessaging.INSTANCE_ID_SCOPE, Integer.valueOf(TJ.FLAG_FORCESSE3));
        this.mKeymap.put("OPPO", 32);
        this.mJsonData = new JSONObject();
    }

    /* synthetic */ YYPushDeviceInfoHttp(AnonymousClass1 r1) {
        this();
    }

    static /* synthetic */ ConcurrentHashMap access$300(YYPushDeviceInfoHttp r0) {
        return r0.mKeymap;
    }

    static /* synthetic */ String access$400() {
        return m_url;
    }

    static /* synthetic */ ConcurrentHashMap access$500(YYPushDeviceInfoHttp r0) {
        return r0.mThirdPartyTokenMap;
    }

    static /* synthetic */ JSONObject access$600(YYPushDeviceInfoHttp r0) {
        return r0.mJsonData;
    }

    public static IReportThirdToken getInstance() {
        if (AppPushInfo.getThirdTokenReportOption().isEnableOptimize() == false) goto L6;
        PushLog.inst().log("YYPushDeviceInfoHttp, get optimize instance");
        return OptimizeHolder.access$100();
    L6:
        PushLog.inst().log("YYPushDeviceInfoHttp, get origin instance");
        return OriginHolder.access$200();
    }

    private void saveThirdPartyTokenToMapFromDb() {
        PushLog.inst().log("YYPushDeviceInfoHttp.saveThirdPartyTokenToMapFromDb");
        String r0 = TokenStore.getInstance().getFcmToken();
        String r1 = TokenStore.getInstance().getSysToken();
        if (r0.equals("") == true) goto L6;
        this.mThirdPartyTokenMap.put(this.mKeymap.get(FirebaseMessaging.INSTANCE_ID_SCOPE), new TokenUploadState(r0, false));
        PushLog.inst().log("YYPushDeviceInfoHttp.saveThirdPartyTokenToMapFromDb get fcm token from db");
    L6:
        if (r1.equals("") == true) goto L15;
        PushLog.inst().log("YYPushDeviceInfoHttp.saveThirdPartyTokenToMapFromDb get thirdParty token from db");
        if (SystemUtil.isHuaWei() == false) goto L12;
        ConcurrentHashMap r2 = this.mThirdPartyTokenMap;
        Integer r3 = this.mKeymap.get("HUAWEI");
        TokenUploadState r4 = new TokenUploadState(r1, false);
    L10:
        r2.put(r3, r4);
        return;
    L12:
        if (SystemUtil.isOppo() == false) goto L14;
        r2 = this.mThirdPartyTokenMap;
        r3 = this.mKeymap.get("OPPO");
        r4 = new TokenUploadState(r1, false);
        goto L10
    L14:
        r2 = this.mThirdPartyTokenMap;
        r3 = this.mKeymap.get("Xiaomi");
        r4 = new TokenUploadState(r1, false);
        goto L10
    }

    private void setReportValue(Context r4) {
        PushLog.inst().log("YYPushDeviceInfoHttp.setReportValue");     // Catch: JSONException -> L4
        this.mJsonData.put("appID", AppPushInfo.getYYKey(r4));     // Catch: JSONException -> L4
        this.mJsonData.put("tokenID", TokenStore.getInstance().getTokenID());     // Catch: JSONException -> L4
        this.mJsonData.put("ticket", AppPushInfo.getYYAuthTicket(r4));     // Catch: JSONException -> L4
        this.mJsonData.put("sdkVer", AppPushInfo.getYYPushVersionNo());     // Catch: JSONException -> L4
        this.mJsonData.put("appVer", AppPushInfo.getAppVersion());     // Catch: JSONException -> L4
        this.mJsonData.put("sysVer", Build.VERSION.RELEASE);     // Catch: JSONException -> L4
        this.mJsonData.put("brand", Build.BRAND);     // Catch: JSONException -> L4
        this.mJsonData.put("model", Build.MODEL);     // Catch: JSONException -> L4
        this.mJsonData.put("deviceID", com.yy.hiidostatis.inner.util.hdid.f.d(r4));     // Catch: JSONException -> L4
        this.mJsonData.put("macAddr", AppPackageUtil.getMac(r4));     // Catch: JSONException -> L4
        this.mJsonData.put("hdid", com.yy.hiidostatis.inner.util.hdid.f.d(r4));     // Catch: JSONException -> L4
        this.mJsonData.put("term", "1");     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        PushLog.inst().log("YYPushDeviceInfoHttp.setReportValue exception:" + e.getMessage());
        e.printStackTrace();
    }

    private void setRequestUrl() {
        m_url = YYPushConsts.getTokenUrl();
    }

    @Override // com.yy.pushsvc.report.optimize.IReportThirdToken
    public synchronized void addToken(String r4, String r5) {
        monitor-enter(this);
        PushLog.inst().log("YYPushDeviceInfoHttp.addThirdpartyToken type:" + r4 + ", token:" + r5);     // Catch: Throwable -> L18
        int r6 = this.mKeymap.get(r4).intValue();     // Catch: Throwable -> L18
        TokenUploadState r0 = this.mThirdPartyTokenMap.get(Integer.valueOf(r6));     // Catch: Throwable -> L18
        if (r0 != null) goto L6;
    L11:
        this.mThirdPartyTokenMap.put(Integer.valueOf(r6), new TokenUploadState(r5, false));     // Catch: Throwable -> L18
        if (isUploadDeviceInfo == true) goto L16;
        PushLog.inst().log("YYPushDeviceInfoHttp.addThirdpartyToken wait call doReportThiradpartyTokenTask");     // Catch: Throwable -> L18
        monitor-exit(this);
        return;
    L16:
        PushLog.inst().log("YYPushDeviceInfoHttp.addThirdpartyToken execute ReporPushDeviceInfoTask");     // Catch: Throwable -> L18
        PushThreadPool.getPool().execute(new ReporPushDeviceInfoTask(this));     // Catch: Throwable -> L18
    L20:
        monitor-exit(this);
        return;
    L6:
        if (r5.equals(r0.getToken()) == false) goto L10;
        PushLog.inst().log("YYPushDeviceInfoHttp.addThirdpartyToken token already insert");     // Catch: Throwable -> L18
        monitor-exit(this);
        return;
    L10:
        PushLog.inst().log("YYPushDeviceInfoHttp.addThirdpartyToken token updated, upload again");     // Catch: Throwable -> L18
        this.mThirdPartyTokenMap.remove(Integer.valueOf(r6));     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        PushLog.inst().log("YYPushDeviceInfoHttp.addThirdpartyToken erro=" + th);     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.pushsvc.report.optimize.IReportThirdToken
    public synchronized void init() {
        monitor-enter(this);
        PushLog.inst().log("YYPushDeviceInfoHttp.doReportThiradpartyTokenTask");     // Catch: Throwable -> L14
        if (isUploadDeviceInfo == true) goto L11;
        isUploadDeviceInfo = true;     // Catch: Throwable -> L14
        setRequestUrl();     // Catch: Throwable -> L14
        setReportValue(YYPush.getInstance().getContext());     // Catch: Throwable -> L14
        saveThirdPartyTokenToMapFromDb();     // Catch: Throwable -> L14
        if (this.mThirdPartyTokenMap.size() == 0) goto L8;
        PushLog.inst().log("YYPushDeviceInfoHttp.doReportThiradpartyTokenTask execute ReporPushDeviceInfoTask");     // Catch: Throwable -> L14
        PushThreadPool.getPool().execute(new ReporPushDeviceInfoTask(this));     // Catch: Throwable -> L14
    L9:
        monitor-exit(this);
        return;
    L8:
        PushLog.inst().log("YYPushDeviceInfoHttp.doReportThiradpartyTokenTask db has no token.");     // Catch: Throwable -> L14
        goto L9
    L11:
        PushLog.inst().log("YYPushDeviceInfoHttp.doReportThiradpartyTokenTask is already upload thirdparty token");     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L14:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.pushsvc.report.optimize.IReportThirdToken
    public void retryUpload() {
        if (isUploadDeviceInfo == false) goto L14;
        PushLog.inst().log("YYPushDeviceInfoHttp.tryUploadDeviceInfoToPushServerByHttp");
        if (this.mThirdPartyTokenMap.size() <= 0) goto L17;
        Iterator<Map.Entry<Integer, TokenUploadState>> r0 = this.mThirdPartyTokenMap.entrySet().iterator();
    L8:
        if (r0.hasNext() == false) goto L18;
        Map.Entry<Integer, TokenUploadState> r1 = r0.next();
        if (r1.getValue().getIsUploaded() == false) goto L11;
        PushLog.inst().log("YYPushDeviceInfoHttp.tryUploadDeviceInfoToPushServerByHttp token has already uploaded, tokenType:" + r1.getKey());
        goto L8
    L11:
        PushLog.inst().log("YYPushDeviceInfoHttp.tryUploadDeviceInfoToPushServerByHttp execute ReporPushDeviceInfoTask");
        PushThreadPool.getPool().execute(new ReporPushDeviceInfoTask(this));
        return;
    L18:
        return;
    L17:
        return;
    }
}
