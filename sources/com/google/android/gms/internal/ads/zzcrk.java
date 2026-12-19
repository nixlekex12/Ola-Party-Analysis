package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcrk implements zzban {
    private zzchd zza;
    private final Executor zzb;
    private final zzcqw zzc;
    private final Clock zzd;
    private boolean zze;
    private boolean zzf;
    private final zzcqz zzg;

    public zzcrk(Executor r2, zzcqw r3, Clock r4) {
        this.zzg = new zzcqz();
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    private final void zzg() {
        final JSONObject r0 = this.zzc.zza(this.zzg);     // Catch: JSONException -> L6
        if (this.zza == null) goto L11;
        this.zzb.execute(new zzcrj(this, r0));     // Catch: JSONException -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zzb("Failed to call video active view js", e);
    }

    public final void zza() {
        this.zze = false;
    }

    public final void zzb() {
        this.zze = true;
        zzg();
    }

    final /* synthetic */ void zzd(JSONObject r3) {
        this.zza.zzl("AFMA_updateActiveView", r3);
    }

    @Override // com.google.android.gms.internal.ads.zzban
    public final void zzdp(zzbam r5) {
        if (this.zzf == false) goto L5;
        boolean r0 = false;
    L6:
        zzcqz r1 = this.zzg;
        r1.zza = r0;
        r1.zzd = this.zzd.elapsedRealtime();
        this.zzg.zzf = r5;
        if (this.zze == false) goto L10;
        zzg();
        return;
    L10:
        return;
    L5:
        r0 = r5.zzj;
        goto L6
    }

    public final void zze(boolean r1) {
        this.zzf = r1;
    }

    public final void zzf(zzchd r1) {
        this.zza = r1;
    }
}
