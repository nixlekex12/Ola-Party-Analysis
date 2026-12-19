package com.google.android.gms.internal.ads;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.formats.NativeAdOptions;
import com.google.android.gms.ads.mediation.NativeMediationAdRequest;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbsl implements NativeMediationAdRequest {
    private final Date zza;
    private final int zzb;
    private final Set zzc;
    private final boolean zzd;
    private final Location zze;
    private final int zzf;
    private final zzbhk zzg;
    private final List zzh;
    private final boolean zzi;
    private final Map zzj;
    private final String zzk;

    public zzbsl(@Nullable Date r1, int r2, @Nullable Set r3, @Nullable Location r4, boolean r5, int r6, zzbhk r7, List r8, boolean r9, int r10, String r11) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zze = r4;
        this.zzd = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzi = r9;
        this.zzk = r11;
        this.zzh = new ArrayList();
        this.zzj = new HashMap();
        if (r8 == null) goto L19;
        Iterator r12 = r8.iterator();
    L6:
        if (r12.hasNext() == false) goto L31;
        String r13 = (String) r12.next();
        if (r13.startsWith("custom:") == true) goto L9;
        this.zzh.add(r13);
        goto L6
    L9:
        String[] r14 = r13.split(":", 3);
        if (r14.length != 3) goto L6;
        if ("true".equals(r14[2]) == true) goto L13;
        if ("false".equals(r14[2]) == false) goto L6;
        Map r15 = this.zzj;
        String r16 = r14[1];
        Boolean r17 = Boolean.FALSE;
    L14:
        r15.put(r16, r17);
        goto L6
    L13:
        r15 = this.zzj;
        r16 = r14[1];
        r17 = Boolean.TRUE;
        goto L14
    L31:
        return;
    }

    @Override // com.google.android.gms.ads.mediation.NativeMediationAdRequest
    public final float getAdVolume() {
        return com.google.android.gms.ads.internal.client.zzej.zzf().zza();
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    @Deprecated
    public final Date getBirthday() {
        return this.zza;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    @Deprecated
    public final int getGender() {
        return this.zzb;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final Set<String> getKeywords() {
        return this.zzc;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final Location getLocation() {
        return this.zze;
    }

    @Override // com.google.android.gms.ads.mediation.NativeMediationAdRequest
    public final NativeAdOptions getNativeAdOptions() {
        NativeAdOptions.Builder r0 = new NativeAdOptions.Builder();
        zzbhk r1 = this.zzg;
        if (r1 == null) goto L18;
        int r2 = r1.zza;
        if (r2 != 2) goto L8;
    L16:
        r0.setAdChoicesPlacement(r1.zze);
    L17:
        r0.setReturnUrlsForImageAssets(r1.zzb);
        r0.setImageOrientation(r1.zzc);
        r0.setRequestMultipleImages(r1.zzd);
        goto L18
    L8:
        if (r2 != 3) goto L10;
    L13:
        com.google.android.gms.ads.internal.client.zzfk r3 = r1.zzf;
        if (r3 == null) goto L16;
        r0.setVideoOptions(new VideoOptions(r3));
        goto L16
    L10:
        if (r2 != 4) goto L17;
        r0.setRequestCustomMuteThisAd(r1.zzg);
        r0.setMediaAspectRatio(r1.zzh);
    L18:
        return r0.build();
    }

    @Override // com.google.android.gms.ads.mediation.NativeMediationAdRequest
    @NonNull
    public final com.google.android.gms.ads.nativead.NativeAdOptions getNativeAdRequestOptions() {
        return zzbhk.zza(this.zzg);
    }

    @Override // com.google.android.gms.ads.mediation.NativeMediationAdRequest
    public final boolean isAdMuted() {
        return com.google.android.gms.ads.internal.client.zzej.zzf().zzw();
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    @Deprecated
    public final boolean isDesignedForFamilies() {
        return this.zzi;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final boolean isTesting() {
        return this.zzd;
    }

    @Override // com.google.android.gms.ads.mediation.NativeMediationAdRequest
    public final boolean isUnifiedNativeAdRequested() {
        if (this.zzh.contains("6") == false) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final int taggedForChildDirectedTreatment() {
        return this.zzf;
    }

    @Override // com.google.android.gms.ads.mediation.NativeMediationAdRequest
    public final Map zza() {
        return this.zzj;
    }

    @Override // com.google.android.gms.ads.mediation.NativeMediationAdRequest
    public final boolean zzb() {
        if (this.zzh.contains("3") == false) goto L6;
        return true;
    L6:
        return false;
    }
}
