package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.MediaContent;
import com.google.android.gms.ads.MuteThisAdListener;
import com.google.android.gms.ads.MuteThisAdReason;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.nativead.NativeAd;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbuo extends NativeAd {
    private final zzbjs zza;
    private final List zzb;

    @Nullable
    private final zzbun zzc;

    @Nullable
    private final NativeAd.AdChoicesInfo zzd;
    private final List zze;

    public zzbuo(zzbjs r6) {
        this.zzb = new ArrayList();
        this.zze = new ArrayList();
        this.zza = r6;
        zzbul r1 = null;
        List r7 = r6.zzu();     // Catch: RemoteException -> L15
        if (r7 == null) goto L53;
        Iterator r8 = r7.iterator();     // Catch: RemoteException -> L15
    L6:
        if (r8.hasNext() == false) goto L53;
        Object r2 = r8.next();     // Catch: RemoteException -> L15
        if ((r2 instanceof IBinder) == false) goto L11;
        zzbhv r3 = zzbhu.zzg((IBinder) r2);     // Catch: RemoteException -> L15
    L12:
        if (r3 == null) goto L6;
        this.zzb.add(new zzbun(r3));     // Catch: RemoteException -> L15
        goto L6
    L11:
        r3 = null;
    L53:
        List r9 = this.zza.zzv();     // Catch: RemoteException -> L29
        if (r9 == null) goto L49;
        Iterator r10 = r9.iterator();     // Catch: RemoteException -> L29
    L20:
        if (r10.hasNext() == false) goto L49;
        Object r4 = r10.next();     // Catch: RemoteException -> L29
        if ((r4 instanceof IBinder) == false) goto L25;
        com.google.android.gms.ads.internal.client.zzcw r5 = com.google.android.gms.ads.internal.client.zzcv.zzb((IBinder) r4);     // Catch: RemoteException -> L29
    L26:
        if (r5 == null) goto L20;
        this.zze.add(new com.google.android.gms.ads.internal.client.zzcx(r5));     // Catch: RemoteException -> L29
        goto L20
    L25:
        r5 = null;
    L49:
        zzbhv r11 = this.zza.zzk();     // Catch: RemoteException -> L35
        if (r11 == null) goto L37;
        zzbun r12 = new zzbun(r11);     // Catch: RemoteException -> L35
    L38:
        this.zzc = r12;
    L43:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    L45:
        this.zzd = r1;
        return;
    L40:
        if (this.zza.zzi() == null) goto L45;
        r1 = new zzbul(this.zza.zzi());     // Catch: RemoteException -> L43
    L37:
        r12 = null;
    L35:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    L29:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    L15:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        goto L53
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final void cancelUnconfirmedClick() {
        this.zza.zzw();     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Failed to cancelUnconfirmedClick", e);
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final void destroy() {
        this.zza.zzx();     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final void enableCustomClickGesture() {
        this.zza.zzC();     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    @Nullable
    public final NativeAd.AdChoicesInfo getAdChoicesInfo() {
        return this.zzd;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    @Nullable
    public final String getAdvertiser() {
        return this.zza.zzn();
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return null;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    @Nullable
    public final String getBody() {
        return this.zza.zzo();
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return null;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    @Nullable
    public final String getCallToAction() {
        return this.zza.zzp();
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return null;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final Bundle getExtras() {
        Bundle r0 = this.zza.zzf();     // Catch: RemoteException -> L5
        if (r0 == null) goto L8;
        return r0;
    L8:
        return new Bundle();
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        goto L8
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    @Nullable
    public final String getHeadline() {
        return this.zza.zzq();
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return null;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    @Nullable
    public final NativeAd.Image getIcon() {
        return this.zzc;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final List<NativeAd.Image> getImages() {
        return this.zzb;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    @Nullable
    public final MediaContent getMediaContent() {
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    L9:
        return null;
    L4:
        if (this.zza.zzj() == null) goto L9;
        return new com.google.android.gms.ads.internal.client.zzep(this.zza.zzj(), null);
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final List<MuteThisAdReason> getMuteThisAdReasons() {
        return this.zze;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    @Nullable
    public final String getPrice() {
        return this.zza.zzs();
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return null;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    @Nullable
    public final ResponseInfo getResponseInfo() {
        com.google.android.gms.ads.internal.client.zzdn r0 = this.zza.zzg();     // Catch: RemoteException -> L4
    L7:
        return ResponseInfo.zza(r0);
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        r0 = null;
        goto L7
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    @Nullable
    public final Double getStarRating() {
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

    @Override // com.google.android.gms.ads.nativead.NativeAd
    @Nullable
    public final String getStore() {
        return this.zza.zzt();
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return null;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final boolean isCustomClickGestureEnabled() {
        return this.zza.zzG();
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return false;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final boolean isCustomMuteThisAdEnabled() {
        return this.zza.zzH();
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return false;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final void muteThisAd(MuteThisAdReason r3) {
        if (this.zza.zzH() == false) goto L17;
        if (r3 != null) goto L10;
        this.zza.zzy(null);     // Catch: RemoteException -> L19
        return;
    L10:
        if ((r3 instanceof com.google.android.gms.ads.internal.client.zzcx) == false) goto L13;
        this.zza.zzy(((com.google.android.gms.ads.internal.client.zzcx) r3).zza());     // Catch: RemoteException -> L19
        return;
    L13:
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Use mute reason from UnifiedNativeAd.getMuteThisAdReasons() or null");     // Catch: RemoteException -> L19
        return;
    L17:
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Ad is not custom mute enabled");     // Catch: RemoteException -> L19
        return;
    L15:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);     // Catch: RemoteException -> L19
    L19:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final void performClick(Bundle r2) {
        this.zza.zzz(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final void recordCustomClickGesture() {
        this.zza.zzA();     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final boolean recordImpression(Bundle r2) {
        return this.zza.zzI(r2);
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return false;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final void reportTouchEvent(Bundle r2) {
        this.zza.zzB(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final void setMuteThisAdListener(MuteThisAdListener r3) {
        this.zza.zzD(new com.google.android.gms.ads.internal.client.zzct(r3));     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final void setOnPaidEventListener(@Nullable OnPaidEventListener r3) {
        this.zza.zzE(new com.google.android.gms.ads.internal.client.zzfe(r3));     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Failed to setOnPaidEventListener", e);
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final void setUnconfirmedClickListener(NativeAd.UnconfirmedClickListener r3) {
        this.zza.zzF(new zzbuw(r3));     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Failed to setUnconfirmedClickListener", e);
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    @Nullable
    protected final /* bridge */ /* synthetic */ Object zza() {
        return this.zza.zzm();
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return null;
    }
}
