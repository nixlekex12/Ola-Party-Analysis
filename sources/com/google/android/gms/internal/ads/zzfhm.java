package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.formats.AdManagerAdViewOptions;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfhm {
    private com.google.android.gms.ads.internal.client.zzl zza;
    private com.google.android.gms.ads.internal.client.zzq zzb;
    private String zzc;
    private com.google.android.gms.ads.internal.client.zzfk zzd;
    private boolean zze;
    private ArrayList zzf;
    private ArrayList zzg;
    private zzbhk zzh;
    private com.google.android.gms.ads.internal.client.zzw zzi;
    private AdManagerAdViewOptions zzj;
    private PublisherAdViewOptions zzk;

    @Nullable
    private com.google.android.gms.ads.internal.client.zzcb zzl;
    private int zzm;
    private zzbnz zzn;
    private final zzfgz zzo;
    private boolean zzp;
    private boolean zzq;

    @Nullable
    private zzepc zzr;
    private boolean zzs;
    private Bundle zzt;
    private com.google.android.gms.ads.internal.client.zzcf zzu;

    public zzfhm() {
        this.zzm = 1;
        this.zzo = new zzfgz();
        this.zzp = false;
        this.zzq = false;
        this.zzs = false;
    }

    static /* bridge */ /* synthetic */ String zzK(zzfhm r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ ArrayList zzM(zzfhm r0) {
        return r0.zzf;
    }

    static /* bridge */ /* synthetic */ ArrayList zzN(zzfhm r0) {
        return r0.zzg;
    }

    static /* bridge */ /* synthetic */ boolean zzO(zzfhm r0) {
        return r0.zzp;
    }

    static /* bridge */ /* synthetic */ boolean zzP(zzfhm r0) {
        return r0.zzq;
    }

    static /* bridge */ /* synthetic */ boolean zzQ(zzfhm r0) {
        return r0.zzs;
    }

    static /* bridge */ /* synthetic */ boolean zzR(zzfhm r0) {
        return r0.zze;
    }

    static /* bridge */ /* synthetic */ com.google.android.gms.ads.internal.client.zzcf zzT(zzfhm r0) {
        return r0.zzu;
    }

    static /* bridge */ /* synthetic */ int zza(zzfhm r0) {
        return r0.zzm;
    }

    static /* bridge */ /* synthetic */ Bundle zzb(zzfhm r0) {
        return r0.zzt;
    }

    static /* bridge */ /* synthetic */ AdManagerAdViewOptions zzc(zzfhm r0) {
        return r0.zzj;
    }

    static /* bridge */ /* synthetic */ PublisherAdViewOptions zzd(zzfhm r0) {
        return r0.zzk;
    }

    static /* bridge */ /* synthetic */ com.google.android.gms.ads.internal.client.zzl zze(zzfhm r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ com.google.android.gms.ads.internal.client.zzq zzg(zzfhm r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ com.google.android.gms.ads.internal.client.zzw zzi(zzfhm r0) {
        return r0.zzi;
    }

    static /* bridge */ /* synthetic */ com.google.android.gms.ads.internal.client.zzcb zzj(zzfhm r0) {
        return r0.zzl;
    }

    static /* bridge */ /* synthetic */ com.google.android.gms.ads.internal.client.zzfk zzk(zzfhm r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ zzbhk zzl(zzfhm r0) {
        return r0.zzh;
    }

    static /* bridge */ /* synthetic */ zzbnz zzm(zzfhm r0) {
        return r0.zzn;
    }

    static /* bridge */ /* synthetic */ zzepc zzn(zzfhm r0) {
        return r0.zzr;
    }

    static /* bridge */ /* synthetic */ zzfgz zzo(zzfhm r0) {
        return r0.zzo;
    }

    public final zzfhm zzA(Bundle r1) {
        this.zzt = r1;
        return this;
    }

    public final zzfhm zzB(boolean r1) {
        this.zze = r1;
        return this;
    }

    public final zzfhm zzC(int r1) {
        this.zzm = r1;
        return this;
    }

    public final zzfhm zzD(zzbhk r1) {
        this.zzh = r1;
        return this;
    }

    public final zzfhm zzE(ArrayList r1) {
        this.zzf = r1;
        return this;
    }

    public final zzfhm zzF(ArrayList r1) {
        this.zzg = r1;
        return this;
    }

    public final zzfhm zzG(PublisherAdViewOptions r2) {
        this.zzk = r2;
        if (r2 == null) goto L5;
        this.zze = r2.zzc();
        this.zzl = r2.zza();
    L5:
        return this;
    }

    public final zzfhm zzH(com.google.android.gms.ads.internal.client.zzl r1) {
        this.zza = r1;
        return this;
    }

    public final zzfhm zzI(com.google.android.gms.ads.internal.client.zzfk r1) {
        this.zzd = r1;
        return this;
    }

    public final zzfho zzJ() {
        Preconditions.checkNotNull(this.zzc, "ad unit must not be null");
        Preconditions.checkNotNull(this.zzb, "ad size must not be null");
        Preconditions.checkNotNull(this.zza, "ad request must not be null");
        return new zzfho(this, null);
    }

    public final String zzL() {
        return this.zzc;
    }

    public final boolean zzS() {
        return this.zzq;
    }

    public final zzfhm zzU(com.google.android.gms.ads.internal.client.zzcf r1) {
        this.zzu = r1;
        return this;
    }

    public final com.google.android.gms.ads.internal.client.zzl zzf() {
        return this.zza;
    }

    public final com.google.android.gms.ads.internal.client.zzq zzh() {
        return this.zzb;
    }

    public final zzfgz zzp() {
        return this.zzo;
    }

    public final zzfhm zzq(zzfho r3) {
        this.zzo.zza(r3.zzo.zza);
        this.zza = r3.zzd;
        this.zzb = r3.zze;
        this.zzu = r3.zzt;
        this.zzc = r3.zzf;
        this.zzd = r3.zza;
        this.zzf = r3.zzg;
        this.zzg = r3.zzh;
        this.zzh = r3.zzi;
        this.zzi = r3.zzj;
        zzr(r3.zzl);
        zzG(r3.zzm);
        this.zzp = r3.zzp;
        this.zzq = r3.zzq;
        this.zzr = r3.zzc;
        this.zzs = r3.zzr;
        this.zzt = r3.zzs;
        return this;
    }

    public final zzfhm zzr(AdManagerAdViewOptions r1) {
        this.zzj = r1;
        if (r1 == null) goto L5;
        this.zze = r1.getManualImpressionsEnabled();
    L5:
        return this;
    }

    public final zzfhm zzs(com.google.android.gms.ads.internal.client.zzq r1) {
        this.zzb = r1;
        return this;
    }

    public final zzfhm zzt(String r1) {
        this.zzc = r1;
        return this;
    }

    public final zzfhm zzu(com.google.android.gms.ads.internal.client.zzw r1) {
        this.zzi = r1;
        return this;
    }

    public final zzfhm zzv(zzepc r1) {
        this.zzr = r1;
        return this;
    }

    public final zzfhm zzw(zzbnz r3) {
        this.zzn = r3;
        this.zzd = new com.google.android.gms.ads.internal.client.zzfk(false, true, false);
        return this;
    }

    public final zzfhm zzx(boolean r1) {
        this.zzp = r1;
        return this;
    }

    public final zzfhm zzy(boolean r1) {
        this.zzq = r1;
        return this;
    }

    public final zzfhm zzz(boolean r1) {
        this.zzs = true;
        return this;
    }
}
