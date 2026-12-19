package com.appsflyer.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import com.google.android.gms.location.LocationRequest;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Locale;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final class AFd1cSDK extends AFd1gSDK {
    private static long getLevel = -7510037666267670981L;
    private static int init = 1;
    private static int onInstallConversionDataLoadedNative;
    private final AFc1ySDK AFLogger$LogLevel;
    private final String AFVersionDeclaration;
    private final AFb1dSDK afWarnLog;

    static {
    }

    public AFd1cSDK(@NonNull String r3, @NonNull AFb1bSDK r4) {
        super(new AFe1qSDK(r4.init().valueOf), r4, r3);
        this.afWarnLog = r4.AFInAppEventParameterName();
        this.AFLogger$LogLevel = r4.init();
        this.AFVersionDeclaration = r3;
    }

    private static void AFInAppEventType(String r7, int r8, Object[] r9) {
        if (r7 == null) goto L4;
        Object r10 = r7.toCharArray();
    L4:
        char[] r11 = (char[]) r10;
        Object r0 = AFg1qSDK.AFKeystoreWrapper;
        monitor-enter(r0);
        AFg1qSDK.AFInAppEventParameterName = r8;     // Catch: Throwable -> L14
        char[] r12 = new char[r11.length];     // Catch: Throwable -> L14
        AFg1qSDK.values = 0;     // Catch: Throwable -> L14
    L7:
        int r2 = AFg1qSDK.values;     // Catch: Throwable -> L14
        if (r2 >= r11.length) goto L10;
        r12[r2] = (char) (((long) (r11[r2] ^ (AFg1qSDK.AFInAppEventParameterName * r2))) ^ getLevel);     // Catch: Throwable -> L14
        AFg1qSDK.values++;     // Catch: Throwable -> L14
        goto L7
    L10:
        String r13 = new String(r12);     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
        r9[0] = r13;
        return;
    L14:
        th = move-exception;
        throw th;
    }

    private void getLevel() {
        int r0 = init + 29;
        onInstallConversionDataLoadedNative = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        this.afErrorLogForExcManagerOnly.AFKeystoreWrapper("sentRegisterRequestToAF", true);
        AFLogger.afDebugLog("[register] Successfully registered for Uninstall Tracking");
        int r2 = init + LocationRequest.PRIORITY_NO_POWER;
        onInstallConversionDataLoadedNative = r2 % TJ.FLAG_FORCESSE3;
        if ((r2 % 2) == 0) goto L5;
        boolean r3 = false;
    L6:
        if (r3 != true) goto L12;
        return;
    L12:
        throw null;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    L5:
        r3 = true;
        goto L6
    }

    @Override // com.appsflyer.internal.AFd1gSDK
    protected final void AFInAppEventParameterName(AFa1qSDK r10) {
        super.AFInAppEventParameterName(r10);
        Context r0 = this.AFLogger$LogLevel.valueOf;
        AFa1dSDK r1 = AFa1dSDK.AFInAppEventType();
        if (r0 == null) goto L53;
        boolean r3 = true;
        if (r1.AFKeystoreWrapper() == true) goto L50;
        PackageManager r2 = r0.getPackageManager();
        PackageInfo r4 = r2.getPackageInfo(r0.getPackageName(), 0);     // Catch: Throwable -> L9
        r10.values("app_version_code", Integer.toString(r4.versionCode));     // Catch: Throwable -> L9
        r10.values("app_version_name", r4.versionName);     // Catch: Throwable -> L9
        r10.values("app_name", r2.getApplicationLabel(r4.applicationInfo).toString());     // Catch: Throwable -> L9
        long r6 = r4.firstInstallTime;     // Catch: Throwable -> L9
        r10.values("installDate", AFa1dSDK.AFInAppEventType(new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US), r6));     // Catch: Throwable -> L9
    L11:
        r1.valueOf(r0, r10.valueOf());
        String r5 = AFa1dSDK.valueOf();
        if (r5 == null) goto L14;
        char r7 = 'V';
    L15:
        if (r7 == '>') goto L56;
        int r8 = init + 57;
        onInstallConversionDataLoadedNative = r8 % TJ.FLAG_FORCESSE3;
        int r9 = r8 % 2;
        r10.values("appUserId", r5);
    L56:
        r10.values("model", Build.MODEL);     // Catch: Throwable -> L19
        Object[] r11 = new Object[1];     // Catch: Throwable -> L19
        AFInAppEventType("홙⥎⡔⭀⩃", (ViewConfiguration.getTapTimeout() >> 16) + 65287, r11);     // Catch: Throwable -> L19
        r10.values(((String) r11[0]).intern(), Build.BRAND);     // Catch: Throwable -> L19
    L22:
        if (AppsFlyerProperties.getInstance().getBoolean("deviceTrackingDisabled", false) == false) goto L24;
        char r12 = ',';
    L25:
        if (r12 == 'C') goto L27;
        r10.values("deviceTrackingDisabled", "true");
    L27:
        AFc1uSDK.AFa1ySDK r13 = AFa1fSDK.AFKeystoreWrapper(r0.getContentResolver());
        if (r13 == null) goto L30;
        char r14 = '8';
    L31:
        if (r14 == 4) goto L40;
        int r15 = init + 47;
        onInstallConversionDataLoadedNative = r15 % TJ.FLAG_FORCESSE3;
        if ((r15 % 2) == 0) goto L39;
        r10.values("amazon_aid", r13.values);
        r10.values("amazon_aid_limit", String.valueOf(r13.AFKeystoreWrapper));
        int r16 = 4 / 0;     // Catch: Throwable -> L37
    L37:
        th = move-exception;
        throw th;
    L39:
        r10.values("amazon_aid", r13.values);
        r10.values("amazon_aid_limit", String.valueOf(r13.AFKeystoreWrapper));
    L40:
        String r17 = AppsFlyerProperties.getInstance().getString("advertiserId");
        if (r17 == null) goto L43;
        int r18 = init + 53;
        onInstallConversionDataLoadedNative = r18 % TJ.FLAG_FORCESSE3;
        int r19 = r18 % 2;
        r10.values("advertiserId", r17);
    L43:
        r10.values("devkey", this.afDebugLog.AFInAppEventParameterName);
        r10.values("uid", AFb1xSDK.values(new WeakReference(r0)));
        r10.values("af_gcm_token", this.AFVersionDeclaration);
        r10.values("launch_counter", Integer.toString(this.afErrorLogForExcManagerOnly.AFKeystoreWrapper("appsFlyerCount", 0)));
        r10.values("sdk", Integer.toString(Build.VERSION.SDK_INT));
        String r20 = this.afWarnLog.values();
        if (r20 == null) goto L46;
        r3 = false;
    L46:
        if (r3 == true) goto L60;
        int r21 = onInstallConversionDataLoadedNative + 45;
        init = r21 % TJ.FLAG_FORCESSE3;
        int r22 = r21 % 2;
        r10.values("channel", r20);
        return;
    L60:
        return;
    L30:
        r14 = 4;
        goto L31
    L24:
        r12 = 'C';
    L19:
        th = move-exception;
        AFLogger.afErrorLog("Exception while collecting device brand and model.", th);
        goto L22
    L14:
        r7 = '>';
    L9:
        th = move-exception;
        AFLogger.afErrorLog("Exception while collecting application version info.", th);
        goto L11
    L50:
        AFLogger.afInfoLog("CustomerUserId not set, Tracking is disabled", true);
        throw new IllegalStateException("CustomerUserId not set, register is not sent");
    L53:
        throw new IllegalStateException("Context is not provided, can't send register request");
    }

    @Override // com.appsflyer.internal.AFd1jSDK, com.appsflyer.internal.AFd1wSDK
    public final void AFKeystoreWrapper() {
        int r0 = onInstallConversionDataLoadedNative + 75;
        init = r0 % TJ.FLAG_FORCESSE3;
        boolean r1 = false;
        if ((r0 % 2) != 0) goto L5;
        boolean r2 = true;
    L6:
        super.AFKeystoreWrapper();
        if (r2 == true) goto L11;
        ResponseNetwork r3 = this.AFLogger;
        if (r3 == null) goto L40;
    L18:
        int r4 = onInstallConversionDataLoadedNative + 39;
        init = r4 % TJ.FLAG_FORCESSE3;
        if ((r4 % 2) != 0) goto L21;
        boolean r5 = true;
    L22:
        if (r5 != true) goto L24;
        r3.isSuccessful();
        throw null;     // Catch: Throwable -> L32
    L32:
        th = move-exception;
        throw th;
    L24:
        if (r3.isSuccessful() == false) goto L26;
        r1 = true;
    L26:
        if (r1 != true) goto L42;
        getLevel();
        int r6 = init + 29;
        onInstallConversionDataLoadedNative = r6 % TJ.FLAG_FORCESSE3;
        int r7 = r6 % 2;
        return;
    L42:
        return;
    L21:
        r5 = false;
        goto L22
    L40:
        return;
    L11:
        r3 = this.AFLogger;
        int r8 = 8 / 0;     // Catch: Throwable -> L34
        if (r3 == null) goto L15;
        boolean r9 = true;
    L16:
        if (r9 == true) goto L18;
        return;
    L15:
        r9 = false;
    L34:
        th = move-exception;
        throw th;
    L5:
        r2 = false;
        goto L6
    }

    @Override // com.appsflyer.internal.AFd1gSDK, com.appsflyer.internal.AFd1jSDK
    protected final boolean afDebugLog() {
        int r0 = onInstallConversionDataLoadedNative;
        int r1 = r0 + 39;
        init = r1 % TJ.FLAG_FORCESSE3;
        int r2 = r1 % 2;
        int r3 = r0 + 101;
        init = r3 % TJ.FLAG_FORCESSE3;
        int r4 = r3 % 2;
        return false;
    }
}
