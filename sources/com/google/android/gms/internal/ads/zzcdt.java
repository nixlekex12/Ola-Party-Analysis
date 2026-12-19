package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcdt {
    private final Context zza;
    private final zzcee zzb;
    private final ViewGroup zzc;
    private zzcds zzd;

    public zzcdt(Context r2, ViewGroup r3, zzchd r4) {
        if (r2.getApplicationContext() == null) goto L5;
        r2 = r2.getApplicationContext();
    L5:
        this.zza = r2;
        this.zzc = r3;
        this.zzb = r4;
        this.zzd = null;
    }

    public final zzcds zza() {
        return this.zzd;
    }

    @Nullable
    public final Integer zzb() {
        zzcds r0 = this.zzd;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.zzl();
    }

    public final void zzc(int r2, int r3, int r4, int r5) {
        Preconditions.checkMainThread("The underlay may only be modified from the UI thread.");
        zzcds r0 = this.zzd;
        if (r0 == null) goto L6;
        r0.zzF(r2, r3, r4, r5);
        return;
    }

    public final void zzd(int r12, int r13, int r14, int r15, int r16, boolean r17, zzced r18) {
        if (this.zzd == null) goto L5;
        return;
    L5:
        zzbew.zza(this.zzb.zzm().zza(), this.zzb.zzk(), new String[]{"vpr2"});
        Context r5 = this.zza;
        zzcee r6 = this.zzb;
        zzcds r1 = new zzcds(r5, r6, r16, r17, r6.zzm().zza(), r18);
        this.zzd = r1;
        this.zzc.addView(r1, 0, new ViewGroup.LayoutParams(-1, -1));
        this.zzd.zzF(r12, r13, r14, r15);
        this.zzb.zzz(false);
    }

    public final void zze() {
        Preconditions.checkMainThread("onDestroy must be called from the UI thread.");
        zzcds r0 = this.zzd;
        if (r0 == null) goto L6;
        r0.zzo();
        this.zzc.removeView(this.zzd);
        this.zzd = null;
        return;
    }

    public final void zzf() {
        Preconditions.checkMainThread("onPause must be called from the UI thread.");
        zzcds r0 = this.zzd;
        if (r0 == null) goto L6;
        r0.zzu();
        return;
    }

    public final void zzg(int r2) {
        zzcds r0 = this.zzd;
        if (r0 == null) goto L6;
        r0.zzC(r2);
        return;
    }
}
