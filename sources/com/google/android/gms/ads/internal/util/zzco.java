package com.google.android.gms.ads.internal.util;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.google.android.gms.internal.ads.zzccv;

/* JADX INFO: loaded from: classes2.dex */
public final class zzco {
    private final View zza;
    private Activity zzb;
    private boolean zzc;
    private boolean zzd;
    private boolean zze;
    private final ViewTreeObserver.OnGlobalLayoutListener zzf;

    public zzco(Activity r1, View r2, ViewTreeObserver.OnGlobalLayoutListener r3, ViewTreeObserver.OnScrollChangedListener r4) {
        this.zzb = r1;
        this.zza = r2;
        this.zzf = r3;
    }

    private static ViewTreeObserver zzf(Activity r0) {
        Window r1 = r0.getWindow();
        if (r1 == null) goto L11;
        View r2 = r1.getDecorView();
        if (r2 != null) goto L8;
        return null;
    L8:
        return r2.getViewTreeObserver();
    L11:
        return null;
    }

    private final void zzg() {
        if (this.zzc == true) goto L11;
        Activity r0 = this.zzb;
        if (r0 == null) goto L9;
        ViewTreeObserver.OnGlobalLayoutListener r1 = this.zzf;
        ViewTreeObserver r2 = zzf(r0);
        if (r2 == null) goto L9;
        r2.addOnGlobalLayoutListener(r1);
    L9:
        View r3 = this.zza;
        ViewTreeObserver.OnGlobalLayoutListener r4 = this.zzf;
        com.google.android.gms.ads.internal.zzu.zzx();
        zzccv.zza(r3, r4);
        this.zzc = true;
        return;
    }

    private final void zzh() {
        Activity r0 = this.zzb;
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.zzc == false) goto L12;
        ViewTreeObserver.OnGlobalLayoutListener r1 = this.zzf;
        ViewTreeObserver r2 = zzf(r0);
        if (r2 == null) goto L10;
        r2.removeOnGlobalLayoutListener(r1);
    L10:
        this.zzc = false;
        return;
    }

    public final void zza() {
        this.zze = false;
        zzh();
    }

    public final void zzb() {
        this.zze = true;
        if (this.zzd == false) goto L6;
        zzg();
        return;
    }

    public final void zzc() {
        this.zzd = true;
        if (this.zze == false) goto L6;
        zzg();
        return;
    }

    public final void zzd() {
        this.zzd = false;
        zzh();
    }

    public final void zze(Activity r1) {
        this.zzb = r1;
    }
}
