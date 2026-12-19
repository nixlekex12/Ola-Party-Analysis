package com.google.android.gms.internal.ads;

import android.os.Build;
import android.os.Bundle;
import android.os.ext.SdkExtensions;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzesd implements zzexv {

    @Nullable
    private final Integer zza;

    private zzesd(@Nullable Integer r1) {
        this.zza = r1;
    }

    static /* bridge */ /* synthetic */ zzesd zzb(VersionInfoParcel r4) {
        zzbeg r0 = zzbep.zzka;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L24;
        com.google.android.gms.ads.internal.zzu.zzp();
        int r1 = 0;
        int r2 = Build.VERSION.SDK_INT;     // Catch: Exception -> L20
        if (r2 >= 30) goto L8;
    L10:
        zzbeg r3 = zzbep.zzkd;     // Catch: Exception -> L20
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).booleanValue() == false) goto L25;
        int r5 = r4.clientJarVersion;     // Catch: Exception -> L20
        zzbeg r6 = zzbep.zzkc;     // Catch: Exception -> L20
        if (r5 < ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6)).intValue()) goto L25;
        if (r2 < 31) goto L25;
        if (SdkExtensions.getExtensionVersion(31) < 9) goto L25;
        r1 = SdkExtensions.getExtensionVersion(31);     // Catch: Exception -> L20
    L25:
    L28:
        return new zzesd(Integer.valueOf(r1));
    L8:
        if (SdkExtensions.getExtensionVersion(30) <= 3) goto L10;
        r1 = SdkExtensions.getExtensionVersion(1000000);     // Catch: Exception -> L20
    L20:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "AdUtil.getAdServicesExtensionVersion");
        goto L28
    L24:
        return new zzesd(null);
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r3) {
        Integer r0 = this.zza;
        Bundle r4 = (Bundle) r3;
        if (r0 == null) goto L6;
        r4.putInt("aos", r0.intValue());
        return;
    }
}
