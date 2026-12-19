package com.yy.pushsvc.report;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.heytap.mcssdk.PushManager;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.yy.hiidostatis.api.HiidoSDK;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiidostatis.defs.obj.Property;
import com.yy.pushsvc.YYPush;
import com.yy.pushsvc.simplify.AppPushInfo;
import com.yy.pushsvc.simplify.TokenStore;
import com.yy.pushsvc.util.AppPackageUtil;
import com.yy.pushsvc.util.NetUtil;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.PushThreadPool;
import com.yy.pushsvc.util.RomUtils;
import com.yy.pushsvc.util.StringUtil;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class PushReporter {
    private static final PushReporter instance = null;
    private static final Map<Long, PushLifecycleStatRecord> mLifecycleRecords = null;
    private long mServiceBegin;
    private volatile com.yy.hiidostatis.defs.d statisAPI;

    static {
        instance = new PushReporter();
        mLifecycleRecords = new HashMap();
    }

    private PushReporter() {
    }

    public static /* synthetic */ void a(PushReporter r0, Context r1, String r2, int r3, String r4) {
        r0.lambda$uploadHttpResponseToHiido$15(r1, r2, r3, r4);
    }

    static /* synthetic */ Map access$000() {
        return mLifecycleRecords;
    }

    static /* synthetic */ void access$100(PushReporter r0, Context r1, String r2, String r3, String r4, String r5) {
        r0.handleReportEvent(r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void b(PushReporter r0, Context r1, long r2) {
        r0.lambda$statLifecycleShow$4(r1, r2);
    }

    public static /* synthetic */ void c(PushReporter r0, Context r1, long r2, boolean r4) {
        r0.lambda$statLifecycleShow$5(r1, r2, r4);
    }

    public static /* synthetic */ void d(PushReporter r0, Context r1, long r2, boolean r4) {
        r0.lambda$statLifecycleCallback$1(r1, r2, r4);
    }

    public static /* synthetic */ void e(PushReporter r0, Context r1, String r2, String r3, String r4) {
        r0.lambda$newReportFailEvtToHiido$13(r1, r2, r3, r4);
    }

    public static /* synthetic */ void f(PushReporter r0, Context r1) {
        r0.lambda$reportHmsVersionEventToHiido$20(r1);
    }

    public static /* synthetic */ void g(PushReporter r0, Context r1, String r2, String r3, Property r4) {
        r0.lambda$reportPermissionEventToHiido$16(r1, r2, r3, r4);
    }

    public static PushReporter getInstance() {
        return instance;
    }

    public static /* synthetic */ void h(PushReporter r0, Context r1, long r2) {
        r0.lambda$statLifecycleProbe$3(r1, r2);
    }

    private void handleReportEvent(Context r8, String r9, String r10, String r11, String r12) {
    L7:
        e = move-exception;
        PushLog.inst().log(String.format("%s handle report event: %s bak1: %s bak2: %s bak3: %s fail: %s", new Object[]{"PushReporter", r9, r10, r11, r12, Log.getStackTraceString(e)}));
        return;
    L4:
        if (this.statisAPI == null) goto L12;
        StatisContent r4 = new StatisContent();     // Catch: Exception -> L7
        r4.h("event", r9);     // Catch: Exception -> L7
        r4.f("business_app", AppPushInfo.getYYKey(r8));     // Catch: Exception -> L7
        r4.h("business_appver", AppPushInfo.getAppVersion());     // Catch: Exception -> L7
        r4.f("net", NetUtil.getNetWorkType(r8));     // Catch: Exception -> L7
        r4.h("rom", RomUtils.getRomInfo().display());     // Catch: Exception -> L7
        r4.h("bak1", r10);     // Catch: Exception -> L7
        r4.h("bak2", r11);     // Catch: Exception -> L7
        r4.h("bak3", r12);     // Catch: Exception -> L7
        this.statisAPI.m("pushevent", r4, true, true);     // Catch: Exception -> L7
        PushLog.inst().log(String.format("%s handle report event: %s", new Object[]{"PushReporter", r4}));     // Catch: Exception -> L7
        return;
    }

    public static /* synthetic */ void i(PushReporter r0, Context r1, String r2, String r3) {
        r0.lambda$reportEvent$17(r1, r2, r3);
    }

    private void init(Context r1) {
        if (r1 == null) goto L5;
        initHiidoSdk(r1);
        return;
    }

    private void initHiidoSdk(@NonNull Context r6) {
        if (this.statisAPI != null) goto L13;
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L6:
        if (this.statisAPI != null) goto L8;
        String r0 = AppPushInfo.getHiidoAppKey(r6);     // Catch: Throwable -> L10
        String r1 = AppPushInfo.getHiidoAppId(r6);     // Catch: Throwable -> L10
        PushLog.inst().log("PushReporter.initHiidoSdk, appKey: " + r0 + ", appId: " + r1);     // Catch: Throwable -> L10
        com.yy.hiidostatis.api.h r2 = new com.yy.hiidostatis.api.h();     // Catch: Throwable -> L10
        r2.f(r0);     // Catch: Throwable -> L10
        r2.e(r1);     // Catch: Throwable -> L10
        r2.g(String.valueOf(AppPushInfo.getYYKey(r6)));     // Catch: Throwable -> L10
        r2.h(AppPushInfo.getYYPushVersion(r6));     // Catch: Throwable -> L10
        this.statisAPI = HiidoSDK.o().e();     // Catch: Throwable -> L10
        this.statisAPI.n(r6, r2);     // Catch: Throwable -> L10
        this.statisAPI.w(0);     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    }

    public static /* synthetic */ void j(PushReporter r0, Context r1, String r2) {
        r0.lambda$newReportSucEvtToHiido$12(r1, r2);
    }

    public static /* synthetic */ void k(PushReporter r0, Context r1, String r2, String r3, Map r4) {
        r0.lambda$reportFetchOutlieMsgEventToHiido$21(r1, r2, r3, r4);
    }

    public static /* synthetic */ void l(PushReporter r0, Context r1, String r2) {
        r0.lambda$reportRegisterEventToHiido$18(r1, r2);
    }

    private /* synthetic */ void lambda$newReportFailEvtToHiido$13(Context r10, String r11, String r12, String r13) {
        init(r10);
        if (YYPush.getInstance().isExtReportEnble() == true) goto L7;
        PushLog.inst().log("PushReporter- newReportFailEvtToHiido: dont report aid=" + r11);
        return;
    L7:
        if (this.statisAPI == null) goto L10;
        PushLog.inst().log("PushReporter newReportFailEvtToHiido aid=" + r11);
        this.statisAPI.q(TokenStore.getInstance().getBindAccount(), r11, r12, r12, r13, TokenStore.getInstance().getTokenID());
        return;
    }

    private /* synthetic */ void lambda$newReportSucEvtToHiido$12(Context r10, String r11) {
        init(r10);
        if (YYPush.getInstance().isExtReportEnble() == true) goto L7;
        PushLog.inst().log("PushReporter- newReportSucEvtToHiido: dont report aid=" + r11);
        return;
    L7:
        if (this.statisAPI == null) goto L10;
        PushLog.inst().log("PushReporter- newReportSucEvtToHiido aid=" + r11);
        this.statisAPI.s(TokenStore.getInstance().getBindAccount(), r11, "200", 0, TokenStore.getInstance().getTokenID());
        return;
    }

    private /* synthetic */ void lambda$reportEvent$17(Context r8, String r9, String r10) {
        init(r8);
        if (YYPush.getInstance().isExtReportEnble() == true) goto L5;
        return;
    L5:
        handleReportEvent(r8, r9, r10, null, null);
    }

    private /* synthetic */ void lambda$reportFetchOutlieMsgEventToHiido$21(Context r8, String r9, String r10, Map r11) {
        init(r8);
        if (this.statisAPI == null) goto L11;
        PushLog.inst().log("PushReporter.reportFetchOutlieMsgEventToHiido, label:" + r9 + ", eid:" + r10 + ", property:" + r11.toString());
        Property r6 = new Property();
        Iterator r12 = r11.entrySet().iterator();
    L6:
        if (r12.hasNext() == false) goto L8;
        Map.Entry r13 = (Map.Entry) r12.next();
        r6.putString((String) r13.getKey(), (String) r13.getValue());
        goto L6
    L8:
        this.statisAPI.u(TokenStore.getInstance().getBindAccount(), r10, r9, r6);
        return;
    }

    private /* synthetic */ void lambda$reportGooglePlayServiceToHiido$19(Context r8) {
        init(r8);     // Catch: Exception -> L6
        String r5 = String.valueOf(GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(r8));     // Catch: Exception -> L6
        String r9 = String.valueOf(r8.getPackageManager().getPackageInfo("com.google.android.gms", 64).versionCode);     // Catch: Exception -> L6
        if (this.statisAPI == null) goto L11;
        Property r6 = new Property();     // Catch: Exception -> L6
        r6.putString("googlePlayServiceVersion", r9);     // Catch: Exception -> L6
        PushLog.inst().log("PushReporter.reportGooglePlayServiceToHiido label:" + r5 + ", googlePlayService version:" + r9);     // Catch: Exception -> L6
        this.statisAPI.u(TokenStore.getInstance().getBindAccount(), "googlePlayServiceEventId", r5, r6);     // Catch: Exception -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        Log.e("PushReporter", "reportGooglePlayServiceToHiido exception:" + e);
    }

    private /* synthetic */ void lambda$reportHmsVersionEventToHiido$20(Context r7) {
        init(r7);     // Catch: Exception -> L14
        PackageInfo r8 = r7.getPackageManager().getPackageInfo("com.huawei.hwid", 16);     // Catch: Exception -> L14
        Property r5 = new Property();     // Catch: Exception -> L14
        if (r8 != null) goto L6;
        r5.putString("hmsversion", "0");     // Catch: Exception -> L14
        PushLog.inst().log("PushReporter.reportHmsVersionEventToHiido packageInfo is null");     // Catch: Exception -> L14
    L7:
        PushLog.inst().log("PushReporter.reportHmsVersionEventToHiido");     // Catch: Exception -> L14
        if (this.statisAPI == null) goto L19;
        String r9 = AppPackageUtil.getEmuiVersion();     // Catch: Exception -> L14
        com.yy.hiidostatis.defs.d r0 = this.statisAPI;     // Catch: Exception -> L14
        long r1 = TokenStore.getInstance().getBindAccount();     // Catch: Exception -> L14
        if (StringUtil.isNullOrEmpty(r9) == false) goto L12;
        r9 = AppPackageUtil.getSystemProperty("ro.build.version.emui");     // Catch: Exception -> L14
    L12:
        r0.u(r1, "HuaweiHmsVersion", r9, r5);     // Catch: Exception -> L14
        return;
    L19:
        return;
    L6:
        r5.putString("hmsversion", String.valueOf(r8.versionCode));     // Catch: Exception -> L14
        PushLog.inst().log("PushReporter.reportHmsVersionEventToHiido hms version:" + r8.versionCode);     // Catch: Exception -> L14
    L14:
        e = move-exception;
        PushLog.inst().log("PushReporter.uploadHmsVersion exception:" + e);
    }

    private /* synthetic */ void lambda$reportNotificationEventToHiido$14(Context r8, String r9, String r10, Property r11) {
        init(r8);
        if (this.statisAPI == null) goto L6;
        PushLog.inst().log("PushReporter.reportNotificationEventToHiido, label:" + r9 + ", eid:" + r10);
        this.statisAPI.u(TokenStore.getInstance().getBindAccount(), r10, r9, r11);
        return;
    }

    private /* synthetic */ void lambda$reportPermissionEventToHiido$16(Context r8, String r9, String r10, Property r11) {
        init(r8);
        if (this.statisAPI == null) goto L6;
        PushLog.inst().log("PushReporter.reportPermissionEventToHiido, label:" + r9 + ", eid:" + r10);
        this.statisAPI.u(TokenStore.getInstance().getBindAccount(), r10, r9, r11);
        return;
    }

    private /* synthetic */ void lambda$reportRegisterEventToHiido$18(Context r8, String r9) {
        init(r8);     // Catch: Exception -> L13
        if (this.statisAPI == null) goto L18;
        Property r6 = new Property();     // Catch: Exception -> L13
        r6.putString("registerPushSdkEventId", r9);     // Catch: Exception -> L13
        PushLog.inst().log("PushReporter.reportRegisterEventToHiido state:" + r9);     // Catch: Exception -> L13
        if (r9.equals("huaWeiNotRegisterHuaWeiPushSdkState") == false) goto L9;
        com.yy.hiidostatis.defs.d r1 = this.statisAPI;     // Catch: Exception -> L13
        long r2 = TokenStore.getInstance().getBindAccount();     // Catch: Exception -> L13
        String r4 = "registerPushSdkEventId";
        String r5 = String.valueOf(HuaweiApiAvailability.getInstance().isHuaweiMobileServicesAvailable(r8));     // Catch: Exception -> L13
    L7:
        r1.u(r2, r4, r5, r6);     // Catch: Exception -> L13
        return;
    L9:
        if (r9.equals("OppoNotRegisterOppoPushSdkState") == false) goto L11;
        r1 = this.statisAPI;     // Catch: Exception -> L13
        r2 = TokenStore.getInstance().getBindAccount();     // Catch: Exception -> L13
        r4 = "registerPushSdkEventId";
        r5 = String.valueOf(PushManager.isSupportPush(r8));     // Catch: Exception -> L13
        goto L7
    L11:
        r1 = this.statisAPI;     // Catch: Exception -> L13
        r2 = TokenStore.getInstance().getBindAccount();     // Catch: Exception -> L13
        r4 = "registerPushSdkEventId";
        r5 = Build.MANUFACTURER;     // Catch: Exception -> L13
        goto L7
    L18:
        return;
    L13:
        e = move-exception;
        Log.e("PushReporter", "reportRegisterEventToHiido state:" + r9 + ",exception:" + e);
    }

    private /* synthetic */ void lambda$statHttpRequest$10(Context r8, String r9) {
        init(r8);
        if (PushLifecycleStatRecord.matchStat(r8) == false) goto L6;
        handleReportEvent(r8, "push_stat_http_request", r9, null, null);
        return;
    }

    private /* synthetic */ void lambda$statHttpResponse$11(Context r13, boolean r14, String r15, String r16) {
        init(r13);
        if (PushLifecycleStatRecord.matchStat(r13) == false) goto L8;
        if (r14 == false) goto L6;
        handleReportEvent(r13, "push_stat_http_response_success", r15, r16, null);
        return;
    L6:
        handleReportEvent(r13, "push_stat_http_response_failure", r15, r16, null);
        return;
    }

    private /* synthetic */ void lambda$statLifecycleCallback$1(Context r1, long r2, boolean r4) {
        init(r1);
        if (PushLifecycleStatRecord.matchStat(r1) == false) goto L11;
        PushLifecycleStatRecord r3 = mLifecycleRecords.get(Long.valueOf(r2));
        if (r3 == null) goto L12;
        if (r4 == false) goto L8;
        String r5 = "push_stat_message_callback";
    L9:
        r3.update(r5);
        return;
    L8:
        r5 = "push_stat_message_callback_null";
        goto L9
    L12:
        return;
    }

    private /* synthetic */ void lambda$statLifecycleCallback$2(Context r5, JSONArray r6, boolean r7) {
        init(r5);
        if (PushLifecycleStatRecord.matchStat(r5) == false) goto L17;
        if (r6 == null) goto L22;
        int r8 = 0;
    L7:
        if (r8 >= r6.length()) goto L23;
        JSONObject r0 = r6.optJSONObject(r8);
        if (r0 == null) goto L16;
        long r1 = r0.optLong("msgid", 0);
        PushLifecycleStatRecord r2 = mLifecycleRecords.get(Long.valueOf(r1));
        if (r2 == null) goto L16;
        if (r7 == false) goto L14;
        String r3 = "push_stat_message_callback";
    L15:
        r2.update(r3);
        goto L16
    L14:
        r3 = "push_stat_message_callback_null";
    L16:
        r8 = r8 + 1;
        goto L7
    L23:
        return;
    L22:
        return;
    }

    private /* synthetic */ void lambda$statLifecycleProbe$3(Context r1, long r2) {
        init(r1);
        if (PushLifecycleStatRecord.matchStat(r1) == false) goto L8;
        PushLifecycleStatRecord r3 = mLifecycleRecords.get(Long.valueOf(r2));
        if (r3 == null) goto L9;
        r3.update("push_stat_message_callback_probe");
        return;
    L9:
        return;
    }

    private /* synthetic */ void lambda$statLifecycleReceive$0(final Context r16, long r17, String r19, boolean r20) {
        init(r16);
        if (PushLifecycleStatRecord.matchStat(r16) == false) goto L9;
        handleReportEvent(r16, "push_stat_sdk_awake", String.valueOf(YYPush.getInstance().hadInit()), null, null);
        Map<Long, PushLifecycleStatRecord> r0 = mLifecycleRecords;
        PushLifecycleStatRecord r1 = r0.get(Long.valueOf(r17));
        if (r1 == null) goto L7;
        handleReportEvent(r16, "push_stat_message_receive_duplicate", r1.getEventDetail(), null, null);
        return;
    L7:
        PushLifecycleStatRecord r2 = new PushLifecycleStatRecord(r17, r19, r20, "push_stat_message_receive", new AnonymousClass1(this, r16));
        r0.put(Long.valueOf(r17), r2);
        return;
    }

    private /* synthetic */ void lambda$statLifecycleShow$4(Context r1, long r2) {
        init(r1);
        if (PushLifecycleStatRecord.matchStat(r1) == false) goto L8;
        PushLifecycleStatRecord r3 = mLifecycleRecords.get(Long.valueOf(r2));
        if (r3 == null) goto L9;
        r3.update("push_stat_message_show");
        return;
    L9:
        return;
    }

    private /* synthetic */ void lambda$statLifecycleShow$5(Context r1, long r2, boolean r4) {
        init(r1);
        if (PushLifecycleStatRecord.matchStat(r1) == false) goto L11;
        PushLifecycleStatRecord r3 = mLifecycleRecords.get(Long.valueOf(r2));
        if (r3 == null) goto L12;
        if (r4 == false) goto L8;
        String r5 = "push_stat_message_third_show";
    L9:
        r3.update(r5);
        return;
    L8:
        r5 = "push_stat_message_sdk_show";
        goto L9
    L12:
        return;
    }

    private /* synthetic */ void lambda$statOutlineServiceDestroy$9(Context r9) {
        init(r9);
        if (PushLifecycleStatRecord.matchStat(r9) == false) goto L6;
        String r5 = String.valueOf(System.currentTimeMillis() - this.mServiceBegin);
        PushLog.inst().log("PushReporter stat outline service destroy: " + r5);
        handleReportEvent(r9, "push_stat_service_destroy", r5, null, null);
        return;
    }

    private /* synthetic */ void lambda$statOutlineServiceFailure$8(Context r8, Throwable r9) {
        init(r8);
        if (PushLifecycleStatRecord.matchStat(r8) == false) goto L6;
        String r4 = Log.getStackTraceString(r9);
        PushLog.inst().log("PushReporter stat outline service failure: " + r4);
        handleReportEvent(r8, "push_stat_service_open_failure", r4, null, null);
        return;
    }

    private /* synthetic */ void lambda$statOutlineServiceStart$6(Context r9) {
        init(r9);
        if (PushLifecycleStatRecord.matchStat(r9) == false) goto L6;
        this.mServiceBegin = System.currentTimeMillis();
        PushLog.inst().log("PushReporter stat outline service start");
        handleReportEvent(r9, "push_stat_service_open_begin", null, null, null);
        return;
    }

    private /* synthetic */ void lambda$statOutlineServiceSuccess$7(Context r9) {
        init(r9);
        if (PushLifecycleStatRecord.matchStat(r9) == false) goto L6;
        String r5 = String.valueOf(System.currentTimeMillis() - this.mServiceBegin);
        PushLog.inst().log("PushReporter stat outline service success: " + r5);
        handleReportEvent(r9, "push_stat_service_open_success", r5, null, null);
        return;
    }

    private /* synthetic */ void lambda$uploadHttpResponseToHiido$15(Context r9, String r10, int r11, String r12) {
        init(r9);
        if (YYPush.getInstance().isExtReportEnble() == true) goto L7;
        PushLog.inst().log("PushReporter- uploadHttpResponseToHiido: dont report aid=" + r10);
        return;
    L7:
        if (this.statisAPI == null) goto L17;
        PushLog.inst().log("PushReporter.uploadHttpResponseToHiido begin to upload aid = " + r10);
        if (r11 != 0) goto L12;
        this.statisAPI.s(TokenStore.getInstance().getBindAccount(), r10, "200", 0, TokenStore.getInstance().getTokenID());
        return;
    L12:
        if (r11 != 1) goto L14;
        PushLog.inst().log("PushReporter.uploadHttpResponseToHiido begin to upload failMsg:" + r12);
        com.yy.hiidostatis.defs.d r0 = this.statisAPI;
        long r1 = TokenStore.getInstance().getBindAccount();
        String r7 = TokenStore.getInstance().getTokenID();
        String r4 = "401";
        String r5 = "401";
    L15:
        r0.q(r1, r10, r4, r5, r12, r7);
        return;
    L14:
        r0 = this.statisAPI;
        r1 = TokenStore.getInstance().getBindAccount();
        r7 = TokenStore.getInstance().getTokenID();
        r4 = "0";
        r5 = "0";
        goto L15
    }

    public static /* synthetic */ void m(PushReporter r0, Context r1, JSONArray r2, boolean r3) {
        r0.lambda$statLifecycleCallback$2(r1, r2, r3);
    }

    public static /* synthetic */ void n(PushReporter r0, Context r1, String r2, String r3, Property r4) {
        r0.lambda$reportNotificationEventToHiido$14(r1, r2, r3, r4);
    }

    public static /* synthetic */ void o(PushReporter r0, Context r1) {
        r0.lambda$reportGooglePlayServiceToHiido$19(r1);
    }

    public static /* synthetic */ void p(PushReporter r0, Context r1, long r2, String r4, boolean r5) {
        r0.lambda$statLifecycleReceive$0(r1, r2, r4, r5);
    }

    public static /* synthetic */ void q(PushReporter r0, Context r1) {
        r0.lambda$statOutlineServiceStart$6(r1);
    }

    public static /* synthetic */ void r(PushReporter r0, Context r1, String r2) {
        r0.lambda$statHttpRequest$10(r1, r2);
    }

    public static /* synthetic */ void s(PushReporter r0, Context r1) {
        r0.lambda$statOutlineServiceSuccess$7(r1);
    }

    public static /* synthetic */ void t(PushReporter r0, Context r1, boolean r2, String r3, String r4) {
        r0.lambda$statHttpResponse$11(r1, r2, r3, r4);
    }

    public static /* synthetic */ void u(PushReporter r0, Context r1) {
        r0.lambda$statOutlineServiceDestroy$9(r1);
    }

    public static /* synthetic */ void v(PushReporter r0, Context r1, Throwable r2) {
        r0.lambda$statOutlineServiceFailure$8(r1, r2);
    }

    public void newReportFailEvtToHiido(final Context r9, final String r10, final String r11, final String r12) {
        PushThreadPool.statExecutor().execute(new r(this, r9, r10, r11, r12));
    }

    public void newReportSucEvtToHiido(final Context r3, final String r4) {
        PushThreadPool.statExecutor().execute(new c(this, r3, r4));
    }

    public void reportEvent(Context r2, String r3) {
        reportEvent(r2, r3, "");
    }

    public void reportEvent(final Context r3, final String r4, final String r5) {
        PushThreadPool.statExecutor().execute(new n(this, r3, r4, r5));
    }

    public void reportFetchOutlieMsgEventToHiido(final Context r9, final String r10, final String r11, final Map<String, String> r12) {
        PushThreadPool.statExecutor().execute(new o(this, r9, r11, r10, r12));
    }

    public void reportGooglePlayServiceToHiido(final Context r3) {
        PushThreadPool.statExecutor().execute(new g(this, r3));
    }

    public void reportHmsVersionEventToHiido(final Context r3) {
        PushThreadPool.statExecutor().execute(new t(this, r3));
    }

    public void reportNotificationEventToHiido(final Context r9, final String r10, final String r11, final Property r12) {
        PushThreadPool.statExecutor().execute(new m(this, r9, r11, r10, r12));
    }

    public void reportPermissionEventToHiido(final Context r9, final String r10, final String r11, final Property r12) {
        PushThreadPool.statExecutor().execute(new u(this, r9, r11, r10, r12));
    }

    public void reportRegisterEventToHiido(final Context r3, final String r4) {
        PushThreadPool.statExecutor().execute(new v(this, r3, r4));
    }

    public void statHttpRequest(final Context r3, final String r4) {
        PushThreadPool.statExecutor().execute(new e(this, r3, r4));
    }

    public void statHttpResponse(final Context r9, final String r10, final boolean r11, final String r12) {
        PushThreadPool.statExecutor().execute(new q(this, r9, r11, r10, r12));
    }

    public void statLifecycleCallback(final Context r9, final long r10, final boolean r12) {
        PushThreadPool.statExecutor().execute(new a(this, r9, r10, r12));
    }

    public void statLifecycleCallback(final Context r3, final JSONArray r4, final boolean r5) {
        PushThreadPool.statExecutor().execute(new i(this, r3, r4, r5));
    }

    public void statLifecycleProbe(final Context r3, final long r4) {
        PushThreadPool.statExecutor().execute(new p(this, r3, r4));
    }

    public void statLifecycleReceive(final Context r10, final long r11, final String r13, final boolean r14) {
        PushThreadPool.statExecutor().execute(new d(this, r10, r11, r13, r14));
    }

    public void statLifecycleShow(final Context r3, final long r4) {
        PushThreadPool.statExecutor().execute(new j(this, r3, r4));
    }

    public void statLifecycleShow(final Context r9, final long r10, final boolean r12) {
        PushThreadPool.statExecutor().execute(new l(this, r9, r10, r12));
    }

    public void statOutlineServiceDestroy(final Context r3) {
        PushThreadPool.statExecutor().execute(new h(this, r3));
    }

    public void statOutlineServiceFailure(final Context r3, final Throwable r4) {
        PushThreadPool.statExecutor().execute(new b(this, r3, r4));
    }

    public void statOutlineServiceStart(final Context r3) {
        PushThreadPool.statExecutor().execute(new s(this, r3));
    }

    public void statOutlineServiceSuccess(final Context r3) {
        PushThreadPool.statExecutor().execute(new k(this, r3));
    }

    public void uploadHttpResponseToHiido(final Context r9, final int r10, final String r11, final String r12) {
        PushThreadPool.statExecutor().execute(new f(this, r9, r11, r10, r12));
    }
}
