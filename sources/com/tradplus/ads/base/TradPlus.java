package com.tradplus.ads.base;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.tradplus.ads.BuildConfig;
import com.tradplus.ads.base.common.SPCacheUtil;
import com.tradplus.ads.base.common.TPDataManager;
import com.tradplus.ads.base.common.TPError;
import com.tradplus.ads.base.common.TPTaskManager;
import com.tradplus.ads.base.common.TPURLManager;
import com.tradplus.ads.base.common.TPUseTimeManager;
import com.tradplus.ads.base.db.StoreManager;
import com.tradplus.ads.base.event.TPPushCenter;
import com.tradplus.ads.base.network.TPOpenResponse;
import com.tradplus.ads.base.network.TPRequestManager;
import com.tradplus.ads.base.network.TPSettingManager;
import com.tradplus.ads.base.util.ACache;
import com.tradplus.ads.base.util.TradPlusDataConstants;
import com.tradplus.ads.common.util.CustomLogUtils;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.facebook.FacebookBanner;
import com.tradplus.ads.pushcenter.reqeust.OpenRequest;
import com.tradplus.ads.pushcenter.utils.RequestUtils;
import com.tradplus.ads.pushcenter.utils.SendMessageUtil;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes4.dex */
public class TradPlus {
    private static String appId;
    private static String config_server;
    private static boolean isCallInit;
    public static boolean isInit;
    private static String log_server;
    private static boolean mIsOpenInit;
    private static TradPlus mTradPlus;
    private final String CHINA_HANDLER_CLASS;
    private final String FACEBOOK_BANNER_CLASS;
    private boolean devAllowTracking;
    private boolean isCheckChinaPlugin;
    private ITPChinaSDKHandler mChinaHandler;
    public IGDPRListener mGDPRListener;
    private Handler mHandler;
    public IPrivacyListener mICCPAListener;
    public OnTradPlusInitSuccessListener onTradPlusInitSuccessListener;
    private OpenRequest openRequest;
    private long startInitSdkTime;

    public interface IGDPRListener {
        void failed(String r1);

        void success(String r1);
    }

    public interface IPrivacyListener {
        void failed(String r1);

        void success(String r1);
    }

    public interface OnTradPlusInitSuccessListener {
        void onInitSuccess();
    }

    static {
    }

    public TradPlus() {
        this.CHINA_HANDLER_CLASS = "com.tradplus.china.api.TPChinaSDKHandler";
        this.FACEBOOK_BANNER_CLASS = "com.tradplus.ads.facebook.FacebookBanner";
        this.isCheckChinaPlugin = false;
        this.devAllowTracking = true;
        this.mHandler = new Handler(Looper.getMainLooper());
    }

    static /* synthetic */ void access$000(TradPlus r0, Context r1) {
        r0.canReadOaid(r1);
    }

    static /* synthetic */ void access$100(TradPlus r0, boolean r1) {
        r0.setEncryption(r1);
    }

    static /* synthetic */ void access$200(TradPlus r0, TPOpenResponse r1) {
        r0.setEidMessageByOpenResponse(r1);
    }

    static /* synthetic */ OpenRequest access$300(TradPlus r0) {
        return r0.openRequest;
    }

    static /* synthetic */ OpenRequest access$302(TradPlus r0, OpenRequest r1) {
        r0.openRequest = r1;
        return r1;
    }

    static /* synthetic */ void access$400(TradPlus r0, Context r1) {
        r0.openRequest(r1);
    }

    static /* synthetic */ String access$500() {
        return appId;
    }

    static /* synthetic */ void access$600(TradPlus r0, TPOpenResponse r1) {
        r0.processDiscardConf(r1);
    }

    static /* synthetic */ void access$700(TradPlus r0, Context r1, TPOpenResponse r2, boolean r3) {
        r0.openSuccess(r1, r2, r3);
    }

    static /* synthetic */ void access$800(TradPlus r0, Context r1, int r2, String r3) {
        r0.openFailed(r1, r2, r3);
    }

    private void canReadOaid(Context r6) {
        String r0 = TPSettingManager.getInstance().getOaid();
        if (TextUtils.isEmpty(r0) == true) goto L5;
        setDevOaid(r6, r0);
    L5:
        String r1 = StoreManager.getLocalKeyEntity("oaid");
        boolean r2 = "1".equals(r1);
        String r3 = TPDataManager.getInstance().getOaidValue();
        LogUtil.show("serverAllowGetOaid: " + r2 + ", localKeyEntity: " + r1 + ", oaidValue: " + r3);
        if (r2 == true) goto L10;
        if (getAuthUID(r6) == true) goto L10;
        return;
    L10:
        if (TextUtils.isEmpty(r3) == false) goto L16;
        if (r2 == false) goto L13;
        GlobalTradPlus.getInstance().setServiceAllowGetOaid(true);
    L13:
        TPDataManager.getInstance().getOaidInfo();
        return;
    }

    public static int checkConsent(char[] r2, int r3) {
    L8:
        return 0;
    L4:
        if (r3 < r2.length) goto L6;
        return 0;
    L6:
        return Integer.parseInt(String.valueOf(r2[r3]));
    }

    private static int checkGoogleUMP() {
        String r1 = getPurposeConsents();     // Catch: Throwable -> L19
        if (TextUtils.isEmpty(r1) == false) goto L6;
        return 1;
    L6:
        String r2 = getPurposeLegitConsents();     // Catch: Throwable -> L19
        if (TextUtils.isEmpty(r2) == false) goto L9;
        return 1;
    L9:
        char[] r3 = r1.toCharArray();     // Catch: Throwable -> L19
        if (String.valueOf(r3[0]).equals("0") == false) goto L12;
        return 1;
    L12:
        char[] r4 = r2.toCharArray();     // Catch: Throwable -> L19
        if ((checkConsent(r3, 8) + checkConsent(r4, 8)) < 1) goto L18;
        if ((checkConsent(r3, 9) + checkConsent(r4, 9)) < 1) goto L18;
        Log.i("TCF2.0", "true");     // Catch: Throwable -> L19
        return 0;
    L18:
        return 1;
    }

    public static String getAddtlConsent() {
        Context r0 = GlobalTradPlus.getInstance().getContext();
        if (r0 != null) goto L5;
        return "";
    L5:
        return SPCacheUtil.getString(r0, getDefaultSPName(r0), "IABTCF_AddtlConsent", "");
    }

    public static String getAllowOaidValue(Context r3) {
        return SPCacheUtil.getString(r3, Const.SPU_NAME, "oaidM", "");
    }

    public static String getAppId() {
        return appId;
    }

    public static String getConfig_server() {
        return config_server;
    }

    public static String getDId() {
        return TPDataManager.getInstance().getUuId();
    }

    public static String getDefaultSPName(Context r1) {
        return r1.getPackageName() + "_preferences";
    }

    public static String getDevOaid(Context r3) {
        return SPCacheUtil.getString(r3, Const.SPU_NAME, "oaid", "");
    }

    @Deprecated
    public static boolean getGDPRChild(Context r3) {
        return SPCacheUtil.getBoolean(r3, Const.SPU_NAME, "gdpr_child", false);
    }

    @Deprecated
    public static int getGDPRDataCollection(Context r3) {
        if (TextUtils.isEmpty(getTCString()) == true) goto L6;
        int r4 = checkGoogleUMP();
    L10:
        Log.i("gdpr", "getGDPRDataCollection: " + r4);
        return r4;
    L6:
        if (isEUTraffic(r3) == false) goto L8;
        String r0 = Const.SPU_NAME;
        int r2 = 2;
    L9:
        r4 = SPCacheUtil.getInt(r3, r0, "UPLOAD_DATA_LEVEL", r2);
        goto L10
    L8:
        r0 = Const.SPU_NAME;
        r2 = 0;
        goto L9
    }

    public static int getGDPRDataCollectionforServer(Context r3) {
        if (isEUTraffic(r3) == false) goto L5;
        String r0 = Const.SPU_NAME;
        int r2 = 2;
    L6:
        int r4 = SPCacheUtil.getInt(r3, r0, "UPLOAD_DATA_LEVEL", r2);
        Log.i("gdpr", "server getGDPRDataCollection: " + r4);
        return r4;
    L5:
        r0 = Const.SPU_NAME;
        r2 = 0;
        goto L6
    }

    public static int getGdprApplies() {
        Context r0 = GlobalTradPlus.getInstance().getContext();
        if (r0 != null) goto L5;
        return 0;
    L5:
        return SPCacheUtil.getInt(r0, getDefaultSPName(r0), "IABTCF_gdprApplies", 0);
    }

    @Deprecated
    public static boolean getIsInit() {
        return isInit;
    }

    public static boolean getIsOpenInit() {
        return mIsOpenInit;
    }

    public static int getLGPDConsent(Context r3) {
        return SPCacheUtil.getInt(r3, Const.SPU_NAME, "br", -1);
    }

    public static String getLog_server() {
        return log_server;
    }

    public static boolean getOpenPersonalizedAd(Context r3) {
        return SPCacheUtil.getBoolean(r3, Const.SPU_NAME, "open_personalized", true);
    }

    public static boolean getPrivacyUserAgree(Context r3) {
        return SPCacheUtil.getBoolean(r3, Const.SPU_NAME, "privacy_useragree", true);
    }

    public static String getPurposeConsents() {
        Context r0 = GlobalTradPlus.getInstance().getContext();
        if (r0 != null) goto L5;
        return "";
    L5:
        return SPCacheUtil.getString(r0, getDefaultSPName(r0), "IABTCF_PurposeConsents", "");
    }

    public static String getPurposeLegitConsents() {
        Context r0 = GlobalTradPlus.getInstance().getContext();
        if (r0 != null) goto L5;
        return "";
    L5:
        return SPCacheUtil.getString(r0, getDefaultSPName(r0), "IABTCF_PurposeLegitimateInterests", "");
    }

    public static String getTCString() {
        Context r0 = GlobalTradPlus.getInstance().getContext();
        if (r0 != null) goto L5;
        return "";
    L5:
        return SPCacheUtil.getString(r0, getDefaultSPName(r0), "IABTCF_TCString", "");
    }

    public static String getTradPlusName() {
        return "TradPlusSDK";
    }

    public static String getTradPlusVersion() {
        return BuildConfig.VERSION_NAME;
    }

    public static String getVendorConsents() {
        Context r0 = GlobalTradPlus.getInstance().getContext();
        if (r0 != null) goto L5;
        return "";
    L5:
        return SPCacheUtil.getString(r0, getDefaultSPName(r0), "IABTCF_VendorConsents", "");
    }

    private boolean hasFacebook() {
        Log.i("facebookCheck", "hasFacebook: " + FacebookBanner.class);
        if (FacebookBanner.class == 0) goto L9;
        return true;
    L9:
        return false;
    }

    private boolean hasFacebook_ChinaPlugin(Context r2) {
        Log.i("facebookCheck", "hasFacebook: ");
        if (TPDataManager.getInstance().isChinaPluginFile() == false) goto L5;
        return false;
    L5:
        if (getChinaHandler() != null) goto L7;
        return false;
    L7:
        if (hasFacebook() == false) goto L13;
        return true;
    L13:
        return false;
    }

    public static TradPlus invoker() {
        if (mTradPlus != null) goto L6;
        mTradPlus = new TradPlus();
    L6:
        return mTradPlus;
    }

    @Deprecated
    public static int isCCPADoNotSell(Context r3) {
        return SPCacheUtil.getInt(r3, Const.SPU_NAME, "CCPA", -1);
    }

    @Deprecated
    public static int isCOPPAAgeRestrictedUser(Context r3) {
        return SPCacheUtil.getInt(r3, Const.SPU_NAME, "isCOPPAAgeRestrictedUser", -1);
    }

    @Deprecated
    public static boolean isCalifornia(Context r3) {
        return SPCacheUtil.getBoolean(r3, Const.SPU_NAME, "ca", false);
    }

    public static boolean isCallInit() {
        return isCallInit;
    }

    @Deprecated
    public static boolean isEUTraffic(Context r3) {
        if (getGdprApplies() != 1) goto L6;
        return true;
    L6:
        return SPCacheUtil.getBoolean(r3, Const.SPU_NAME, "ue", false);
    }

    @Deprecated
    public static boolean isFirstShowGDPR(Context r3) {
        return SPCacheUtil.getBoolean(r3, Const.SPU_NAME, "isFirst_show_gdpr", false);
    }

    private void openFailed(Context r4, int r5, String r6) {
        this.openRequest.setRt(RequestUtils.getInstance().countRuntime(this.openRequest.getCreateTime()) + "");
        this.openRequest.setCf("1");
        this.openRequest.setEc(TPError.parseErrorCode(r5));
        TPPushCenter.getInstance().saveEvent(this.openRequest);
    }

    private void openRequest(final Context r4) {
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SDK_INIT_START, BuildConfig.VERSION_NAME);
        TPRequestManager.getInstance().requestOpen(r4, new AnonymousClass2(this, r4));
    }

    private void openSuccess(Context r6, TPOpenResponse r7, boolean r8) {
        this.openRequest.setRt(RequestUtils.getInstance().countRuntime(this.openRequest.getCreateTime()) + "");
        this.openRequest.setEc("1");
        if (r8 == false) goto L5;
        this.openRequest.setCf("2");
    L7:
        if (r7.getCode() != null) goto L9;
    L12:
        TPPushCenter.getInstance().saveEvent(this.openRequest);
        log_server = r7.getLogserver();
        if (TPDataManager.getInstance().isTestMode() == true) goto L15;
        config_server = r7.getConfserver();
    L15:
        setEUTraffic(r6, r7.isUe());
        setCalifornia(r6, r7.isCa());
        boolean r9 = true;
        setIsInit(true);
        CustomLogUtils r0 = CustomLogUtils.getInstance();
        CustomLogUtils.TradPlusLog r1 = CustomLogUtils.TradPlusLog.NETWORK_STATE;
        if (r7.getCn() != 1) goto L18;
        boolean r3 = true;
    L19:
        r0.log(r1, r3);
        GlobalTradPlus r2 = GlobalTradPlus.getInstance();
        if (r7.getGet_oaid() == 1) goto L23;
        r9 = false;
    L23:
        r2.setServiceAllowGetOaid(r9);
        StoreManager.saveKeyEntity("oaid", r7.getGet_oaid() + "");
        TPDataManager.getInstance().getGaidInfo();
        TPDataManager.getInstance().getOaidInfo();
        SendMessageUtil.getInstance().sendPrivacyResult(r6.getApplicationContext());
        return;
    L18:
        r3 = false;
        goto L19
    L9:
        if (r7.getCode().equals("0") == true) goto L11;
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.APPID_MATCH_PACKAGE);
    L11:
        this.openRequest.setSc(r7.getCode());
        goto L12
    L5:
        this.openRequest.setCf("1");
        goto L7
    }

    private void processDiscardConf(TPOpenResponse r4) {
        if (r4.getDiscardconf() != 1) goto L5;
        ACache.get(GlobalTradPlus.getInstance().getContext(), TradPlusDataConstants.CACHETRADPLUSCONFIGTYPE).clear();
        StoreManager.clearConfigResponse();
        StoreManager.clearUvaConfig();
    L5:
        SPCacheUtil.putInt(GlobalTradPlus.getInstance().getContext(), Const.SPU_NAME, "discardconf", r4.getDiscardconf());
    }

    public static void setAppId(String r0) {
        appId = r0;
    }

    @Deprecated
    public static void setAuthUID(Context r3, boolean r4) {
        GlobalTradPlus.getInstance().refreshContext(r3);
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.AUTHUID, String.valueOf(r4));
        SPCacheUtil.putBoolean(r3, Const.SPU_NAME, "auth_uid", r4);
    }

    @Deprecated
    public static void setCCPADoNotSell(Context r3, boolean r4) {
        Log.i("ccpa", "setCCPA: " + r4);
        GlobalTradPlus.getInstance().refreshContext(r3);
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.CCPA, String.valueOf(r4));
        SPCacheUtil.putInt(r3, Const.SPU_NAME, "CCPA", r4 ? 1 : 0);
    }

    @Deprecated
    public static void setCOPPAIsAgeRestrictedUser(Context r3, boolean r4) {
        Log.i("child", "setIsChild: " + r4);
        GlobalTradPlus.getInstance().refreshContext(r3);
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.COPPA, String.valueOf(r4));
        SPCacheUtil.putInt(r3, Const.SPU_NAME, "isCOPPAAgeRestrictedUser", r4 ? 1 : 0);
        TPDataManager r5 = TPDataManager.getInstance();
        if (r4 == false) goto L5;
        r5.putEmptyGaid();
        return;
    L5:
        r5.getGaidInfo();
    }

    @Deprecated
    public static void setCalifornia(Context r3, boolean r4) {
        Log.i("california", "setCalifornia: " + r4);
        GlobalTradPlus.getInstance().refreshContext(r3);
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.ISCA, String.valueOf(r4));
        if (r3 != null) goto L5;
        return;
    L5:
        SPCacheUtil.putBoolean(r3, Const.SPU_NAME, "ca", r4);
    }

    public static void setDevOaid(Context r2, String r3) {
        SPCacheUtil.putString(r2, Const.SPU_NAME, "oaid", r3);
    }

    @Deprecated
    public static void setEUTraffic(Context r3, boolean r4) {
        Log.i("gdpr", "setEUTraffic: " + r4 + ":context:" + r3);
        GlobalTradPlus.getInstance().refreshContext(r3);
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.ISEU, String.valueOf(r4));
        if (r3 != null) goto L5;
        return;
    L5:
        SPCacheUtil.putBoolean(r3, Const.SPU_NAME, "ue", r4);
    }

    private void setEidMessageByOpenResponse(TPOpenResponse r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        TPOpenResponse.EventruleBean r0 = r4.getEventrule();
        if (r0 == null) goto L12;
        TPPushCenter.getInstance().setUnusedEids(r0.getUnused_eids());
        TPPushCenter.getInstance().setSimplify(r0.getAll());
        TPUseTimeManager.getInstance().setRefreshTime(r0.getEid20_time_period() * 1000);
        TPUseTimeManager r1 = TPUseTimeManager.getInstance();
        boolean r2 = true;
        if (r0.getEid20() == 1) goto L10;
        r2 = false;
    L10:
        r1.setTrackUseTimeAllow(r2);
        TPPushCenter.getInstance().setMaxMessageLength(r4.getMaxpushlength());
        TPPushCenter.getInstance().setTime(r4.getPushtime());
        return;
    }

    private void setEncryption(boolean r1) {
        TPRequestManager.setServeHttpEncrypt(r1);
    }

    @Deprecated
    public static void setGDPRChild(Context r3, boolean r4) {
        GlobalTradPlus.getInstance().refreshContext(r3);
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.GDPR, String.valueOf(r4));
        SPCacheUtil.putBoolean(r3, Const.SPU_NAME, "gdpr_child", r4);
    }

    @Deprecated
    public static void setGDPRDataCollection(Context r3, int r4) {
        GlobalTradPlus.getInstance().refreshContext(r3);
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.GDPR, String.valueOf(r4));
        if (r3 != null) goto L7;
        Log.e(Const.RESOURCE_HEAD, "setGDPRDataCollection: context should not be null");
        return;
    L7:
        if (r4 == 0) goto L11;
        if (r4 == 1) goto L11;
        Log.e(Const.RESOURCE_HEAD, "GDPR level setting error!!! Level must be PERSONALIZED or NONPERSONALIZED.");
    L13:
        if (isEUTraffic(r3) == false) goto L23;
        if (TextUtils.isEmpty(getTCString()) == false) goto L23;
        TPDataManager.getInstance().putEmptyGaid();
        if (r4 == 1) goto L23;
        if (r4 == 2) goto L23;
        TPDataManager.getInstance().getGaidInfo();
        TPDataManager.getInstance().getGaidM();
    L23:
        if (isInit == false) goto L26;
        SendMessageUtil.getInstance().sendPrivacyResult(r3.getApplicationContext());
        return;
    L26:
        return;
    L11:
        SPCacheUtil.putInt(r3, Const.SPU_NAME, "UPLOAD_DATA_LEVEL", r4);
        goto L13
    }

    @Deprecated
    public static void setIsCNLanguageLog(boolean r1) {
        CustomLogUtils.getInstance().setLogCNLanguage(r1);
    }

    @Deprecated
    public static void setIsFirstShowGDPR(Context r2, boolean r3) {
        SPCacheUtil.putBoolean(r2, Const.SPU_NAME, "isFirst_show_gdpr", r3);
    }

    private static void setIsInit(boolean r0) {
        isInit = r0;
    }

    public static void setIsOpenInit(boolean r0) {
        mIsOpenInit = r0;
    }

    public static void setLGPDConsent(Context r3, int r4) {
        Log.i("LGPD", "setLGPDConsent: " + r4);
        GlobalTradPlus.getInstance().refreshContext(r3);
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.ISBR, String.valueOf(r4));
        if (r3 != null) goto L5;
        return;
    L5:
        SPCacheUtil.putInt(r3, Const.SPU_NAME, "br", r4);
    }

    public static void setOpenPersonalizedAd(Context r2, boolean r3) {
        SPCacheUtil.putBoolean(r2, Const.SPU_NAME, "open_personalized", r3);
    }

    public static void setPrivacyUserAgree(Context r2, boolean r3) {
        SPCacheUtil.putBoolean(r2, Const.SPU_NAME, "privacy_useragree", r3);
    }

    @Deprecated
    public static void showUploadDataNotifyDialog(Context r1, ATGDPRAuthCallback r2, String r3) {
        if (TPURLManager.getInstance().isCnServer() == false) goto L5;
        return;
    L5:
        TradplusGDPRAuthActivity.mCallback = r2;
        Intent r4 = new Intent(r1, TradplusGDPRAuthActivity.class);
        r4.putExtra("gdpr_url", r3);
        r4.setFlags(268435456);
        r1.startActivity(r4);
    }

    public void checkSDKInit() {
        if (isCallInit() == false) goto L5;
        return;
    L5:
        initSDK(GlobalTradPlus.getInstance().getContext(), "");
    }

    public void checkTestMode(boolean r5) {
        final String r0 = TPDataManager.getInstance().getGaidMBySP();
        if (r5 == true) goto L5;
    L7:
        long r1 = 0;
    L8:
        TPTaskManager.getInstance().getThreadHandler().postDelayed(new AnonymousClass3(this, r0), r1);
        return;
    L5:
        if (TextUtils.isEmpty(r0) == false) goto L7;
        r1 = 1000;
        goto L8
    }

    @Deprecated
    public boolean getAuthUID(Context r4) {
        return SPCacheUtil.getBoolean(r4, Const.SPU_NAME, "auth_uid", false);
    }

    public synchronized ITPChinaSDKHandler getChinaHandler() {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.isCheckChinaPlugin == false) goto L17;
        ITPChinaSDKHandler r0 = this.mChinaHandler;     // Catch: Throwable -> L13
        monitor-exit(this);
        return r0;
    L17:
        Constructor r1 = Class.forName("com.tradplus.china.api.TPChinaSDKHandler").asSubclass(ITPChinaSDKHandler.class).getDeclaredConstructor(null);     // Catch: Exception -> L16 Throwable -> L13
        r1.setAccessible(true);     // Catch: Exception -> L16 Throwable -> L13
        this.mChinaHandler = (ITPChinaSDKHandler) r1.newInstance(new Object[0]);     // Catch: Exception -> L16 Throwable -> L13
    L10:
        this.isCheckChinaPlugin = true;     // Catch: Throwable -> L13
        ITPChinaSDKHandler r2 = this.mChinaHandler;     // Catch: Throwable -> L13
        monitor-exit(this);
        return r2;
    }

    public OnTradPlusInitSuccessListener getOnTradPlusInitSuccessListener() {
        return this.onTradPlusInitSuccessListener;
    }

    public long getStartInitSdkTime() {
        return this.startInitSdkTime;
    }

    @Deprecated
    public void initSDK(Context r3, String r4) {
        if (hasFacebook_ChinaPlugin(r3) == true) goto L7;
        initSDK(r3, "", r4, null);
        return;
    L7:
        throw new IllegalArgumentException("facebook,admob and china plugin can not be together ");
    }

    @Deprecated
    public void initSDK(Context r2, String r3, OnTradPlusInitSuccessListener r4) {
        if (hasFacebook_ChinaPlugin(r2) == true) goto L7;
        initSDK(r2, "", r3, r4);
        return;
    L7:
        throw new IllegalArgumentException("facebook,admob and china plugin can not be together ");
    }

    @Deprecated
    public void initSDK(final Context r3, String r4, String r5, OnTradPlusInitSuccessListener r6) {
        GlobalTradPlus.getInstance().refreshContext(r3);
        isCallInit = true;
        this.startInitSdkTime = System.currentTimeMillis();
        if (r6 == null) goto L6;
        this.onTradPlusInitSuccessListener = r6;
    L6:
        if (TextUtils.isEmpty(r5) == true) goto L8;
        appId = r5.trim();
    L9:
        TPTaskManager.getInstance().runDyCorePool(new AnonymousClass1(this, r3));
        return;
    L8:
        Log.i("TradPlusLog", "****************");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.APPID_EMPTY);
        Log.i("TradPlusLog", "****************");
        goto L9
    }

    public boolean isAllowTracking() {
        if (isEUTraffic(GlobalTradPlus.getInstance().getContext()) == false) goto L7;
        if (getGDPRDataCollection(GlobalTradPlus.getInstance().getContext()) == 0) goto L7;
        return false;
    L7:
        if (TPDataManager.getInstance() != null) goto L9;
        return false;
    L9:
        if (TPDataManager.getInstance().getAdvertisingLimited() == 0) goto L11;
        return false;
    L11:
        if (isDevAllowTracking() == true) goto L13;
        return false;
    L13:
        if (getGDPRChild(GlobalTradPlus.getInstance().getContext()) == false) goto L15;
        return false;
    L15:
        if (isCOPPAAgeRestrictedUser(GlobalTradPlus.getInstance().getContext()) == 1) goto L23;
        return true;
    L23:
        return false;
    }

    public boolean isBiddingLmt() {
        if (TPDataManager.getInstance() != null) goto L5;
        return false;
    L5:
        if (TPDataManager.getInstance().getAdvertisingLimited() == 0) goto L7;
        return false;
    L7:
        if (isDevAllowTracking() == true) goto L9;
        return false;
    L9:
        if (getGDPRChild(GlobalTradPlus.getInstance().getContext()) == false) goto L11;
        return false;
    L11:
        if (isCOPPAAgeRestrictedUser(GlobalTradPlus.getInstance().getContext()) == 1) goto L18;
        return true;
    L18:
        return false;
    }

    public boolean isDevAllowTracking() {
        return this.devAllowTracking;
    }

    public boolean isLmt() {
        if (TPDataManager.getInstance().getAdvertisingLimited() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public void runOnMainThread(Runnable r3) {
        if (Looper.getMainLooper() != Looper.myLooper()) goto L5;
        r3.run();
        return;
    L5:
        this.mHandler.post(r3);
    }

    public void setDevAllowTracking(boolean r3) {
        TPDataManager.getInstance().putEmptyGaid();
        Context r0 = GlobalTradPlus.getInstance().getContext();
        if (r0 != null) goto L5;
        r0 = GlobalTradPlus.getInstance().getContext();
    L5:
        if (r0 != null) goto L8;
        this.devAllowTracking = r3;
        return;
    L8:
        if (r3 == false) goto L10;
        TPDataManager.getInstance().getGaidInfo();
        TPDataManager.getInstance().getGaidM();
    L10:
        this.devAllowTracking = r3;
        if (isInit == false) goto L14;
        SendMessageUtil.getInstance().sendPrivacyResult(r0.getApplicationContext());
        return;
    }

    public void setOnTradPlusInitSuccessListener(OnTradPlusInitSuccessListener r1) {
        this.onTradPlusInitSuccessListener = r1;
    }

    public void setPrivacyListener(IPrivacyListener r1) {
        this.mICCPAListener = r1;
    }

    @Deprecated
    public void setmGDPRListener(IGDPRListener r1) {
        this.mGDPRListener = r1;
    }
}
