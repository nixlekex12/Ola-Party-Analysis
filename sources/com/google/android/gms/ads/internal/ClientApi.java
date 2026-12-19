package com.google.android.gms.ads.internal;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzbq;
import com.google.android.gms.ads.internal.client.zzbu;
import com.google.android.gms.ads.internal.client.zzcd;
import com.google.android.gms.ads.internal.client.zzco;
import com.google.android.gms.ads.internal.client.zzdj;
import com.google.android.gms.ads.internal.client.zzew;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.overlay.zzad;
import com.google.android.gms.ads.internal.overlay.zzaf;
import com.google.android.gms.ads.internal.overlay.zzag;
import com.google.android.gms.ads.internal.overlay.zzz;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbhz;
import com.google.android.gms.internal.ads.zzbif;
import com.google.android.gms.internal.ads.zzbmo;
import com.google.android.gms.internal.ads.zzbmr;
import com.google.android.gms.internal.ads.zzbrf;
import com.google.android.gms.internal.ads.zzbuz;
import com.google.android.gms.internal.ads.zzbvg;
import com.google.android.gms.internal.ads.zzbyk;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.ads.zzcbg;
import com.google.android.gms.internal.ads.zzcjd;
import com.google.android.gms.internal.ads.zzdmn;
import com.google.android.gms.internal.ads.zzdmp;
import com.google.android.gms.internal.ads.zzdwl;
import com.google.android.gms.internal.ads.zzeof;
import com.google.android.gms.internal.ads.zzfbt;
import com.google.android.gms.internal.ads.zzfbu;
import com.google.android.gms.internal.ads.zzfdh;
import com.google.android.gms.internal.ads.zzfey;
import com.google.android.gms.internal.ads.zzfgm;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class ClientApi extends zzcd {
    @KeepForSdk
    public ClientApi() {
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final zzbq zzb(IObjectWrapper r1, String r2, zzbrf r3, int r4) {
        Context r5 = (Context) ObjectWrapper.unwrap(r1);
        return new zzeof(zzcjd.zzb(r5, r3, r4), r5, r2);
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final zzbu zzc(IObjectWrapper r1, com.google.android.gms.ads.internal.client.zzq r2, String r3, zzbrf r4, int r5) {
        Context r6 = (Context) ObjectWrapper.unwrap(r1);
        zzfbt r7 = zzcjd.zzb(r6, r4, r5).zzt();
        r7.zza(r3);
        r7.zzb(r6);
        zzfbu r8 = r7.zzc();
        zzbeg r9 = zzbep.zzfp;
        if (r5 < ((Integer) zzba.zzc().zza(r9)).intValue()) goto L7;
        return r8.zza();
    L7:
        return new zzew();
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final zzbu zzd(IObjectWrapper r1, com.google.android.gms.ads.internal.client.zzq r2, String r3, zzbrf r4, int r5) {
        Context r6 = (Context) ObjectWrapper.unwrap(r1);
        zzfdh r7 = zzcjd.zzb(r6, r4, r5).zzu();
        r7.zzc(r6);
        r7.zza(r2);
        r7.zzb(r3);
        return r7.zzd().zza();
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final zzbu zze(IObjectWrapper r1, com.google.android.gms.ads.internal.client.zzq r2, String r3, zzbrf r4, int r5) {
        Context r6 = (Context) ObjectWrapper.unwrap(r1);
        zzfey r7 = zzcjd.zzb(r6, r4, r5).zzv();
        r7.zzc(r6);
        r7.zza(r2);
        r7.zzb(r3);
        return r7.zzd().zza();
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final zzbu zzf(IObjectWrapper r5, com.google.android.gms.ads.internal.client.zzq r6, String r7, int r8) {
        return new zzt((Context) ObjectWrapper.unwrap(r5), r6, r7, new VersionInfoParcel(241806000, r8, true, false));
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final zzco zzg(IObjectWrapper r2, int r3) {
        return zzcjd.zzb((Context) ObjectWrapper.unwrap(r2), null, r3).zzc();
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final zzdj zzh(IObjectWrapper r1, zzbrf r2, int r3) {
        return zzcjd.zzb((Context) ObjectWrapper.unwrap(r1), r2, r3).zzm();
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final zzbhz zzi(IObjectWrapper r3, IObjectWrapper r4) {
        return new zzdmp((FrameLayout) ObjectWrapper.unwrap(r3), (FrameLayout) ObjectWrapper.unwrap(r4), 241806000);
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final zzbif zzj(IObjectWrapper r2, IObjectWrapper r3, IObjectWrapper r4) {
        return new zzdmn((View) ObjectWrapper.unwrap(r2), (HashMap) ObjectWrapper.unwrap(r3), (HashMap) ObjectWrapper.unwrap(r4));
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final zzbmr zzk(IObjectWrapper r1, zzbrf r2, int r3, zzbmo r4) {
        Context r5 = (Context) ObjectWrapper.unwrap(r1);
        zzdwl r6 = zzcjd.zzb(r5, r2, r3).zzk();
        r6.zzb(r5);
        r6.zza(r4);
        return r6.zzc().zzd();
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final zzbuz zzl(IObjectWrapper r1, zzbrf r2, int r3) {
        return zzcjd.zzb((Context) ObjectWrapper.unwrap(r1), r2, r3).zzn();
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final zzbvg zzm(IObjectWrapper r4) {
        Activity r5 = (Activity) ObjectWrapper.unwrap(r4);
        AdOverlayInfoParcel r0 = AdOverlayInfoParcel.zza(r5.getIntent());
        if (r0 == null) goto L22;
        int r1 = r0.zzk;
        if (r1 == 1) goto L21;
        if (r1 == 2) goto L27;
        if (r1 == 3) goto L26;
        if (r1 == 4) goto L25;
        if (r1 == 5) goto L24;
        return new com.google.android.gms.ads.internal.overlay.zzu(r5);
    L24:
        return new zzad(r5);
    L25:
        return new zzz(r5, r0);
    L26:
        return new zzag(r5);
    L27:
        return new zzaf(r5);
    L21:
        return new com.google.android.gms.ads.internal.overlay.zzt(r5);
    L22:
        return new com.google.android.gms.ads.internal.overlay.zzu(r5);
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final zzbyk zzn(IObjectWrapper r1, zzbrf r2, int r3) {
        Context r4 = (Context) ObjectWrapper.unwrap(r1);
        zzfgm r5 = zzcjd.zzb(r4, r2, r3).zzw();
        r5.zzb(r4);
        return r5.zzc().zzb();
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final zzbza zzo(IObjectWrapper r1, String r2, zzbrf r3, int r4) {
        Context r5 = (Context) ObjectWrapper.unwrap(r1);
        zzfgm r6 = zzcjd.zzb(r5, r3, r4).zzw();
        r6.zzb(r5);
        r6.zza(r2);
        return r6.zzc().zza();
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final zzcbg zzp(IObjectWrapper r1, zzbrf r2, int r3) {
        return zzcjd.zzb((Context) ObjectWrapper.unwrap(r1), r2, r3).zzq();
    }
}
