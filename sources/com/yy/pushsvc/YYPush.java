package com.yy.pushsvc;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.format.Time;
import android.util.Log;
import androidx.appcompat.widget.j0;
import androidx.browser.trusted.c;
import androidx.core.app.u0;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.messaging.FirebaseMessaging;
import com.heytap.mcssdk.PushManager;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.push.HmsMessaging;
import com.joyy.apm.reporter.api.a;
import com.live.party.R;
import com.xiaomi.channel.commonutils.android.Region;
import com.xiaomi.mipush.sdk.MiPushClient;
import com.xiaomi.push.service.i0;
import com.xiaomi.push.service.receivers.NetworkStatusReceiver;
import com.yy.hiidostatis.defs.obj.Property;
import com.yy.pushsvc.apm.ApmReportTools;
import com.yy.pushsvc.log.ILogHandler;
import com.yy.pushsvc.receiver.NetworkChangeReceiver;
import com.yy.pushsvc.receiver.ScreenChangeReceiver;
import com.yy.pushsvc.receiver.YYPushCallBackManager;
import com.yy.pushsvc.receiver.YYPushKitErrorCodes;
import com.yy.pushsvc.receiver.YYPushMsgDispatcher;
import com.yy.pushsvc.receiver.YYPushToken;
import com.yy.pushsvc.report.PushReporter;
import com.yy.pushsvc.report.TokenRegisterState;
import com.yy.pushsvc.report.YYPushDeviceInfoHttp;
import com.yy.pushsvc.report.YYPushReportStatisticsHttp;
import com.yy.pushsvc.report.YYTokenBindHttp;
import com.yy.pushsvc.report.YYTokenLoginHttp;
import com.yy.pushsvc.report.YYTokenUnBindHttp;
import com.yy.pushsvc.repush.RepushManager;
import com.yy.pushsvc.service.ForegroundLiveService;
import com.yy.pushsvc.service.KeepLiveJobService;
import com.yy.pushsvc.service.outline.FetchOutlineMsgLocalService;
import com.yy.pushsvc.service.outline.FetchOutlineMsgService;
import com.yy.pushsvc.simplify.AppPushInfo;
import com.yy.pushsvc.simplify.TokenStore;
import com.yy.pushsvc.template.TemplateConfig;
import com.yy.pushsvc.template.TemplateManager;
import com.yy.pushsvc.thirdparty.PushOppoRegisterCallBack;
import com.yy.pushsvc.util.ActivityLifecycleHelper;
import com.yy.pushsvc.util.AppPackageUtil;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.PushThreadPool;
import com.yy.pushsvc.util.StringUtil;
import com.yy.pushsvc.util.SystemUtil;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class YYPush {
    private static final Set<Integer> schedulerHour = null;
    private static int schedulerMinute;
    private volatile boolean isAppCreate;
    private boolean isXMNetReceiverEnable;
    private boolean lockReshow;
    private volatile IAcquireAppState mAcquireAppState;
    private Context mContext;
    private boolean mExtReportEnble;
    private final AtomicBoolean mInit;
    private volatile boolean mIsUseJobSchedulerFlag;
    private volatile int mJobId;
    private String mXiaomiId;
    private String mXiaomiKey;
    private boolean suspendStrategyEnable;

    /* JADX INFO: renamed from: com.yy.pushsvc.YYPush$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ YYPush this$0;
        final /* synthetic */ Context val$context;

        AnonymousClass1(YYPush r1, Context r2) {
            this.this$0 = r1;
            this.val$context = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            PushLog.inst().log("YYPush.asyncinitAllPush use ThirdPartyPush, manufacturer=" + Build.MANUFACTURER + ", sdkVersion:" + AppPushInfo.getYYPushVersion(this.val$context));
            YYPush.access$200(this.this$0);     // Catch: Throwable -> L5
        L7:
            TokenStore.getInstance().init(this.val$context);
            YYPushDeviceInfoHttp.getInstance().init();
            PushReporter.getInstance().reportRegisterEventToHiido(this.val$context, "registerPushSdkState");
            boolean r2 = false;
            r2 = u0.d(this.val$context.getApplicationContext()).a();     // Catch: Exception -> L10
        L12:
            PushReporter.getInstance().reportEvent(this.val$context, "push_init_event", String.valueOf(r2));
            PushReporter.getInstance().reportEvent(this.val$context, "register_fcm_token");
            PushReporter.getInstance().reportGooglePlayServiceToHiido(this.val$context);
            YYPush.access$300(this.this$0, this.val$context);
            u0 r3 = u0.d(this.val$context.getApplicationContext());     // Catch: Exception -> L15
            Property r4 = new Property();     // Catch: Exception -> L15
            boolean r5 = r3.a();     // Catch: Exception -> L15
            PushLog.inst().log("YYPush.asyncinitAllPush notificationPermission:" + r5);     // Catch: Exception -> L15
            r4.putString("NotificationPermission", String.valueOf(r5));     // Catch: Exception -> L15
            PushReporter.getInstance().reportPermissionEventToHiido(this.val$context, "NotificationPermission", Build.BRAND, r4);     // Catch: Exception -> L15
        L18:
            if (SystemUtil.isXiaoMi() == false) goto L20;
        L28:
            YYPush.access$500(this.this$0, this.val$context);
        L36:
            e = move-exception;
            PushLog.inst().log("YYPush.asyncinitAllPush exception:" + e);
        L38:
            HashSet r0 = new HashSet();
            if (YYPush.access$700(this.this$0) == false) goto L45;
            if (YYPush.access$800(this.this$0) == false) goto L43;
            YYPush.access$900(this.this$0, this.val$context);
        L43:
            r0.add("Xiaomi");
            TokenRegisterState.getInstance().doStateCheck(r0, this.val$context);
            PushLog.inst().log("YYPush.asyncinitAllPush, register xiaomi push sdk");
            MiPushClient.setRegion(Region.Global);
            MiPushClient.registerPush(this.val$context, YYPush.access$1000(this.this$0), YYPush.access$1100(this.this$0));
            new Property().putString("registerPushSdk", "Xiaomi");
            PushReporter.getInstance().reportRegisterEventToHiido(this.val$context, "registerXiaoMiPushSdkState");
            PushReporter r1 = PushReporter.getInstance();
            Context r6 = this.val$context;
            String r7 = "register_xiaomi_token";
        L47:
            r1.reportEvent(r6, r7);
        L54:
            JSONArray r8 = TokenStore.getInstance().getUnReportedStasticsFromDb(this.val$context);
            if (r8 == null) goto L57;
            PushLog.inst().log("YYPush.asyncinitAllPush , db has reportStastics begin to call doReportStatisticsByHttp");
            YYPushReportStatisticsHttp.getInstance().doReportStatisticsByHttp(this.val$context, r8);
        L58:
            YYPush.access$1400(this.this$0, this.val$context);
            if (AppPushInfo.getIsNeedAccountSync() == false) goto L74;
            YYPush.access$1500(this.this$0, this.val$context);
            return;
        L74:
            return;
        L57:
            PushLog.inst().log("YYPush.asyncinitAllPush , db has no reportStastics");
            goto L58
        L45:
            if (YYPush.access$1200(this.this$0, this.val$context) == false) goto L49;
            AGConnectInstance.initialize(this.val$context);
            HmsMessaging.getInstance(this.val$context).setAutoInitEnabled(true);
            r0.add("HUAWEI");
            TokenRegisterState.getInstance().doStateCheck(r0, this.val$context);
            PushReporter.getInstance().reportRegisterEventToHiido(this.val$context, "registerHuaWeiPushSdkState");
            r1 = PushReporter.getInstance();
            r6 = this.val$context;
            r7 = "register_huawei_token";
            goto L47
        L49:
            if (YYPush.access$1300(this.this$0, this.val$context) == false) goto L54;
            PushManager r9 = PushManager.getInstance();     // Catch: Throwable -> L52
            Context r10 = this.val$context;     // Catch: Throwable -> L52
            r9.register(r10, AppPushInfo.getOpushAppkey(r10), AppPushInfo.getOpushAppSecret(this.val$context), new PushOppoRegisterCallBack());     // Catch: Throwable -> L52
            PushReporter.getInstance().reportRegisterEventToHiido(this.val$context, "registerOppoPushSdkState");     // Catch: Throwable -> L52
            PushReporter.getInstance().reportEvent(this.val$context, "register_oppo_token");     // Catch: Throwable -> L52
        L52:
            th = move-exception;
            PushLog.inst().log("YYPush- register, failed:" + th);
            goto L54
        L30:
            if (TextUtils.isEmpty(AppPushInfo.getFcmToken()) == false) goto L32;
        L34:
            FirebaseInstanceId.getInstance().getInstanceId().addOnCompleteListener(new AnonymousClass2(this)).addOnFailureListener(new C26761(this));     // Catch: Exception -> L36
            goto L38
        L32:
            if (YYPushCallBackManager.getInstance().getPushTokenCallBack() == null) goto L34;
            YYPushCallBackManager.getInstance().getPushTokenCallBack().onSuccess(AppPushInfo.getFcmToken());     // Catch: Exception -> L36
            goto L34
        L20:
            if (SystemUtil.isHuaWei() == true) goto L28;
            YYPush.access$400(this.this$0, this.val$context);
        L26:
            e = move-exception;
            PushLog.inst().log("YYPush.asyncinitAllPush Exception:" + e);
            goto L28
        L23:
            if (Build.VERSION.SDK_INT >= 24) goto L28;
            this.val$context.startService(new Intent(this.val$context, ForegroundLiveService.class));     // Catch: Exception -> L26
        L15:
            e = move-exception;
            PushLog.inst().log("YYPush.asyncinitAllPush exception:" + e);
        L10:
            e = move-exception;
            Log.e("YYPush", "run exception:" + e);
        L5:
            th = move-exception;
            PushLog.inst().log("YYPush.asyncinitAllPush createNotificationChannel " + Log.getStackTraceString(th));
            goto L7
        }
    }

    private static class Holder {
        private static final YYPush INSTANCE = null;

        static {
            INSTANCE = new YYPush(null);
        }

        private Holder() {
        }

        static /* synthetic */ YYPush access$100() {
            return INSTANCE;
        }
    }

    public interface IYYPushTokenCallback {
        void onFailed(YYPushKitErrorCodes r1);

        void onSuccess(String r1);

        void onUpdateServerUninstallFcmToken(String r1);
    }

    static {
        schedulerHour = new HashSet();
        schedulerMinute = 20;
    }

    private YYPush() {
        this.mXiaomiId = "";
        this.mXiaomiKey = "";
        this.mIsUseJobSchedulerFlag = true;
        this.isXMNetReceiverEnable = true;
        this.mInit = new AtomicBoolean(false);
        this.lockReshow = false;
    }

    /* synthetic */ YYPush(AnonymousClass1 r1) {
        this();
    }

    static /* synthetic */ String access$1000(YYPush r0) {
        return r0.mXiaomiId;
    }

    static /* synthetic */ String access$1100(YYPush r0) {
        return r0.mXiaomiKey;
    }

    static /* synthetic */ boolean access$1200(YYPush r0, Context r1) {
        return r0.canUseHuaWei(r1);
    }

    static /* synthetic */ boolean access$1300(YYPush r0, Context r1) {
        return r0.canUseOppo(r1);
    }

    static /* synthetic */ void access$1400(YYPush r0, Context r1) {
        r0.registerNetWorkChangeReceiver(r1);
    }

    static /* synthetic */ void access$1500(YYPush r0, Context r1) {
        r0.startAccountSync(r1);
    }

    static /* synthetic */ void access$200(YYPush r0) {
        r0.createNotificationChannel();
    }

    static /* synthetic */ void access$300(YYPush r0, Context r1) {
        r0.registerYYPush(r1);
    }

    static /* synthetic */ void access$400(YYPush r0, Context r1) {
        r0.schedulerJob(r1);
    }

    static /* synthetic */ void access$500(YYPush r0, Context r1) {
        r0.setupFetchOutlineMsg(r1);
    }

    static /* synthetic */ boolean access$600(YYPush r0, String r1) {
        return r0.isJsonObject(r1);
    }

    static /* synthetic */ boolean access$700(YYPush r0) {
        return r0.canUseXiaoMi();
    }

    static /* synthetic */ boolean access$800(YYPush r0) {
        return r0.isXMNetReceiverEnable;
    }

    static /* synthetic */ void access$900(YYPush r0, Context r1) {
        r0.registerXiaoMiNetWorkChangeReceiver(r1);
    }

    private void asyncinitAllPush(Context r3) {
        PushThreadPool.getPool().execute(new AnonymousClass1(this, r3));
    }

    private long calculateSchedulerDelay(int r7, int r8) {
        Time r0 = new Time();
        r0.setToNow();
        int r1 = r0.hour;
        int r2 = r0.minute;
        int r3 = r8 + 30;
        int r4 = (new Random().nextInt(r3) % ((r3 - r8) + 1)) + r8;
        if (r4 < 60) goto L5;
        r7 = (r7 + 1) % 24;
    L5:
        int r5 = r4 % 60;
        Log.i("YYPush", "calculateSchedulerDelay: currentHour:" + r1 + ", currentMinute:" + r2 + ", schedulerHour:" + r7 + ", schedulerMinute:" + r5);
        PushLog.inst().log("currentHour = " + r1 + ", currentMinute = " + r2 + ", schedulerHour = " + r7 + ", schedulerMinute = " + r5);
        if (r1 < 0) goto L9;
        if (r1 >= r7) goto L9;
        return (((r7 - r1) * 60) - r2) + r5;
    L9:
        if (r1 != r7) goto L13;
        if (r2 >= r5) goto L13;
        return r5 - r2;
    L13:
        return ((((24 - r1) * 60) - r2) + (r7 * 60)) + r5;
    }

    private boolean canUseHuaWei(Context r4) {
        if (SystemUtil.isHuaWei() == false) goto L11;
        PushReporter.getInstance().reportHmsVersionEventToHiido(r4);
        if (isSupportHms(r4) == true) goto L7;
    L10:
        PushReporter.getInstance().reportRegisterEventToHiido(r4, "huaWeiNotRegisterHuaWeiPushSdkState");
        goto L11
    L7:
        if (AppPushInfo.getUseHuawei() == false) goto L10;
        return true;
    L11:
        return false;
    }

    private boolean canUseOppo(Context r8) {
        String r1 = AppPushInfo.getOpushAppkey(r8);     // Catch: Exception -> L17
        String r2 = AppPushInfo.getOpushAppSecret(r8);     // Catch: Exception -> L17
        if (SystemUtil.isOppo() == true) goto L6;
    L12:
        boolean r3 = false;
    L13:
        PushLog.inst().log("YYPush.isSupportOpush:" + r3 + ",appKey:" + r1 + ",appSecret:" + r2);     // Catch: Exception -> L17
        if (r3 == true) goto L16;
        PushReporter.getInstance().reportRegisterEventToHiido(r8, "OppoNotRegisterOppoPushSdkState");     // Catch: Exception -> L17
    L16:
        return r3;
    L6:
        if (PushManager.isSupportPush(r8) == false) goto L12;
        if (StringUtil.isNullOrEmpty(r1) == true) goto L12;
        if (StringUtil.isNullOrEmpty(r2) == true) goto L12;
        r3 = true;
    L17:
        e = move-exception;
        PushLog.inst().log("YYPush.isSupportOpush exception:" + Log.getStackTraceString(e));
        return false;
    }

    private boolean canUseXiaoMi() {
        if (SystemUtil.isXiaoMi() == true) goto L5;
    L15:
        return false;
    L5:
        if (SystemUtil.isMiUi() == true) goto L7;
    L14:
        PushReporter.getInstance().reportRegisterEventToHiido(this.mContext, "XiaoMiNotRegisterXiaoMiPushSdkState");
        goto L15
    L7:
        if (TextUtils.isEmpty(this.mXiaomiId) == true) goto L14;
        if (TextUtils.isEmpty(this.mXiaomiKey) == true) goto L14;
        if (AppPushInfo.getUseXiaomi() == false) goto L14;
        return true;
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT < 26) goto L6;
        String r0 = getContext().getString(R.string.channel_name);
        String r1 = getContext().getString(R.string.channel_description);
        NotificationChannel r4 = new NotificationChannel(String.valueOf(AppPushInfo.getYYKey(getContext())), r0, 3);
        i0.a(r4, r1);
        c.a((NotificationManager) j0.a(getContext(), NotificationManager.class), r4);
        return;
    }

    public static YYPush getInstance() {
        return Holder.access$100();
    }

    private boolean isJsonObject(String r6) {
        JSONObject r2 = new JSONObject(r6);     // Catch: Exception -> L9
        if (r2.has("token") == false) goto L8;
        PushLog.inst().log("YYPush.isJsonObject getToken from fcm , token:" + r2.getString("token"));     // Catch: Exception -> L9
        return true;
    L8:
        return false;
    L9:
        e = move-exception;
        PushLog.inst().log("YYPush.isJsonObject exception:" + e);
        return false;
    }

    private boolean isSupportHms(Context r2) {
        if (HuaweiApiAvailability.getInstance().isHuaweiMobileServicesAvailable(r2) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    private void onAppCreate(Context r2) {
        if (this.isAppCreate == true) goto L5;
        ActivityLifecycleHelper.setActivityLifecycleCallback(r2);
    L5:
        this.isAppCreate = true;
    }

    private void registerNetWorkChangeReceiver(Context r4) {
        PushLog.inst().log("YYPush.registerNetWorkChangeReceiver");     // Catch: Throwable -> L4
        r4.registerReceiver(new NetworkChangeReceiver(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        PushLog.inst().log("YYPush.registerNetWorkChangeReceiver//erro=" + th);
    }

    private void registerXiaoMiNetWorkChangeReceiver(Context r4) {
        PushLog.inst().log("YYPush.registerXiaoMiNetWorkChangeReceiver");     // Catch: Throwable -> L4
        r4.registerReceiver(new NetworkStatusReceiver(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        PushLog.inst().log("YYPush.registerXiaoMiNetWorkChangeReceiver//erro=" + th);
    }

    private void registerYYPush(Context r2) {
        YYTokenLoginHttp.getinstance().registerYYPush(r2);
    }

    private void schedulerJob(Context r11) {
        PushLog.inst().log("YYPush.schedulerJob mIsUseJobSchedulerFlag = " + this.mIsUseJobSchedulerFlag);     // Catch: Exception -> L11
        if (this.mIsUseJobSchedulerFlag == false) goto L21;
        ComponentName r0 = new ComponentName(r11, KeepLiveJobService.class);     // Catch: Exception -> L11
        JobScheduler r12 = (JobScheduler) r11.getSystemService("jobscheduler");     // Catch: Exception -> L11
        Set<Integer> r1 = schedulerHour;     // Catch: Exception -> L11
        r1.add(10);     // Catch: Exception -> L11
        r1.add(14);     // Catch: Exception -> L11
        r1.add(18);     // Catch: Exception -> L11
        r1.add(22);     // Catch: Exception -> L11
        Iterator<Integer> r2 = r1.iterator();     // Catch: Exception -> L11
    L6:
        if (r2.hasNext() == false) goto L22;
        Integer r3 = r2.next();     // Catch: Exception -> L11
        int r4 = this.mJobId;     // Catch: Exception -> L11
        this.mJobId = r4 + 1;     // Catch: Exception -> L11
        JobInfo.Builder r5 = new JobInfo.Builder(r4, r0);     // Catch: Exception -> L11
        long r6 = calculateSchedulerDelay(r3.intValue(), schedulerMinute) * 60;     // Catch: Exception -> L11
        r5.setMinimumLatency(r6 * 1000);     // Catch: Exception -> L11
        r5.setOverrideDeadline((r6 + 150) * 1000);     // Catch: Exception -> L11
        r5.setRequiredNetworkType(1);     // Catch: Exception -> L11
        r5.setRequiresDeviceIdle(false);     // Catch: Exception -> L11
        r5.setRequiresCharging(false);     // Catch: Exception -> L11
        if (r12 == null) goto L6;
        r12.schedule(r5.build());     // Catch: Exception -> L11
        goto L6
    L22:
        return;
    L21:
        return;
    L11:
        e = move-exception;
        PushLog.inst().log("PushMgr.schedulerJob exception:" + e);
    }

    private void setupFetchOutlineMsg(Context r9) {
        int r0 = AppPushInfo.getSDKVersion();
        final boolean r1 = AppPushInfo.isEnableFetchOutlineMsg();
        String r2 = "" + AppPushInfo.getYYKey(r9);
        PushLog.inst().log("YYPush:" + r2 + ".asyncinitAllPush isEnableFetchOutlineMsg:" + r1 + ",sysSdkVer:" + r0);
        PushReporter.getInstance().reportFetchOutlieMsgEventToHiido(r9, "fetchOutlineMsgEnable", r2, new AnonymousClass2(this, r1));
        if (r1 == false) goto L9;
        if (r0 <= 22) goto L9;
        Intent r4 = new Intent(r9, FetchOutlineMsgService.class);     // Catch: Exception -> L7
        r4.putExtra("isEnable", true);     // Catch: Exception -> L7
        r4.putExtra("isTestEnv", AppPushInfo.isTestEnv());     // Catch: Exception -> L7
        r4.putExtra("isHttp", AppPushInfo.isUseHttpFetchOutlineMsg());     // Catch: Exception -> L7
        r4.putExtra("host", AppPushInfo.getPushDomain());     // Catch: Exception -> L7
        r9.startService(r4);     // Catch: Exception -> L7
    L7:
        e = move-exception;
        PushLog.inst().log("YYPush start outline service failure: " + Log.getStackTraceString(e));
    L9:
        if (r1 == false) goto L25;
        if (r0 <= 22) goto L26;
        PushReporter.getInstance().statOutlineServiceStart(r9);     // Catch: Throwable -> L16
        if (AppPushInfo.isUseBindFetchOutlineService() == false) goto L14;
        r9.getApplicationContext().bindService(new Intent(r9, FetchOutlineMsgLocalService.class), new AnonymousClass3(this), 1);     // Catch: Throwable -> L16
    L19:
        return;
    L14:
        r9.startService(new Intent(r9, FetchOutlineMsgLocalService.class));     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        PushReporter.getInstance().statOutlineServiceFailure(r9, th);
        return;
    L26:
        return;
    }

    private void startAccountSync(Context r8) {
        AccountManager r2 = (AccountManager) r8.getSystemService("account");     // Catch: Throwable -> L9
        PushLog.inst().log("YYPush.startAccountSync account period:" + AppPushInfo.getAccountSyncPeriod());     // Catch: Throwable -> L9
        String r4 = r8.getString(R.string.app_name);     // Catch: Throwable -> L9
        String r5 = r8.getPackageName();     // Catch: Throwable -> L9
        if (TextUtils.isEmpty(r4) == false) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r5) == true) goto L15;
        Account r6 = new Account(r8.getString(R.string.app_name), r8.getPackageName() + ".sync.account.type");     // Catch: Throwable -> L9
        r2.addAccountExplicitly(r6, null, null);     // Catch: Throwable -> L9
        ContentResolver.setIsSyncable(r6, r8.getPackageName() + ".account.provider", 1);     // Catch: Throwable -> L9
        ContentResolver.setSyncAutomatically(r6, r8.getPackageName() + ".account.provider", true);     // Catch: Throwable -> L9
        ContentResolver.addPeriodicSync(r6, r8.getPackageName() + ".account.provider", new Bundle(), AppPushInfo.getAccountSyncPeriod());     // Catch: Throwable -> L9
        PushReporter.getInstance().newReportSucEvtToHiido(r8, "hiidoAddAccountEventId");     // Catch: Throwable -> L9
        return;
    L15:
        return;
    L9:
        th = move-exception;
        Log.e("YYPush", "startAccountSync: " + th);
        PushReporter.getInstance().newReportFailEvtToHiido(r8, "hiidoAddAccountEventId", "401", th.toString());
    }

    public YYPushKitErrorCodes bindAccount(String r3) {
        if (this.mContext != null) goto L7;
        return YYPushKitErrorCodes.ERROR;
    L7:
        return YYTokenBindHttp.getinstance().bindAccount(this.mContext, r3);
    }

    public IAcquireAppState getAcquireAppState() {
        return this.mAcquireAppState;
    }

    public Context getContext() {
        return this.mContext;
    }

    public boolean getIsForeground() {
        return ActivityLifecycleHelper.isForeground();
    }

    public boolean hadInit() {
        return this.mInit.get();
    }

    public void init(Context r4, IYYPushTokenCallback r5, String r6, String r7, String r8, IMsgArriveCallback r9) {
        if (r4 == null) goto L11;
        if (this.mInit.compareAndSet(false, true) == false) goto L12;
        this.mContext = r4;
        if (AppPackageUtil.isGtServiceProcess(r4) == false) goto L8;
        return;
    L8:
        onAppCreate(r4);
        YYPushMsgDispatcher.getInstance().init(r4, r9);
        this.mXiaomiId = r6;
        this.mXiaomiKey = r7;
        ScreenChangeReceiver.getInstance().register(r4);
        RepushManager.getInstance().init(r4);
        AppPushInfo.setXiaomiId(r6);
        AppPushInfo.setXiaomiKey(r7);
        AppPushInfo.getYYPushVersion(r4);
        AppPushInfo.setAppVersion(r8);
        YYPushToken.getInstance().register(r5);
        asyncinitAllPush(r4);
        TemplateManager.getInstance().init(r4);
        return;
    L12:
        return;
    L11:
        throw new IllegalArgumentException("context is null");
    }

    public boolean isExtReportEnble() {
        return this.mExtReportEnble;
    }

    public boolean isLockReshow() {
        return this.lockReshow;
    }

    public void isNeedAccountSync(boolean r3) {
        Log.i("YYPush", "setIsNeedAccountSync: " + r3);
        AppPushInfo.setIsNeedAccountSync(r3);
    }

    public void isNeedGetUnreadMsg(boolean r3) {
        Log.i("YYPush", "isGetUnreadMsg: " + r3);
    }

    public void isStartPushService(boolean r3) {
        Log.i("YYPush", "isStartPushService:" + r3);
    }

    public boolean isSuspendStrategyEnable() {
        return this.suspendStrategyEnable;
    }

    public boolean isXMNetReceiverEnable() {
        return this.isXMNetReceiverEnable;
    }

    public void reportPushShow(long r3) {
        PushReporter.getInstance().statLifecycleShow(this.mContext, r3);
    }

    public void setAccountSyncPeriod(int r3) {
        Log.i("YYPush", "setAccountSyncPeriod: " + r3);
        AppPushInfo.setAccountSyncPeriod(r3);
    }

    public void setAcquireAppState(IAcquireAppState r1) {
        this.mAcquireAppState = r1;
    }

    public void setApmReporter(a r1) {
        ApmReportTools.setApmReporter(r1);
    }

    public void setExtReportEnble(boolean r1) {
        this.mExtReportEnble = r1;
    }

    public void setFetchOutlineMsgEnable(boolean r3) {
        Log.i("YYPush", "setFetchOutlineMsgEnable: " + r3);
        AppPushInfo.setEnableFetchOutlineMsg(r3);
    }

    public void setFetchOutlineUseHttp(boolean r3) {
        Log.i("YYPush", "setFetchOutlineUseHttp: " + r3);
        AppPushInfo.setFetchOutlineUseHttp(r3);
    }

    public void setGetUnreadMsgMaxNum(int r3) {
        Log.i("YYPush", "setGetUnreadMsgMaxNum: " + r3);
        AppPushInfo.setGetUnreadMsgMaxNum(r3);
    }

    public void setLockReshow(boolean r1) {
        this.lockReshow = r1;
    }

    public void setLogDir(String r2) {
        AppPushInfo.setLogPath(this.mContext, r2);
    }

    public void setLogHandle(ILogHandler r2) {
        PushLog.inst().setLogHandler(r2);
    }

    public void setSuspendStrategyEnable(boolean r1) {
        this.suspendStrategyEnable = r1;
    }

    public void setTemplateConfig(TemplateConfig r2) {
        TemplateManager.getInstance().setConfig(r2);
    }

    public void setXMNetReceiverEnable(boolean r1) {
        this.isXMNetReceiverEnable = r1;
    }

    public YYPushKitErrorCodes unBindAccount(String r3) {
        return YYTokenUnBindHttp.getinstance().unBindAccount(this.mContext, r3);
    }

    public void uploadFcmClickEvtToHiido(Context r13, long r14, long r16) {
        PushLog.inst().log("YYPush.uploadFcmClickEvt msgid:" + r14 + ",pushid:" + r16);
        TokenStore.getInstance().uploadFcmReportStatistics(r13, FirebaseMessaging.INSTANCE_ID_SCOPE, r14, r16, 4, false);
    }

    public void uploadFcmUnreadMsgClickEvtToHiido(Context r13, long r14, long r16) {
        PushLog.inst().log("YYPush.uploadFcmUnreadMsgClickEvtToHiido msgid:" + r14 + ",pushid:" + r16);
        TokenStore.getInstance().uploadFcmReportStatistics(r13, FirebaseMessaging.INSTANCE_ID_SCOPE, r14, r16, 4, true);
    }

    public void uploadYYPushClickEvt(Context r3, long r4, long r6) {
        PushLog.inst().log("YYPush.uploadYYPushClickEvt msgId:" + r4 + ", pushId:" + r6);
    }
}
