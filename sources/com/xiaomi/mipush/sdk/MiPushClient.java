package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.android.Region;
import com.xiaomi.push.BuildConfig;
import com.xiaomi.push.Cdo;
import com.xiaomi.push.bg;
import com.xiaomi.push.cz;
import com.xiaomi.push.df;
import com.xiaomi.push.di;
import com.xiaomi.push.dj;
import com.xiaomi.push.dt;
import com.xiaomi.push.du;
import com.xiaomi.push.dy;
import com.xiaomi.push.ea;
import com.xiaomi.push.ec;
import com.xiaomi.push.service.at;
import com.xiaomi.push.service.aw;
import com.xiaomi.push.service.receivers.NetworkStatusReceiver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes4.dex */
public abstract class MiPushClient {
    private static Context sContext;
    private static long sCurMsgId;
    protected static volatile Region sUserSetRegion;

    public static class CodeResult {
        private long resultCode;

        public CodeResult() {
            this.resultCode = -1;
        }

        public long getResultCode() {
            return this.resultCode;
        }

        protected void setResultCode(long r1) {
            this.resultCode = r1;
        }
    }

    public interface ICallbackResult<R> {
        void onResult(R r1);
    }

    @Deprecated
    public static abstract class MiPushClientCallback {
        private String category;

        public MiPushClientCallback() {
        }

        protected String getCategory() {
            return this.category;
        }

        public void onCommandResult(String r1, long r2, String r4, List<String> r5) {
        }

        public void onInitializeResult(long r1, String r3, String r4) {
        }

        public void onReceiveMessage(MiPushMessage r1) {
        }

        public void onReceiveMessage(String r1, String r2, String r3, boolean r4) {
        }

        public void onSubscribeResult(long r1, String r3, String r4) {
        }

        public void onUnsubscribeResult(long r1, String r3, String r4) {
        }

        protected void setCategory(String r1) {
            this.category = r1;
        }
    }

    public static class TokenResult {
        private long resultCode;
        private String token;

        public TokenResult() {
            this.resultCode = -1;
        }

        public long getResultCode() {
            return this.resultCode;
        }

        public String getToken() {
            return this.token;
        }

        protected void setResultCode(long r1) {
            this.resultCode = r1;
        }

        protected void setToken(String r1) {
            this.token = r1;
        }
    }

    public interface UPSRegisterCallBack extends ICallbackResult<TokenResult> {
    }

    public interface UPSTurnCallBack extends ICallbackResult<CodeResult> {
    }

    public interface UPSUnRegisterCallBack extends ICallbackResult<TokenResult> {
    }

    static {
        sCurMsgId = System.currentTimeMillis();
        sUserSetRegion = null;
    }

    public MiPushClient() {
    }

    private static boolean acceptTimeSet(Context r1, String r2, String r3) {
        return TextUtils.equals(getAcceptTime(r1), r2 + "," + r3);
    }

    static /* synthetic */ Context access$000() {
        return sContext;
    }

    static /* synthetic */ void access$100(Context r0, String r1, String r2, MiPushClientCallback r3, String r4, ICallbackResult r5, String r6) {
        initialize(r0, r1, r2, r3, r4, r5, r6);
    }

    public static long accountSetTime(Context r2, String r3) {
        return r2.getSharedPreferences("mipush_extra", 0).getLong("account_" + r3, -1);
    }

    static synchronized void addAcceptTime(Context r3, String r4, String r5) {
        monitor-enter(MiPushClient.class);
        SharedPreferences.Editor r6 = r3.getSharedPreferences("mipush_extra", 0).edit();     // Catch: Throwable -> L7
        r6.putString("accept_time", r4 + "," + r5);     // Catch: Throwable -> L7
        com.xiaomi.channel.commonutils.android.h.a(r6);     // Catch: Throwable -> L7
        monitor-exit(MiPushClient.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    static synchronized void addAccount(Context r3, String r4) {
        monitor-enter(MiPushClient.class);
        r3.getSharedPreferences("mipush_extra", 0).edit().putLong("account_" + r4, System.currentTimeMillis()).commit();     // Catch: Throwable -> L7
        monitor-exit(MiPushClient.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    static synchronized void addAlias(Context r3, String r4) {
        monitor-enter(MiPushClient.class);
        r3.getSharedPreferences("mipush_extra", 0).edit().putLong("alias_" + r4, System.currentTimeMillis()).commit();     // Catch: Throwable -> L7
        monitor-exit(MiPushClient.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private static void addPullNotificationTime(Context r3) {
        SharedPreferences.Editor r4 = r3.getSharedPreferences("mipush_extra", 0).edit();
        r4.putLong("last_pull_notification", System.currentTimeMillis());
        com.xiaomi.channel.commonutils.android.h.a(r4);
    }

    private static void addRegRequestTime(Context r3) {
        SharedPreferences.Editor r4 = r3.getSharedPreferences("mipush_extra", 0).edit();
        r4.putLong("last_reg_request", System.currentTimeMillis());
        com.xiaomi.channel.commonutils.android.h.a(r4);
    }

    static synchronized void addTopic(Context r3, String r4) {
        monitor-enter(MiPushClient.class);
        r3.getSharedPreferences("mipush_extra", 0).edit().putLong("topic_" + r4, System.currentTimeMillis()).commit();     // Catch: Throwable -> L7
        monitor-exit(MiPushClient.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static long aliasSetTime(Context r2, String r3) {
        return r2.getSharedPreferences("mipush_extra", 0).getLong("alias_" + r3, -1);
    }

    private static void checkNotNull(Object r2, String r3) {
        if (r2 == null) goto L5;
        return;
    L5:
        throw new IllegalArgumentException("param " + r3 + " is not nullable");
    }

    private static boolean checkRegionNotMIUIPhone(Context r7, String r8) {
        boolean r2 = false;
        SharedPreferences r0 = sContext.getSharedPreferences("mipush_region", 0);
        String r3 = r0.getString("user_region", "");
        SharedPreferences.Editor r1 = r0.edit();
        if (TextUtils.isEmpty(r3) == false) goto L16;
        r1.putString("user_region", r8);
        String r9 = getAppRegion(r7);
        if (TextUtils.isEmpty(r9) == false) goto L7;
    L18:
        r1.putBoolean("req_hosts", true);
        r2 = true;
    L19:
        r1.apply();
        com.xiaomi.channel.commonutils.logger.b.m189a("current register region: " + r8);
        return r2;
    L7:
        if (Region.Europe.name().equals(r9) == true) goto L18;
        if (r9.equals(r8) == true) goto L19;
        if ("Singapore".equals(r9) == false) goto L18;
        if (Region.Global.name().equals(r8) == true) goto L19;
    L16:
        if (r8.equals(r3) == true) goto L19;
        r1.putString("user_region", r8);
        goto L18
    }

    protected static void clearExtras(Context r2) {
        SharedPreferences.Editor r3 = r2.getSharedPreferences("mipush_extra", 0).edit();
        r3.clear();
        r3.commit();
    }

    private static void clearExtrasForInitialize(Context r5) {
        SharedPreferences.Editor r0 = r5.getSharedPreferences("mipush_extra", 0).edit();
        Iterator<String> r1 = getAllAlias(r5).iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.remove("alias_" + r1.next());
        goto L4
    L6:
        Iterator<String> r2 = getAllUserAccount(r5).iterator();
    L8:
        if (r2.hasNext() == false) goto L10;
        r0.remove("account_" + r2.next());
        goto L8
    L10:
        Iterator<String> r6 = getAllTopic(r5).iterator();
    L12:
        if (r6.hasNext() == false) goto L14;
        r0.remove("topic_" + r6.next());
        goto L12
    L14:
        r0.remove("accept_time");
        r0.commit();
    }

    public static void clearLocalNotificationType(Context r2) {
        if (ag.a(r2).a("clearLocalNotificationType") == false) goto L5;
        return;
    L5:
        ag.a(r2).m230e();
    }

    public static void clearNotification(Context r2) {
        if (ag.a(r2).a("clearNotification") == false) goto L5;
        return;
    L5:
        ag.a(r2).a(-1);
    }

    public static void clearNotification(Context r2, int r3) {
        if (ag.a(r2).a("clearNotification") == false) goto L5;
        return;
    L5:
        ag.a(r2).a(r3);
    }

    public static void clearNotification(Context r2, String r3, String r4) {
        if (ag.a(r2).a("clearNotification") == false) goto L5;
        return;
    L5:
        ag.a(r2).a(r3, r4);
    }

    public static void disablePush(Context r2) {
        if (ag.a(r2).a("disablePush") == false) goto L5;
        return;
    L5:
        ag.a(r2).a(true);
    }

    public static void enablePush(Context r2) {
        if (ag.a(r2).a("enablePush") == false) goto L5;
        return;
    L5:
        ag.a(r2).a(false);
    }

    protected static String getAcceptTime(Context r2) {
        return r2.getSharedPreferences("mipush_extra", 0).getString("accept_time", "00:00-23:59");
    }

    public static List<String> getAllAlias(Context r3) {
        ArrayList r0 = new ArrayList();
        Iterator<String> r4 = r3.getSharedPreferences("mipush_extra", 0).getAll().keySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        String r1 = r4.next();
        if (r1.startsWith("alias_") == false) goto L4;
        r0.add(r1.substring(6));
        goto L4
    L8:
        return r0;
    }

    public static List<String> getAllTopic(Context r3) {
        ArrayList r0 = new ArrayList();
        Iterator<String> r4 = r3.getSharedPreferences("mipush_extra", 0).getAll().keySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L10;
        String r1 = r4.next();
        if (r1.startsWith("topic_") == false) goto L4;
        if (r1.contains("**ALL**") == true) goto L4;
        r0.add(r1.substring(6));
        goto L4
    L10:
        return r0;
    }

    public static List<String> getAllUserAccount(Context r3) {
        ArrayList r0 = new ArrayList();
        Iterator<String> r4 = r3.getSharedPreferences("mipush_extra", 0).getAll().keySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        String r1 = r4.next();
        if (r1.startsWith("account_") == false) goto L4;
        r0.add(r1.substring(8));
        goto L4
    L8:
        return r0;
    }

    public static String getAppRegion(Context r1) {
        if (a.m195a(r1).m204c() == true) goto L5;
        return null;
    L5:
        return a.m195a(r1).f();
    }

    protected static boolean getOpenFCMPush(Context r1) {
        checkNotNull(r1, "context");
        return d.a(r1).b(c.b);
    }

    protected static boolean getOpenHmsPush(Context r1) {
        checkNotNull(r1, "context");
        return d.a(r1).b(c.a);
    }

    protected static boolean getOpenOPPOPush(Context r1) {
        checkNotNull(r1, "context");
        return d.a(r1).b(c.c);
    }

    protected static boolean getOpenVIVOPush(Context r1) {
        return d.a(r1).b(c.d);
    }

    public static String getRegId(Context r1) {
        if (a.m195a(r1).m204c() == true) goto L5;
        return null;
    L5:
        return a.m195a(r1).m203c();
    }

    @Deprecated
    public static void initialize(Context r0, String r1, String r2, MiPushClientCallback r3) {
    }

    private static void initialize(Context r11, String r12, String r13, MiPushClientCallback r14, String r15, ICallbackResult r16, String r17) {
        com.xiaomi.channel.commonutils.logger.b.a(r11.getApplicationContext());     // Catch: Throwable -> L65
        com.xiaomi.channel.commonutils.logger.b.e("sdk_version = 5_1_1-G");     // Catch: Throwable -> L65
        if (r14 == null) goto L6;
        PushMessageHandler.a(r14);     // Catch: Throwable -> L65
    L6:
        if (r16 == null) goto L9;
        PushMessageHandler.a(r16);     // Catch: Throwable -> L65
    L9:
        if (com.xiaomi.channel.commonutils.android.j.m186a(sContext) == false) goto L12;
        p.a(sContext);     // Catch: Throwable -> L65
    L12:
        if (com.xiaomi.channel.commonutils.android.f.m179a() == false) goto L14;
        boolean r3 = false;
    L20:
        if (a.m195a(sContext).a() == Constants.a()) goto L22;
        boolean r5 = true;
    L23:
        if (r5 == true) goto L29;
        if (shouldSendRegRequest(sContext) == true) goto L29;
        ag.a(sContext).m223a();     // Catch: Throwable -> L65
        com.xiaomi.channel.commonutils.logger.b.m189a("Could not send  register message within 5s repeatly .");     // Catch: Throwable -> L65
        return;
    L29:
        if (r5 == false) goto L31;
    L50:
        String r2 = com.xiaomi.push.ad.a(6);     // Catch: Throwable -> L65
        a.m195a(sContext).m197a();     // Catch: Throwable -> L65
        a.m195a(sContext).a(Constants.a());     // Catch: Throwable -> L65
        a.m195a(sContext).a(r12, r13, r2);     // Catch: Throwable -> L65
        clearExtras(sContext);     // Catch: Throwable -> L65
        clearNotification(r11);     // Catch: Throwable -> L65
        du r4 = new du();     // Catch: Throwable -> L65
        r4.a(aw.b());     // Catch: Throwable -> L65
        r4.b(r12);     // Catch: Throwable -> L65
        r4.e(r13);     // Catch: Throwable -> L65
        r4.d(sContext.getPackageName());     // Catch: Throwable -> L65
        r4.f(r2);     // Catch: Throwable -> L65
        Context r0 = sContext;     // Catch: Throwable -> L65
        r4.c(com.xiaomi.channel.commonutils.android.a.m167a(r0, r0.getPackageName()));     // Catch: Throwable -> L65
        Context r1 = sContext;     // Catch: Throwable -> L65
        r4.b(com.xiaomi.channel.commonutils.android.a.a(r1, r1.getPackageName()));     // Catch: Throwable -> L65
        r4.h(BuildConfig.VERSION_NAME);     // Catch: Throwable -> L65
        r4.a(BuildConfig.VERSION_CODE);     // Catch: Throwable -> L65
        r4.a(dj.c);     // Catch: Throwable -> L65
        if (TextUtils.isEmpty(r15) == true) goto L53;
        r4.g(r15);     // Catch: Throwable -> L65
    L53:
        int r6 = com.xiaomi.channel.commonutils.android.c.a();     // Catch: Throwable -> L65
        if (r6 < 0) goto L56;
        r4.c(r6);     // Catch: Throwable -> L65
    L56:
        ag.a(sContext).a(r4, r5, r3);     // Catch: Throwable -> L65
        sContext.getSharedPreferences("mipush_extra", 4).getBoolean("mipush_registed", true);     // Catch: Throwable -> L65
    L57:
        addRegRequestTime(sContext);     // Catch: Throwable -> L65
        scheduleOcVersionCheckJob();     // Catch: Throwable -> L65
        if (sContext.getPackageName().equals("com.xiaomi.xmsf") == false) goto L60;
    L63:
        operateSyncAction(r11);     // Catch: Throwable -> L65
        return;
    L60:
        if (Logger.getUserLogger() == null) goto L62;
        Logger.setLogger(sContext, Logger.getUserLogger());     // Catch: Throwable -> L65
    L62:
        com.xiaomi.channel.commonutils.logger.b.a(2);     // Catch: Throwable -> L65
        goto L63
    L31:
        if (a.m195a(sContext).a(r12, r13) == false) goto L50;
        if (a.m195a(sContext).m207f() == true) goto L50;
        if (r3 == true) goto L50;
        if (1 != PushMessageHelper.getPushMode(sContext)) goto L38;
        checkNotNull(r14, "callback");     // Catch: Throwable -> L65
        r14.onInitializeResult(0, null, a.m195a(sContext).m203c());     // Catch: Throwable -> L65
    L39:
        ag.a(sContext).m223a();     // Catch: Throwable -> L65
        if (a.m195a(sContext).m199a() == false) goto L46;
        dt r7 = new dt();     // Catch: Throwable -> L65
        r7.b(a.m195a(sContext).m196a());     // Catch: Throwable -> L65
        r7.c(df.g.f298a);     // Catch: Throwable -> L65
        r7.a(aw.a());     // Catch: Throwable -> L65
        HashMap r8 = new HashMap();     // Catch: Throwable -> L65
        r7.f435a = r8;     // Catch: Throwable -> L65
        Context r9 = sContext;     // Catch: Throwable -> L65
        r8.put("app_version", com.xiaomi.channel.commonutils.android.a.m167a(r9, r9.getPackageName()));     // Catch: Throwable -> L65
        Map<String, String> r10 = r7.f435a;     // Catch: Throwable -> L65
        Context r18 = sContext;     // Catch: Throwable -> L65
        r10.put("app_version_code", Integer.toString(com.xiaomi.channel.commonutils.android.a.a(r18, r18.getPackageName())));     // Catch: Throwable -> L65
        r7.f435a.put("push_sdk_vn", BuildConfig.VERSION_NAME);     // Catch: Throwable -> L65
        r7.f435a.put("push_sdk_vc", Integer.toString(BuildConfig.VERSION_CODE));     // Catch: Throwable -> L65
        String r19 = a.m195a(sContext).e();     // Catch: Throwable -> L65
        if (TextUtils.isEmpty(r19) == true) goto L44;
        r7.f435a.put("deviceid", r19);     // Catch: Throwable -> L65
    L44:
        ag.a(sContext).a(r7, cz.i, false, null);     // Catch: Throwable -> L65
    L46:
        if (shouldUseMIUIPush(sContext) == false) goto L57;
        if (shouldPullNotification(sContext) == false) goto L57;
        dt r20 = new dt();     // Catch: Throwable -> L65
        r20.b(a.m195a(sContext).m196a());     // Catch: Throwable -> L65
        r20.c(df.j.f298a);     // Catch: Throwable -> L65
        r20.a(aw.a());     // Catch: Throwable -> L65
        r20.a(false);     // Catch: Throwable -> L65
        ag.a(sContext).a(r20, cz.i, false, null, false);     // Catch: Throwable -> L65
        addPullNotificationTime(sContext);     // Catch: Throwable -> L65
        goto L57
    L38:
        ArrayList r21 = new ArrayList();     // Catch: Throwable -> L65
        r21.add(a.m195a(sContext).m203c());     // Catch: Throwable -> L65
        MiPushCommandMessage r22 = PushMessageHelper.generateCommandMessage(bg.a.f190a, r21, 0, null, null);     // Catch: Throwable -> L65
        PushMessageHelper.sendCommandMessageBroadcast(sContext, r22);     // Catch: Throwable -> L65
        goto L39
    L22:
        r5 = false;
        goto L23
    L14:
        if (TextUtils.isEmpty(r17) == false) goto L17;
        com.xiaomi.channel.commonutils.logger.b.m189a("please set region before registering");     // Catch: Throwable -> L65
        return;
    L17:
        r3 = checkRegionNotMIUIPhone(sContext, r17);     // Catch: Throwable -> L65
    L65:
        th = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(th);
    }

    private static void operateSyncAction(Context r3) {
        if ("syncing".equals(x.a(sContext).a(am.a)) == false) goto L6;
        disablePush(sContext);
    L6:
        if ("syncing".equals(x.a(sContext).a(am.b)) == false) goto L9;
        enablePush(sContext);
    L9:
        if ("syncing".equals(x.a(sContext).a(am.c)) == false) goto L12;
        syncAssemblePushToken(sContext);
    L12:
        if ("syncing".equals(x.a(sContext).a(am.d)) == false) goto L15;
        syncAssembleFCMPushToken(sContext);
    L15:
        if ("syncing".equals(x.a(sContext).a(am.e)) == false) goto L18;
        syncAssembleCOSPushToken(r3);
    L18:
        if ("syncing".equals(x.a(sContext).a(am.f)) == false) goto L21;
        syncAssembleFTOSPushToken(r3);
        return;
    }

    public static void pausePush(Context r7, String r8) {
        if (ag.a(r7).a("pausePush") == false) goto L5;
        return;
    L5:
        setAcceptTime(r7, 0, 0, 0, 0, r8);
    }

    static void reInitialize(Context r5, dj r6) {
        com.xiaomi.channel.commonutils.logger.b.e("re-register reason: " + r6);
        String r0 = com.xiaomi.push.ad.a(6);
        String r1 = a.m195a(r5).m196a();
        String r2 = a.m195a(r5).b();
        a.m195a(r5).m197a();
        clearExtrasForInitialize(r5);
        clearNotification(r5);
        a.m195a(r5).a(Constants.a());
        a.m195a(r5).a(r1, r2, r0);
        du r3 = new du();
        r3.a(aw.b());
        r3.b(r1);
        r3.e(r2);
        r3.f(r0);
        r3.d(r5.getPackageName());
        r3.c(com.xiaomi.channel.commonutils.android.a.m167a(r5, r5.getPackageName()));
        r3.b(com.xiaomi.channel.commonutils.android.a.a(r5, r5.getPackageName()));
        r3.h(BuildConfig.VERSION_NAME);
        r3.a(BuildConfig.VERSION_CODE);
        r3.a(r6);
        int r7 = com.xiaomi.channel.commonutils.android.c.a();
        if (r7 < 0) goto L5;
        r3.c(r7);
    L5:
        ag.a(r5).a(r3, false, false);
    }

    @Deprecated
    public static void registerCrashHandler(Thread.UncaughtExceptionHandler r0) {
        Thread.setDefaultUncaughtExceptionHandler(r0);
    }

    private static void registerNetworkReceiver(Context r3) {
        IntentFilter r0 = new IntentFilter();     // Catch: Throwable -> L4
        r0.addAction("android.net.conn.CONNECTIVITY_CHANGE");     // Catch: Throwable -> L4
        r0.addCategory("android.intent.category.DEFAULT");     // Catch: Throwable -> L4
        com.xiaomi.channel.commonutils.android.g.a(r3.getApplicationContext(), new NetworkStatusReceiver(null), r0, 2);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("dynamic register network status receiver failed:" + th);
    }

    public static void registerPush(Context r1, String r2, String r3) {
        registerPush(r1, r2, r3, new PushConfiguration());
    }

    public static void registerPush(Context r6, String r7, String r8, PushConfiguration r9) {
        registerPush(r6, r7, r8, r9, null, null);
    }

    private static void registerPush(Context r2, final String r3, final String r4, PushConfiguration r5, final String r6, final ICallbackResult r7) {
        checkNotNull(r2, "context");
        checkNotNull(r3, "appID");
        checkNotNull(r4, "appToken");
        if (com.xiaomi.channel.commonutils.android.f.m179a() == true) goto L5;
        checkNotNull(sUserSetRegion, "region");
    L5:
        Context r0 = r2.getApplicationContext();
        sContext = r0;
        if (r0 != null) goto L8;
        sContext = r2;
    L8:
        Context r8 = sContext;
        if (ag.a(r8).a("registerPush") == false) goto L11;
        return;
    L11:
        com.xiaomi.channel.commonutils.android.j.a(r8);
        if (NetworkStatusReceiver.a() == true) goto L14;
        registerNetworkReceiver(sContext);
    L14:
        d.a(sContext).a(r5);
        com.xiaomi.push.o.a(r8).a(new AnonymousClass1(r3, r4, r6, r7));
    }

    public static void registerPush(Context r6, String r7, String r8, String r9) {
        registerPush(r6, r7, r8, new PushConfiguration(), r9, null);
    }

    public static void registerToken(Context r6, String r7, String r8, String r9, UPSRegisterCallBack r10) {
        if (ag.a(r6).a("registerToken") == false) goto L5;
        return;
    L5:
        registerPush(r6, r7, r8, new PushConfiguration(), null, r10);
    }

    static synchronized void removeAcceptTime(Context r3) {
        monitor-enter(MiPushClient.class);
        SharedPreferences.Editor r4 = r3.getSharedPreferences("mipush_extra", 0).edit();     // Catch: Throwable -> L7
        r4.remove("accept_time");     // Catch: Throwable -> L7
        com.xiaomi.channel.commonutils.android.h.a(r4);     // Catch: Throwable -> L7
        monitor-exit(MiPushClient.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    static synchronized void removeAccount(Context r3, String r4) {
        monitor-enter(MiPushClient.class);
        r3.getSharedPreferences("mipush_extra", 0).edit().remove("account_" + r4).commit();     // Catch: Throwable -> L7
        monitor-exit(MiPushClient.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    static synchronized void removeAlias(Context r3, String r4) {
        monitor-enter(MiPushClient.class);
        r3.getSharedPreferences("mipush_extra", 0).edit().remove("alias_" + r4).commit();     // Catch: Throwable -> L7
        monitor-exit(MiPushClient.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    static synchronized void removeAllAccounts(Context r3) {
        monitor-enter(MiPushClient.class);
        Iterator<String> r1 = getAllUserAccount(r3).iterator();     // Catch: Throwable -> L11
    L6:
        if (r1.hasNext() == false) goto L9;
        removeAccount(r3, r1.next());     // Catch: Throwable -> L11
        goto L6
    L9:
        monitor-exit(MiPushClient.class);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    static synchronized void removeAllAliases(Context r3) {
        monitor-enter(MiPushClient.class);
        Iterator<String> r1 = getAllAlias(r3).iterator();     // Catch: Throwable -> L11
    L6:
        if (r1.hasNext() == false) goto L9;
        removeAlias(r3, r1.next());     // Catch: Throwable -> L11
        goto L6
    L9:
        monitor-exit(MiPushClient.class);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    static synchronized void removeAllTopics(Context r3) {
        monitor-enter(MiPushClient.class);
        Iterator<String> r1 = getAllTopic(r3).iterator();     // Catch: Throwable -> L11
    L6:
        if (r1.hasNext() == false) goto L9;
        removeTopic(r3, r1.next());     // Catch: Throwable -> L11
        goto L6
    L9:
        monitor-exit(MiPushClient.class);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    static synchronized void removeTopic(Context r3, String r4) {
        monitor-enter(MiPushClient.class);
        r3.getSharedPreferences("mipush_extra", 0).edit().remove("topic_" + r4).commit();     // Catch: Throwable -> L7
        monitor-exit(MiPushClient.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static void reportAppRunInBackground(Context r6, boolean r7) {
        if (ag.a(r6).a("reportAppRunInBackground") == false) goto L6;
        return;
    L6:
        if (a.m195a(r6).m202b() == true) goto L8;
        return;
    L8:
        if (r7 == false) goto L10;
        df r8 = df.R;
    L11:
        dt r1 = new dt();
        r1.b(a.m195a(r6).m196a());
        r1.c(r8.f298a);
        r1.d(r6.getPackageName());
        r1.a(aw.a());
        r1.a(false);
        ag.a(r6).a(r1, cz.i, false, null, false);
        return;
    L10:
        r8 = df.Q;
        goto L11
    }

    static void reportIgnoreRegMessageClicked(Context r9, String r10, di r11, String r12, String r13) {
        dt r1 = new dt();
        if (TextUtils.isEmpty(r13) == false) goto L6;
        com.xiaomi.channel.commonutils.logger.b.d("do not report clicked message");
        return;
    L6:
        r1.b(r13);
        r1.c("bar:click");
        r1.a(r10);
        r1.a(false);
        ag.a(r9).a(r1, cz.i, false, true, r11, true, r12, r13);
    }

    public static void reportMessageClicked(Context r2, MiPushMessage r3) {
        if (ag.a(r2).a("reportMessageClicked") == false) goto L5;
        return;
    L5:
        di r0 = new di();
        r0.a(r3.getMessageId());
        r0.b(r3.getTopic());
        r0.d(r3.getDescription());
        r0.c(r3.getTitle());
        r0.c(r3.getNotifyId());
        r0.a(r3.getNotifyType());
        r0.b(r3.getPassThrough());
        r0.a(r3.getExtra());
        reportMessageClicked(r2, r3.getMessageId(), r0, null);
    }

    @Deprecated
    public static void reportMessageClicked(Context r2, String r3) {
        if (ag.a(r2).a("reportMessageClicked") == false) goto L5;
        return;
    L5:
        reportMessageClicked(r2, r3, null, null);
    }

    static void reportMessageClicked(Context r2, String r3, di r4, String r5) {
        dt r0 = new dt();
        if (TextUtils.isEmpty(r5) == true) goto L5;
    L9:
        r0.b(r5);
        r0.c("bar:click");
        r0.a(r3);
        r0.a(false);
        ag.a(r2).a(r0, cz.i, false, r4);
        return;
    L5:
        if (a.m195a(r2).m202b() == false) goto L7;
        r5 = a.m195a(r2).m196a();
        goto L9
    L7:
        com.xiaomi.channel.commonutils.logger.b.d("do not report clicked message");
    }

    public static void resumePush(Context r7, String r8) {
        if (ag.a(r7).a("resumePush") == false) goto L5;
        return;
    L5:
        setAcceptTime(r7, 0, 0, 23, 59, r8);
    }

    private static void scheduleOcVersionCheckJob() {
        com.xiaomi.push.o.a(sContext).a(new w(sContext), 86400, 5);
    }

    public static void setAcceptTime(Context r22, int r23, int r24, int r25, int r26, String r27) {
        if (ag.a(r22).a("setAcceptTime") == false) goto L5;
        return;
    L5:
        if (r23 < 0) goto L24;
        if (r23 >= 24) goto L24;
        if (r25 < 0) goto L24;
        if (r25 >= 24) goto L24;
        if (r24 < 0) goto L24;
        if (r24 >= 60) goto L24;
        if (r26 < 0) goto L24;
        if (r26 >= 60) goto L24;
        long r5 = ((TimeZone.getTimeZone("GMT+08").getRawOffset() - TimeZone.getDefault().getRawOffset()) / 1000) / 60;
        long r10 = ((((long) ((r23 * 60) + r24)) + r5) + 1440) % 1440;
        long r12 = ((((long) ((r25 * 60) + r26)) + r5) + 1440) % 1440;
        ArrayList r6 = new ArrayList();
        r6.add(String.format("%1$02d:%2$02d", new Object[]{Long.valueOf(r10 / 60), Long.valueOf(r10 % 60)}));
        r6.add(String.format("%1$02d:%2$02d", new Object[]{Long.valueOf(r12 / 60), Long.valueOf(r12 % 60)}));
        ArrayList r7 = new ArrayList();
        r7.add(String.format("%1$02d:%2$02d", new Object[]{Integer.valueOf(r23), Integer.valueOf(r24)}));
        r7.add(String.format("%1$02d:%2$02d", new Object[]{Integer.valueOf(r25), Integer.valueOf(r26)}));
        if (acceptTimeSet(r22, (String) r6.get(0), (String) r6.get(1)) == true) goto L18;
        setCommand(r22, bg.i.f190a, r6, r27);
        return;
    L18:
        if (1 != PushMessageHelper.getPushMode(r22)) goto L20;
        PushMessageHandler.a(r22, r27, bg.i.f190a, 0, null, r7);
        return;
    L20:
        PushMessageHelper.sendCommandMessageBroadcast(r22, PushMessageHelper.generateCommandMessage(bg.i.f190a, r7, 0, null, null));
        return;
    L24:
        throw new IllegalArgumentException("the input parameter is not valid.");
    }

    public static void setAlias(Context r2, String r3, String r4) {
        if (ag.a(r2).a("setAlias") == false) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r3) == true) goto L9;
        setCommand(r2, bg.c.f190a, r3, r4);
        return;
    }

    protected static void setCommand(Context r12, String r13, String r14, String r15) {
        ArrayList r6 = new ArrayList();
        if (TextUtils.isEmpty(r14) == true) goto L5;
        r6.add(r14);
    L5:
        bg r0 = bg.c;
        if (r0.f190a.equalsIgnoreCase(r13) == false) goto L14;
        if (Math.abs(System.currentTimeMillis() - aliasSetTime(r12, r14)) >= 86400000) goto L14;
        if (1 != PushMessageHelper.getPushMode(r12)) goto L12;
    L11:
        PushMessageHandler.a(r12, r15, r13, 0, null, r6);
        return;
    L12:
        PushMessageHelper.sendCommandMessageBroadcast(r12, PushMessageHelper.generateCommandMessage(r0.f190a, r6, 0, null, r15));
        return;
    L14:
        if (bg.d.f190a.equalsIgnoreCase(r13) == true) goto L16;
    L19:
        r0 = bg.e;
        if (r0.f190a.equalsIgnoreCase(r13) == false) goto L27;
        if (Math.abs(System.currentTimeMillis() - accountSetTime(r12, r14)) >= 3600000) goto L27;
        if (1 != PushMessageHelper.getPushMode(r12)) goto L12;
    L27:
        if (bg.f.f190a.equalsIgnoreCase(r13) == true) goto L29;
    L31:
        setCommand(r12, r13, r6, r15);
        return;
    L29:
        if (accountSetTime(r12, r14) >= 0) goto L31;
        StringBuilder r16 = new StringBuilder();
        String r17 = "Don't cancel account for ";
    L18:
        r16.append(r17);
        r16.append(com.xiaomi.push.ad.a(r6.toString(), 3));
        r16.append(" is unseted");
        com.xiaomi.channel.commonutils.logger.b.m189a(r16.toString());
        return;
    L16:
        if (aliasSetTime(r12, r14) >= 0) goto L19;
        r16 = new StringBuilder();
        r17 = "Don't cancel alias for ";
        goto L18
    }

    protected static void setCommand(Context r3, String r4, ArrayList<String> r5, String r6) {
        if (TextUtils.isEmpty(a.m195a(r3).m196a()) == false) goto L5;
        return;
    L5:
        Cdo r0 = new Cdo();
        String r1 = aw.a();
        r0.a(r1);
        r0.b(a.m195a(r3).m196a());
        r0.c(r4);
        Iterator<String> r7 = r5.iterator();
    L7:
        if (r7.hasNext() == false) goto L9;
        r0.m486a(r7.next());
        goto L7
    L9:
        r0.e(r6);
        r0.d(r3.getPackageName());
        com.xiaomi.channel.commonutils.logger.b.e("cmd:" + r4 + ", " + r1);
        ag.a(r3).a(r0, cz.j, null);
    }

    public static void setLocalNotificationType(Context r2, int r3) {
        if (ag.a(r2).a("setLocalNotificationType") == false) goto L5;
        return;
    L5:
        ag r4 = ag.a(r2);
        r4.b(r3 & (-1));
    }

    public static void setRegion(Region r1) {
        if (com.xiaomi.channel.commonutils.android.f.m179a() == false) goto L5;
        return;
    L5:
        sUserSetRegion = r1;
    }

    public static void setUserAccount(Context r2, String r3, String r4) {
        if (ag.a(r2).a("setUserAccount") == false) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r3) == true) goto L9;
        setCommand(r2, bg.e.f190a, r3, r4);
        return;
    }

    private static boolean shouldPullNotification(Context r6) {
        SharedPreferences r7 = r6.getSharedPreferences("mipush_extra", 0);
        if (Math.abs(System.currentTimeMillis() - r7.getLong("last_pull_notification", -1)) <= 300000) goto L6;
        return true;
    L6:
        return false;
    }

    private static boolean shouldSendRegRequest(Context r6) {
        SharedPreferences r7 = r6.getSharedPreferences("mipush_extra", 0);
        if (Math.abs(System.currentTimeMillis() - r7.getLong("last_reg_request", -1)) <= 5000) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean shouldUseMIUIPush(Context r0) {
        return ag.a(r0).m224a();
    }

    public static void subscribe(Context r13, String r14, String r15) {
        if (ag.a(r13).a("subscribe") == false) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(a.m195a(r13).m196a()) == false) goto L8;
        return;
    L8:
        if (TextUtils.isEmpty(r14) == false) goto L11;
        return;
    L11:
        if (Math.abs(System.currentTimeMillis() - topicSubscribedTime(r13, r14)) <= 86400000) goto L14;
        dy r0 = new dy();
        String r1 = aw.a();
        r0.a(r1);
        r0.b(a.m195a(r13).m196a());
        r0.c(r14);
        r0.d(r13.getPackageName());
        r0.e(r15);
        com.xiaomi.channel.commonutils.logger.b.e("cmd:" + bg.g + ", " + r1);
        ag.a(r13).a(r0, cz.c, null);
        return;
    L14:
        if (1 != PushMessageHelper.getPushMode(r13)) goto L16;
        PushMessageHandler.a(r13, r15, 0, null, r14);
        return;
    L16:
        ArrayList r8 = new ArrayList();
        r8.add(r14);
        PushMessageHelper.sendCommandMessageBroadcast(r13, PushMessageHelper.generateCommandMessage(bg.g.f190a, r8, 0, null, null));
    }

    public static void syncAssembleCOSPushToken(Context r3) {
        if (ag.a(r3).a("syncAssembleCOSPushToken") == false) goto L5;
        return;
    L5:
        ag.a(r3).a(null, am.e, c.c);
    }

    public static void syncAssembleFCMPushToken(Context r3) {
        if (ag.a(r3).a("syncAssembleFCMPushToken") == false) goto L5;
        return;
    L5:
        ag.a(r3).a(null, am.d, c.b);
    }

    public static void syncAssembleFTOSPushToken(Context r3) {
        if (ag.a(r3).a("syncAssembleFTOSPushToken") == false) goto L5;
        return;
    L5:
        ag.a(r3).a(null, am.f, c.d);
    }

    public static void syncAssemblePushToken(Context r3) {
        if (ag.a(r3).a("syncAssemblePushToken") == false) goto L5;
        return;
    L5:
        ag.a(r3).a(null, am.c, c.a);
    }

    public static long topicSubscribedTime(Context r2, String r3) {
        return r2.getSharedPreferences("mipush_extra", 0).getLong("topic_" + r3, -1);
    }

    public static void turnOffPush(Context r2, UPSTurnCallBack r3) {
        if (ag.a(r2).a("turnOffPush") == false) goto L5;
        return;
    L5:
        disablePush(r2);
        if (r3 == null) goto L9;
        CodeResult r4 = new CodeResult();
        r4.setResultCode(0);
        r4.getResultCode();
        r3.onResult(r4);
        return;
    }

    public static void turnOnPush(Context r2, UPSTurnCallBack r3) {
        if (ag.a(r2).a("turnOnPush") == false) goto L5;
        return;
    L5:
        enablePush(r2);
        if (r3 == null) goto L9;
        CodeResult r4 = new CodeResult();
        r4.setResultCode(0);
        r4.getResultCode();
        r3.onResult(r4);
        return;
    }

    public static void unRegisterToken(Context r2, UPSUnRegisterCallBack r3) {
        if (ag.a(r2).a("unRegisterToken") == false) goto L5;
        return;
    L5:
        unregisterPush(r2);
        if (r3 == null) goto L9;
        TokenResult r4 = new TokenResult();
        r4.setToken(null);
        r4.getToken();
        r4.setResultCode(0);
        r4.getResultCode();
        r3.onResult(r4);
        return;
    }

    public static void unregisterPush(Context r2) {
        if (ag.a(r2).a("unregisterPush") == false) goto L5;
        return;
    L5:
        g.c(r2);
        at.a(r2).a();
        if (a.m195a(r2).m202b() == true) goto L8;
        return;
    L8:
        ea r0 = new ea();
        r0.a(aw.a());
        r0.b(a.m195a(r2).m196a());
        r0.c(a.m195a(r2).m203c());
        r0.e(a.m195a(r2).b());
        r0.d(r2.getPackageName());
        ag.a(r2).a(r0);
        PushMessageHandler.a();
        PushMessageHandler.b();
        a.m195a(r2).m201b();
        clearLocalNotificationType(r2);
        clearNotification(r2);
        clearExtras(r2);
    }

    public static void unsetAlias(Context r2, String r3, String r4) {
        if (ag.a(r2).a("unsetAlias") == false) goto L5;
        return;
    L5:
        setCommand(r2, bg.d.f190a, r3, r4);
    }

    public static void unsetUserAccount(Context r2, String r3, String r4) {
        if (ag.a(r2).a("unsetUserAccount") == false) goto L5;
        return;
    L5:
        setCommand(r2, bg.f.f190a, r3, r4);
    }

    public static void unsubscribe(Context r5, String r6, String r7) {
        if (ag.a(r5).a("unsubscribe") == false) goto L6;
        return;
    L6:
        if (a.m195a(r5).m202b() == true) goto L9;
        return;
    L9:
        if (topicSubscribedTime(r5, r6) >= 0) goto L12;
        com.xiaomi.channel.commonutils.logger.b.m189a("Don't cancel subscribe for " + r6 + " is unsubscribed");
        return;
    L12:
        ec r0 = new ec();
        String r1 = aw.a();
        r0.a(r1);
        r0.b(a.m195a(r5).m196a());
        r0.c(r6);
        r0.d(r5.getPackageName());
        r0.e(r7);
        com.xiaomi.channel.commonutils.logger.b.e("cmd:" + bg.h + ", " + r1);
        ag.a(r5).a(r0, cz.d, null);
    }
}
