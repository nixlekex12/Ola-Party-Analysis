package com.google.android.gms.ads.internal.client;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.gms.ads.h5.OnH5AdsEventListener;
import com.google.android.gms.internal.ads.zzbhz;
import com.google.android.gms.internal.ads.zzbif;
import com.google.android.gms.internal.ads.zzbju;
import com.google.android.gms.internal.ads.zzbjv;
import com.google.android.gms.internal.ads.zzbmr;
import com.google.android.gms.internal.ads.zzbrf;
import com.google.android.gms.internal.ads.zzbuz;
import com.google.android.gms.internal.ads.zzbvd;
import com.google.android.gms.internal.ads.zzbvg;
import com.google.android.gms.internal.ads.zzbwl;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.ads.zzbzm;
import com.google.android.gms.internal.ads.zzcbg;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaw {
    private final zzk zza;
    private final zzi zzb;
    private final zzeq zzc;
    private final zzbju zzd;
    private final zzbzm zze;
    private final zzbvd zzf;
    private final zzbjv zzg;
    private zzbwl zzh;

    public zzaw(zzk r1, zzi r2, zzeq r3, zzbju r4, zzbzm r5, zzbvd r6, zzbjv r7) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
    }

    static /* bridge */ /* synthetic */ zzi zza(zzaw r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ zzk zzb(zzaw r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ zzeq zzg(zzaw r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ zzbju zzj(zzaw r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ zzbjv zzk(zzaw r0) {
        return r0.zzg;
    }

    static /* bridge */ /* synthetic */ zzbvd zzn(zzaw r0) {
        return r0.zzf;
    }

    static /* bridge */ /* synthetic */ zzbwl zzp(zzaw r0) {
        return r0.zzh;
    }

    static /* bridge */ /* synthetic */ void zzs(zzaw r0, zzbwl r1) {
        r0.zzh = r1;
    }

    static /* bridge */ /* synthetic */ void zzt(Context r6, String r7) {
        Bundle r4 = new Bundle();
        r4.putString("action", "no_ads_fallback");
        r4.putString("flow", r7);
        zzay.zzb().zzo(r6, zzay.zzc().afmaVersion, "gmob-apps", r4, true);
    }

    public final zzbq zzc(Context r2, String r3, zzbrf r4) {
        return (zzbq) new zzao(this, r2, r3, r4).zzd(r2, false);
    }

    public final zzbu zzd(Context r8, zzq r9, String r10, zzbrf r11) {
        return (zzbu) new zzak(this, r8, r9, r10, r11).zzd(r8, false);
    }

    public final zzbu zze(Context r8, zzq r9, String r10, zzbrf r11) {
        return (zzbu) new zzam(this, r8, r9, r10, r11).zzd(r8, false);
    }

    @Nullable
    public final zzdj zzf(Context r2, zzbrf r3) {
        return (zzdj) new zzac(this, r2, r3).zzd(r2, false);
    }

    public final zzbhz zzh(Context r2, FrameLayout r3, FrameLayout r4) {
        return (zzbhz) new zzas(this, r3, r4, r2).zzd(r2, false);
    }

    public final zzbif zzi(View r2, HashMap r3, HashMap r4) {
        return (zzbif) new zzau(this, r2, r3, r4).zzd(r2.getContext(), false);
    }

    @RequiresApi
    public final zzbmr zzl(Context r2, zzbrf r3, OnH5AdsEventListener r4) {
        return (zzbmr) new zzai(this, r2, r3, r4).zzd(r2, false);
    }

    @Nullable
    public final zzbuz zzm(Context r2, zzbrf r3) {
        return (zzbuz) new zzag(this, r2, r3).zzd(r2, false);
    }

    @Nullable
    public final zzbvg zzo(Activity r6) {
        zzaa r0 = new zzaa(this, r6);
        Intent r1 = r6.getIntent();
        boolean r4 = false;
        if (r1.hasExtra("com.google.android.gms.ads.internal.overlay.useClientJar") == true) goto L5;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("useClientJar flag not found in activity intent extras.");
    L7:
        return (zzbvg) r0.zzd(r6, r4);
    L5:
        r4 = r1.getBooleanExtra("com.google.android.gms.ads.internal.overlay.useClientJar", false);
        goto L7
    }

    public final zzbza zzq(Context r2, String r3, zzbrf r4) {
        return (zzbza) new zzav(this, r2, r3, r4).zzd(r2, false);
    }

    @Nullable
    public final zzcbg zzr(Context r2, zzbrf r3) {
        return (zzcbg) new zzae(this, r2, r3).zzd(r2, false);
    }
}
