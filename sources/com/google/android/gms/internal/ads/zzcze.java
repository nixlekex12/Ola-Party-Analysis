package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.List;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcze extends com.google.android.gms.ads.internal.client.zzdm {
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final String zzd;
    private final List zze;
    private final long zzf;
    private final String zzg;
    private final zzehq zzh;
    private final Bundle zzi;

    public zzcze(zzfgt r3, String r4, zzehq r5, zzfgw r6, String r7) {
        String r0 = null;
        if (r3 != null) goto L5;
        String r1 = null;
    L6:
        this.zzb = r1;
        this.zzc = r7;
        if (r6 != null) goto L9;
        String r8 = null;
    L10:
        this.zzd = r8;
        if ("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(r4) == false) goto L13;
    L34:
        r0 = r3.zzw.getString("class_name");     // Catch: JSONException -> L16
    L17:
        if (r0 == null) goto L19;
        r4 = r0;
    L19:
        this.zza = r4;
        this.zze = r5.zzc();
        this.zzh = r5;
        this.zzf = com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis() / 1000;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzgZ)).booleanValue() == false) goto L23;
        if (r6 == null) goto L23;
        Bundle r9 = r6.zzj;
    L24:
        this.zzi = r9;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzjl)).booleanValue() == false) goto L31;
        if (r6 == null) goto L31;
        if (TextUtils.isEmpty(r6.zzh) == true) goto L31;
        String r10 = r6.zzh;
    L32:
        this.zzg = r10;
        return;
    L31:
        r10 = "";
    L23:
        r9 = new Bundle();
        goto L24
    L13:
        if ("com.google.ads.mediation.customevent.CustomEventAdapter".equals(r4) == false) goto L17;
    L9:
        r8 = r6.zzb;
        goto L10
    L5:
        r1 = r3.zzac;
        goto L6
    }

    public final long zzc() {
        return this.zzf;
    }

    public final String zzd() {
        return this.zzg;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdn
    public final Bundle zze() {
        return this.zzi;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdn
    @Nullable
    public final com.google.android.gms.ads.internal.client.zzu zzf() {
        zzehq r0 = this.zzh;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.zza();
    }

    @Override // com.google.android.gms.ads.internal.client.zzdn
    public final String zzg() {
        return this.zza;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdn
    public final String zzh() {
        return this.zzc;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdn
    public final String zzi() {
        return this.zzb;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdn
    public final List zzj() {
        return this.zze;
    }

    public final String zzk() {
        return this.zzd;
    }
}
