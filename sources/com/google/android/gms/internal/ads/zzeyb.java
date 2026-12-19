package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzeyb implements zzexv {
    public final boolean zza;
    public final boolean zzb;
    public final String zzc;
    public final boolean zzd;
    public final boolean zze;
    public final boolean zzf;
    public final String zzg;
    public final ArrayList zzh;

    @Nullable
    public final String zzi;

    @Nullable
    public final String zzj;
    public final String zzk;
    public final boolean zzl;
    public final String zzm;
    public final long zzn;
    public final boolean zzo;

    @Nullable
    public final String zzp;
    public final int zzq;

    public zzeyb(boolean r4, boolean r5, String r6, boolean r7, boolean r8, boolean r9, String r10, ArrayList r11, @Nullable String r12, @Nullable String r13, String r14, boolean r15, String r16, long r17, boolean r19, @Nullable String r20, int r21) {
        this.zza = r4;
        this.zzb = r5;
        this.zzc = r6;
        this.zzd = r7;
        this.zze = r8;
        this.zzf = r9;
        this.zzg = r10;
        this.zzh = r11;
        this.zzi = r12;
        this.zzj = r13;
        this.zzk = r14;
        this.zzl = r15;
        this.zzm = r16;
        this.zzn = r17;
        this.zzo = r19;
        this.zzp = r20;
        this.zzq = r21;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r5) {
        Bundle r6 = (Bundle) r5;
        r6.putBoolean("cog", this.zza);
        r6.putBoolean("coh", this.zzb);
        r6.putString("gl", this.zzc);
        r6.putBoolean("simulator", this.zzd);
        r6.putBoolean("is_latchsky", this.zze);
        r6.putInt("build_api_level", this.zzq);
        zzbeg r0 = zzbep.zzkY;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
        r6.putBoolean("is_sidewinder", this.zzf);
    L5:
        r6.putString("hl", this.zzg);
        if (this.zzh.isEmpty() == true) goto L8;
        r6.putStringArrayList("hl_list", this.zzh);
    L8:
        r6.putString("mv", this.zzi);
        r6.putString("submodel", this.zzm);
        Bundle r1 = zzfic.zza(r6, "device");
        r6.putBundle("device", r1);
        r1.putString("build", this.zzk);
        r1.putLong("remaining_data_partition_space", this.zzn);
        Bundle r2 = zzfic.zza(r1, "browser");
        r1.putBundle("browser", r2);
        r2.putBoolean("is_browser_custom_tabs_capable", this.zzl);
        if (TextUtils.isEmpty(this.zzj) == true) goto L11;
        Bundle r3 = zzfic.zza(r1, "play_store");
        r1.putBundle("play_store", r3);
        r3.putString("package_version", this.zzj);
    L11:
        zzbeg r4 = zzbep.zzlq;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).booleanValue() == false) goto L15;
        r6.putBoolean("is_bstar", this.zzo);
    L15:
        if (TextUtils.isEmpty(this.zzp) == true) goto L17;
        r6.putString("v_unity", this.zzp);
    L17:
        zzbeg r7 = zzbep.zzlj;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7)).booleanValue() == false) goto L21;
        zzbeg r8 = zzbep.zzlg;
        zzfic.zzg(r6, "gotmt_l", true, ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r8)).booleanValue());
        zzbeg r9 = zzbep.zzlf;
        zzfic.zzg(r6, "gotmt_i", true, ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r9)).booleanValue());
        return;
    }
}
