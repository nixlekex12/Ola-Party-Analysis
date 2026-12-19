package com.yy.hiyo.wallet.ad;

import android.content.SharedPreferences;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.google.android.gms.location.LocationRequest;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.g1;
import com.yy.base.utils.p1;
import com.yy.socialplatformbase.data.AdPlatform;
import com.yy.socialplatformbase.data.AdvertiseType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes9.dex */
public final enum AdConfigureManager extends Enum<AdConfigureManager> {
    private static final /* synthetic */ AdConfigureManager[] $VALUES = null;
    public static final AdConfigureManager INSTANCE = null;
    private boolean isBackFromImAndGamePage;
    private final boolean isBackToFrontInterstitialAdShow;
    private final Map<Integer, Long> mAdCacheTimestampMap;
    private final List<AdPlatform> mAllowedAdPlatformConfigList;
    private long mBackgroundTime;
    private long mGameEndTime;
    private long mGameStartTime;
    private int mGameWinStreakTime;
    private final Set<AdPlatform> mInitAdPlatformList;
    private long mInterstitialAdDismissTimeStamp;
    private final Map<Integer, com.yy.hiyo.wallet.base.bean.a> mLocalAdPlacementMap;
    private final Map<Integer, com.yy.hiyo.wallet.base.bean.a> mOriginLocalAdPlacementMap;
    private long mPkGameConsumedTotalTime;
    private final Map<Integer, Long> mRequestTimestampMap;
    private SharedPreferences mSharedPreferences;

    @Retention(RetentionPolicy.SOURCE)
    public @interface AdUiType {
    }

    class a implements Runnable {
        final /* synthetic */ AdConfigureManager a;

        a(AdConfigureManager r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
            Map<Integer, com.yy.hiyo.wallet.ad.config.e> r1 = com.yy.hiyo.wallet.ad.a.d().c();
            AdConfigureManager.access$000(this.a).clear();
            Iterator<Map.Entry<Integer, com.yy.hiyo.wallet.ad.config.e>> r2 = r1.entrySet().iterator();
        L4:
            if (r2.hasNext() == false) goto L23;
            Map.Entry<Integer, com.yy.hiyo.wallet.ad.config.e> r3 = r2.next();
            List<com.yy.hiyo.wallet.ad.config.f> r4 = r3.getValue().b();
            if (r4 == null) goto L4;
            if (r4.size() <= 0) goto L4;
            int r6 = 0;
        L11:
            if (r6 >= r4.size()) goto L4;
            com.yy.hiyo.wallet.ad.config.f r7 = r4.get(r6);
            AdConfigureManager.access$100(this.a).add(r7.d());
            if (AdConfigureManager.access$000(this.a).containsKey(r3.getKey()) == true) goto L22;
            if (AdConfigureManager.access$200(this.a).contains(r7.d()) == false) goto L22;
            if (AdConfigureManager.access$300(this.a, r7.d(), r7.c(), r0) == true) goto L22;
            if (com.yy.base.env.l.E() == false) goto L21;
            com.yy.base.featurelog.d.b("FTAdv", "updateConfigBean localId=%d, %s, %s, %s", new Object[]{r3.getKey(), r7.b(), r7.c(), r7.d()});
        L21:
            com.yy.hiyo.wallet.base.bean.a r8 = new com.yy.hiyo.wallet.base.bean.a(r7.b(), r7.c().getValue(), this.a.getConstDefPlatformId(r7.d()));
            r8.j(r7.e());
            AdConfigureManager.access$000(this.a).put(r3.getKey(), r8);
        L22:
            r6 = r6 + 1;
            goto L11
        L23:
            AdConfigureManager.access$400(this.a).clear();
            Iterator r5 = AdConfigureManager.access$000(this.a).entrySet().iterator();
        L25:
            if (r5.hasNext() == false) goto L27;
            Map.Entry r9 = (Map.Entry) r5.next();
            r9.getKey();
            r9.getValue();
            AdConfigureManager.access$400(this.a).put((Integer) r9.getKey(), com.yy.hiyo.wallet.base.bean.a.a((com.yy.hiyo.wallet.base.bean.a) r9.getValue()));
            goto L25
        L27:
            ((com.yy.hiyo.wallet.base.h) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.h.class)).getData().setAdLoaded(true);
        }
    }

    static /* synthetic */ class b {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[AdPlatform.values().length];
            a = r0;
            r0[AdPlatform.facebook.ordinal()] = 1;     // Catch: NoSuchFieldError -> L12
        L20:
            a[AdPlatform.google.ordinal()] = 2;     // Catch: NoSuchFieldError -> L13
        L24:
            a[AdPlatform.vungle.ordinal()] = 3;     // Catch: NoSuchFieldError -> L14
        L34:
            a[AdPlatform.unity.ordinal()] = 4;     // Catch: NoSuchFieldError -> L15
        L22:
            a[AdPlatform.pangle.ordinal()] = 5;     // Catch: NoSuchFieldError -> L16
        L26:
            a[AdPlatform.topon.ordinal()] = 6;     // Catch: NoSuchFieldError -> L17
        L28:
            a[AdPlatform.tradplus.ordinal()] = 7;     // Catch: NoSuchFieldError -> L18
        L30:
            a[AdPlatform.liffoff.ordinal()] = 8;     // Catch: NoSuchFieldError -> L19
            return;
        }
    }

    static {
        AdConfigureManager r0 = new AdConfigureManager("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new AdConfigureManager[]{r0};
    }

    private AdConfigureManager(String r2, int r3) {
        super(r2, r3);
        this.mLocalAdPlacementMap = new ConcurrentHashMap();
        this.mOriginLocalAdPlacementMap = new ConcurrentHashMap();
        this.mRequestTimestampMap = new HashMap();
        this.mAdCacheTimestampMap = new HashMap();
        this.mGameStartTime = 0;
        this.mGameEndTime = 0;
        this.mBackgroundTime = 0;
        this.mInterstitialAdDismissTimeStamp = 0;
        this.isBackToFrontInterstitialAdShow = false;
        this.isBackFromImAndGamePage = false;
        this.mGameWinStreakTime = 0;
        this.mPkGameConsumedTotalTime = 0;
        this.mInitAdPlatformList = new CopyOnWriteArraySet();
        this.mAllowedAdPlatformConfigList = new CopyOnWriteArrayList();
    }

    public static /* synthetic */ void a(AdConfigureManager r0) {
        r0.lambda$getPkGameConsumedTotalTimeFromPref$1();
    }

    static /* synthetic */ Map access$000(AdConfigureManager r0) {
        return r0.mLocalAdPlacementMap;
    }

    static /* synthetic */ Set access$100(AdConfigureManager r0) {
        return r0.mInitAdPlatformList;
    }

    static /* synthetic */ List access$200(AdConfigureManager r0) {
        return r0.mAllowedAdPlatformConfigList;
    }

    static /* synthetic */ boolean access$300(AdConfigureManager r0, AdPlatform r1, AdvertiseType r2, UserInfoKS r3) {
        return r0.isLimitFbAd(r1, r2, r3);
    }

    static /* synthetic */ Map access$400(AdConfigureManager r0) {
        return r0.mOriginLocalAdPlacementMap;
    }

    public static /* synthetic */ void b(AdConfigureManager r0, long r1) {
        r0.lambda$savePkGameConsumedTotalTime$0(r1);
    }

    private boolean isLimitFbAd(AdPlatform r2, AdvertiseType r3, UserInfoKS r4) {
        AdPlatform r5 = AdPlatform.facebook;
        if (r4 == null) goto L10;
        int r6 = com.yy.base.utils.m.e(r4.birthday);
        if (r2 == r5) goto L7;
        return false;
    L7:
        if (r6 >= 18) goto L12;
        return true;
    L12:
        return false;
    L10:
        return false;
    }

    private /* synthetic */ void lambda$getPkGameConsumedTotalTimeFromPref$1() {
        this.mPkGameConsumedTotalTime = this.mSharedPreferences.getLong("pk_game_time" + com.yy.appbase.account.b.n(), 0);
        com.yy.base.featurelog.d.b("FTAdv_AdConfigureManager", "getPkGameConsumedTotalTimeFromPref AccountUtil.getUid()=%d, mPkGameConsumedTotalTime=%d", new Object[]{Long.valueOf(com.yy.appbase.account.b.n()), Long.valueOf(this.mPkGameConsumedTotalTime)});
    }

    private /* synthetic */ void lambda$savePkGameConsumedTotalTime$0(long r5) {
        SharedPreferences.Editor r0 = this.mSharedPreferences.edit();
        r0.putLong("pk_game_time" + com.yy.appbase.account.b.n(), r5);
        r0.apply();
    }

    private void savePkGameConsumedTotalTime(final long r5) {
        if (this.mSharedPreferences != null) goto L5;
        this.mSharedPreferences = g1.a.e(com.yy.base.g.b, "pk_game_time", 0);
        long r0 = 100;
    L6:
        u.r(new c(this, r5), r0);
        return;
    L5:
        r0 = 0;
        goto L6
    }

    public static AdConfigureManager valueOf(String r1) {
        return (AdConfigureManager) Enum.valueOf(AdConfigureManager.class, r1);
    }

    public static AdConfigureManager[] values() {
        return (AdConfigureManager[]) $VALUES.clone();
    }

    public void addPkGameConsumedTotalTime() {
        long r0 = (this.mPkGameConsumedTotalTime + this.mGameEndTime) - this.mGameStartTime;
        this.mPkGameConsumedTotalTime = r0;
        com.yy.base.featurelog.d.b("FTAdv_AdConfigureManager", "addPkGameConsumedTotalTime=%d", new Object[]{Long.valueOf(r0)});
        if (this.mPkGameConsumedTotalTime <= 6000000) goto L5;
        this.mPkGameConsumedTotalTime = 6000000;
    L5:
        savePkGameConsumedTotalTime(this.mPkGameConsumedTotalTime);
    }

    public boolean canAdClose(int r5) {
        com.yy.hiyo.wallet.ad.config.e r0 = com.yy.hiyo.wallet.ad.a.d().b(r5);
        if (r0 != null) goto L5;
        return false;
    L5:
        boolean r1 = r0.p();
        com.yy.base.featurelog.d.b("FTAdv", "AdConfigureManager canAdClose：" + r5 + "  canAdClose：" + r1, new Object[0]);
        return r1;
    }

    public boolean canAdvertiseTypeCache(int r5) {
        com.yy.hiyo.wallet.base.bean.a r0 = this.mLocalAdPlacementMap.get(Integer.valueOf(r5));
        if (r0 != null) goto L5;
        com.yy.base.logger.m.d("FTAdv_AdConfigureManager", "canAdvertiseTypeCache false, adId=%s, AdConfigBean null", new Object[]{Integer.valueOf(r5)});
        return false;
    L5:
        if (r0.b() != AdvertiseType.smallBanner.getValue()) goto L7;
    L9:
        return false;
    L7:
        if (r0.b() == AdvertiseType.bigBanner.getValue()) goto L9;
        return true;
    }

    public boolean canNativeInflate(int r4) {
        com.yy.hiyo.wallet.base.bean.a r5 = this.mLocalAdPlacementMap.get(Integer.valueOf(r4));
        if (r5 != null) goto L5;
        return false;
    L5:
        if (r5.b() != AdvertiseType.nativeAd.getValue()) goto L7;
    L8:
        return true;
    L7:
        if (r5.b() == AdvertiseType.nativeBanner.getValue()) goto L8;
        return false;
    }

    public boolean canRequestAd(int r7) {
        com.yy.hiyo.wallet.ad.config.e r0 = com.yy.hiyo.wallet.ad.a.d().b(r7);
        if (r0 != null) goto L7;
        com.yy.base.featurelog.d.b("FTAdv", "AdConfigureManager canRequestAd AdvertiseConfigInfo=null, localAdId=%d", new Object[]{Integer.valueOf(r7)});
        return false;
    L7:
        if (canShowAdAfterInstalled(r0.g()) == true) goto L9;
    L12:
        return false;
    L9:
        if (canRequestAdByInterval(r7, r0.k()) == false) goto L12;
        com.yy.base.featurelog.d.b("FTAdv", "AdConfigureManager canRequestAd %d", new Object[]{Integer.valueOf(r7)});
        return true;
    }

    public boolean canRequestAdByInterval(int r9, long r10) {
        if (this.mRequestTimestampMap.containsKey(Integer.valueOf(r9)) == false) goto L15;
        com.yy.base.featurelog.d.b("FTAdv", "AdConfigureManager canRequestAdByInterval mRequestTimestampMap.get(localAdId)=%d", new Object[]{this.mRequestTimestampMap.get(Integer.valueOf(r9))});
        if ((System.currentTimeMillis() - this.mRequestTimestampMap.get(Integer.valueOf(r9)).longValue()) <= ((r10 * 60) * 1000)) goto L11;
        if (com.yy.base.g.f == false) goto L9;
        com.yy.base.featurelog.d.b("FTAdv", "canRequestAdByInterval >timeInterval", new Object[0]);
    L9:
        return true;
    L11:
        if (com.yy.base.g.f == false) goto L13;
        com.yy.base.featurelog.d.b("FTAdv", "canRequestAdByInterval <timeInterval", new Object[0]);
    L13:
        return false;
    L15:
        if (com.yy.base.g.f == false) goto L17;
        com.yy.base.featurelog.d.b("FTAdv", "canRequestAdByInterval no", new Object[0]);
    L17:
        return true;
    }

    public boolean canShowAdAfterInstalled(long r8) {
        com.yy.base.featurelog.d.b("FTAdv", "AdConfigureManager canShowAdAfterInstalled timeInterval=%d，%d", new Object[]{Long.valueOf(r8), Long.valueOf(com.yy.base.env.l.p0)});
        if (com.yy.base.env.l.p0 != 0) goto L6;
        return true;
    L6:
        if ((System.currentTimeMillis() - com.yy.base.env.l.p0) <= ((r8 * 60) * 1000)) goto L9;
        return true;
    L9:
        return false;
    }

    public boolean canShowAdByGameConsumedTime(int r11) {
        com.yy.hiyo.wallet.ad.config.e r0 = com.yy.hiyo.wallet.ad.a.d().b(r11);
        if (r0 != null) goto L5;
        return false;
    L5:
        com.yy.base.featurelog.d.b("FTAdv", "AdConfigureManager canShowAdByGameConsumedTime localAdId=%d, info.getGameMins()=%d, mGameEndTime - mGameStartTime=%d", new Object[]{Integer.valueOf(r11), Integer.valueOf(r0.h()), Long.valueOf(this.mGameEndTime - this.mGameStartTime)});
        if ((this.mGameEndTime - this.mGameStartTime) <= ((((long) r0.h()) * 60) * 1000)) goto L9;
        return true;
    L9:
        return false;
    }

    public boolean canShowAdByPKGameWinStreakTime(int r6) {
        com.yy.hiyo.wallet.ad.config.e r0 = com.yy.hiyo.wallet.ad.a.d().b(r6);
        if (r0 != null) goto L5;
        return false;
    L5:
        com.yy.base.featurelog.d.b("FTAdv", "AdConfigureManager canShowAdByPKGameWinStreakTime localAdId=%s, info.getWinStreakTime()=%d, mGameWinStreakTime=%d", new Object[]{Integer.valueOf(r6), Integer.valueOf(r0.o()), Integer.valueOf(this.mGameWinStreakTime)});
        if (this.mGameWinStreakTime < r0.o()) goto L9;
        return true;
    L9:
        return false;
    }

    public boolean canShowAdByPkGameConsumedTime(int r11) {
        com.yy.hiyo.wallet.ad.config.e r0 = com.yy.hiyo.wallet.ad.a.d().b(r11);
        if (r0 != null) goto L5;
        return false;
    L5:
        com.yy.base.featurelog.d.b("FTAdv", "AdConfigureManager canShowAdByGameConsumedTime localAdId=%d, info.getGameMins()=%d, mPkGameConsumedTotalTime=%d", new Object[]{Integer.valueOf(r11), Integer.valueOf((r0.h() * 60) * 1000), Long.valueOf(this.mPkGameConsumedTotalTime)});
        if (this.mPkGameConsumedTotalTime <= ((((long) r0.h()) * 60) * 1000)) goto L9;
        return true;
    L9:
        return false;
    }

    public boolean canShowBackToFrontInterstitialAd() {
        if (com.yy.base.g.f == false) goto L6;
        com.yy.base.featurelog.d.b("FTAdv", "canShowBackToFrontInterstitialAd %d, %d", new Object[]{Long.valueOf(SystemClock.elapsedRealtime() - this.mBackgroundTime), Long.valueOf(SystemClock.elapsedRealtime() - this.mInterstitialAdDismissTimeStamp)});
    L6:
        if ((SystemClock.elapsedRealtime() - this.mBackgroundTime) > 40000) goto L8;
    L10:
        return false;
    L8:
        if ((SystemClock.elapsedRealtime() - this.mInterstitialAdDismissTimeStamp) <= 3000) goto L10;
        return true;
    }

    public boolean canShowGameAd(int r2) {
        if (canShowAdByPkGameConsumedTime(r2) == true) goto L5;
    L7:
        return false;
    L5:
        if (canShowAdByPKGameWinStreakTime(r2) == false) goto L7;
        return true;
    }

    public boolean canShowToast(int r3) {
        if (r3 != 1) goto L5;
    L15:
        return false;
    L5:
        if (r3 == 2) goto L15;
        if (r3 == 3) goto L15;
        if (r3 == 4) goto L15;
        if (r3 == 5) goto L15;
        if (r3 == 101) goto L15;
        return true;
    }

    public void clearAdCacheTimestampMap() {
        this.mAdCacheTimestampMap.clear();
    }

    public int dealWithGoogleRewardVideoAd(int r4) {
        if (r4 != 103) goto L10;
        AdConfigureManager r0 = INSTANCE;
        if (r0.isGoogleRewardVideoAd(r4) == false) goto L10;
        if (r0.isGoogleRewardVideoAd(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY) == false) goto L10;
        com.yy.base.featurelog.d.b("FTAdv", "AdManager dealWithGoogleRewardVideoAd=%s", new Object[]{Integer.valueOf(r4)});
        return LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY;
    L10:
        return r4;
    }

    public long getAdCacheTimestamp(int r3) {
        Long r4 = this.mAdCacheTimestampMap.get(Integer.valueOf(r3));
        if (r4 != null) goto L6;
        return 0;
    L6:
        return r4.longValue();
    }

    public int getAdLineNumber(int r2) {
        com.yy.hiyo.wallet.ad.config.e r3 = com.yy.hiyo.wallet.ad.a.d().b(r2);
        if (r3 != null) goto L7;
        return -1;
    L7:
        return r3.i();
    }

    public int getAdUiType(int r2) {
        com.yy.hiyo.wallet.ad.config.e r3 = com.yy.hiyo.wallet.ad.a.d().b(r2);
        if (r3 != null) goto L7;
        return 1;
    L7:
        return p1.N(r3.n());
    }

    public List<AdPlatform> getAllowedAdPlatformConfigList() {
        return this.mAllowedAdPlatformConfigList;
    }

    public int getConstDefPlatformId(AdPlatform r2) {
        switch(b.a[r2.ordinal()]) {
            case 1: goto L20;
            case 2: goto L18;
            case 3: goto L16;
            case 4: goto L14;
            case 5: goto L12;
            case 6: goto L10;
            case 7: goto L8;
            case 8: goto L6;
            default: goto L4;
        };
    L4:
        return 0;
    L6:
        return LocationRequest.PRIORITY_LOW_POWER;
    L8:
        return 103;
    L10:
        return 41;
    L12:
        return 31;
    L14:
        return LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY;
    L16:
        return 101;
    L18:
        return 6;
    L20:
        return 5;
    }

    public Set<AdPlatform> getInitAdPlatformList() {
        return this.mInitAdPlatformList;
    }

    @NonNull
    public Map<Integer, com.yy.hiyo.wallet.base.bean.a> getLocalAdPlacementMap() {
        return this.mLocalAdPlacementMap;
    }

    public void getPkGameConsumedTotalTimeFromPref() {
        if (this.mSharedPreferences != null) goto L5;
        this.mSharedPreferences = g1.a.e(com.yy.base.g.b, "pk_game_time", 0);
        long r0 = 100;
    L6:
        u.r(new com.yy.hiyo.wallet.ad.b(this), r0);
        return;
    L5:
        r0 = 0;
        goto L6
    }

    public boolean isAdCacheExpired(int r9) {
        if (this.mAdCacheTimestampMap.containsKey(Integer.valueOf(r9)) == true) goto L5;
        com.yy.base.logger.m.l("FTAdv_AdConfigureManager", "isAdCacheExpired %d=false, no cache", new Object[]{Integer.valueOf(r9)});
        return true;
    L5:
        if ((SystemClock.elapsedRealtime() - this.mAdCacheTimestampMap.get(Integer.valueOf(r9)).longValue()) <= 3600000) goto L8;
        com.yy.base.featurelog.d.b("FTAdv", "AdConfigureManager isAdCacheExpired %d=yes", new Object[]{Integer.valueOf(r9)});
        return true;
    L8:
        com.yy.base.featurelog.d.b("FTAdv", "AdConfigureManager isAdCacheExpired %d=no", new Object[]{Integer.valueOf(r9)});
        return false;
    }

    public boolean isBackFromImAndGamePage() {
        return this.isBackFromImAndGamePage;
    }

    public boolean isCurCacheHigherPlacement(int r7, com.yy.socialplatformbase.data.a r8) {
        com.yy.hiyo.wallet.base.bean.a r0 = this.mLocalAdPlacementMap.get(Integer.valueOf(r7));
        if (r0 == null) goto L28;
        List<com.yy.hiyo.wallet.ad.config.f> r9 = com.yy.hiyo.wallet.ad.a.d().b(r7).b();
        if (r9 == null) goto L29;
        int r2 = 0;
    L7:
        int r4 = -1;
        if (r2 >= r9.size()) goto L13;
        if (r8.g().equals(r9.get(r2).b()) == true) goto L14;
        r2 = r2 + 1;
    L14:
        int r10 = 0;
    L16:
        if (r10 >= r9.size()) goto L21;
        if (r0.e().equals(r9.get(r10).b()) == true) goto L19;
        r10 = r10 + 1;
        goto L16
    L19:
        r4 = r10;
    L21:
        if (r4 < r2) goto L30;
        return true;
    L30:
        return false;
    L13:
        r2 = -1;
        goto L14
    L29:
        return false;
    L28:
        return false;
    }

    public boolean isGoogleRewardVideoAd(int r4) {
        com.yy.hiyo.wallet.base.bean.a r5 = this.mLocalAdPlacementMap.get(Integer.valueOf(r4));
        if (r5 != null) goto L5;
        return false;
    L5:
        if (r5.b() == AdvertiseType.motivation.getValue()) goto L7;
        return false;
    L7:
        if (r5.d() != 6) goto L12;
        return true;
    L12:
        return false;
    }

    public boolean isNativeFullScreenAd(int r4) {
        com.yy.hiyo.wallet.base.bean.a r0 = this.mLocalAdPlacementMap.get(Integer.valueOf(r4));
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r4 == 100) goto L11;
        if (r4 == 201) goto L11;
        if (r4 == 300) goto L11;
        return false;
    L11:
        if (r0.b() != AdvertiseType.nativeAd.getValue()) goto L16;
        return true;
    L16:
        return false;
    }

    public boolean isRewardVideoAd(int r3) {
        com.yy.hiyo.wallet.base.bean.a r4 = this.mLocalAdPlacementMap.get(Integer.valueOf(r3));
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.b() != AdvertiseType.motivation.getValue()) goto L9;
        return true;
    L9:
        return false;
    }

    public boolean isShowPkGameAd(int r2) {
        if (r2 != 300) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isUnityRewardVideoAd(int r4) {
        com.yy.hiyo.wallet.base.bean.a r5 = this.mLocalAdPlacementMap.get(Integer.valueOf(r4));
        if (r5 != null) goto L5;
        return false;
    L5:
        if (r5.b() == AdvertiseType.motivation.getValue()) goto L7;
        return false;
    L7:
        if (r5.d() != 102) goto L12;
        return true;
    L12:
        return false;
    }

    public boolean isVungleRewardVideoAd(int r4) {
        com.yy.hiyo.wallet.base.bean.a r5 = this.mLocalAdPlacementMap.get(Integer.valueOf(r4));
        if (r5 != null) goto L5;
        return false;
    L5:
        if (r5.b() == AdvertiseType.motivation.getValue()) goto L7;
        return false;
    L7:
        if (r5.d() != 101) goto L12;
        return true;
    L12:
        return false;
    }

    public boolean needCacheAfterShowAd(int r3) {
        if (isRewardVideoAd(r3) == true) goto L6;
        return false;
    L6:
        if (r3 != 100) goto L8;
        return false;
    L8:
        if (r3 != 201) goto L10;
        return false;
    L10:
        if (r3 == 300) goto L15;
        return true;
    L15:
        return false;
    }

    public void refreshAdConfig(int r7) {
        com.yy.base.featurelog.d.b("FTAdv", "AdConfigureManager refreshAdConfig localAdId=%s", new Object[]{Integer.valueOf(r7)});
        com.yy.hiyo.wallet.base.bean.a r1 = this.mLocalAdPlacementMap.get(Integer.valueOf(r7));
        com.yy.hiyo.wallet.base.bean.a r4 = this.mOriginLocalAdPlacementMap.get(Integer.valueOf(r7));
        if (r1 == null) goto L13;
        if (r4 != null) goto L6;
        return;
    L6:
        if (p1.E(r1.e()) == false) goto L8;
        return;
    L8:
        if (p1.E(r4.e()) == false) goto L10;
        return;
    L10:
        if (r1.e().equals(r4.e()) == true) goto L17;
        com.yy.base.featurelog.d.b("FTAdv", "AdConfigureManager refreshAdConfig originAdConfigBean.getPlacementId()=%s", new Object[]{r4.e()});
        this.mLocalAdPlacementMap.put(Integer.valueOf(r7), com.yy.hiyo.wallet.base.bean.a.a(r4));
        return;
    L17:
        return;
    }

    public long removeCacheTimestamp(int r3) {
        this.mAdCacheTimestampMap.remove(Integer.valueOf(r3));
        return 0;
    }

    public void setAdCacheTimestamp(int r2, long r3) {
        this.mAdCacheTimestampMap.put(Integer.valueOf(r2), Long.valueOf(r3));
    }

    public void setAllowedAdPlatformConfigList(List<AdPlatform> r2) {
        this.mAllowedAdPlatformConfigList.clear();
        this.mAllowedAdPlatformConfigList.addAll(r2);
    }

    public void setAppBackgroundTime(long r1) {
        this.mBackgroundTime = r1;
    }

    public void setBackFromImAndGamePage(boolean r4) {
        com.yy.base.featurelog.d.b("FTAdv", "AdConfigureManager backFromImAndGamePage=%b", new Object[]{Boolean.valueOf(r4)});
        this.isBackFromImAndGamePage = r4;
    }

    public void setGameEndTime(long r1) {
        this.mGameEndTime = r1;
    }

    public void setGameStartTime(long r1) {
        this.mGameStartTime = r1;
    }

    public void setGameWinStreakTime(int r4) {
        com.yy.base.featurelog.d.b("FTAdv", "AdConfigureManager gameWinStreakTime=%d", new Object[]{Integer.valueOf(r4)});
        this.mGameWinStreakTime = r4;
    }

    public void setInterstitialAdDismissTimeStamp(long r1) {
        this.mInterstitialAdDismissTimeStamp = r1;
    }

    public void setPkGameConsumedTotalTime(int r4) {
        com.yy.base.featurelog.d.b("FTAdv_AdConfigureManager", "setPkGameConsumedTotalTime pkGameConsumedTotalTime=%d", new Object[]{Integer.valueOf(r4)});
        long r0 = r4;
        this.mPkGameConsumedTotalTime = r0;
        savePkGameConsumedTotalTime(r0);
    }

    public void setRequestTimestamp(int r2, long r3) {
        this.mRequestTimestampMap.put(Integer.valueOf(r2), Long.valueOf(r3));
    }

    public boolean updateAdIdConfig(int r11, int r12) {
        com.yy.hiyo.wallet.base.bean.a r0 = this.mLocalAdPlacementMap.get(Integer.valueOf(r11));
        if (r0 != null) goto L5;
        return false;
    L5:
        com.yy.hiyo.wallet.ad.config.e r2 = com.yy.hiyo.wallet.ad.a.d().b(r11);
        if (r2 == null) goto L27;
        List<com.yy.hiyo.wallet.ad.config.f> r3 = r2.b();
        if (r3 == null) goto L27;
        int r4 = -1;
        UserInfoKS r5 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        int r6 = 0;
    L11:
        if (r6 >= r3.size()) goto L16;
        if (r0.e().equals(r3.get(r6).b()) == true) goto L14;
        r6 = r6 + 1;
        goto L11
    L14:
        r4 = r6;
    L16:
        if (r4 < 0) goto L27;
        int r7 = r4 + 1;
        com.yy.base.featurelog.d.b("FTAdv", "AdConfigureManager updateAdIdConfig index=%d,localAdId=%d", new Object[]{Integer.valueOf(r7), Integer.valueOf(r11)});
    L19:
        if (r7 >= r3.size()) goto L27;
        com.yy.hiyo.wallet.ad.config.f r8 = r3.get(r7);
        if (this.mAllowedAdPlatformConfigList.contains(r8.d()) == false) goto L26;
        if (isLimitFbAd(r8.d(), r8.c(), r5) == true) goto L26;
        com.yy.base.featurelog.d.b("FTAdv", "AdConfigureManager updateAdIdConfig index=%d", new Object[]{Integer.valueOf(r7)});
        AdStatisHelper.j(r11, r0, r8, r12);
        r0.i(r8.b());
        r0.g(r8.c().getValue());
        r0.h(getConstDefPlatformId(r8.d()));
        r0.j(r8.e());
        return true;
    L26:
        r7 = r7 + 1;
    L27:
        return false;
    }

    public void updateConfigBean() {
        if (com.yy.base.g.f == false) goto L5;
        com.yy.base.featurelog.d.b("FTAdv", "updateConfigBean mAllowedAdPlatformConfigList=%s", new Object[]{this.mAllowedAdPlatformConfigList});
    L5:
        u.q(new a(this));
    }
}
