package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeqf implements zzexw {
    private final zzgge zza;
    private final zzgge zzb;
    private final Context zzc;
    private final zzfho zzd;

    @Nullable
    private final View zze;

    public zzeqf(zzgge r1, zzgge r2, Context r3, zzfho r4, @Nullable ViewGroup r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
    }

    private final List zze() {
        ArrayList r0 = new ArrayList();
        View r1 = this.zze;
    L3:
        if (r1 == null) goto L14;
        Object r2 = r1.getParent();
        if (r2 == null) goto L14;
        if ((r2 instanceof ViewGroup) == false) goto L10;
        int r3 = ((ViewGroup) r2).indexOfChild(r1);
    L11:
        Bundle r4 = new Bundle();
        r4.putString("type", r2.getClass().getName());
        r4.putInt("index_of_child", r3);
        r0.add(r4);
        if ((r2 instanceof View) == false) goto L14;
        r1 = (View) r2;
        goto L3
    L10:
        r3 = -1;
    L14:
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 3;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        zzbep.zza(this.zzc);
        zzbeg r0 = zzbep.zzla;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L7;
        zzgge r1 = this.zzb;
        Callable r2 = new zzeqd(this);
    L6:
        return r1.zzb(r2);
    L7:
        r1 = this.zza;
        r2 = new zzeqe(this);
        goto L6
    }

    final /* synthetic */ zzeqg zzc() throws Exception {
        zzfho r0 = this.zzd;
        return new zzeqg(this.zzc, r0.zze, zze());
    }

    final /* synthetic */ zzeqg zzd() throws Exception {
        zzfho r0 = this.zzd;
        return new zzeqg(this.zzc, r0.zze, zze());
    }
}
