package com.google.android.gms.ads.query;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzdx;
import com.google.android.gms.ads.internal.client.zzem;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbgi;
import com.google.android.gms.internal.ads.zzbvx;

/* JADX INFO: loaded from: classes2.dex */
public class QueryInfo {
    private final zzem zza;

    public QueryInfo(zzem r1) {
        this.zza = r1;
    }

    public static void generate(@NonNull Context r1, @NonNull AdFormat r2, @Nullable AdRequest r3, @NonNull QueryInfoGenerationCallback r4) {
        zza(r1, r2, r3, null, r4);
    }

    public static void generate(@NonNull Context r1, @NonNull AdFormat r2, @Nullable AdRequest r3, @NonNull String r4, @NonNull QueryInfoGenerationCallback r5) {
        Preconditions.checkNotNull(r4, "AdUnitId cannot be null.");
        zza(r1, r2, r3, r4, r5);
    }

    private static void zza(final Context r8, final AdFormat r9, @Nullable final AdRequest r10, @Nullable final String r11, final QueryInfoGenerationCallback r12) {
        zzbep.zza(r8);
        if (((Boolean) zzbgi.zzk.zze()).booleanValue() == false) goto L10;
        zzbeg r0 = zzbep.zzlg;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == false) goto L10;
        com.google.android.gms.ads.internal.util.client.zzb.zzb.execute(new zza(r8, r9, r10, r11, r12));
        return;
    L10:
        if (r10 != null) goto L12;
        zzdx r13 = null;
    L13:
        new zzbvx(r8, r9, r13, r11).zzb(r12);
        return;
    L12:
        r13 = r10.zza();
        goto L13
    }

    @NonNull
    public String getQuery() {
        return this.zza.zzb();
    }

    @NonNull
    @KeepForSdk
    public Bundle getQueryBundle() {
        return this.zza.zza();
    }

    @NonNull
    @KeepForSdk
    public String getRequestId() {
        return this.zza.zzc();
    }
}
