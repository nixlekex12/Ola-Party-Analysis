package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeqy implements zzexv {
    public final com.google.android.gms.ads.internal.client.zzq zza;

    @Nullable
    public final String zzb;
    public final boolean zzc;
    public final String zzd;
    public final float zze;
    public final int zzf;
    public final int zzg;

    @Nullable
    public final String zzh;
    public final boolean zzi;

    public zzeqy(com.google.android.gms.ads.internal.client.zzq r2, @Nullable String r3, boolean r4, String r5, float r6, int r7, int r8, @Nullable String r9, boolean r10) {
        Preconditions.checkNotNull(r2, "the adSize must not be null");
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r6;
        this.zzf = r7;
        this.zzg = r8;
        this.zzh = r9;
        this.zzi = r10;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r10) {
        Bundle r11 = (Bundle) r10;
        int r1 = 0;
        if (this.zza.zze != (-1)) goto L5;
        boolean r0 = true;
    L6:
        zzfic.zzf(r11, "smart_w", "full", r0);
        if (this.zza.zzb != (-2)) goto L9;
        boolean r2 = true;
    L10:
        zzfic.zzf(r11, "smart_h", "auto", r2);
        zzfic.zzg(r11, "ene", true, this.zza.zzj);
        zzfic.zzf(r11, "rafmt", "102", this.zza.zzm);
        zzfic.zzf(r11, "rafmt", "103", this.zza.zzn);
        zzfic.zzf(r11, "rafmt", "105", this.zza.zzo);
        zzfic.zzg(r11, "inline_adaptive_slot", true, this.zzi);
        zzfic.zzg(r11, "interscroller_slot", true, this.zza.zzo);
        zzfic.zzc(r11, "format", this.zzb);
        zzfic.zzf(r11, "fluid", "height", this.zzc);
        zzfic.zzf(r11, "sz", this.zzd, !TextUtils.isEmpty(this.zzd));
        r11.putFloat("u_sd", this.zze);
        r11.putInt("sw", this.zzf);
        r11.putInt("sh", this.zzg);
        zzfic.zzf(r11, "sc", this.zzh, !TextUtils.isEmpty(this.zzh));
        ArrayList<? extends Parcelable> r3 = new ArrayList();
        com.google.android.gms.ads.internal.client.zzq[] r4 = this.zza.zzg;
        if (r4 != null) goto L14;
        Bundle r5 = new Bundle();
        r5.putInt("height", this.zza.zzb);
        r5.putInt("width", this.zza.zze);
        r5.putBoolean("is_fluid_height", this.zza.zzi);
        r3.add(r5);
    L16:
        r11.putParcelableArrayList("valid_ad_sizes", r3);
        return;
    L14:
        if (r1 >= r4.length) goto L16;
        com.google.android.gms.ads.internal.client.zzq r6 = r4[r1];
        Bundle r7 = new Bundle();
        r7.putBoolean("is_fluid_height", r6.zzi);
        r7.putInt("height", r6.zzb);
        r7.putInt("width", r6.zze);
        r3.add(r7);
        r1 = r1 + 1;
        goto L14
    L9:
        r2 = false;
        goto L10
    L5:
        r0 = false;
        goto L6
    }
}
