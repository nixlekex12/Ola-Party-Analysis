package com.appsflyer;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.internal.AFa1dSDK;
import com.appsflyer.internal.platform_extension.PluginInfo;
import java.net.URI;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class AppsFlyerLib {
    public AppsFlyerLib() {
    }

    public static AppsFlyerLib getInstance() {
        return AFa1dSDK.AFInAppEventType();
    }

    public abstract void addPushNotificationDeepLinkPath(String... r1);

    public abstract void anonymizeUser(boolean r1);

    public abstract void appendParametersToDeepLinkingURL(String r1, Map<String, String> r2);

    public abstract void enableFacebookDeferredApplinks(boolean r1);

    @Nullable
    public abstract String getAppsFlyerUID(@NonNull Context r1);

    public abstract String getAttributionId(Context r1);

    public abstract String getHostName();

    public abstract String getHostPrefix();

    public abstract String getOutOfStore(Context r1);

    public abstract String getSdkVersion();

    public abstract AppsFlyerLib init(@NonNull String r1, AppsFlyerConversionListener r2, @NonNull Context r3);

    public abstract boolean isPreInstalledApp(Context r1);

    public abstract boolean isStopped();

    public abstract void logEvent(Context r1, String r2, Map<String, Object> r3);

    public abstract void logEvent(@NonNull Context r1, String r2, Map<String, Object> r3, AppsFlyerRequestListener r4);

    public abstract void logLocation(Context r1, double r2, double r4);

    public abstract void logSession(Context r1);

    public abstract void onPause(Context r1);

    @Deprecated
    public abstract void performOnAppAttribution(@NonNull Context r1, @NonNull URI r2);

    public abstract void performOnDeepLinking(@NonNull Intent r1, @NonNull Context r2);

    public abstract void registerConversionListener(Context r1, AppsFlyerConversionListener r2);

    public abstract void registerValidatorListener(Context r1, AppsFlyerInAppPurchaseValidatorListener r2);

    public abstract void sendAdRevenue(Context r1, Map<String, Object> r2);

    public abstract void sendInAppPurchaseData(Context r1, Map<String, Object> r2, PurchaseHandler.PurchaseValidationCallback r3);

    public abstract void sendPurchaseData(Context r1, Map<String, Object> r2, PurchaseHandler.PurchaseValidationCallback r3);

    public abstract void sendPushNotificationData(Activity r1);

    public abstract void setAdditionalData(Map<String, Object> r1);

    public abstract void setAndroidIdData(String r1);

    public abstract void setAppId(String r1);

    public abstract void setAppInviteOneLink(String r1);

    public abstract void setCollectAndroidID(boolean r1);

    public abstract void setCollectIMEI(boolean r1);

    @Deprecated
    public abstract void setCollectOaid(boolean r1);

    public abstract void setCurrencyCode(String r1);

    public abstract void setCustomerIdAndLogSession(String r1, @NonNull Context r2);

    public abstract void setCustomerUserId(String r1);

    public abstract void setDebugLog(boolean r1);

    public abstract void setDisableAdvertisingIdentifiers(boolean r1);

    public abstract void setDisableNetworkData(boolean r1);

    public abstract void setExtension(String r1);

    public abstract void setHost(@Nullable String r1, @NonNull String r2);

    public abstract void setImeiData(String r1);

    public abstract void setIsUpdate(boolean r1);

    public abstract void setLogLevel(AFLogger.LogLevel r1);

    public abstract void setMinTimeBetweenSessions(int r1);

    public abstract void setOaidData(String r1);

    public abstract void setOneLinkCustomDomain(String... r1);

    public abstract void setOutOfStore(String r1);

    public abstract void setPartnerData(@NonNull String r1, Map<String, Object> r2);

    public abstract void setPhoneNumber(String r1);

    public abstract void setPluginInfo(@NonNull PluginInfo r1);

    public abstract void setPreinstallAttribution(String r1, String r2, String r3);

    public abstract void setResolveDeepLinkURLs(String... r1);

    @Deprecated
    public abstract void setSharingFilter(@NonNull String... r1);

    @Deprecated
    public abstract void setSharingFilterForAllPartners();

    public abstract void setSharingFilterForPartners(String... r1);

    public abstract void setUserEmails(AppsFlyerProperties.EmailsCryptType r1, String... r2);

    public abstract void setUserEmails(String... r1);

    public abstract void start(@NonNull Context r1);

    public abstract void start(@NonNull Context r1, String r2);

    public abstract void start(@NonNull Context r1, String r2, AppsFlyerRequestListener r3);

    public abstract void stop(boolean r1, Context r2);

    public abstract void subscribeForDeepLink(DeepLinkListener r1);

    public abstract void subscribeForDeepLink(DeepLinkListener r1, long r2);

    public abstract void unregisterConversionListener();

    public abstract void updateServerUninstallToken(Context r1, String r2);

    public abstract void validateAndLogInAppPurchase(Context r1, String r2, String r3, String r4, String r5, String r6, Map<String, String> r7);

    public abstract void waitForCustomerUserId(boolean r1);
}
