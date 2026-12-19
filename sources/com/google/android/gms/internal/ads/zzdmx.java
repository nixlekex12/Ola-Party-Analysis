package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.util.Clock;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdmx implements View.OnClickListener {

    @Nullable
    @VisibleForTesting
    String zza;

    @Nullable
    @VisibleForTesting
    Long zzb;

    @Nullable
    @VisibleForTesting
    WeakReference zzc;
    private final zzdqs zzd;
    private final Clock zze;

    @Nullable
    private zzbjp zzf;

    @Nullable
    private zzblp zzg;

    public zzdmx(zzdqs r1, Clock r2) {
        this.zzd = r1;
        this.zze = r2;
    }

    private final void zzd() {
        this.zza = null;
        this.zzb = null;
        WeakReference r1 = this.zzc;
        if (r1 == null) goto L10;
        View r2 = (View) r1.get();
        if (r2 == null) goto L9;
        r2.setClickable(false);
        r2.setOnClickListener(null);
        this.zzc = null;
        return;
    L9:
        return;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r5) {
        WeakReference r0 = this.zzc;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get() == r5) goto L8;
        return;
    L8:
        if (this.zza != null) goto L10;
    L12:
        zzd();
        return;
    L10:
        if (this.zzb == null) goto L12;
        HashMap r6 = new HashMap();
        r6.put("id", this.zza);
        r6.put("time_interval", String.valueOf(this.zze.currentTimeMillis() - this.zzb.longValue()));
        r6.put("messageType", "onePointFiveClick");
        this.zzd.zzj("sendMessageToNativeJs", r6);
        goto L12
    }

    @Nullable
    public final zzbjp zza() {
        return this.zzf;
    }

    public final void zzb() {
        if (this.zzf != null) goto L6;
        return;
    L6:
        if (this.zzb == null) goto L15;
        zzd();
        this.zzf.zze();     // Catch: RemoteException -> L10
        return;
    L10:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        return;
    }

    public final void zzc(final zzbjp r4) {
        this.zzf = r4;
        zzblp r0 = this.zzg;
        if (r0 == null) goto L5;
        this.zzd.zzn("/unconfirmedClick", r0);
    L5:
        zzblp r1 = new zzdmw(this, r4);
        this.zzg = r1;
        this.zzd.zzl("/unconfirmedClick", r1);
    }
}
