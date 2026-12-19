package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.Nullable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfon extends zzfoj {
    private final zzfol zza;
    private final zzfok zzb;
    private final zzfpi zzc;
    private zzfqv zzd;
    private zzfps zze;
    private boolean zzf;
    private boolean zzg;
    private final String zzh;

    zzfon(zzfok r4, zzfol r5, String r6) {
        this.zzc = new zzfpi();
        this.zzf = false;
        this.zzg = false;
        this.zzb = r4;
        this.zza = r5;
        this.zzh = r6;
        zzk(null);
        if (r5.zzd() != zzfom.zza) goto L5;
    L8:
        this.zze = new zzfpt(r6, r5.zza());
    L9:
        this.zze.zzn();
        zzfpe.zza().zzd(this);
        this.zze.zzf(r4);
        return;
    L5:
        if (r5.zzd() == zzfom.zzc) goto L8;
        this.zze = new zzfpw(r6, r5.zzi(), null);
        goto L9
    }

    private final void zzk(View r2) {
        this.zzd = new zzfqv(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzfoj
    public final void zzb(View r2, zzfoq r3, @Nullable String r4) {
        if (this.zzg == false) goto L5;
        return;
    L5:
        this.zzc.zzb(r2, r3, "Ad overlay");
    }

    @Override // com.google.android.gms.internal.ads.zzfoj
    public final void zzc() {
        if (this.zzg == false) goto L5;
        return;
    L5:
        this.zzd.clear();
        if (this.zzg == true) goto L8;
        this.zzc.zzc();
    L8:
        this.zzg = true;
        this.zze.zze();
        zzfpe.zza().zze(this);
        this.zze.zzc();
        this.zze = null;
    }

    @Override // com.google.android.gms.internal.ads.zzfoj
    public final void zzd(View r4) {
        if (this.zzg == false) goto L6;
        return;
    L6:
        if (zzf() == r4) goto L19;
        zzk(r4);
        this.zze.zzb();
        Collection r0 = zzfpe.zza().zzc();
        if (r0 != null) goto L10;
        return;
    L10:
        if (r0.isEmpty() == true) goto L28;
        Iterator r1 = r0.iterator();
    L13:
        if (r1.hasNext() == false) goto L30;
        zzfon r2 = (zzfon) r1.next();
        if (r2 == this) goto L13;
        if (r2.zzf() != r4) goto L13;
        r2.zzd.clear();
        goto L13
    L30:
        return;
    L28:
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzfoj
    public final void zze() {
        if (this.zzf == false) goto L5;
        return;
    L5:
        this.zzf = true;
        zzfpe.zza().zzf(this);
        float r0 = zzfpm.zzb().zza();
        this.zze.zzl(r0);
        this.zze.zzg(zzfpc.zza().zzb());
        this.zze.zzi(this, this.zza);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View zzf() {
        return (View) this.zzd.get();
    }

    public final zzfps zzg() {
        return this.zze;
    }

    public final String zzh() {
        return this.zzh;
    }

    public final List zzi() {
        return this.zzc.zza();
    }

    public final boolean zzj() {
        if (this.zzf == true) goto L5;
        return false;
    L5:
        if (this.zzg == true) goto L10;
        return true;
    L10:
        return false;
    }
}
