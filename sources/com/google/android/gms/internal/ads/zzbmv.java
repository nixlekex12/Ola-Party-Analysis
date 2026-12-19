package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.gms.ads.h5.OnH5AdsEventListener;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
public final class zzbmv {
    private final Context zza;
    private final OnH5AdsEventListener zzb;

    @Nullable
    private zzbmr zzc;

    public zzbmv(Context r3, OnH5AdsEventListener r4) {
        Preconditions.checkState(true, "Android version must be Lollipop or higher");
        Preconditions.checkNotNull(r3);
        Preconditions.checkNotNull(r4);
        this.zza = r3;
        this.zzb = r4;
        zzbep.zza(r3);
    }

    public static final boolean zzc(String r4) {
        zzbeg r0 = zzbep.zzjU;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
        return false;
    L5:
        Preconditions.checkNotNull(r4);
        int r1 = r4.length();
        zzbeg r2 = zzbep.zzjW;
        if (r1 <= ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).intValue()) goto L9;
        com.google.android.gms.ads.internal.util.client.zzm.zze("H5 GMSG exceeds max length");
        return false;
    L9:
        Uri r5 = Uri.parse(r4);
        if ("gmsg".equals(r5.getScheme()) == true) goto L12;
    L17:
        return false;
    L12:
        if ("mobileads.google.com".equals(r5.getHost()) == false) goto L17;
        if ("/h5ads".equals(r5.getPath()) == false) goto L17;
        return true;
    }

    private final void zzd() {
        if (this.zzc == null) goto L5;
        return;
    L5:
        Context r0 = this.zza;
        this.zzc = com.google.android.gms.ads.internal.client.zzay.zza().zzl(r0, new zzbrb(), this.zzb);
    }

    public final void zza() {
        zzbeg r0 = zzbep.zzjU;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L15;
        zzd();
        zzbmr r1 = this.zzc;
        if (r1 == null) goto L14;
        r1.zze();     // Catch: RemoteException -> L9
        return;
    L9:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        return;
    L14:
        return;
    }

    public final boolean zzb(String r3) {
        if (zzc(r3) == true) goto L5;
        return false;
    L5:
        zzd();
        zzbmr r0 = this.zzc;
        if (r0 != null) goto L14;
        return false;
    L14:
        r0.zzf(r3);     // Catch: RemoteException -> L9
        return true;
    L9:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        return true;
    }
}
