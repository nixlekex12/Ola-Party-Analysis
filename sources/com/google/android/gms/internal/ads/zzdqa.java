package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdqa extends zzbio {
    private final Context zza;
    private final zzdlt zzb;
    private zzdmt zzc;
    private zzdlo zzd;

    public zzdqa(Context r1, zzdlt r2, zzdmt r3, zzdlo r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    static /* bridge */ /* synthetic */ zzdlo zzc(zzdqa r0) {
        return r0.zzd;
    }

    private final zzbhj zzd(String r2) {
        return new zzdpz(this, "_videoMediaView");
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final com.google.android.gms.ads.internal.client.zzdq zze() {
        return this.zzb.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final zzbhs zzf() throws RemoteException {
        return this.zzd.zzc().zza();
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "InternalNativeCustomTemplateAdShim.getMediaContent");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final zzbhv zzg(String r2) {
        return (zzbhv) this.zzb.zzh().get(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final IObjectWrapper zzh() {
        return ObjectWrapper.wrap(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final String zzi() {
        return this.zzb.zzA();
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final String zzj(String r2) {
        return (String) this.zzb.zzi().get(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final List zzk() {
        androidx.collection.h r0 = this.zzb.zzh();     // Catch: NullPointerException -> L11
        androidx.collection.h r1 = this.zzb.zzi();     // Catch: NullPointerException -> L11
        String[] r2 = new String[r0.size() + r1.size()];     // Catch: NullPointerException -> L11
        int r3 = 0;
        int r4 = 0;
        int r5 = 0;
    L4:
        if (r4 >= r0.size()) goto L7;
        r2[r5] = (String) r0.l(r4);     // Catch: NullPointerException -> L11
        r5 = r5 + 1;     // Catch: NullPointerException -> L11
        r4 = r4 + 1;     // Catch: NullPointerException -> L11
    L7:
        if (r3 >= r1.size()) goto L9;
        r2[r5] = (String) r1.l(r3);     // Catch: NullPointerException -> L11
        r5 = r5 + 1;     // Catch: NullPointerException -> L11
        r3 = r3 + 1;     // Catch: NullPointerException -> L11
        goto L7
    L9:
        return Arrays.asList(r2);
    L11:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "InternalNativeCustomTemplateAdShim.getAvailableAssetNames");
        return new ArrayList();
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final void zzl() {
        zzdlo r0 = this.zzd;
        if (r0 == null) goto L5;
        r0.zzb();
    L5:
        this.zzd = null;
        this.zzc = null;
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final void zzm() {
        String r0 = this.zzb.zzC();     // Catch: NullPointerException -> L14
        if (Objects.equals(r0, "Google") == false) goto L7;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Illegal argument specified for omid partner name.");     // Catch: NullPointerException -> L14
        return;
    L7:
        if (TextUtils.isEmpty(r0) == false) goto L10;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Not starting OMID session. OM partner name has not been configured.");     // Catch: NullPointerException -> L14
        return;
    L10:
        zzdlo r1 = this.zzd;     // Catch: NullPointerException -> L14
        if (r1 == null) goto L18;
        r1.zzf(r0, false);     // Catch: NullPointerException -> L14
        return;
    L18:
        return;
    L14:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "InternalNativeCustomTemplateAdShim.initializeDisplayOpenMeasurement");
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final void zzn(String r2) {
        zzdlo r0 = this.zzd;
        if (r0 == null) goto L6;
        r0.zzF(r2);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final void zzo() {
        zzdlo r0 = this.zzd;
        if (r0 == null) goto L6;
        r0.zzI();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final void zzp(IObjectWrapper r2) {
        Object r3 = ObjectWrapper.unwrap(r2);
        if ((r3 instanceof View) == true) goto L6;
        return;
    L6:
        if (this.zzb.zzu() == null) goto L11;
        zzdlo r0 = this.zzd;
        if (r0 == null) goto L12;
        r0.zzJ((View) r3);
        return;
    L12:
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final boolean zzq() {
        zzdlo r0 = this.zzd;
        if (r0 == null) goto L9;
        if (r0.zzW() == true) goto L9;
        return false;
    L9:
        if (this.zzb.zzr() != null) goto L12;
        return false;
    L12:
        if (this.zzb.zzs() == null) goto L14;
        return false;
    L14:
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final boolean zzr(IObjectWrapper r2) {
        Object r3 = ObjectWrapper.unwrap(r2);
        if ((r3 instanceof ViewGroup) == false) goto L14;
        zzdmt r0 = this.zzc;
        if (r0 != null) goto L8;
        return false;
    L8:
        if (r0.zzf((ViewGroup) r3) == false) goto L13;
        this.zzb.zzq().zzar(zzd("_videoMediaView"));
        return true;
    L13:
        return false;
    L14:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final boolean zzs(IObjectWrapper r2) {
        Object r3 = ObjectWrapper.unwrap(r2);
        if ((r3 instanceof ViewGroup) == false) goto L14;
        zzdmt r0 = this.zzc;
        if (r0 != null) goto L8;
        return false;
    L8:
        if (r0.zzg((ViewGroup) r3) == false) goto L13;
        this.zzb.zzs().zzar(zzd("_videoMediaView"));
        return true;
    L13:
        return false;
    L14:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final boolean zzt() {
        zzehg r0 = this.zzb.zzu();
        if (r0 == null) goto L9;
        com.google.android.gms.ads.internal.zzu.zzA().zzk(r0.zza());
        if (this.zzb.zzr() == null) goto L11;
        this.zzb.zzr().zzd("onSdkLoaded", new androidx.collection.a());
        return true;
    L11:
        return true;
    L9:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Trying to start OMID session before creation.");
        return false;
    }
}
