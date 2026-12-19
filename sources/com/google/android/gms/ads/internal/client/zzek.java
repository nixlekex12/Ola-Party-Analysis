package com.google.android.gms.ads.internal.client;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.ads.zzbqx;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
public final class zzek extends ContentProvider {
    public zzek() {
    }

    @Override // android.content.ContentProvider
    public final void attachInfo(Context r6, ProviderInfo r7) {
        Bundle r0 = null;
        r0 = Wrappers.packageManager(r6).getApplicationInfo(r6.getPackageName(), TJ.FLAG_FORCESSE3).metaData;     // Catch: PackageManager.NameNotFoundException -> L5 NullPointerException -> L7
    L10:
        zzbqx r1 = zzbqx.zza();
        if (r0 != null) goto L51;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Metadata was null.");
    L29:
        if (r0 == null) goto L36;
        boolean r2 = r0.getBoolean("com.google.android.gms.ads.flag.OPTIMIZE_INITIALIZATION", false);
        boolean r3 = r0.getBoolean("com.google.android.gms.ads.flag.OPTIMIZE_AD_LOADING", false);
        if (r2 == false) goto L34;
        com.google.android.gms.ads.internal.util.client.zzm.zze("com.google.android.gms.ads.flag.OPTIMIZE_INITIALIZATION is enabled");
    L34:
        if (r3 == false) goto L36;
        com.google.android.gms.ads.internal.util.client.zzm.zze("com.google.android.gms.ads.flag.OPTIMIZE_AD_LOADING is enabled");
    L36:
        super.attachInfo(r6, r7);
        return;
    L51:
        String r4 = (String) r0.get("com.google.android.gms.ads.APPLICATION_ID");     // Catch: ClassCastException -> L46
        Boolean r5 = (Boolean) r0.get("com.google.android.gms.ads.DELAY_APP_MEASUREMENT_INIT");     // Catch: ClassCastException -> L43
        String r8 = (String) r0.get("com.google.android.gms.ads.INTEGRATION_MANAGER");     // Catch: ClassCastException -> L40
        if (r4 == null) goto L27;
        if (r4.matches("^ca-app-pub-[0-9]{16}~[0-9]{10}$") == false) goto L25;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Publisher provided Google AdMob App ID in manifest: ".concat(r4));
        if (r5 != null) goto L22;
    L23:
        r1.zzb(r6, r4);
        goto L29
    L22:
        if (r5.booleanValue() == true) goto L29;
    L25:
        throw new IllegalStateException("\n\n******************************************************************************\n* Invalid application ID. Follow instructions here:                          *\n* https://googlemobileadssdk.page.link/admob-android-update-manifest         *\n* to find your app ID.                                                       *\n* Google Ad Manager publishers should follow instructions here:              *\n* https://googlemobileadssdk.page.link/ad-manager-android-update-manifest.   *\n******************************************************************************\n\n");
    L27:
        if (TextUtils.isEmpty(r8) == true) goto L39;
        com.google.android.gms.ads.internal.util.client.zzm.zze("The Google Mobile Ads SDK is integrated by ".concat(String.valueOf(r8)));
        goto L29
    L39:
        throw new IllegalStateException("\n\n******************************************************************************\n* Missing application ID. AdMob publishers should follow the instructions    *\n* here:                                                                      *\n* https://googlemobileadssdk.page.link/admob-android-update-manifest         *\n* to add a valid App ID inside the AndroidManifest.                          *\n* Google Ad Manager publishers should follow instructions here:              *\n* https://googlemobileadssdk.page.link/ad-manager-android-update-manifest.   *\n******************************************************************************\n\n");
    L40:
        e = move-exception;
        throw new IllegalStateException("The com.google.android.gms.ads.INTEGRATION_MANAGER metadata must have a String value.", e);
    L43:
        e = move-exception;
        throw new IllegalStateException("The com.google.android.gms.ads.DELAY_APP_MEASUREMENT_INIT metadata must have a boolean value.", e);
    L46:
        e = move-exception;
        throw new IllegalStateException("The com.google.android.gms.ads.APPLICATION_ID metadata must have a String value.", e);
    L5:
        e = e;
        String r9 = "Failed to load metadata: Package name not found.";
    L9:
        com.google.android.gms.ads.internal.util.client.zzm.zzh(r9, e);
    L7:
        e = e;
        r9 = "Failed to load metadata: Null pointer exception.";
        goto L9
    }

    @Override // android.content.ContentProvider
    public final int delete(@NonNull Uri r1, String r2, String[] r3) {
        return 0;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public final String getType(@NonNull Uri r1) {
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public final Uri insert(@NonNull Uri r1, ContentValues r2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public final Cursor query(@NonNull Uri r1, String[] r2, String r3, String[] r4, String r5) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(@NonNull Uri r1, ContentValues r2, String r3, String[] r4) {
        return 0;
    }
}
