package com.appsflyer.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.oaid.OaidClient;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GoogleApiAvailability;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class AFa1fSDK {

    @Nullable
    static Boolean AFInAppEventParameterName;
    static String valueOf;
    public final String[] values;

    public AFa1fSDK() {
    }

    public AFa1fSDK(String... r9) {
        if (r9 != null) goto L5;
    L26:
        this.values = null;
        return;
    L5:
        if (r9.length == 0) goto L26;
        Pattern r1 = Pattern.compile("[\\w]{1,45}");
        ArrayList r2 = new ArrayList();
        int r3 = r9.length;
        int r5 = 0;
    L8:
        if (r5 >= r3) goto L17;
        String r6 = r9[r5];
        if (r6 != null) goto L12;
    L14:
        AFLogger.afWarnLog("Invalid partner name: ".concat(String.valueOf(r6)));
    L15:
        r5 = r5 + 1;
        goto L8
    L12:
        if (r1.matcher(r6).matches() == false) goto L14;
        r2.add(r6.toLowerCase(Locale.getDefault()));
        goto L15
    L17:
        if (r2.contains("all") == false) goto L21;
        this.values = new String[]{"all"};
        return;
    L21:
        if (r2.isEmpty() == true) goto L24;
        this.values = (String[]) r2.toArray(new String[0]);
        return;
    L24:
        this.values = null;
    }

    @Nullable
    public static AFc1uSDK.AFa1ySDK AFInAppEventType(Context r13, Map<String, Object> r14) {
        String r3 = null;
        Boolean r4 = null;
        if (valueOf() == true) goto L5;
        return null;
    L5:
        AFLogger.afInfoLog("Trying to fetch GAID..");
        StringBuilder r2 = new StringBuilder();
        int r5 = -1;
        r5 = GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(r13);     // Catch: Throwable -> L8
    L57:
        AdvertisingIdClient.Info r7 = AdvertisingIdClient.getAdvertisingIdInfo(r13);     // Catch: Throwable -> L27
        if (r7 == null) goto L25;
        String r8 = r7.getId();     // Catch: Throwable -> L27
        r4 = Boolean.valueOf(r7.isLimitAdTrackingEnabled());     // Catch: Throwable -> L22
        if (r8 != null) goto L60;
    L18:
        r2.append("emptyOrNull |");     // Catch: Throwable -> L20
    L19:
        boolean r9 = true;
    L45:
        if (r13.getClass().getName().equals("android.app.ReceiverRestrictedContext") == false) goto L48;
        r8 = AppsFlyerProperties.getInstance().getString("advertiserId");
        r4 = Boolean.valueOf(!Boolean.parseBoolean(AppsFlyerProperties.getInstance().getString("advertiserIdEnabled")));
        r2.append("context = android.app.ReceiverRestrictedContext |");
    L48:
        if (r2.length() <= 0) goto L50;
        StringBuilder r15 = new StringBuilder();
        r15.append(r5);
        r15.append(": ");
        r15.append(r2);
        r14.put("gaidError", r15.toString());
    L50:
        if (r8 == null) goto L54;
        if (r4 == null) goto L54;
        r14.put("advertiserId", r8);
        r14.put("advertiserIdEnabled", String.valueOf(!r4.booleanValue()));
        AppsFlyerProperties.getInstance().set("advertiserId", r8);
        AppsFlyerProperties.getInstance().set("advertiserIdEnabled", String.valueOf(!r4.booleanValue()));
        r14.put("isGaidWithGps", String.valueOf(r9));
    L54:
        return new AFc1uSDK.AFa1ySDK(r8, r4);
    L20:
        th = th;
        r9 = true;
    L24:
        Throwable r12 = th;
        Boolean r10 = r4;
        r3 = r8;
        Throwable r11 = r12;
    L29:
        StringBuilder r16 = new StringBuilder("Google Play Services is missing ");
        r16.append(r11.getMessage());
        AFLogger.afErrorLog(r16.toString(), r11);
        r2.append(r11.getClass().getSimpleName());
        r2.append(" |");
        AFLogger.afInfoLog("WARNING: Google Play Services is missing.");
        if (AppsFlyerProperties.getInstance().getBoolean("enableGpsFallback", true) == true) goto L58;
        r8 = r3;
        r4 = r10;
        goto L45
    L58:
        AFa1jSDK.AFa1ySDK r6 = AFa1jSDK.valueOf(r13);     // Catch: Throwable -> L37
        String r17 = r6.values;     // Catch: Throwable -> L37
        r4 = Boolean.valueOf(r6.AFInAppEventType());     // Catch: Throwable -> L37
        if (r17 != null) goto L34;
    L35:
        r2.append("emptyOrNull (bypass) |");     // Catch: Throwable -> L37
    L36:
        r8 = r17;
        goto L45
    L34:
        if (r17.length() != 0) goto L36;
    L37:
        th = move-exception;
        AFLogger.afErrorLog(th.getMessage(), th, true, false, false);
        r2.append(th.getClass().getSimpleName());
        r2.append(" |");
        r8 = AppsFlyerProperties.getInstance().getString("advertiserId");
        Boolean r18 = Boolean.valueOf(!Boolean.parseBoolean(AppsFlyerProperties.getInstance().getString("advertiserIdEnabled")));
        if (th.getLocalizedMessage() == null) goto L41;
        String r19 = th.getLocalizedMessage();
    L42:
        AFLogger.afInfoLog(r19);
        r4 = r18;
        goto L45
    L41:
        r19 = th.toString();
        goto L42
    L60:
        if (r8.length() != 0) goto L19;
    L22:
        th = th;
        r9 = false;
        goto L24
    L25:
        r2.append("gpsAdInfo-null |");     // Catch: Throwable -> L27
        throw new IllegalStateException("GpsAdIndo is null");     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        r11 = th;
        r9 = false;
        r10 = null;
    L8:
        th = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("isGooglePlayServicesAvailable error", th);
        goto L57
    }

    @Nullable
    public static AFc1uSDK.AFa1ySDK AFKeystoreWrapper(ContentResolver r4) {
        if (valueOf() == true) goto L5;
        return null;
    L5:
        if (r4 != null) goto L8;
        return null;
    L8:
        if (AppsFlyerProperties.getInstance().getString("amazon_aid") == null) goto L10;
        return null;
    L10:
        if ("Amazon".equals(Build.MANUFACTURER) == false) goto L25;
        int r0 = Settings.Secure.getInt(r4, "limit_ad_tracking", 2);
        if (r0 == 0) goto L26;
        if (r0 == 2) goto L27;
        String r5 = Settings.Secure.getString(r4, "advertising_id");     // Catch: Throwable -> L18
    L21:
        return new AFc1uSDK.AFa1ySDK(r5, Boolean.TRUE);
    L18:
        th = move-exception;
        AFLogger.afErrorLog("Couldn't fetch Amazon Advertising ID (Ad-Tracking is limited!)", th);
        r5 = "";
        goto L21
    L27:
        return null;
    L26:
        return new AFc1uSDK.AFa1ySDK(Settings.Secure.getString(r4, "advertising_id"), Boolean.FALSE);
    L25:
        return null;
    }

    @Nullable
    public static AFc1uSDK.AFa1ySDK valueOf(Context r5) {
        AppsFlyerProperties r0 = AppsFlyerProperties.getInstance();
        String r1 = valueOf;
        if (r1 == null) goto L5;
        boolean r3 = true;
    L7:
        if (r3 == false) goto L9;
    L8:
        Boolean r6 = null;
    L26:
        if (r1 == null) goto L29;
        AFc1uSDK.AFa1ySDK r2 = new AFc1uSDK.AFa1ySDK(r1, r6);
        r2.AFInAppEventType = Boolean.valueOf(r3);
        return r2;
    L29:
        return null;
    L9:
        Boolean r4 = AFInAppEventParameterName;
        if (r4 == null) goto L14;
        if (r4.booleanValue() == false) goto L14;
    L32:
        OaidClient r7 = new OaidClient(r5);     // Catch: Throwable -> L23
        r7.setLogging(r0.isEnableLog());     // Catch: Throwable -> L23
        OaidClient.Info r8 = r7.fetch();     // Catch: Throwable -> L23
        if (r8 == null) goto L25;
        String r9 = r8.getId();     // Catch: Throwable -> L23
        r6 = r8.getLat();     // Catch: Throwable -> L22
        r1 = r9;
    L22:
        r1 = r9;
    L24:
        AFLogger.afDebugLog("No OAID library");
    L25:
        r6 = null;
        r1 = null;
    L23:
        r1 = null;
    L14:
        if (AFInAppEventParameterName != null) goto L25;
        if (r0.getBoolean("collectOAID", true) == false) goto L25;
    L5:
        r3 = false;
        goto L7
    }

    private static boolean valueOf() {
        Boolean r0 = AFInAppEventParameterName;
        if (r0 != null) goto L5;
        return true;
    L5:
        if (r0.booleanValue() == true) goto L11;
        return false;
    L11:
        return true;
    }
}
