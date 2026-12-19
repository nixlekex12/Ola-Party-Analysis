package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.mediation.NetworkExtras;
import com.google.android.gms.ads.search.SearchAdRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdx {
    private final String zza;
    private final List zzb;
    private final Set zzc;
    private final Bundle zzd;
    private final Map zze;
    private final String zzf;
    private final String zzg;

    @Nullable
    @NotOnlyInitialized
    private final SearchAdRequest zzh;
    private final int zzi;
    private final Set zzj;
    private final Bundle zzk;
    private final Set zzl;
    private final boolean zzm;
    private final String zzn;
    private final int zzo;
    private final long zzp;

    public zzdx(zzdw r3, @Nullable SearchAdRequest r4) {
        this.zzp = System.currentTimeMillis();
        this.zza = zzdw.zzf(r3);
        this.zzb = zzdw.zzm(r3);
        this.zzc = Collections.unmodifiableSet(zzdw.zzk(r3));
        this.zzd = zzdw.zzd(r3);
        this.zze = Collections.unmodifiableMap(zzdw.zzi(r3));
        this.zzf = zzdw.zzg(r3);
        this.zzg = zzdw.zzh(r3);
        this.zzh = r4;
        this.zzi = zzdw.zzb(r3);
        this.zzj = Collections.unmodifiableSet(zzdw.zzl(r3));
        this.zzk = zzdw.zzc(r3);
        this.zzl = Collections.unmodifiableSet(zzdw.zzj(r3));
        this.zzm = zzdw.zzD(r3);
        this.zzn = zzdw.zze(r3);
        this.zzo = zzdw.zza(r3);
    }

    public final int zza() {
        return this.zzo;
    }

    public final int zzb() {
        return this.zzi;
    }

    public final long zzc() {
        return this.zzp;
    }

    @Nullable
    public final Bundle zzd(Class r3) {
        Bundle r0 = this.zzd.getBundle("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter");
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getBundle(r3.getName());
    }

    public final Bundle zze() {
        return this.zzk;
    }

    @Nullable
    public final Bundle zzf(Class r2) {
        return this.zzd.getBundle(r2.getName());
    }

    public final Bundle zzg() {
        return this.zzd;
    }

    @Nullable
    @Deprecated
    public final NetworkExtras zzh(Class r2) {
        return (NetworkExtras) this.zze.get(r2);
    }

    @Nullable
    public final SearchAdRequest zzi() {
        return this.zzh;
    }

    @Nullable
    public final String zzj() {
        return this.zzn;
    }

    public final String zzk() {
        return this.zza;
    }

    public final String zzl() {
        return this.zzf;
    }

    public final String zzm() {
        return this.zzg;
    }

    public final List zzn() {
        return new ArrayList(this.zzb);
    }

    public final Set zzo() {
        return this.zzl;
    }

    public final Set zzp() {
        return this.zzc;
    }

    @Deprecated
    public final boolean zzq() {
        return this.zzm;
    }

    public final boolean zzr(Context r3) {
        RequestConfiguration r0 = zzej.zzf().zzc();
        zzay.zzb();
        Set r1 = this.zzj;
        String r4 = com.google.android.gms.ads.internal.util.client.zzf.zzz(r3);
        if (r1.contains(r4) == false) goto L5;
        return true;
    L5:
        if (r0.getTestDeviceIds().contains(r4) == true) goto L11;
        return false;
    L11:
        return true;
    }
}
