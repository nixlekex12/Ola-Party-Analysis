package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.formats.AdManagerAdViewOptions;
import com.google.android.gms.ads.formats.NativeAdOptions;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfho {

    @Nullable
    public final com.google.android.gms.ads.internal.client.zzfk zza;

    @Nullable
    public final zzbnz zzb;

    @Nullable
    public final zzepc zzc;
    public final com.google.android.gms.ads.internal.client.zzl zzd;
    public final com.google.android.gms.ads.internal.client.zzq zze;
    public final String zzf;
    public final ArrayList zzg;
    public final ArrayList zzh;
    public final zzbhk zzi;
    public final com.google.android.gms.ads.internal.client.zzw zzj;
    public final int zzk;
    public final AdManagerAdViewOptions zzl;
    public final PublisherAdViewOptions zzm;
    public final com.google.android.gms.ads.internal.client.zzcb zzn;
    public final zzfhb zzo;
    public final boolean zzp;
    public final boolean zzq;
    public final boolean zzr;
    public final Bundle zzs;

    @Nullable
    public final com.google.android.gms.ads.internal.client.zzcf zzt;

    /* synthetic */ zzfho(zzfhm r33, zzfhn r34) {
        this.zze = zzfhm.zzg(r33);
        this.zzf = zzfhm.zzK(r33);
        this.zzt = zzfhm.zzT(r33);
        int r3 = zzfhm.zze(r33).zza;
        long r4 = zzfhm.zze(r33).zzb;
        Bundle r6 = zzfhm.zze(r33).zzc;
        int r7 = zzfhm.zze(r33).zzd;
        List r8 = zzfhm.zze(r33).zze;
        boolean r9 = zzfhm.zze(r33).zzf;
        int r10 = zzfhm.zze(r33).zzg;
        boolean r11 = true;
        if (zzfhm.zze(r33).zzh == false) goto L5;
    L8:
        this.zzd = new com.google.android.gms.ads.internal.client.zzl(r3, r4, r6, r7, r8, r9, r10, r11, zzfhm.zze(r33).zzi, zzfhm.zze(r33).zzj, zzfhm.zze(r33).zzk, zzfhm.zze(r33).zzl, zzfhm.zze(r33).zzm, zzfhm.zze(r33).zzn, zzfhm.zze(r33).zzo, zzfhm.zze(r33).zzp, zzfhm.zze(r33).zzq, zzfhm.zze(r33).zzr, zzfhm.zze(r33).zzs, zzfhm.zze(r33).zzt, zzfhm.zze(r33).zzu, zzfhm.zze(r33).zzv, com.google.android.gms.ads.internal.util.zzt.zza(zzfhm.zze(r33).zzw), zzfhm.zze(r33).zzx, zzfhm.zze(r33).zzy, zzfhm.zze(r33).zzz);
        if (zzfhm.zzk(r33) == null) goto L12;
        com.google.android.gms.ads.internal.client.zzfk r1 = zzfhm.zzk(r33);
    L15:
        this.zza = r1;
        this.zzg = zzfhm.zzM(r33);
        this.zzh = zzfhm.zzN(r33);
        if (zzfhm.zzM(r33) != null) goto L19;
        zzbhk r2 = null;
    L22:
        this.zzi = r2;
        this.zzj = zzfhm.zzi(r33);
        this.zzk = zzfhm.zza(r33);
        this.zzl = zzfhm.zzc(r33);
        this.zzm = zzfhm.zzd(r33);
        this.zzn = zzfhm.zzj(r33);
        this.zzb = zzfhm.zzm(r33);
        this.zzo = new zzfhb(zzfhm.zzo(r33), null);
        this.zzp = zzfhm.zzO(r33);
        this.zzq = zzfhm.zzP(r33);
        this.zzc = zzfhm.zzn(r33);
        this.zzr = zzfhm.zzQ(r33);
        this.zzs = zzfhm.zzb(r33);
        return;
    L19:
        if (zzfhm.zzl(r33) != null) goto L21;
        r2 = new zzbhk(new NativeAdOptions.Builder().build());
        goto L22
    L21:
        r2 = zzfhm.zzl(r33);
        goto L22
    L12:
        if (zzfhm.zzl(r33) == null) goto L14;
        r1 = zzfhm.zzl(r33).zzf;
        goto L15
    L14:
        r1 = null;
        goto L15
    L5:
        if (zzfhm.zzR(r33) == true) goto L8;
        r11 = false;
        goto L8
    }

    @Nullable
    public final zzbjm zza() {
        PublisherAdViewOptions r0 = this.zzm;
        if (r0 == null) goto L5;
    L9:
        if (r0 == null) goto L13;
        return r0.zzb();
    L13:
        return this.zzl.zza();
    L5:
        if (this.zzl != null) goto L9;
        return null;
    }

    public final boolean zzb() {
        zzbeg r0 = zzbep.zzde;
        String r1 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0);
        return this.zzf.matches(r1);
    }
}
