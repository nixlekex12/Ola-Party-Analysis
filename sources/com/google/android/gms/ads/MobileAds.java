package com.google.android.gms.ads;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import androidx.browser.customtabs.c;
import androidx.browser.customtabs.d;
import androidx.browser.customtabs.m;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.google.android.gms.ads.internal.client.zzej;
import com.google.android.gms.ads.internal.util.client.zzm;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbvx;
import com.google.android.gms.internal.ads.zzcbg;
import com.tradplus.ads.google.BuildConfig;

/* JADX INFO: loaded from: classes2.dex */
public class MobileAds {
    private MobileAds() {
    }

    public static void disableMediationAdapterInitialization(@NonNull Context r1) {
        zzej.zzf().zzl(r1);
    }

    @Nullable
    public static InitializationStatus getInitializationStatus() {
        return zzej.zzf().zze();
    }

    @KeepForSdk
    private static String getInternalVersion() {
        return zzej.zzf().zzh();
    }

    @NonNull
    public static RequestConfiguration getRequestConfiguration() {
        return zzej.zzf().zzc();
    }

    @NonNull
    public static VersionInfo getVersion() {
        zzej.zzf();
        String[] r0 = TextUtils.split(BuildConfig.NETWORK_VERSION, "\\.");
        if (r0.length != 3) goto L11;
        return new VersionInfo(Integer.parseInt(r0[0]), Integer.parseInt(r0[1]), Integer.parseInt(r0[2]));
    L8:
        return new VersionInfo(0, 0, 0);
    L11:
        return new VersionInfo(0, 0, 0);
    }

    @RequiresPermission
    public static void initialize(@NonNull Context r2) {
        zzej.zzf().zzm(r2, null, null);
    }

    public static void initialize(@NonNull Context r2, @NonNull OnInitializationCompleteListener r3) {
        zzej.zzf().zzm(r2, null, r3);
    }

    public static void openAdInspector(@NonNull Context r1, @NonNull OnAdInspectorClosedListener r2) {
        zzej.zzf().zzp(r1, r2);
    }

    public static void openDebugMenu(@NonNull Context r1, @NonNull String r2) {
        zzej.zzf().zzq(r1, r2);
    }

    public static boolean putPublisherFirstPartyIdEnabled(boolean r1) {
        return zzej.zzf().zzx(r1);
    }

    @Nullable
    public static m registerCustomTabsSession(@NonNull Context r2, @NonNull d r3, @NonNull String r4, @Nullable c r5) {
        zzej.zzf();
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        zzcbg r0 = zzbvx.zza(r2);
        if (r0 != null) goto L12;
        zzm.zzg("Internal error, query info generator is null.");
        return null;
    L12:
        return (m) ObjectWrapper.unwrap(r0.zze(ObjectWrapper.wrap(r2), ObjectWrapper.wrap(r3), r4, ObjectWrapper.wrap(r5)));
    L9:
        e = move-exception;
        zzm.zzh("Unable to register custom tabs session. Error: ", e);
        return null;
    }

    @KeepForSdk
    public static void registerRtbAdapter(@NonNull Class<? extends RtbAdapter> r1) {
        zzej.zzf().zzr(r1);
    }

    public static void registerWebView(@NonNull WebView r1) {
        zzej.zzf();
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        if (r1 != null) goto L6;
        zzm.zzg("The webview to be registered cannot be null.");
        return;
    L6:
        zzcbg r0 = zzbvx.zza(r1.getContext());
        if (r0 != null) goto L15;
        zzm.zzg("Internal error, query info generator is null.");
        return;
    L15:
        r0.zzj(ObjectWrapper.wrap(r1));     // Catch: RemoteException -> L12
        return;
    L12:
        e = move-exception;
        zzm.zzh("", e);
    }

    public static void setAppMuted(boolean r1) {
        zzej.zzf().zzs(r1);
    }

    public static void setAppVolume(float r1) {
        zzej.zzf().zzt(r1);
    }

    @KeepForSdk
    private static void setPlugin(String r1) {
        zzej.zzf().zzu(r1);
    }

    public static void setRequestConfiguration(@NonNull RequestConfiguration r1) {
        zzej.zzf().zzv(r1);
    }
}
