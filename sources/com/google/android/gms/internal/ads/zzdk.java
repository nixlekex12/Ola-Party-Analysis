package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Looper;
import android.view.accessibility.CaptioningManager;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class zzdk {
    private final int zza;
    private final int zzb;
    private final int zzc;
    private final int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private final zzgbc zzh;
    private final zzgbc zzi;
    private final int zzj;
    private final int zzk;
    private final zzgbc zzl;
    private final zzdj zzm;
    private zzgbc zzn;
    private int zzo;
    private final HashMap zzp;
    private final HashSet zzq;

    @Deprecated
    public zzdk() {
        this.zza = Integer.MAX_VALUE;
        this.zzb = Integer.MAX_VALUE;
        this.zzc = Integer.MAX_VALUE;
        this.zzd = Integer.MAX_VALUE;
        this.zze = Integer.MAX_VALUE;
        this.zzf = Integer.MAX_VALUE;
        this.zzg = true;
        this.zzh = zzgbc.zzm();
        this.zzi = zzgbc.zzm();
        this.zzj = Integer.MAX_VALUE;
        this.zzk = Integer.MAX_VALUE;
        this.zzl = zzgbc.zzm();
        this.zzm = zzdj.zza;
        this.zzn = zzgbc.zzm();
        this.zzo = 0;
        this.zzp = new HashMap();
        this.zzq = new HashSet();
    }

    protected zzdk(zzdl r3) {
        this.zza = Integer.MAX_VALUE;
        this.zzb = Integer.MAX_VALUE;
        this.zzc = Integer.MAX_VALUE;
        this.zzd = Integer.MAX_VALUE;
        this.zze = r3.zzl;
        this.zzf = r3.zzm;
        this.zzg = r3.zzn;
        this.zzh = r3.zzo;
        this.zzi = r3.zzq;
        this.zzj = Integer.MAX_VALUE;
        this.zzk = Integer.MAX_VALUE;
        this.zzl = r3.zzu;
        this.zzm = r3.zzv;
        this.zzn = r3.zzw;
        this.zzo = r3.zzx;
        this.zzq = new HashSet(r3.zzE);
        this.zzp = new HashMap(r3.zzD);
    }

    static /* bridge */ /* synthetic */ int zza(zzdk r0) {
        return r0.zzo;
    }

    static /* bridge */ /* synthetic */ int zzb(zzdk r0) {
        return r0.zzf;
    }

    static /* bridge */ /* synthetic */ int zzc(zzdk r0) {
        return r0.zze;
    }

    static /* bridge */ /* synthetic */ zzdj zzd(zzdk r0) {
        return r0.zzm;
    }

    static /* bridge */ /* synthetic */ zzgbc zzg(zzdk r0) {
        return r0.zzi;
    }

    static /* bridge */ /* synthetic */ zzgbc zzh(zzdk r0) {
        return r0.zzl;
    }

    static /* bridge */ /* synthetic */ zzgbc zzi(zzdk r0) {
        return r0.zzn;
    }

    static /* bridge */ /* synthetic */ zzgbc zzj(zzdk r0) {
        return r0.zzh;
    }

    static /* bridge */ /* synthetic */ HashMap zzk(zzdk r0) {
        return r0.zzp;
    }

    static /* bridge */ /* synthetic */ HashSet zzl(zzdk r0) {
        return r0.zzq;
    }

    static /* bridge */ /* synthetic */ boolean zzm(zzdk r0) {
        return r0.zzg;
    }

    public final zzdk zze(Context r3) {
        if (zzgd.zza < 23) goto L5;
    L6:
        CaptioningManager r4 = (CaptioningManager) r3.getSystemService("captioning");
        if (r4 != null) goto L9;
    L14:
        return this;
    L9:
        if (r4.isEnabled() == false) goto L14;
        this.zzo = 1088;
        Locale r5 = r4.getLocale();
        if (r5 == null) goto L14;
        this.zzn = zzgbc.zzn(r5.toLanguageTag());
        goto L14
    L5:
        if (Looper.myLooper() == null) goto L14;
        goto L6
    }

    public final zzdk zzf(int r1, int r2, boolean r3) {
        this.zze = r1;
        this.zzf = r2;
        this.zzg = true;
        return this;
    }
}
