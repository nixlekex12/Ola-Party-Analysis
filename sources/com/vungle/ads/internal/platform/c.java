package com.vungle.ads.internal.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.tasks.Task;
import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import com.vungle.ads.internal.util.o;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class c implements d {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private com.vungle.ads.internal.model.b advertisingInfo;

    @Nullable
    private String appSetId;

    @NotNull
    private final AudioManager audioManager;

    @NotNull
    private final Context context;
    private final boolean isSideLoaded;

    @NotNull
    private final PowerManager powerManager;

    @NotNull
    private final VungleThreadPoolExecutor uaExecutor;

    @Nullable
    private String userAgent;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final String getCarrierName$vungle_ads_release(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Object r3 = r2.getSystemService("phone");
            Intrinsics.f(r3, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            return ((TelephonyManager) r3).getNetworkOperatorName();
        }
    }

    static {
        Companion = new a(null);
    }

    public c(@NotNull Context r2, @NotNull VungleThreadPoolExecutor r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "uaExecutor");
        this.context = r2;
        this.uaExecutor = r3;
        updateAppSetID();
        Object r4 = r2.getSystemService("power");
        Intrinsics.f(r4, "null cannot be cast to non-null type android.os.PowerManager");
        this.powerManager = (PowerManager) r4;
        Object r5 = r2.getSystemService("audio");
        Intrinsics.f(r5, "null cannot be cast to non-null type android.media.AudioManager");
        this.audioManager = (AudioManager) r5;
    }

    public static /* synthetic */ void a(c r0, androidx.core.util.a r1) {
        m125getUserAgentLazy$lambda0(r0, r1);
    }

    public static /* synthetic */ void b(c r0, AppSetIdInfo r1) {
        m126updateAppSetID$lambda1(r0, r1);
    }

    /* JADX INFO: renamed from: getUserAgentLazy$lambda-0, reason: not valid java name */
    private static final void m125getUserAgentLazy$lambda0(c r1, androidx.core.util.a r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$consumer");
        new e(r1.context).getUserAgent(r2);
    }

    private final void updateAppSetID() {
        AppSetIdClient r0 = AppSet.getClient(this.context);     // Catch: NoClassDefFoundError -> L4
        Intrinsics.checkNotNullExpressionValue(r0, "getClient(context)");     // Catch: NoClassDefFoundError -> L4
        Task<AppSetIdInfo> r1 = r0.getAppSetIdInfo();     // Catch: NoClassDefFoundError -> L4
        Intrinsics.checkNotNullExpressionValue(r1, "client.appSetIdInfo");     // Catch: NoClassDefFoundError -> L4
        r1.addOnSuccessListener(new com.vungle.ads.internal.platform.a(this));     // Catch: NoClassDefFoundError -> L4
        return;
    L4:
        e = move-exception;
        o.Companion.e("AndroidPlatform", "Required libs to get AppSetID Not available: " + e.getLocalizedMessage());
    }

    /* JADX INFO: renamed from: updateAppSetID$lambda-1, reason: not valid java name */
    private static final void m126updateAppSetID$lambda1(c r1, AppSetIdInfo r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L6;
        r1.appSetId = r2.getId();
        return;
    }

    @Override // com.vungle.ads.internal.platform.d
    @NotNull
    public com.vungle.ads.internal.model.b getAdvertisingInfo() {
        com.vungle.ads.internal.model.b r2 = this.advertisingInfo;
        boolean r3 = false;
        if (r2 == null) goto L13;
        String r5 = r2.getAdvertisingId();
        if (r5 != null) goto L7;
    L10:
        boolean r6 = true;
    L11:
        if (r6 == true) goto L13;
        return r2;
    L7:
        if (r5.length() == 0) goto L10;
        r6 = false;
    L13:
        com.vungle.ads.internal.model.b r4 = new com.vungle.ads.internal.model.b();
    L32:
        o.Companion.e("AndroidPlatform", "Cannot load Advertising ID");
    L33:
        this.advertisingInfo = r4;
        return r4;
    L16:
        if (Intrinsics.c("Amazon", Build.MANUFACTURER) == false) goto L40;
        ContentResolver r0 = this.context.getContentResolver();     // Catch: Settings.SettingNotFoundException -> L22 Exception -> L32
        if (Settings.Secure.getInt(r0, "limit_ad_tracking") != 1) goto L20;
        r3 = true;
    L20:
        r4.setLimitAdTracking(r3);     // Catch: Settings.SettingNotFoundException -> L22 Exception -> L32
        r4.setAdvertisingId(Settings.Secure.getString(r0, "advertising_id"));     // Catch: Settings.SettingNotFoundException -> L22 Exception -> L32
    L35:
        goto L33
    L22:
        e = move-exception;
        o.Companion.w("AndroidPlatform", "Error getting Amazon advertising info", e);     // Catch: Exception -> L32
        goto L35
    L40:
        AdvertisingIdClient.Info r7 = AdvertisingIdClient.getAdvertisingIdInfo(this.context);     // Catch: GooglePlayServicesNotAvailableException -> L27 NoClassDefFoundError -> L29 Exception -> L32
        Intrinsics.checkNotNullExpressionValue(r7, "getAdvertisingIdInfo(context)");     // Catch: GooglePlayServicesNotAvailableException -> L27 NoClassDefFoundError -> L29 Exception -> L32
        r4.setAdvertisingId(r7.getId());     // Catch: GooglePlayServicesNotAvailableException -> L27 NoClassDefFoundError -> L29 Exception -> L32
        r4.setLimitAdTracking(r7.isLimitAdTrackingEnabled());     // Catch: GooglePlayServicesNotAvailableException -> L27 NoClassDefFoundError -> L29 Exception -> L32
    L27:
        e = move-exception;
        o.Companion.e("AndroidPlatform", "Play services Not available: " + e.getLocalizedMessage());     // Catch: Exception -> L32
    L29:
        e = move-exception;
        o.Companion.e("AndroidPlatform", "Play services Not available: " + e.getLocalizedMessage());     // Catch: Exception -> L32
        r4.setAdvertisingId(Settings.Secure.getString(this.context.getContentResolver(), "advertising_id"));     // Catch: Exception -> L32
        goto L35
    }

    @Override // com.vungle.ads.internal.platform.d
    @Nullable
    public String getAppSetId() {
        return this.appSetId;
    }

    @Override // com.vungle.ads.internal.platform.d
    @NotNull
    public String getCarrierName() {
        String r0 = Companion.getCarrierName$vungle_ads_release(this.context);
        Intrinsics.checkNotNullExpressionValue(r0, "getCarrierName(context)");
        return r0;
    }

    @Override // com.vungle.ads.internal.platform.d
    @Nullable
    public String getUserAgent() {
        String r0 = this.userAgent;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return System.getProperty("http.agent");
    }

    @Override // com.vungle.ads.internal.platform.d
    public void getUserAgentLazy(@NotNull final androidx.core.util.a<String> r3) {
        Intrinsics.checkNotNullParameter(r3, "consumer");
        this.uaExecutor.execute(new b(this, r3));
    }

    @Override // com.vungle.ads.internal.platform.d
    public float getVolumeLevel() {
        return this.audioManager.getStreamVolume(3) / this.audioManager.getStreamMaxVolume(3);
    L4:
        return 0.0f;
    }

    @Override // com.vungle.ads.internal.platform.d
    public boolean isAtLeastMinimumSDK() {
        return true;
    }

    @Override // com.vungle.ads.internal.platform.d
    public boolean isBatterySaverEnabled() {
        return this.powerManager.isPowerSaveMode();
    }

    @Override // com.vungle.ads.internal.platform.d
    public boolean isSdCardPresent() {
        return Intrinsics.c(Environment.getExternalStorageState(), "mounted");
    L4:
        e = move-exception;
        o.Companion.e("AndroidPlatform", "Acquiring external storage state failed", e);
        return false;
    }

    @Override // com.vungle.ads.internal.platform.d
    public boolean isSideLoaded() {
        return this.isSideLoaded;
    }

    @Override // com.vungle.ads.internal.platform.d
    public boolean isSilentModeEnabled() {
        if (this.audioManager.getRingerMode() == 0) goto L7;
        if (this.audioManager.getRingerMode() == 1) goto L7;
        return false;
    L7:
        return true;
    L13:
        return false;
    }

    @Override // com.vungle.ads.internal.platform.d
    public boolean isSoundEnabled() {
        if (this.audioManager.getStreamVolume(3) > 0) goto L11;
        return false;
    L11:
        return true;
    L12:
        return true;
    }

    public void setUserAgent(@Nullable String r1) {
        this.userAgent = r1;
    }
}
