package com.tradplus.ads.base.common;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.tradplus.ads.BuildConfig;
import com.tradplus.ads.base.Const;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.TradPlus;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import com.tradplus.ads.base.util.TestDeviceUtil;
import com.tradplus.ads.pushcenter.event.utils.CPIds;
import com.tradplus.ads.pushcenter.event.utils.SegmentIds;
import java.io.File;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class TPDataManager {
    private static TPDataManager instance;
    private boolean chinaPluginFile;
    private Context context;
    private Map<String, CPIds> cpIdsMap;
    private boolean debugModeFile;
    private int discardconf;
    private String firstInstallTime;
    private String ip;
    private String iso;
    public String mAdvertisingId;
    public boolean mAdvertisingLimited;
    private String mAppName;
    private String mAppPackageName;
    private String mAppVersion;
    private String mDeviceOsVersion;
    private String mDeviceType;
    private int mHeightPixels;
    private String mIsoCountryCode;
    private String mLanguageCode;
    private int mNetworkType;
    private String mOaid;
    private boolean mOaidLimited;
    private String mRam;
    private String mSdkVersion;
    private int mWidthPixels;
    private HashMap<String, Boolean> privacyDeviceParam;
    private Map<String, SegmentIds> segmentIdsMap;
    private boolean testModeFile;
    private TPDataCenter tpDataCenter;
    private String tpGuid;
    private String uuId;

    public TPDataManager() {
        this.mNetworkType = 0;
        this.privacyDeviceParam = new HashMap();
        this.privacyDeviceParam = PrivacyDataInfo.getInstance().getPrivacyDeviceParam();
        Context r1 = GlobalTradPlus.getInstance().getContext();
        this.context = r1;
        this.tpDataCenter = TPDataCenter.getInstance(r1);
        this.cpIdsMap = new HashMap();
        this.segmentIdsMap = new HashMap();
        this.testModeFile = checkTestMode();
        this.debugModeFile = checkDebugMode();
        this.chinaPluginFile = checkChinaPlugin();
        if (this.privacyDeviceParam.containsKey("mcc") == false) goto L5;
        this.mIsoCountryCode = "";
    L7:
        if (this.privacyDeviceParam.containsKey("screen") == false) goto L9;
    L12:
        this.mWidthPixels = 0;
        this.mHeightPixels = 0;
    L14:
        if (this.privacyDeviceParam.containsKey("os_vc") == false) goto L16;
        this.mDeviceOsVersion = "";
    L17:
        this.mSdkVersion = BuildConfig.VERSION_NAME;
        if (this.privacyDeviceParam.containsKey("package_name") == false) goto L20;
        this.mAppPackageName = "";
    L21:
        ApplicationInfo r2 = null;
        PackageManager r3 = this.context.getPackageManager();
        r2 = r3.getApplicationInfo(this.mAppPackageName, 0);     // Catch: Throwable -> L24
    L26:
        if (r2 == null) goto L28;
        this.mAppName = (String) r3.getApplicationLabel(r2);
    L28:
        this.mDeviceType = this.tpDataCenter.getDeviceType(this.context);
        if (this.privacyDeviceParam.containsKey("app_vc") == false) goto L31;
        this.mAppVersion = "";
    L33:
        if (this.privacyDeviceParam.containsKey("language") == false) goto L35;
        this.mLanguageCode = "";
    L37:
        if (this.privacyDeviceParam.containsKey("app_install_time") == false) goto L39;
        this.firstInstallTime = "";
    L41:
        if (this.privacyDeviceParam.containsKey("ram") == false) goto L43;
        this.mRam = "";
    L45:
        if (this.privacyDeviceParam.containsKey("network_type") == false) goto L47;
        this.mNetworkType = 0;
    L48:
        Context r4 = this.context;
        String r5 = Const.SPU_NAME;
        this.discardconf = SPCacheUtil.getInt(r4, r5, "discardconf", 0);
        String r0 = SPCacheUtil.getString(this.context, r5, "uid", "");
        if (TextUtils.isEmpty(r0) == true) goto L51;
        this.uuId = r0;
        return;
    L51:
        String r6 = "UID-" + UUID.randomUUID().toString();
        this.uuId = r6;
        SPCacheUtil.putString(this.context, r5, "uid", r6);
        return;
    L47:
        this.tpDataCenter.getNetworkType(new AnonymousClass1(this));
        goto L48
    L43:
        this.mRam = this.tpDataCenter.getTotalRam();
        goto L45
    L39:
        this.firstInstallTime = this.tpDataCenter.getInstallTime(this.context);
        goto L41
    L35:
        this.mLanguageCode = this.tpDataCenter.getLanguageCode(this.context);
        goto L37
    L31:
        this.mAppVersion = this.tpDataCenter.getAppVersionFromContext(this.context);
    L24:
        th = move-exception;
        th.printStackTrace();
        goto L26
    L20:
        this.mAppPackageName = this.context.getPackageName();
        goto L21
    L16:
        this.mDeviceOsVersion = Build.VERSION.RELEASE;
        goto L17
    L9:
        if (this.privacyDeviceParam.containsKey("screen_density") == true) goto L12;
        this.mWidthPixels = this.tpDataCenter.getScreenWidth(this.context);
        this.mHeightPixels = this.tpDataCenter.getScreenHeight(this.context);
        goto L14
    L5:
        this.mIsoCountryCode = this.context.getResources().getConfiguration().locale.getCountry();
        goto L7
    }

    static /* synthetic */ int access$002(TPDataManager r0, int r1) {
        r0.mNetworkType = r1;
        return r1;
    }

    static /* synthetic */ String access$102(TPDataManager r0, String r1) {
        r0.mOaid = r1;
        return r1;
    }

    static /* synthetic */ boolean access$202(TPDataManager r0, boolean r1) {
        r0.mOaidLimited = r1;
        return r1;
    }

    private static File getDiskCacheDir(Context r2, String r3) {
        if ("mounted".equals(Environment.getExternalStorageState()) == false) goto L5;
    L8:
        File r4 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
    L10:
        return new File(r4.getPath() + File.separator + r3);
    L5:
        if (Environment.isExternalStorageRemovable() == false) goto L8;
        r4 = r2.getCacheDir();
        goto L10
    }

    public static TPDataManager getInstance() {
        TPDataManager r0 = instance;
        if (r0 == null) goto L5;
    L14:
        return r0;
    L5:
        monitor-enter(TPDataManager.class);
        r0 = instance;     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new TPDataManager();     // Catch: Throwable -> L11
        instance = r0;     // Catch: Throwable -> L11
    L9:
        monitor-exit(TPDataManager.class);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    public boolean checkChinaPlugin() {
        return getDiskCacheDir(this.context, "check_china_plugin.flag").exists();
    }

    public boolean checkDebugMode() {
        return getDiskCacheDir(this.context, "tp_debug_mode.flag").exists();
    }

    public boolean checkTestMode() {
        return getDiskCacheDir(this.context, "tp_test_env.flag").exists();
    }

    public String getAdvertisingId() {
        HashMap<String, Boolean> r0 = this.privacyDeviceParam;
        if (r0 != null) goto L5;
    L7:
        String r1 = getOaidValue();
        String r2 = TestDeviceUtil.getInstance().getTestModeId();
        if (TextUtils.isEmpty(r2) == true) goto L11;
        return r2;
    L11:
        if (TradPlus.invoker().isAllowTracking() == true) goto L14;
        putEmptyGaid();
        return "";
    L14:
        String r3 = getGaidBySP();
        if (TextUtils.isEmpty(r3) == true) goto L18;
        return r3;
    L18:
        if (TextUtils.isEmpty(r1) == true) goto L20;
        return r1;
    L20:
        return "";
    L5:
        if (r0.containsKey("gaid") == false) goto L7;
        return "";
    }

    public int getAdvertisingLimited() {
        if (this.mAdvertisingLimited == false) goto L6;
        return 1;
    L6:
        return 0;
    }

    public String getAmazonAdId() {
        Context r1 = GlobalTradPlus.getInstance().getContext();     // Catch: Throwable -> L7
        if (r1 == null) goto L9;
        String r2 = Settings.Secure.getString(r1.getContentResolver(), "advertising_id");     // Catch: Throwable -> L7
    L11:
        if (TextUtils.isEmpty(r2) == false) goto L14;
        return "";
    L14:
        return r2;
    L9:
        r2 = "";
    L7:
        th = move-exception;
        th.printStackTrace();
        goto L9
    }

    public String getAppName() {
        return this.mAppName;
    }

    public String getAppPackageName() {
        return this.mAppPackageName;
    }

    public String getAppVersion() {
        return this.mAppVersion;
    }

    public String getBrand() {
        HashMap<String, Boolean> r0 = this.privacyDeviceParam;
        if (r0 == null) goto L9;
        if (r0.containsKey("brand") == false) goto L9;
        return "";
    L9:
        return Build.BRAND;
    }

    public float getDensity() {
        HashMap<String, Boolean> r0 = this.privacyDeviceParam;
        if (r0 == null) goto L9;
        if (r0.containsKey("screen_density") == false) goto L9;
        return 0.0f;
    L9:
        return this.tpDataCenter.getDensity();
    }

    public int getDeviceCounByType() {
        int r0 = this.mNetworkType;
        if (r0 != (-101)) goto L5;
        return 2;
    L5:
        if (r0 == 4) goto L27;
        int r3 = 7;
        if (r0 == 7) goto L27;
        if (r0 == 11) goto L27;
        if (r0 != 13) goto L13;
        return 6;
    L13:
        if (r0 == 20) goto L24;
        r3 = -1;
        if (r0 == (-1)) goto L24;
        if (r0 != 0) goto L18;
        return 0;
    L18:
        if (r0 == 1) goto L27;
        if (r0 == 2) goto L27;
        return 5;
    L24:
        return r3;
    L27:
        return 4;
    }

    public String getDeviceOsVersion() {
        return this.mDeviceOsVersion;
    }

    public String getDeviceType() {
        return this.mDeviceType;
    }

    public int getDiscardconf() {
        return this.discardconf;
    }

    public int getDpi() {
        HashMap<String, Boolean> r0 = this.privacyDeviceParam;
        if (r0 == null) goto L9;
        if (r0.containsKey("screen") == false) goto L9;
        return 0;
    L9:
        return this.tpDataCenter.getDpi();
    }

    public String getFirstInstallTime() {
        return this.firstInstallTime;
    }

    public String getGaidBySP() {
        if (TradPlus.invoker().isAllowTracking() == true) goto L6;
        return "";
    L6:
        return SPCacheUtil.getString(GlobalTradPlus.getInstance().getContext(), Const.SPU_NAME, "gaid", "");
    }

    public String getGaidInfo() {
        HashMap<String, Boolean> r0 = this.privacyDeviceParam;
        if (r0 == null) goto L8;
        if (r0.containsKey("gaid") == false) goto L8;
        return "";
    L8:
        if (TextUtils.isEmpty(this.mAdvertisingId) == false) goto L10;
        this.tpDataCenter.getAdvertisingInfo(this.context, new AnonymousClass2(this));
    L10:
        return "";
    }

    public void getGaidM() {
        HashMap<String, Boolean> r0 = this.privacyDeviceParam;
        if (r0 == null) goto L8;
        if (r0.containsKey("gaid") == false) goto L8;
        return;
    L8:
        if (TextUtils.isEmpty(getGaidMBySP()) == true) goto L15;
        return;
    L15:
        this.tpDataCenter.getAdertisingIdM(this.context, new AnonymousClass3(this));     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        th.printStackTrace();
    }

    public String getGaidMBySP() {
        return SPCacheUtil.getString(GlobalTradPlus.getInstance().getContext(), Const.SPU_NAME, "gaidM", "");
    }

    public String getGaidValue() {
        HashMap<String, Boolean> r0 = this.privacyDeviceParam;
        if (r0 == null) goto L9;
        if (r0.containsKey("gaid") == false) goto L9;
        return "";
    L9:
        return getAdvertisingId();
    }

    public int getHeightPixels() {
        return this.mHeightPixels;
    }

    public CPIds getIds(String r2) {
        return this.cpIdsMap.get(r2);
    }

    public String getIp() {
        return this.ip;
    }

    public String getIso() {
        return this.iso;
    }

    public String getIsoCountryCode() {
        return this.mIsoCountryCode;
    }

    public String getLanguageCode() {
        return this.mLanguageCode;
    }

    public String getModel() {
        HashMap<String, Boolean> r0 = this.privacyDeviceParam;
        if (r0 == null) goto L9;
        if (r0.containsKey("model") == false) goto L9;
        return "";
    L9:
        return Build.MODEL;
    }

    public int getNetworkClassByType() {
        int r0 = this.mNetworkType;
        if (r0 != (-101)) goto L5;
        return 1;
    L5:
        if (r0 == (-1)) goto L15;
        switch(r0) {
            case 1: goto L13;
            case 2: goto L13;
            case 3: goto L11;
            case 4: goto L13;
            case 5: goto L11;
            case 6: goto L11;
            case 7: goto L13;
            case 8: goto L11;
            case 9: goto L11;
            case 10: goto L11;
            case 11: goto L13;
            case 12: goto L11;
            case 13: goto L9;
            case 14: goto L11;
            case 15: goto L11;
            default: goto L7;
        };
    L7:
        return 5;
    L9:
        return 4;
    L11:
        return 3;
    L13:
        return 2;
    L15:
        return -1;
    }

    public int getNetworkType() {
        return this.mNetworkType;
    }

    public void getOaidInfo() {
        HashMap<String, Boolean> r0 = this.privacyDeviceParam;
        if (r0 == null) goto L8;
        if (r0.containsKey("device_oaid") == false) goto L8;
        return;
    L8:
        if (GlobalTradPlus.getInstance().isAllowGetOaid() == true) goto L10;
        return;
    L10:
        if (TextUtils.isEmpty(this.mOaid) == false) goto L14;
        this.tpDataCenter.getOaid(this.context, new AnonymousClass4(this));
        return;
    }

    public String getOaidMBySP() {
        return SPCacheUtil.getString(GlobalTradPlus.getInstance().getContext(), Const.SPU_NAME, "oaidM", "");
    }

    public String getOaidValue() {
        HashMap<String, Boolean> r0 = this.privacyDeviceParam;
        if (r0 == null) goto L8;
        if (r0.containsKey("device_oaid") == false) goto L8;
        return "";
    L8:
        if (GlobalTradPlus.getInstance().isAllowGetOaid() == true) goto L12;
        putOaidM("");
        return "";
    L12:
        if (isOaidLimited() == false) goto L14;
    L17:
        return "";
    L14:
        if (TextUtils.isEmpty(this.mOaid) == true) goto L17;
        putOaidM(this.mOaid);
        return this.mOaid;
    }

    public int getOrientationInt() {
        return this.tpDataCenter.getOrientationInt(this.context);
    }

    public String getRam() {
        return this.mRam;
    }

    public float getScreenSizeOfPPI() {
        HashMap<String, Boolean> r0 = this.privacyDeviceParam;
        if (r0 != null) goto L5;
    L10:
        DisplayMetrics r1 = this.context.getResources().getDisplayMetrics();
        return (float) Math.sqrt(Math.pow(getWidthPixels() / r1.xdpi, 2.0d) + Math.pow(getHeightPixels() / r1.ydpi, 2.0d));
    L5:
        if (r0.containsKey("screen_density") == false) goto L7;
        return 0.0f;
    L7:
        if (this.privacyDeviceParam.containsKey("screen") == false) goto L10;
        return 0.0f;
    }

    public String getSdkVersion() {
        return this.mSdkVersion;
    }

    public SegmentIds getSegmentIds(String r2) {
        return this.segmentIdsMap.get(r2);
    }

    public String getTimeZone() {
        HashMap<String, Boolean> r0 = this.privacyDeviceParam;
        if (r0 == null) goto L9;
        if (r0.containsKey("timezone") == false) goto L9;
        return "";
    L9:
        return Calendar.getInstance().getTimeZone().getID();
    }

    public String getTpAdId() {
        if (TestDeviceUtil.getInstance().isNeedTPAdId() == true) goto L5;
        return "";
    L5:
        String r0 = getGaidMBySP();
        if (TextUtils.isEmpty(r0) == true) goto L8;
        return r0;
    L8:
        return "";
    }

    public String getTpGuid() {
        return this.tpGuid;
    }

    public String getUuId() {
        return this.uuId;
    }

    public int getWidthPixels() {
        return this.mWidthPixels;
    }

    public boolean isChinaPluginFile() {
        return this.chinaPluginFile;
    }

    public boolean isDebugMode() {
        return this.debugModeFile;
    }

    public boolean isOaidLimited() {
        return this.mOaidLimited;
    }

    public boolean isTestMode() {
        return this.testModeFile;
    }

    public void putEmptyGaid() {
        this.mAdvertisingId = "";
        putGaidM("");
        SPCacheUtil.putString(GlobalTradPlus.getInstance().getContext(), Const.SPU_NAME, "gaid", "");
    }

    public void putGaid(String r4) {
        SPCacheUtil.putString(GlobalTradPlus.getInstance().getContext(), Const.SPU_NAME, "gaid", r4);
    }

    public void putGaidM(String r4) {
        SPCacheUtil.putString(GlobalTradPlus.getInstance().getContext(), Const.SPU_NAME, "gaidM", r4);
    }

    public void putIds(String r3) {
        this.cpIdsMap.put(r3, new CPIds());
    }

    public void putOaidM(String r4) {
        SPCacheUtil.putString(GlobalTradPlus.getInstance().getContext(), Const.SPU_NAME, "oaidM", r4);
    }

    public void putSegmentIds(String r3, String r4, String r5) {
        this.segmentIdsMap.put(r3, new SegmentIds(r4, r5));
    }

    public void setAdvertisingId(String r1) {
        this.mAdvertisingId = r1;
    }

    public void setDebugMode(boolean r1) {
        this.debugModeFile = r1;
    }

    public void setDiscardconf(int r1) {
        this.discardconf = r1;
    }

    public void setIp(String r1) {
        this.ip = r1;
    }

    public void setIso(String r1) {
        this.iso = r1;
    }

    public void setRam(String r1) {
        this.mRam = r1;
    }

    public void setTpGuid(String r1) {
        this.tpGuid = r1;
    }

    public void setUuId(String r1) {
        this.uuId = r1;
    }
}
