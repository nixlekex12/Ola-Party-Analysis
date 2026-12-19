package com.yy.yylite.crash;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.sdk.crashreport.CrashInfo;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
public final enum CrashSdkHelper extends Enum<CrashSdkHelper> {
    private static final /* synthetic */ CrashSdkHelper[] $VALUES = null;
    public static String ANR_URL;
    public static String CRASH_URL;
    public static String DAU_URL;
    public static String FEEDBACK_URL;
    public static final CrashSdkHelper INSTANCE = null;
    private static volatile boolean hadInit;
    private static volatile boolean mImmediately;
    private static com.yy.hago.xlog.h mLogBlocker;
    private static String sSecurityHardeningMd5;
    private int mAnrCheckInterval;
    private String mAppId;
    private f mCallBack;
    private Context mContext;
    private com.yy.sdk.crashreport.c.h mCrashCallback;
    private final Map<String, String> mExtendInfo;
    private String mHdid;
    private Runnable mInitSdkRunnable;
    private Runnable mResetCrashFlagCommand;
    private long mUid;
    private j mUserLogProvider;
    private boolean sIsCrashing;

    class a implements Runnable {
        final /* synthetic */ CrashSdkHelper a;

        a(CrashSdkHelper r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.l("CrashSdkHelper", "init runnable to init crash sdk", new Object[0]);
            this.a.initCrashSdk();
        }
    }

    class b implements com.yy.sdk.crashreport.anr.b.d {
        final /* synthetic */ CrashSdkHelper a;

        b(CrashSdkHelper r1) {
            this.a = r1;
        }

        @Override // com.yy.sdk.crashreport.anr.b.d
        public void a(ActivityManager.ProcessErrorStateInfo r2) {
            CrashSdkHelper.access$000(this.a, true);
            if (CrashSdkHelper.access$100(this.a) == true) goto L13;
        L8:
            th = move-exception;
            m.e("CrashSdkHelper", th);
            return;
        L5:
            if (d1.g("anruploadlogs", true) == false) goto L14;
            CrashSdkHelper.access$200(this.a, true);     // Catch: Throwable -> L8
            return;
        L14:
            return;
        }
    }

    class c implements com.yy.hago.xlog.b {
        final /* synthetic */ CrashSdkHelper a;

        c(CrashSdkHelper r1) {
            this.a = r1;
        }

        @Override // com.yy.hago.xlog.b
        public void a(boolean r1) {
            if (CrashSdkHelper.access$300() == null) goto L6;
            CrashSdkHelper.access$300().b();
            return;
        }
    }

    class d implements com.yy.sdk.crashreport.c.h {
        final /* synthetic */ CrashSdkHelper a;

        class a implements Runnable {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (CrashSdkHelper.access$100(this.a.a) == false) goto L6;
                CrashSdkHelper.access$102(this.a.a, false);
                return;
            }
        }

        d(CrashSdkHelper r1) {
            this.a = r1;
        }

        @Override // com.yy.sdk.crashreport.c.h
        public void a(String r1, boolean r2, String r3, String r4, String r5) {
            m.l("CrashSdkHelper", "afterCrashCallback", new Object[0]);
            if (CrashSdkHelper.access$700(this.a) != null) goto L5;
            CrashSdkHelper.access$702(this.a, new a(this));
        L6:
            u.r(CrashSdkHelper.access$700(this.a), 5000);
            return;
        L5:
            u.Z(CrashSdkHelper.access$700(this.a));
            goto L6
        }

        @Override // com.yy.sdk.crashreport.c.h
        public void b(String r1, boolean r2, String r3, String r4, String r5) {
            l.M(r1, r2);
            m.l("CrashSdkHelper", "CrashCallback crashId: %s, isNativeCrash: %s, dumpFile: %s", new Object[]{r1, Boolean.valueOf(r2), r3});
            if (d1.g("crashcfd", false) == false) goto L6;
            CrashSdkHelper.access$600(this.a);
            return;
        }

        @Override // com.yy.sdk.crashreport.c.h
        public void c(boolean r4, String r5, String r6, String r7) {
            m.l("CrashSdkHelper", "preCrashCallback isNativeCrash: %s  dumpFile: %s logFile: %s", new Object[]{Boolean.valueOf(r4), r5, r7});
            CrashSdkHelper.access$102(this.a, true);
            if (CrashSdkHelper.access$400(this.a) == null) goto L5;
            CrashSdkHelper.access$400(this.a).a("", r4, r5);
        L5:
            if (r4 == true) goto L9;
            String r8 = CrashSdkHelper.access$500(this.a, r5);
            if (TextUtils.isEmpty(r8) == true) goto L9;
            m.d("get crash: ", r8, new Object[0]);
        L9:
            CrashSdkHelper.access$000(this.a, false);
            CrashSdkHelper.access$200(this.a, false);
        }
    }

    class e implements com.yy.base.fdutils.j.a<Integer> {
        final /* synthetic */ com.yy.base.fdutils.j a;
        final /* synthetic */ CrashSdkHelper b;

        class a implements com.yy.base.fdutils.j.a<HashMap<String, Integer>> {
            final /* synthetic */ e a;

            a(e r1) {
                this.a = r1;
            }

            public void a(HashMap<String, Integer> r5) {
                Iterator<Map.Entry<String, Integer>> r6 = r5.entrySet().iterator();
            L4:
                if (r6.hasNext() == false) goto L6;
                Map.Entry<String, Integer> r0 = r6.next();
                m.d("fdList", "fdname = %s , fdcount = %d", new Object[]{r0.getKey(), r0.getValue()});
                goto L4
            }

            @Override // com.yy.base.fdutils.j.a
            public /* bridge */ /* synthetic */ void onSuccess(HashMap<String, Integer> r1) {
                a(r1);
            }
        }

        e(CrashSdkHelper r1, com.yy.base.fdutils.j r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(Integer r3) {
            m.d("fdList", "fd file count = %s", new Object[]{r3});
            com.yy.base.fdutils.j.g(new a(this));     // Catch: Exception -> L5
            return;
        L5:
            e = move-exception;
            m.e("CrashSdkHelper", e);
        }

        @Override // com.yy.base.fdutils.j.a
        public /* bridge */ /* synthetic */ void onSuccess(Integer r1) {
            a(r1);
        }
    }

    public interface f {
        void a(String r1, boolean r2, String r3);

        void b(String r1);
    }

    static {
        CrashSdkHelper r0 = new CrashSdkHelper("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new CrashSdkHelper[]{r0};
        CRASH_URL = "https://crash-reporting.olaparty.com/crash/reporting";
        ANR_URL = "https://crash-reporting.olaparty.com/anr/reporting";
        FEEDBACK_URL = "https://crash-reporting.olaparty.com/feedback/reporting";
        DAU_URL = "https://crash-reporting.olaparty.com/dau/reporting";
        hadInit = false;
        mImmediately = false;
        sSecurityHardeningMd5 = "none";
    }

    private CrashSdkHelper(String r1, int r2) {
        super(r1, r2);
        this.mAnrCheckInterval = -1;
        this.mExtendInfo = new HashMap();
        this.mUserLogProvider = new i();
        this.mInitSdkRunnable = new a(this);
        this.mCrashCallback = new d(this);
    }

    public static /* synthetic */ List a(List r0) {
        return lambda$reportGameExceptionLog$1(r0);
    }

    static /* synthetic */ void access$000(CrashSdkHelper r0, boolean r1) {
        r0.appendInfoBeforeCrashOrAnrUpload(r1);
    }

    static /* synthetic */ boolean access$100(CrashSdkHelper r0) {
        return r0.sIsCrashing;
    }

    static /* synthetic */ boolean access$102(CrashSdkHelper r0, boolean r1) {
        r0.sIsCrashing = r1;
        return r1;
    }

    static /* synthetic */ void access$200(CrashSdkHelper r0, boolean r1) {
        r0.updateCrashOrAnrUserFile(r1);
    }

    static /* synthetic */ com.yy.hago.xlog.h access$300() {
        return mLogBlocker;
    }

    static /* synthetic */ f access$400(CrashSdkHelper r0) {
        return r0.mCallBack;
    }

    static /* synthetic */ String access$500(CrashSdkHelper r0, String r1) {
        return r0.getCrashInfo(r1);
    }

    static /* synthetic */ void access$600(CrashSdkHelper r0) {
        r0.writeFDList();
    }

    static /* synthetic */ Runnable access$700(CrashSdkHelper r0) {
        return r0.mResetCrashFlagCommand;
    }

    static /* synthetic */ Runnable access$702(CrashSdkHelper r0, Runnable r1) {
        r0.mResetCrashFlagCommand = r1;
        return r1;
    }

    private void addRuntimeLength(String r3, String r4, long r5) {
        addExtend(r3, String.valueOf(r5));
        if (r5 > CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L7;
        String r6 = "30sec";
    L5:
        addExtend(r4, r6);
        return;
    L7:
        if (r5 > 60000) goto L10;
        r6 = "1min";
        goto L5
    L10:
        if (r5 > 300000) goto L13;
        r6 = "5min";
        goto L5
    L13:
        if (r5 > 600000) goto L16;
        r6 = "10min";
        goto L5
    L16:
        if (r5 > 1200000) goto L19;
        r6 = "20min";
        goto L5
    L19:
        if (r5 > 1800000) goto L22;
        r6 = "30min";
        goto L5
    L22:
        if (r5 > 3600000) goto L25;
        r6 = "60min";
        goto L5
    L25:
        if (r5 > 5400000) goto L28;
        r6 = "90min";
        goto L5
    L28:
        if (r5 > 7200000) goto L31;
        r6 = "120min";
        goto L5
    L31:
        if (r5 > 10800000) goto L33;
        r6 = "180min";
        goto L5
    L33:
        r6 = "above180min";
        goto L5
    }

    private void addSecurityHardeningMd5ToCrashInfoExtend() {
        if (p1.n(sSecurityHardeningMd5, "none") == false) goto L5;
        sSecurityHardeningMd5 = com.yy.base.env.h.b("yyshellv2");
    L5:
        addExtend("secu_hard", sSecurityHardeningMd5);
    }

    private void appendInfoBeforeCrashOrAnrUpload(boolean r6) {
        String r0 = l.q();
        if (p1.G(r0) == false) goto L5;
        addExtend("GameId", r0);
    L5:
        String r1 = l.r();
        if (p1.G(r1) == false) goto L8;
        addExtend("GameVersion", r1);
    L8:
        String r2 = l.z();
        if (p1.G(r2) == false) goto L11;
        addExtend("RoomId", r2);
        addExtend("cplugin", l.n());
    L11:
        String r3 = "1";
        if (r6 == false) goto L17;
        if (this.sIsCrashing == false) goto L17;
        addExtend("isCrashing", "1");
    L17:
        if (d1.e("key_alpha_video_count") == false) goto L19;
        addExtend("alphaVideo", "" + d1.k("key_alpha_video_count"));
        d1.t("key_alpha_video_count");
        d1.r("key_alpha_video_crash_count");
    L19:
        addExtend("cpuNum", String.valueOf(com.yy.base.utils.u.f()));
        addExtend("cpuArch", com.yy.base.utils.u.e());
        addExtend("cpuName", com.yy.base.utils.u.g());
        if (com.yy.base.g.d == false) goto L22;
        addExtend("gpuName", com.yy.base.utils.u.k());
        String r7 = com.yy.base.utils.u.m();
    L23:
        addExtend("gpuVendor", r7);
        addExtend("screenWidth", String.valueOf(w0.i()));
        addExtend("screenHeight", String.valueOf(w0.f()));
        addExtend(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, String.valueOf(com.yy.base.g.a()));
        addExtend("gameProcessNum", String.valueOf(h.c(com.yy.base.g.b)));
        boolean r8 = p1.k(com.yy.base.g.u, "ChannelWindow");
        if (l.p() == null) goto L26;
        boolean r4 = true;
    L28:
        if (r8 == true) goto L30;
        if (r4 == true) goto L36;
    L39:
        addRuntimeLength("runtime", "runtimeGap", SystemClock.uptimeMillis() - com.yy.base.g.g);
        addRuntimeLength("runtimeFore", "runtimeForeGap", l.s());
        if (this.mExtendInfo.containsKey("foreground") == true) goto L47;
        if (com.yy.base.g.t == true) goto L45;
        r3 = "0";
    L45:
        addExtend("foreground", r3);
    L47:
        if (l.J() == false) goto L49;
        addExtend("lastVersion", l.t());
    L49:
        addSecurityHardeningMd5ToCrashInfoExtend();
        return;
    L36:
        if (com.yy.base.g.t == false) goto L38;
        String r9 = "3";
    L33:
        addExtend("minichannel", r9);
        goto L39
    L38:
        r9 = "4";
        goto L33
    L30:
        if (com.yy.base.g.t == false) goto L32;
        addExtend("minichannel", "1");
        goto L39
    L32:
        r9 = "2";
        goto L33
    L26:
        r4 = false;
        goto L28
    L22:
        addExtend("gpuName", com.yy.base.utils.u.l());
        r7 = com.yy.base.utils.u.n();
        goto L23
    }

    public static /* synthetic */ void b() {
        lambda$getSecurityHardeningMd5$2();
    }

    public static /* synthetic */ List c(CrashSdkHelper r0) {
        return r0.lambda$initCrashSdk$0();
    }

    private String getCrashInfo(String r7) {
        FileInputStream r1 = null;
        if (TextUtils.isEmpty(r7) == false) goto L5;
        return null;
    L5:
        File r0 = new File(r7);
    L24:
        e = e;
        FileInputStream r2 = null;
    L26:
        m.l("CrashSdkHelper", "getCrashInfo e: %s", new Object[]{e});     // Catch: Throwable -> L33
        if (r2 != null) goto L41;
    L32:
        return null;
    L41:
        r2.close();     // Catch: IOException -> L30
    L30:
        e = move-exception;
        e.printStackTrace();
    L33:
        th = th;
        r1 = r2;
    L35:
        if (r1 != null) goto L43;
    L40:
        throw th;
    L43:
        r1.close();     // Catch: IOException -> L38
    L38:
        e = move-exception;
        e.printStackTrace();
    L22:
        th = th;
        goto L35
    L7:
        if (r0.exists() == false) goto L32;
        r2 = new FileInputStream(r0);     // Catch: Throwable -> L22 Exception -> L24
    L47:
        byte[] r3 = new byte[Segment.SHARE_MINIMUM];     // Catch: Exception -> L20 Throwable -> L33
        StringBuilder r4 = new StringBuilder();     // Catch: Exception -> L20 Throwable -> L33
    L11:
        int r5 = r2.read(r3);     // Catch: Exception -> L20 Throwable -> L33
        if (r5 == (-1)) goto L14;
        r4.append(new String(r3, 0, r5));     // Catch: Exception -> L20 Throwable -> L33
        goto L11
    L14:
        r2.close();     // Catch: Exception -> L20 Throwable -> L33
        String r8 = r4.toString();     // Catch: Exception -> L20 Throwable -> L33
        r2.close();     // Catch: IOException -> L17
    L19:
        return r8;
    L17:
        e = move-exception;
        e.printStackTrace();
    L20:
        e = e;
        goto L26
    }

    private void getSecurityHardeningMd5() {
        u.r(new com.yy.yylite.crash.e(), 1500);
    }

    private static /* synthetic */ void lambda$getSecurityHardeningMd5$2() {
        sSecurityHardeningMd5 = com.yy.base.env.h.b("yyshellv2");
    }

    private /* synthetic */ List lambda$initCrashSdk$0() {
        j r0 = this.mUserLogProvider;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.a();
    }

    private static /* synthetic */ List lambda$reportGameExceptionLog$1(List r0) {
        return r0;
    }

    private void updateCrashOrAnrUserFile(boolean r5) {
    L8:
        e = move-exception;
        m.e("CrashSdkHelper", e);
        List<String> r2 = null;
    L10:
        if (r2 != null) goto L12;
        r2 = new ArrayList();
    L12:
        if (r5 == true) goto L14;
    L15:
        r2.add(com.yy.base.utils.filestorage.b.l().d(true, com.yy.base.env.b.a).getAbsolutePath() + File.separator + "uncaught_exception.txt");
    L16:
        m.l("CrashSdkHelper", "preCrashCallback logFile: %s", new Object[]{r2});
        com.yy.sdk.crashreport.c.u(r2);
        return;
    L14:
        if (this.sIsCrashing == false) goto L16;
    L4:
        if (com.yy.hago.xlog.g.i(new c(this), true) == false) goto L6;
        com.yy.hago.xlog.h r3 = new com.yy.hago.xlog.h();     // Catch: Exception -> L8
        mLogBlocker = r3;     // Catch: Exception -> L8
        r3.a();     // Catch: Exception -> L8
        mLogBlocker.c();     // Catch: Exception -> L8
    L6:
        r2 = com.yy.hago.xlog.g.q();     // Catch: Exception -> L8
        goto L10
    }

    public static CrashSdkHelper valueOf(String r1) {
        return (CrashSdkHelper) Enum.valueOf(CrashSdkHelper.class, r1);
    }

    public static CrashSdkHelper[] values() {
        return (CrashSdkHelper[]) $VALUES.clone();
    }

    private void writeFDList() {
        com.yy.base.fdutils.j.i(new e(this, new com.yy.base.fdutils.j()));
    }

    public void addExtend(String r4, String r5) {
        m.l("CrashSdkHelper", "addExtend key: %s, value: %s", new Object[]{r4, r5});
        if (TextUtils.isEmpty(r4) == false) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r5) == false) goto L8;
        this.mExtendInfo.remove(r4);
    L10:
        if (hadInit == false) goto L13;
        com.yy.sdk.crashreport.c.s(this.mExtendInfo);
        return;
    L13:
        return;
    L8:
        this.mExtendInfo.put(r4, r5);
        goto L10
    }

    public f getCallBack() {
        return this.mCallBack;
    }

    public String getExtend(String r2, String r3) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return r3;
    L5:
        String r4 = this.mExtendInfo.get(r2);
        if (r4 != null) goto L9;
        return r3;
    L9:
        return r4;
    }

    void initCrashSdk() {
        m.l("CrashSdkHelper", "initCrashSdk appId: %s, hadInit: %s, mExtendInfo: %s", new Object[]{this.mAppId, Boolean.valueOf(hadInit), this.mExtendInfo});
        if (this.mContext != null) goto L7;
        m.d("CrashSdkHelper", "init crash sdk context is null, please call initCrashSdk(@NonNull Context context, @NonNull String appId, @Nullable long uid)", new Object[0]);
        return;
    L7:
        if (hadInit == false) goto L9;
        return;
    L9:
        getSecurityHardeningMd5();
        monitor-enter(this);
    L34:
        th = move-exception;
        throw th;
    L12:
        if (hadInit == false) goto L37;
        monitor-exit(this);     // Catch: Throwable -> L34
        return;
    L37:
        Thread.setDefaultUncaughtExceptionHandler(new com.yy.yylite.crash.a(Thread.getDefaultUncaughtExceptionHandler(), mImmediately));     // Catch: Throwable -> L30
        this.mExtendInfo.putAll(h.b());     // Catch: Throwable -> L30
        this.mExtendInfo.put("uid", String.valueOf(this.mUid));     // Catch: Throwable -> L30
        this.mExtendInfo.put("proc_name", com.yy.base.env.h.c((Application) this.mContext) + "");     // Catch: Throwable -> L30
        m.l("CrashSdkHelper", "getCrashSdkReportExtendInfo mExtendInfo: %s", new Object[]{this.mExtendInfo});     // Catch: Throwable -> L30
        com.yy.yylite.crash.c r0 = null;
        if (com.yy.base.g.d == false) goto L18;
        r0 = new com.yy.yylite.crash.c();     // Catch: Throwable -> L30
    L18:
        String r1 = com.yy.base.utils.a.d(this.mContext);     // Catch: Throwable -> L30
        com.yy.sdk.crashreport.c.i r3 = new com.yy.sdk.crashreport.c.i();     // Catch: Throwable -> L30
        r3.d(this.mContext);     // Catch: Throwable -> L30
        r3.b(this.mAppId);     // Catch: Throwable -> L30
        r3.c(r1);     // Catch: Throwable -> L30
        r3.g(this.mHdid);     // Catch: Throwable -> L30
        r3.h(r0);     // Catch: Throwable -> L30
        r3.e(CRASH_URL);     // Catch: Throwable -> L30
        r3.a(ANR_URL);     // Catch: Throwable -> L30
        r3.f(FEEDBACK_URL);     // Catch: Throwable -> L30
        com.yy.sdk.crashreport.c.l(r3);     // Catch: Throwable -> L30
        boolean r2 = d1.g("key_close_anr_sample", false);     // Catch: Throwable -> L30
        com.yy.sdk.crashreport.anr.a.C2690a r4 = new com.yy.sdk.crashreport.anr.a.C2690a(this.mContext);     // Catch: Throwable -> L30
        r4.g(false);     // Catch: Throwable -> L30
        if (r2 == true) goto L28;
        int r5 = this.mAnrCheckInterval;     // Catch: Throwable -> L30
        if (r5 <= 100) goto L28;
        int r6 = com.yy.base.g.e;     // Catch: Throwable -> L30
        if (r6 != 1) goto L25;
        this.mAnrCheckInterval = r5 * 3;     // Catch: Throwable -> L30
    L27:
        r4.f(this.mAnrCheckInterval);     // Catch: Throwable -> L30
        goto L28
    L25:
        if (r6 != 2) goto L27;
        this.mAnrCheckInterval = r5 * 2;     // Catch: Throwable -> L30
    L28:
        com.yy.sdk.crashreport.c.w(r4.e());     // Catch: Throwable -> L30
        com.yy.sdk.crashreport.c.p(new b(this));     // Catch: Throwable -> L30
        this.mExtendInfo.put("marketId", r1);     // Catch: Throwable -> L30
        com.yy.sdk.crashreport.c.s(this.mExtendInfo);     // Catch: Throwable -> L30
        com.yy.sdk.crashreport.c.t(this.mUid);     // Catch: Throwable -> L30
        com.yy.sdk.crashreport.c.r(this.mCrashCallback);     // Catch: Throwable -> L30
        hadInit = true;     // Catch: Throwable -> L30
        u.Z(this.mInitSdkRunnable);     // Catch: Throwable -> L30
    L32:
        monitor-exit(this);     // Catch: Throwable -> L34
        return;
    L30:
        th = move-exception;
        m.e("CrashSdkHelper", th);     // Catch: Throwable -> L34
        goto L32
    }

    public void initCrashSdk(@NonNull Context r1, @NonNull String r2, @Nullable long r3, boolean r5, String r6, int r7, @Nullable com.yy.base.taskexecutor.j r8) {
        this.mContext = r1;
        this.mAppId = r2;
        this.mHdid = r6;
        this.mAnrCheckInterval = r7;
        if (r3 <= 0) goto L5;
        this.mUid = r3;
    L5:
        m.l("CrashSdkHelper", "initCrashSdk appId: %s, uid: %s, immediately: %s", new Object[]{r2, Long.valueOf(r3), Boolean.valueOf(r5)});
        mImmediately = r5;
        Runnable r4 = this.mInitSdkRunnable;
        if (r8 == null) goto L8;
        r8.a(r4);
    L9:
        if (r5 == false) goto L14;
        Runnable r9 = this.mInitSdkRunnable;
        if (r8 == null) goto L13;
        r8.execute(r9);
    L18:
        com.yy.sdk.crashreport.c.v(new com.yy.yylite.crash.f(this));
        return;
    L13:
        u.q(r9);
        goto L18
    L14:
        Runnable r10 = this.mInitSdkRunnable;
        if (r8 == null) goto L17;
        r8.execute(r10, 5000);
        goto L18
    L17:
        u.r(r10, 5000);
        goto L18
    L8:
        u.Z(r4);
        goto L9
    }

    public boolean isHadInit() {
        return hadInit;
    }

    public void reportCustomerLog(boolean r1, String r2, int r3) {
        if (r1 == false) goto L4;
        CrashInfo.CrashType r4 = CrashInfo.CrashType.CrashTypeNative;
    L5:
        com.yy.sdk.crashreport.c.B(r4, r2, r3);
        return;
    L4:
        r4 = CrashInfo.CrashType.CrashTypeJava;
        goto L5
    }

    public void reportGameExceptionLog(String r2, String r3, String r4, Map<String, String> r5, final List<String> r6) {
        if (r6 == null) goto L4;
        com.yy.sdk.crashreport.c.k r0 = new com.yy.yylite.crash.d(r6);
    L5:
        com.yy.sdk.crashreport.c.A(r2, r3, r4, r5, r0);
        return;
    L4:
        r0 = null;
        goto L5
    }

    public void setCrashCallBack(f r1) {
        this.mCallBack = r1;
    }

    public void setUid(long r4, String r6) {
        m.l("CrashSdkHelper", "setUid: %s", new Object[]{Long.valueOf(r4)});
        this.mUid = r4;
        this.mHdid = r6;
        if (hadInit == false) goto L6;
        this.mExtendInfo.put("uid", String.valueOf(this.mUid));
        this.mExtendInfo.put("hdid", String.valueOf(r6));
        com.yy.sdk.crashreport.c.s(this.mExtendInfo);
        com.yy.sdk.crashreport.c.t(r4);
        return;
    }

    public void setUserLogProvider(@NonNull j r1) {
        this.mUserLogProvider = r1;
    }

    public void testJavaCrash() {
        if (hadInit == false) goto L6;
        com.yy.sdk.crashreport.c.x();
        return;
    }

    public void testNativeCrash() {
        if (hadInit == false) goto L6;
        com.yy.sdk.crashreport.c.y();
        return;
    }

    public void updateAnrCheckTimeThreshold(int r1) {
        com.yy.sdk.crashreport.c.q(r1);
    }
}
