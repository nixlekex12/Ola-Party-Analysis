package com.yy.hiyo.module.splash;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.yy.appbase.push.tips.PushPermissionTipManager;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.s1;
import com.yy.base.utils.v;
import com.yy.base.utils.w1;
import com.yy.hiyo.app.ServiceManager;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.ihago.base.srv.splash.GetUserSplashListRes;
import net.ihago.base.srv.splash.RedirectTargetType;
import net.ihago.base.srv.splash.SplashRankInfo;
import net.ihago.base.srv.splash.SplashRankUserInfo;
import net.ihago.base.srv.splash.UserSplashConfig;

/* JADX INFO: loaded from: classes8.dex */
public final enum SplashManager extends Enum<SplashManager> {
    private static final /* synthetic */ SplashManager[] $VALUES = null;
    public static final SplashManager INSTANCE = null;
    private final com.yy.hiyo.module.splash.ad.a adPreload;
    private volatile List<String> cacheGameIds;
    private volatile boolean hasReadGidConfig;
    private final Object lockLastConfigureSplashData;

    @Nullable
    public UserSplashConfig mLastConfigureSplashData;
    private com.yy.base.taskexecutor.g mLimitExecutor;
    private GetUserSplashListRes mLocalSplashDataRes;
    private SplashModel mSplashModel;
    private SplashShowData mSplashShowData;
    private volatile List<UserSplashConfig> mSplashs;
    private boolean splashViewShowIng;

    class a implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ SplashManager b;

        /* JADX INFO: renamed from: com.yy.hiyo.module.splash.SplashManager$a$a, reason: collision with other inner class name */
        class RunnableC2157a implements Runnable {
            final /* synthetic */ StringBuilder a;
            final /* synthetic */ a b;

            RunnableC2157a(a r1, StringBuilder r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                w1.R0(new File(SplashManager.access$100(this.b.b)), this.a.toString().getBytes(), false);     // Catch: Exception -> L5
                return;
            L5:
                e = move-exception;
                com.yy.base.logger.m.d("SplashManager", "setGameIds error: " + Log.getStackTraceString(e), new Object[0]);
            }
        }

        a(SplashManager r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            SplashManager.access$000(this.b).clear();
            StringBuilder r0 = new StringBuilder();
            StringBuilder r1 = new StringBuilder();
            r1.append("setGameIds :");
            if (r.f(this.a) == false) goto L5;
            String r2 = "0";
        L6:
            r1.append(r2);
            com.yy.base.logger.m.l("SplashManager", r1.toString(), new Object[0]);
            List r3 = this.a;
            if (r3 != null) goto L9;
        L14:
            u.A().execute(new RunnableC2157a(this, r0));
            return;
        L9:
            if (r3.isEmpty() == true) goto L14;
            Iterator r4 = this.a.iterator();
        L12:
            if (r4.hasNext() == false) goto L14;
            GameInfo r5 = (GameInfo) r4.next();
            r0.append(r5.gid);
            r0.append(",");
            SplashManager.access$000(this.b).add(r5.gid);
            goto L12
        L5:
            r2 = String.valueOf(this.a.size());
            goto L6
        }
    }

    static {
        SplashManager r0 = new SplashManager("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new SplashManager[]{r0};
    }

    private SplashManager(String r1, int r2) {
        super(r1, r2);
        this.lockLastConfigureSplashData = new Object();
        this.cacheGameIds = new ArrayList();
        this.hasReadGidConfig = false;
        this.adPreload = new com.yy.hiyo.module.splash.ad.a();
    }

    public static /* synthetic */ void a(SplashManager r0) {
        r0.lambda$recordShowData$1();
    }

    static /* synthetic */ List access$000(SplashManager r0) {
        return r0.cacheGameIds;
    }

    static /* synthetic */ String access$100(SplashManager r0) {
        return r0.getGameIdsPath();
    }

    public static /* synthetic */ void b(SplashManager r0) {
        r0.lambda$clickSplash$0();
    }

    public static /* synthetic */ void c(SplashManager r0) {
        r0.preloadPath();
    }

    private void downloadResFile(@NonNull UserSplashConfig r5) {
        HashSet r0 = new HashSet();
        if (TextUtils.isEmpty(r5.resource_url) == true) goto L5;
        r0.add(r5.resource_url);
    L5:
        SplashRankInfo r1 = r5.rank_info;
        if (r1 != null) goto L8;
    L17:
        com.yy.base.logger.m.l("SplashManager", "downloadResFile splashId: " + r5.splash_id + ", urls: " + TextUtils.join(",", r0), new Object[0]);
        ResPersistUtils.o(ResPersistUtils.Dir.SPLASH, r0);
        return;
    L8:
        if (r.f(r1.users) == true) goto L17;
        Iterator<SplashRankUserInfo> r2 = r5.rank_info.users.iterator();
    L11:
        if (r2.hasNext() == false) goto L17;
        SplashRankUserInfo r3 = r2.next();
        if (r3 == null) goto L11;
        if (TextUtils.isEmpty(r3.image) == true) goto L11;
        r0.add(r3.image);
        goto L11
    }

    private String getGameIdsPath() {
        return w1.H().getAbsolutePath() + "/splash/splash_cache_game_ids.txt";
    }

    private String getShowDataSaveConfigPath() {
        return w1.H().getAbsolutePath() + "/splash/showConfig.txt";
    }

    private SplashModel getSplashModel() {
        if (this.mSplashModel != null) goto L6;
        this.mSplashModel = SplashModel.a;
    L6:
        return this.mSplashModel;
    }

    private SplashShowData.SplashShow getTargetShowData(String r7) {
        SplashShowData.SplashShow r1 = null;
        if (p1.G(r7) == false) goto L23;
        SplashShowData r0 = this.mSplashShowData;
        if (r0 == null) goto L24;
        boolean r2 = false;
        List r3 = r0.mSplashShows;
        if (r3 != null) goto L10;
        r3 = new CopyOnWriteArrayList();
        this.mSplashShowData.mSplashShows = r3;
    L10:
        if (r3.isEmpty() == true) goto L17;
        Iterator r4 = r3.iterator();
    L13:
        if (r4.hasNext() == false) goto L17;
        SplashShowData.SplashShow r5 = (SplashShowData.SplashShow) r4.next();
        if (r7.equals(r5.splashId) == false) goto L13;
        r2 = true;
        r1 = r5;
    L17:
        if (r2 == true) goto L25;
        SplashShowData.SplashShow r6 = new SplashShowData.SplashShow();
        r6.splashId = r7;
        r3.add(r6);
        return r6;
    L25:
        return r1;
    L24:
        return null;
    L23:
        return null;
    }

    private boolean hasValidDataForTodayToShow(@NonNull UserSplashConfig r13, @Nullable SplashShowData r14, boolean r15) {
        boolean r0 = d1.g("ENV_AD_DIALOG", false);
        if (com.yy.base.utils.g.e() == false) goto L7;
        if (r0 == false) goto L7;
        return true;
    L7:
        if (r14 != null) goto L11;
        com.yy.base.logger.m.l("SplashManager", "hasValidDataForTodayToShow splashShowData is null", new Object[0]);
        return true;
    L11:
        if (r14.mSplashShows != null) goto L14;
        com.yy.base.logger.m.l("SplashManager", "hasValidDataForTodayToShow splashShowData mSplashShows is null", new Object[0]);
        return true;
    L14:
        long r4 = System.currentTimeMillis();
        com.yy.base.logger.m.l("SplashManager", "hasValidDataForTodayToShow lastShow splashId=" + r14.lastShowSplashId + ", splash ad info: ad_id=" + r13.advertise_id + ", resource_load_limit=" + r13.resource_load_limit + ", lastUpdateTime: " + r14.lastUpdateTime + ", curId=" + r13.splash_id + ", showInterval: " + r13.show_interval + ", current: " + r4, new Object[0]);
        if (r15 == false) goto L23;
        String r16 = r13.splash_id;
        if (r16 == null) goto L23;
        if (r16.equals(r14.lastShowSplashId) == true) goto L23;
        if ((r14.lastUpdateTime + (r13.show_interval.longValue() * 1000)) <= r4) goto L23;
        return false;
    L23:
        Iterator<SplashShowData.SplashShow> r17 = r14.mSplashShows.iterator();
    L25:
        if (r17.hasNext() == false) goto L35;
        SplashShowData.SplashShow r18 = r17.next();
        String r2 = r13.splash_id;
        if (r2 == null) goto L25;
        if (r2.equals(r18.splashId) == false) goto L25;
        com.yy.base.logger.m.l("SplashManager", "hasValidDataForTodayToShow configData: no_click_show_count %s, no_click_show_cnt_daily %s", new Object[]{r13.no_click_show_count, r13.no_click_show_cnt_daily});
        if (r18.isValid(r13.no_click_show_count.longValue(), r13.no_click_show_cnt_daily.longValue()) == true) goto L25;
        com.yy.base.logger.m.l("SplashManager", "hasValidDataForTodayToShow is not valid!!! splashShow:%s, no_click_show_count %s, no_click_show_cnt_daily %s", new Object[]{r18, r13.no_click_show_count, r13.no_click_show_cnt_daily});
        return false;
    L35:
        return true;
    }

    private boolean isResourceHadDownloaded(@NonNull UserSplashConfig r11) {
        if (r11.redirect_type.intValue() != RedirectTargetType.TargetAdvertise.getValue()) goto L5;
        return true;
    L5:
        String r0 = ResPersistUtils.f(ResPersistUtils.Dir.SPLASH, r11.resource_url);
        com.yy.base.logger.m.l("SplashManager", "isResourceHadDownloaded path: " + r0, new Object[0]);
        if (TextUtils.isEmpty(r0) == false) goto L8;
        return false;
    L8:
        File r1 = new File(r0);
        if (r1.exists() == true) goto L11;
    L38:
        com.yy.base.logger.m.l("SplashManager", "isResourceHadDownloaded res file not exist", new Object[0]);
        return false;
    L11:
        if (r1.length() <= 0) goto L38;
        if (r11.redirect_type.intValue() != RedirectTargetType.TargetRank.getValue()) goto L37;
        SplashRankInfo r2 = r11.rank_info;
        if (r2 == null) goto L37;
        if (r.f(r2.users) == true) goto L36;
        int r3 = 0;
    L21:
        if (r3 >= r11.rank_info.users.size()) goto L37;
        SplashRankUserInfo r4 = r11.rank_info.users.get(r3);
        if (r4 == null) goto L24;
        String r5 = ResPersistUtils.f(ResPersistUtils.Dir.SPLASH, r4.image);
        if (TextUtils.isEmpty(r5) == true) goto L27;
        File r6 = new File(r5);
        if (r6.exists() == false) goto L35;
        if (r6.length() <= 0) goto L35;
        r3 = r3 + 1;
    L35:
        com.yy.base.logger.m.l("SplashManager", "isResourceHadDownloaded rank file not exist", new Object[0]);
        goto L36
    L27:
        com.yy.base.logger.m.l("SplashManager", "isResourceHadDownloaded rank image path null: " + r3, new Object[0]);
        return false;
    L24:
        return false;
    L36:
        return false;
    L37:
        return true;
    }

    private /* synthetic */ void lambda$clickSplash$0() {
        com.yy.base.utils.json.a.q(getShowDataSaveConfigPath(), this.mSplashShowData, SplashShowData.class);
    }

    private /* synthetic */ void lambda$recordShowData$1() {
        com.yy.base.utils.json.a.q(getShowDataSaveConfigPath(), this.mSplashShowData, SplashShowData.class);
    }

    private synchronized void preloadPath() {
        monitor-enter(this);
    L29:
        th = move-exception;
        throw th;
    L4:
        if (r.f(this.mSplashs) == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        Iterator<UserSplashConfig> r0 = this.mSplashs.iterator();     // Catch: Throwable -> L29
    L9:
        if (r0.hasNext() == false) goto L27;
        UserSplashConfig r1 = r0.next();     // Catch: Throwable -> L29
        if (r1 == null) goto L9;
        if (TextUtils.isEmpty(r1.resource_url) == true) goto L9;
        ResPersistUtils.f(ResPersistUtils.Dir.SPLASH, r1.resource_url);     // Catch: Throwable -> L29
        SplashRankInfo r2 = r1.rank_info;     // Catch: Throwable -> L29
        if (r2 == null) goto L9;
        if (r.f(r2.users) == true) goto L9;
        Iterator<SplashRankUserInfo> r3 = r1.rank_info.users.iterator();     // Catch: Throwable -> L29
    L20:
        if (r3.hasNext() == false) goto L9;
        SplashRankUserInfo r4 = r3.next();     // Catch: Throwable -> L29
        if (r4 == null) goto L20;
        if (TextUtils.isEmpty(r4.image) == true) goto L20;
        ResPersistUtils.f(ResPersistUtils.Dir.SPLASH, r4.image);     // Catch: Throwable -> L29
        goto L20
    L27:
        monitor-exit(this);
    }

    private void readLocalShowedData() {
        com.yy.base.logger.m.l("SplashManager", "readLocalShowedData() start", new Object[0]);
        if (this.mSplashShowData != null) goto L13;
        String r0 = getShowDataSaveConfigPath();
        if (w1.l0(r0) == false) goto L7;
        this.mSplashShowData = (SplashShowData) com.yy.base.utils.json.a.h(r0, SplashShowData.class);
    L7:
        SplashShowData r1 = this.mSplashShowData;
        if (r1 != null) goto L10;
    L11:
        this.mSplashShowData = new SplashShowData();
        return;
    L10:
        if (s1.r(r1.lastUpdateTime, System.currentTimeMillis()) == false) goto L11;
        return;
    }

    public static SplashManager valueOf(String r1) {
        return (SplashManager) Enum.valueOf(SplashManager.class, r1);
    }

    public static SplashManager[] values() {
        return (SplashManager[]) $VALUES.clone();
    }

    public void clickSplash(String r4) {
        SplashShowData.SplashShow r0 = getTargetShowData(r4);
        if (r0 == null) goto L8;
        r0.hasClick = true;
        SplashShowData r1 = this.mSplashShowData;
        if (r1 == null) goto L9;
        r1.lastUpdateTime = System.currentTimeMillis();
        this.mSplashShowData.lastShowSplashId = r4;
        u.q(new f(this));
        return;
    L9:
        return;
    }

    @Nullable
    public UserSplashConfig getFirstValidSplash() {
        return loadSplash(getSavedSplashData(), false);
    }

    public synchronized List<UserSplashConfig> getSavedSplashData() {
        monitor-enter(this);
        StringBuilder r1 = new StringBuilder();     // Catch: Throwable -> L70
        r1.append("getSavedSplashData mSplashs: ");     // Catch: Throwable -> L70
        boolean r3 = true;
        if (this.mSplashs == null) goto L6;
        boolean r2 = true;
    L7:
        r1.append(r2);     // Catch: Throwable -> L70
        com.yy.base.logger.m.l("SplashManager", r1.toString(), new Object[0]);     // Catch: Throwable -> L70
        if (this.mSplashs == null) goto L12;
        List<UserSplashConfig> r0 = this.mSplashs;     // Catch: Throwable -> L70
        monitor-exit(this);
        return r0;
    L12:
        com.yy.base.logger.m.l("SplashManager", "getSavedSplashData hasReadGidConfig: " + this.hasReadGidConfig, new Object[0]);     // Catch: Throwable -> L70
        FileInputStream r4 = null;
        if (this.hasReadGidConfig == true) goto L77;
        ArrayList r5 = new ArrayList();     // Catch: Throwable -> L70
        File r6 = new File(getGameIdsPath());     // Catch: Throwable -> L33 Exception -> L35
        if (r6.exists() == false) goto L29;
        com.yy.base.logger.m.l("SplashManager", "getSavedSplashData gameIsFile exist", new Object[0]);     // Catch: Throwable -> L33 Exception -> L35
        FileInputStream r7 = new FileInputStream(r6);     // Catch: Throwable -> L33 Exception -> L35
        byte[] r8 = v.a(r7);     // Catch: Exception -> L27 Throwable -> L40
        if (r8 != null) goto L21;
    L25:
        com.yy.base.logger.m.l("SplashManager", "getSavedSplashData gameIsFile bytes null", new Object[0]);     // Catch: Exception -> L27 Throwable -> L40
    L74:
    L80:
    L31:
        v.b(r7);     // Catch: Throwable -> L70
        this.cacheGameIds = r5;     // Catch: Throwable -> L70
        this.hasReadGidConfig = true;     // Catch: Throwable -> L70
        goto L77
    L21:
        if (r8.length <= 0) goto L25;
        String r9 = new String(r8);     // Catch: Exception -> L27 Throwable -> L40
        if (p1.E(r9) == true) goto L74;
        r5.addAll(Arrays.asList(r9.split(",")));     // Catch: Exception -> L27 Throwable -> L40
    L27:
        e = e;
    L37:
        com.yy.base.logger.m.d("SplashManager", "getSavedSplashData error: " + Log.getStackTraceString(e), new Object[0]);     // Catch: Throwable -> L40
    L40:
        th = th;
        r4 = r7;
    L42:
        v.b(r4);     // Catch: Throwable -> L70
        throw th;     // Catch: Throwable -> L70
    L29:
        com.yy.base.logger.m.l("SplashManager", "getSavedSplashData gameIsFile not exist", new Object[0]);     // Catch: Throwable -> L33 Exception -> L35
        r7 = null;
    L35:
        e = e;
        r7 = null;
    L33:
        th = th;
    L77:
        StringBuilder r10 = new StringBuilder();     // Catch: Exception -> L66 Throwable -> L70
        r10.append("getSavedSplashData mLocalSplashDataRes: ");     // Catch: Exception -> L66 Throwable -> L70
        if (this.mLocalSplashDataRes == null) goto L47;
        boolean r11 = true;
    L48:
        r10.append(r11);     // Catch: Exception -> L66 Throwable -> L70
        com.yy.base.logger.m.l("SplashManager", r10.toString(), new Object[0]);     // Catch: Exception -> L66 Throwable -> L70
        if (this.mLocalSplashDataRes != null) goto L55;
        this.mLocalSplashDataRes = getSplashModel().e();     // Catch: Exception -> L66 Throwable -> L70
        StringBuilder r12 = new StringBuilder();     // Catch: Exception -> L66 Throwable -> L70
        r12.append("getSavedSplashData read config mLocalSplashDataRes: ");     // Catch: Exception -> L66 Throwable -> L70
        if (this.mLocalSplashDataRes != null) goto L54;
        r3 = false;
    L54:
        r12.append(r3);     // Catch: Exception -> L66 Throwable -> L70
        com.yy.base.logger.m.l("SplashManager", r12.toString(), new Object[0]);     // Catch: Exception -> L66 Throwable -> L70
    L55:
        GetUserSplashListRes r13 = this.mLocalSplashDataRes;     // Catch: Exception -> L66 Throwable -> L70
        if (r13 != null) goto L58;
    L63:
        List<UserSplashConfig> r14 = this.mSplashs;     // Catch: Exception -> L66 Throwable -> L70
        monitor-exit(this);
        return r14;
    L58:
        if (r.f(r13.splashes) == true) goto L63;
        this.mSplashs = this.mLocalSplashDataRes.splashes;     // Catch: Exception -> L66 Throwable -> L70
        com.yy.base.logger.m.l("SplashManager", "getSavedSplashData mLocalSplashDataRes.list: " + this.mLocalSplashDataRes.splashes.size(), new Object[0]);     // Catch: Exception -> L66 Throwable -> L70
        if (u.O() == false) goto L62;
        u.q(new g(this));     // Catch: Exception -> L66 Throwable -> L70
        goto L63
    L62:
        preloadPath();     // Catch: Exception -> L66 Throwable -> L70
        goto L63
    L47:
        r11 = false;
    L66:
        e = move-exception;
        com.yy.base.logger.m.d("SplashManager", "getSavedSplashData error: " + Log.getStackTraceString(e), new Object[0]);     // Catch: Throwable -> L70
        return null;
    L6:
        r2 = false;
    L70:
        th = move-exception;
        throw th;
    }

    @Nullable
    public UserSplashConfig getWillLoadSplashData() {
        UserSplashConfig r0 = this.mLastConfigureSplashData;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Object r1 = this.lockLastConfigureSplashData;
        monitor-enter(r1);
        StringBuilder r2 = new StringBuilder();     // Catch: Throwable -> L14
        r2.append("getWillLoadSplashData : ");     // Catch: Throwable -> L14
        if (this.mLastConfigureSplashData == null) goto L10;
        boolean r3 = true;
    L11:
        r2.append(r3);     // Catch: Throwable -> L14
        com.yy.base.logger.m.l("SplashManager", r2.toString(), new Object[0]);     // Catch: Throwable -> L14
        UserSplashConfig r4 = this.mLastConfigureSplashData;     // Catch: Throwable -> L14
        monitor-exit(r1);     // Catch: Throwable -> L14
        return r4;
    L10:
        r3 = false;
    L14:
        th = move-exception;
        throw th;
    }

    public boolean isSplashViewShowIng() {
        return this.splashViewShowIng;
    }

    public UserSplashConfig loadSplash(List<UserSplashConfig> r12, boolean r13) {
        com.yy.base.logger.m.l("SplashManager", "loadSplash downloadOthers: " + r13, new Object[0]);
        if (r.f(r12) == false) goto L6;
        com.yy.base.logger.m.d("SplashManager", "loadSplash configureSplashData empty!!!", new Object[0]);
        return null;
    L6:
        ArrayList r0 = new ArrayList(r12);
        int r14 = r0.size() - 1;
        UserSplashConfig r5 = null;
    L8:
        if (r14 < 0) goto L43;
        UserSplashConfig r7 = (UserSplashConfig) r0.get(r14);
        if (r7 != null) goto L13;
        com.yy.base.logger.m.d("SplashManager", "loadSplash splash data is null: " + r14, new Object[0]);
    L42:
        r14 = r14 - 1;
        goto L8
    L13:
        if (d.a(r7) == true) goto L15;
        com.yy.base.logger.m.d("SplashManager", "loadSplash configureSplashData check Splash id not Valid:%s !!!", new Object[]{r7.splash_id});
        goto L42
    L15:
        boolean r8 = isResourceHadDownloaded(r7);
        com.yy.base.logger.m.l("SplashManager", "loadSplash isResourceHadDownloaded=%b, id=%s", new Object[]{Boolean.valueOf(r8), r7.splash_id});
        if (r8 == false) goto L18;
    L21:
        if (r5 != null) goto L42;
        boolean r9 = hasValidDataForTodayToShow(r7, this.mSplashShowData, !r13);
        com.yy.base.logger.m.l("SplashManager", "loadSplash hasValidDataForTodayToShow: " + r9, new Object[0]);
        if (r9 == false) goto L42;
        String r10 = r7.game_id;
        com.yy.base.logger.m.l("SplashManager", "loadSplash gameId: " + r10, new Object[0]);
        if (p1.G(r10) == true) goto L29;
    L39:
        r5 = r7;
        if (r13 == true) goto L42;
    L29:
        if (com.yy.base.g.o == false) goto L31;
        com.yy.hiyo.game.service.i r11 = (com.yy.hiyo.game.service.i) ServiceManager.v().U(com.yy.hiyo.game.service.i.class);
    L32:
        if (r11 != null) goto L34;
        com.yy.base.logger.m.l("SplashManager", "gameInfoService null, skip check game info!!!!", new Object[0]);
        if (this.cacheGameIds.contains(r10) == true) goto L39;
        com.yy.base.logger.m.d("SplashManager", "cache gid not contain gid:%s !!!!", new Object[]{r10});
        goto L42
    L34:
        if (r11.getGameInfoByGid(r10) != null) goto L39;
        com.yy.base.logger.m.d("SplashManager", "loadSplash gInfo null, gameId:%s ", new Object[]{r10});
        goto L42
    L31:
        r11 = null;
        goto L32
    L18:
        if (r7.redirect_type.intValue() == RedirectTargetType.TargetAdvertise.getValue()) goto L21;
        if (r13 == false) goto L42;
        downloadResFile(r7);
    L43:
        if (r5 != null) goto L45;
    L47:
        int r15 = 0;
    L48:
        d1.w("app_open_ad_wait_time", r15);
        Object[] r16 = new Object[2];
        if (r5 != null) goto L51;
        String r1 = "null";
    L52:
        r16[0] = r1;
        r16[1] = Integer.valueOf(r15);
        com.yy.base.logger.m.l("SplashManager", "loadSplash result : SplashData %s, ad resource_load_limit %d ms", r16);
        return r5;
    L51:
        r1 = "not null";
        goto L52
    L45:
        if (r5.redirect_type.intValue() != RedirectTargetType.TargetAdvertise.getValue()) goto L47;
        r15 = r5.resource_load_limit.intValue();
        goto L48
    }

    public boolean needShowSplash() {
        UserSplashConfig r0 = getWillLoadSplashData();
        if (r0 != null) goto L6;
        com.yy.base.logger.m.l("SplashManager", "needShowSplash data is null", new Object[0]);
        return false;
    L6:
        com.yy.base.logger.m.l("SplashManager", "needShowSplash data: " + r0, new Object[0]);
        if (com.yy.base.g.e == 1) goto L9;
    L12:
        boolean r3 = d.a(r0);
        com.yy.base.logger.m.l("SplashManager", "needShowSplash isValid: " + r3, new Object[0]);
        if (r3 == true) goto L15;
        return false;
    L15:
        boolean r1 = isResourceHadDownloaded(r0);
        com.yy.base.logger.m.l("SplashManager", "needShowSplash isResourceDownload: " + r1, new Object[0]);
        return r1;
    L9:
        if (r0.redirect_type.intValue() != RedirectTargetType.TargetAdvertise.getValue()) goto L12;
        com.yy.base.logger.m.l("SplashManager", "needShowSplash low phone not show ad", new Object[0]);
        return false;
    }

    @WorkerThread
    public void readLocalData() {
        if (com.yy.base.utils.g.e() == true) goto L5;
    L9:
        com.yy.base.logger.m.l("SplashManager", "readLocalData", new Object[0]);
        Object r0 = this.lockLastConfigureSplashData;
        monitor-enter(r0);
        readLocalShowedData();     // Catch: Throwable -> L24
        UserSplashConfig r1 = getFirstValidSplash();     // Catch: Throwable -> L24
        this.mLastConfigureSplashData = r1;     // Catch: Throwable -> L24
        monitor-exit(r0);     // Catch: Throwable -> L24
        if (r1 != null) goto L15;
    L21:
        com.yy.base.env.l.E = false;
    L22:
        com.yy.base.logger.m.l("SplashManager", "readLocalData() mLastConfigureSplashData = " + this.mLastConfigureSplashData + ", isWaitAd = " + com.yy.base.env.l.E, new Object[0]);
        return;
    L15:
        if (r1.redirect_type.intValue() != RedirectTargetType.TargetAdvertise.getValue()) goto L21;
        if (this.mLastConfigureSplashData.resource_load_limit.longValue() <= 0) goto L19;
        boolean r2 = true;
    L20:
        com.yy.base.env.l.E = r2;
        goto L22
    L19:
        r2 = false;
    L24:
        th = move-exception;
        throw th;
    L5:
        if (u.O() == false) goto L9;
        throw new RuntimeException("should not call in main thread!");
    }

    public void recordShowData(String r4) {
        SplashShowData.SplashShow r0 = getTargetShowData(r4);
        if (r0 == null) goto L5;
        r0.showTimes++;
        r0.todayShowTimes++;
        com.yy.base.logger.m.l("SplashManager", "update showTimes=" + r0.showTimes + "; id=" + r0.splashId, new Object[0]);
    L5:
        SplashShowData r1 = this.mSplashShowData;
        if (r1 == null) goto L9;
        r1.lastUpdateTime = System.currentTimeMillis();
        this.mSplashShowData.lastShowSplashId = r4;
        u.q(new e(this));
        return;
    }

    public synchronized void releaseData() {
        monitor-enter(this);
        this.mSplashs = null;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @WorkerThread
    public void requestSplash() {
        if (com.yy.appbase.account.b.n() > 0) goto L5;
        return;
    L5:
        GetUserSplashListRes r0 = getSplashModel().f();
        if (r0 != null) goto L8;
        this.adPreload.a(null);
        return;
    L8:
        UserSplashConfig r1 = loadSplash(r0.splashes, true);
        this.adPreload.a(r1);
    }

    public void setGameIds(List<GameInfo> r4) {
        if (this.mLimitExecutor != null) goto L5;
        this.mLimitExecutor = u.h(8000, false);
    L5:
        this.mLimitExecutor.execute(new a(this, r4));
    }

    public void setSplashViewShowIng(boolean r1) {
        this.splashViewShowIng = r1;
        PushPermissionTipManager.o(r1);
    }
}
