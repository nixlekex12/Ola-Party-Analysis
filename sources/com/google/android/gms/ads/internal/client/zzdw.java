package com.google.android.gms.ads.internal.client;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.mediation.NetworkExtras;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdw {
    private final HashSet zza;
    private final Bundle zzb;
    private final HashMap zzc;
    private final HashSet zzd;
    private final Bundle zze;
    private final HashSet zzf;
    private String zzg;
    private final List zzh;
    private String zzi;
    private String zzj;
    private int zzk;
    private boolean zzl;
    private String zzm;
    private int zzn;

    public zzdw() {
        this.zza = new HashSet();
        this.zzb = new Bundle();
        this.zzc = new HashMap();
        this.zzd = new HashSet();
        this.zze = new Bundle();
        this.zzf = new HashSet();
        this.zzh = new ArrayList();
        this.zzk = -1;
        this.zzn = 60000;
    }

    static /* bridge */ /* synthetic */ boolean zzD(zzdw r0) {
        return r0.zzl;
    }

    static /* bridge */ /* synthetic */ int zza(zzdw r0) {
        return r0.zzn;
    }

    static /* bridge */ /* synthetic */ int zzb(zzdw r0) {
        return r0.zzk;
    }

    static /* bridge */ /* synthetic */ Bundle zzc(zzdw r0) {
        return r0.zze;
    }

    static /* bridge */ /* synthetic */ Bundle zzd(zzdw r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ String zze(zzdw r0) {
        return r0.zzm;
    }

    static /* bridge */ /* synthetic */ String zzf(zzdw r0) {
        return r0.zzg;
    }

    static /* bridge */ /* synthetic */ String zzg(zzdw r0) {
        return r0.zzi;
    }

    static /* bridge */ /* synthetic */ String zzh(zzdw r0) {
        return r0.zzj;
    }

    static /* bridge */ /* synthetic */ HashMap zzi(zzdw r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ HashSet zzj(zzdw r0) {
        return r0.zzf;
    }

    static /* bridge */ /* synthetic */ HashSet zzk(zzdw r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ HashSet zzl(zzdw r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ List zzm(zzdw r0) {
        return r0.zzh;
    }

    public final void zzA(String r1) {
        this.zzi = r1;
    }

    public final void zzB(String r1) {
        this.zzj = r1;
    }

    @Deprecated
    public final void zzC(boolean r1) {
        this.zzk = r1 ? 1 : 0;
    }

    public final void zzn(String r2) {
        this.zzf.add(r2);
    }

    public final void zzo(Class r4, Bundle r5) {
        if (this.zzb.getBundle("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter") != null) goto L5;
        this.zzb.putBundle("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter", new Bundle());
    L5:
        Bundle r0 = this.zzb.getBundle("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter");
        Preconditions.checkNotNull(r0);
        r0.putBundle(r4.getName(), r5);
    }

    public final void zzp(String r2, String r3) {
        this.zze.putString(r2, r3);
    }

    public final void zzq(String r2) {
        this.zza.add(r2);
    }

    public final void zzr(Class r2, @Nullable Bundle r3) {
        this.zzb.putBundle(r2.getName(), r3);
    }

    @Deprecated
    public final void zzs(NetworkExtras r3) {
        this.zzc.put(r3.getClass(), r3);
    }

    public final void zzt(String r2) {
        this.zzd.add(r2);
    }

    public final void zzu(String r2) {
        this.zzd.remove("B3EEABB8EE11C2BE770B684D95219ECB");
    }

    public final void zzv(String r1) {
        this.zzm = r1;
    }

    public final void zzw(String r1) {
        this.zzg = r1;
    }

    public final void zzx(int r1) {
        this.zzn = r1;
    }

    @Deprecated
    public final void zzy(boolean r1) {
        this.zzl = r1;
    }

    public final void zzz(List r3) {
        this.zzh.clear();
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        String r0 = (String) r4.next();
        if (TextUtils.isEmpty(r0) == true) goto L7;
        this.zzh.add(r0);
        goto L4
    L7:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("neighboring content URL should not be null or empty");
        goto L4
    }
}
