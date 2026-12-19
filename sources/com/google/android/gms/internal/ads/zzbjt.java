package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.formats.UnifiedNativeAd;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbjt extends UnifiedNativeAd {
    private final zzbjs zza;
    private final List zzb;
    private final zzbhw zzc;
    private final VideoController zzd;
    private final NativeAd.AdChoicesInfo zze;
    private final List zzf;

    public zzbjt(zzbjs r6) {
        this.zzb = new ArrayList();
        this.zzd = new VideoController();
        this.zzf = new ArrayList();
        this.zza = r6;
        zzbhp r1 = null;
        List r7 = r6.zzu();     // Catch: RemoteException -> L21
        if (r7 == null) goto L57;
        Iterator r8 = r7.iterator();     // Catch: RemoteException -> L21
    L6:
        if (r8.hasNext() == false) goto L57;
        Object r2 = r8.next();     // Catch: RemoteException -> L21
        if ((r2 instanceof IBinder) == false) goto L17;
        IBinder r3 = (IBinder) r2;     // Catch: RemoteException -> L21
        if (r3 == null) goto L17;
        IInterface r4 = r3.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");     // Catch: RemoteException -> L21
        if ((r4 instanceof zzbhv) == false) goto L16;
        zzbhv r5 = (zzbhv) r4;     // Catch: RemoteException -> L21
    L18:
        if (r5 == null) goto L6;
        this.zzb.add(new zzbhw(r5));     // Catch: RemoteException -> L21
        goto L6
    L16:
        r5 = new zzbht(r3);     // Catch: RemoteException -> L21
    L17:
        r5 = null;
    L57:
        List r9 = this.zza.zzv();     // Catch: RemoteException -> L35
        if (r9 == null) goto L53;
        Iterator r10 = r9.iterator();     // Catch: RemoteException -> L35
    L26:
        if (r10.hasNext() == false) goto L53;
        Object r11 = r10.next();     // Catch: RemoteException -> L35
        if ((r11 instanceof IBinder) == false) goto L31;
        com.google.android.gms.ads.internal.client.zzcw r12 = com.google.android.gms.ads.internal.client.zzcv.zzb((IBinder) r11);     // Catch: RemoteException -> L35
    L32:
        if (r12 == null) goto L26;
        this.zzf.add(new com.google.android.gms.ads.internal.client.zzcx(r12));     // Catch: RemoteException -> L35
        goto L26
    L31:
        r12 = null;
    L53:
        zzbhv r13 = this.zza.zzk();     // Catch: RemoteException -> L41
        if (r13 == null) goto L43;
        zzbhw r14 = new zzbhw(r13);     // Catch: RemoteException -> L41
    L44:
        this.zzc = r14;
    L49:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    L51:
        this.zze = r1;
        return;
    L46:
        if (this.zza.zzi() == null) goto L51;
        r1 = new zzbhp(this.zza.zzi());     // Catch: RemoteException -> L49
    L43:
        r14 = null;
    L41:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    L35:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    L21:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        goto L57
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    public final void performClick(Bundle r2) {
        this.zza.zzz(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    public final boolean recordImpression(Bundle r2) {
        return this.zza.zzI(r2);
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return false;
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    public final void reportTouchEvent(Bundle r2) {
        this.zza.zzB(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    public final VideoController zza() {
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Exception occurred while getting video controller", e);
    L9:
        return this.zzd;
    L3:
        if (this.zza.zzh() == null) goto L9;
        this.zzd.zzb(this.zza.zzh());     // Catch: RemoteException -> L6
        goto L9
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    public final NativeAd.Image zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    @Nullable
    public final Double zzc() {
        double r1 = this.zza.zze();     // Catch: RemoteException -> L8
        if (r1 == (-1.0d)) goto L13;
        return Double.valueOf(r1);
    L13:
        return null;
    L8:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return null;
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    @Nullable
    public final Object zzd() {
        IObjectWrapper r0 = this.zza.zzl();     // Catch: RemoteException -> L6
        if (r0 == null) goto L12;
        return ObjectWrapper.unwrap(r0);
    L12:
        return null;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return null;
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    @Nullable
    public final String zze() {
        return this.zza.zzn();
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return null;
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    @Nullable
    public final String zzf() {
        return this.zza.zzo();
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return null;
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    @Nullable
    public final String zzg() {
        return this.zza.zzp();
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return null;
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    @Nullable
    public final String zzh() {
        return this.zza.zzq();
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return null;
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    @Nullable
    public final String zzi() {
        return this.zza.zzs();
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return null;
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    @Nullable
    public final String zzj() {
        return this.zza.zzt();
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return null;
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    public final List zzk() {
        return this.zzb;
    }
}
