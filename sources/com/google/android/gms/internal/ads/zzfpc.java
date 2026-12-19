package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfpc implements zzfpf {
    private static final zzfpc zzb = null;
    protected final zzfqc zza;
    private Date zzc;
    private boolean zzd;
    private final zzfpg zze;
    private boolean zzf;

    static {
        zzb = new zzfpc(new zzfpg());
    }

    private zzfpc(zzfpg r2) {
        this.zza = new zzfqc();
        this.zze = r2;
    }

    public static zzfpc zza() {
        return zzb;
    }

    public final Date zzb() {
        Date r0 = this.zzc;
        if (r0 != null) goto L5;
        return null;
    L5:
        return (Date) r0.clone();
    }

    @Override // com.google.android.gms.internal.ads.zzfpf
    public final void zzc(boolean r4) {
        if (this.zzf == true) goto L15;
        if (r4 == false) goto L15;
        Date r0 = new Date();
        Date r1 = this.zzc;
        if (r1 != null) goto L8;
    L9:
        this.zzc = r0;
        if (this.zzd == false) goto L15;
        Iterator r2 = zzfpe.zza().zzb().iterator();
    L13:
        if (r2.hasNext() == false) goto L15;
        ((zzfon) r2.next()).zzg().zzg(zzb());
        goto L13
    L8:
        if (r0.after(r1) == true) goto L9;
    L15:
        this.zzf = r4;
    }

    public final void zzd(@NonNull Context r2) {
        if (this.zzd == true) goto L6;
        this.zze.zzd(r2);
        this.zze.zze(this);
        this.zze.zzf();
        this.zzf = this.zze.zza;
        this.zzd = true;
        return;
    }
}
