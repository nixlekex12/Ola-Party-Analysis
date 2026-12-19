package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdpt extends zzbob implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, zzbhh {
    private View zza;
    private com.google.android.gms.ads.internal.client.zzdq zzb;
    private zzdlo zzc;
    private boolean zzd;
    private boolean zze;

    public zzdpt(zzdlo r2, zzdlt r3) {
        this.zza = r3.zzf();
        this.zzb = r3.zzj();
        this.zzc = r2;
        this.zzd = false;
        this.zze = false;
        if (r3.zzs() == null) goto L6;
        r3.zzs().zzap(this);
        return;
    }

    private final void zzg() {
        zzdlo r0 = this.zzc;
        if (r0 == null) goto L8;
        View r1 = this.zza;
        if (r1 == null) goto L9;
        r0.zzB(r1, Collections.emptyMap(), Collections.emptyMap(), zzdlo.zzX(this.zza));
        return;
    L9:
        return;
    }

    private final void zzh() {
        View r0 = this.zza;
        if (r0 == null) goto L10;
        ViewParent r1 = r0.getParent();
        if ((r1 instanceof ViewGroup) == false) goto L9;
        ((ViewGroup) r1).removeView(this.zza);
        return;
    L9:
        return;
    }

    private static final void zzi(zzbof r0, int r1) {
        r0.zze(r1);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        zzg();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzboc
    @Nullable
    public final com.google.android.gms.ads.internal.client.zzdq zzb() throws RemoteException {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        if (this.zzd == false) goto L7;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("getVideoController: Instream ad should not be used after destroyed");
        return null;
    L7:
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzboc
    @Nullable
    public final zzbhs zzc() {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        if (this.zzd == false) goto L6;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("getVideoController: Instream ad should not be used after destroyed");
        return null;
    L6:
        zzdlo r0 = this.zzc;
        if (r0 != null) goto L9;
    L12:
        return null;
    L9:
        if (r0.zzc() == null) goto L12;
        return r0.zzc().zza();
    }

    @Override // com.google.android.gms.internal.ads.zzboc
    public final void zzd() throws RemoteException {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        zzh();
        zzdlo r0 = this.zzc;
        if (r0 == null) goto L5;
        r0.zzb();
    L5:
        this.zzc = null;
        this.zza = null;
        this.zzb = null;
        this.zzd = true;
    }

    @Override // com.google.android.gms.internal.ads.zzboc
    public final void zze(IObjectWrapper r2) throws RemoteException {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        zzf(r2, new zzdps(this));
    }

    @Override // com.google.android.gms.internal.ads.zzboc
    public final void zzf(IObjectWrapper r4, zzbof r5) throws RemoteException {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        if (this.zzd == false) goto L6;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Instream ad can not be shown after destroy().");
        zzi(r5, 2);
        return;
    L6:
        View r0 = this.zza;
        if (r0 != null) goto L9;
    L21:
        if (r0 != null) goto L23;
        String r6 = "can not get video view.";
    L24:
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Instream internal error: ".concat(r6));
        zzi(r5, 0);
        return;
    L23:
        r6 = "can not get video controller.";
        goto L24
    L9:
        if (this.zzb == null) goto L21;
        if (this.zze == false) goto L15;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Instream ad should not be used again.");
        zzi(r5, 1);
        return;
    L15:
        this.zze = true;
        zzh();
        ((ViewGroup) ObjectWrapper.unwrap(r4)).addView(this.zza, new ViewGroup.LayoutParams(-1, -1));
        com.google.android.gms.ads.internal.zzu.zzx();
        zzccv.zza(this.zza, this);
        com.google.android.gms.ads.internal.zzu.zzx();
        zzccv.zzb(this.zza, this);
        zzg();
        r5.zzf();     // Catch: RemoteException -> L18
        return;
    L18:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }
}
