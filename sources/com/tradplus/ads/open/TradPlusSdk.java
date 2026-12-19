package com.tradplus.ads.open;

import android.content.Context;
import android.util.Log;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.common.TPDiskManager;
import com.tradplus.ads.base.common.TPPrivacyManager;
import com.tradplus.ads.base.common.TPURLManager;
import com.tradplus.ads.base.event.TPPushCenter;
import com.tradplus.ads.base.network.TPSettingManager;
import com.tradplus.ads.core.AdCacheManager;
import com.tradplus.ads.core.GlobalImpressionManager;
import com.tradplus.ads.mgr.TradPlusMgr;
import com.tradplus.ads.mgr.autoload.AutoLoadManager;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TradPlusSdk {

    public interface TPGDPRAuthListener {
        void onAuthResult(int r1);
    }

    public interface TPGDPRListener {
        void failed(String r1);

        void success(String r1);
    }

    public interface TPPrivacyListener {
        void failed(String r1);

        void success(String r1);
    }

    public interface TradPlusInitListener {
        void onInitSuccess();
    }

    private TradPlusSdk() {
    }

    public static void checkAutoExpiration() {
        AutoLoadManager.getInstance().timeToLoadAd();
    }

    public static void checkCurrentArea(Context r1, TPPrivacyManager.OnPrivacyRegionListener r2) {
        TPPrivacyManager.getInstance().checkCurrentArea(r1, r2);
    }

    public static void clearCache(String r2) {
        int r0 = AdCacheManager.getInstance().getReadyAdNum(r2);     // Catch: Throwable -> L4
        AdCacheManager.getInstance().removeEndCache(r2, r0);     // Catch: Throwable -> L4
        return;
    }

    public static boolean getAuthUID(Context r0) {
        return TradPlusMgr.getAuthUID(r0);
    }

    public static String getDevOaid(Context r0) {
        return TradPlusMgr.getDevOaid(r0);
    }

    public static boolean getGDPRChild(Context r0) {
        return TradPlusMgr.getGDPRChild(r0);
    }

    public static int getGDPRDataCollection(Context r0) {
        return TradPlusMgr.getGDPRDataCollection(r0);
    }

    public static boolean getIsInit() {
        return TradPlusMgr.getIsInit();
    }

    public static int getLGPDConsent(Context r0) {
        return TradPlusMgr.getLGPDConsent(r0);
    }

    public static String getSdkVersion() {
        return GlobalTradPlus.getInstance().getSdkVersion();
    }

    public static void initSdk(Context r0, String r1) {
        TradPlusMgr.initSdk(r0, r1.trim());
    }

    public static boolean isAllowMessagePush() {
        return TPPushCenter.getInstance().isEnable();
    }

    public static int isCCPADoNotSell(Context r0) {
        return TradPlusMgr.isCCPADoNotSell(r0);
    }

    public static int isCOPPAAgeRestrictedUser(Context r0) {
        return TradPlusMgr.isCOPPAAgeRestrictedUser(r0);
    }

    public static boolean isCalifornia(Context r0) {
        return TradPlusMgr.isCalifornia(r0);
    }

    public static boolean isDevAllowTracking() {
        return TradPlusMgr.isDevAllowTracking();
    }

    public static boolean isEUTraffic(Context r0) {
        return TradPlusMgr.isEUTraffic(r0);
    }

    public static boolean isFirstShowGDPR(Context r0) {
        return TradPlusMgr.isFirstShowGDPR(r0);
    }

    public static boolean isOpenPersonalizedAd() {
        return GlobalTradPlus.getInstance().isOpenPersonalizedAd();
    }

    public static boolean isPrivacyUserAgree() {
        return GlobalTradPlus.getInstance().isPrivacyUserAgree();
    }

    public static void setAllowMessagePush(boolean r1) {
        TPPushCenter.getInstance().setEnable(r1);
    }

    public static void setAuthUID(Context r0, boolean r1) {
        TradPlusMgr.setAuthUID(r0, r1);
    }

    public static void setAutoExpiration(boolean r0) {
        if (r0 == false) goto L4;
        AutoLoadManager.getInstance().startAutoLoadRunnable();
        return;
    L4:
        AutoLoadManager.getInstance().removeAutoLoadRunnable();
    }

    public static void setCCPADoNotSell(Context r0, boolean r1) {
        TradPlusMgr.setCCPADoNotSell(r0, r1);
    }

    public static void setCOPPAIsAgeRestrictedUser(Context r0, boolean r1) {
        TradPlusMgr.setCOPPAIsAgeRestrictedUser(r0, r1);
    }

    public static void setCalifornia(Context r0, boolean r1) {
        TradPlusMgr.setCalifornia(r0, r1);
    }

    public static void setCnServer(boolean r1) {
        TPURLManager.getInstance().setCnServer(r1);
    }

    public static void setDebugMode(boolean r0) {
        TradPlusMgr.setDebugMode(r0);
    }

    public static void setDevAllowTracking(boolean r0) {
        TradPlusMgr.setDevAllowTracking(r0);
    }

    public static void setDevOAID(Context r0, String r1) {
        TradPlusMgr.setDevOaid(r0, r1);
    }

    public static void setEUTraffic(Context r0, boolean r1) {
        TradPlusMgr.setEUTraffic(r0, r1);
    }

    public static void setGDPRChild(Context r0, boolean r1) {
        TradPlusMgr.setGDPRChild(r0, r1);
    }

    public static void setGDPRDataCollection(Context r0, int r1) {
        TradPlusMgr.setGDPRDataCollection(r0, r1);
    }

    public static void setGDPRListener(TPGDPRListener r0) {
        TradPlusMgr.setGDPRListener(r0);
    }

    public static void setGlobalImpressionListener(GlobalImpressionManager.GlobalImpressionListener r1) {
        GlobalImpressionManager.getInstance().setGlobalImpressionListener(r1);
    }

    public static void setIsCNLanguageLog(boolean r0) {
        TradPlusMgr.setIsCNLanguageLog(r0);
    }

    public static void setIsFirstShowGDPR(Context r0, boolean r1) {
        TradPlusMgr.setIsFirstShowGDPR(r0, r1);
    }

    public static void setLGPDConsent(Context r0, int r1) {
        TradPlusMgr.setLGPDConsent(r0, r1);
    }

    public static void setMaxDatabaseSize(long r1) {
        TPDiskManager.getInstance().setMaxDatabaseSize(r1);
    }

    public static void setOpenDelayLoadAds(boolean r1) {
        AutoLoadManager.getInstance().setOpenDelayLoadAds(r1);
    }

    public static void setOpenPersonalizedAd(boolean r1) {
        GlobalTradPlus.getInstance().setOpenPersonalizedAd(r1);
    }

    public static void setPrivacyListener(TPPrivacyListener r0) {
        TradPlusMgr.setPrivacyListener(r0);
    }

    public static void setPrivacyUserAgree(boolean r2) {
        Log.i("UserAgree", "privacyUserAgree: " + r2);
        GlobalTradPlus.getInstance().setPrivacyUserAgree(r2);
    }

    public static void setSettingDataParam(Map<String, Object> r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        TPSettingManager.getInstance().setSettingDataParam(r1);
    }

    public static void setTradPlusInitListener(TradPlusInitListener r0) {
        TradPlusMgr.setTradPlusInitListener(r0);
    }

    public static void showUploadDataNotifyDialog(Context r0, TPGDPRAuthListener r1, String r2) {
        TradPlusMgr.showUploadDataNotifyDialog(r0, r1, r2);
    }
}
