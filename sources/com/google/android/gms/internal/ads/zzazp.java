package com.google.android.gms.internal.ads;

import android.util.DisplayMetrics;
import android.view.View;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzazp extends zzazs {
    private final View zzi;

    public zzazp(zzaye r8, String r9, String r10, zzatp r11, int r12, int r13, View r14) {
        super(r8, "fHaUCxrr3fcbpdQPVJw6OSoHeHoizr6wmxmAsnLvDUhuNG2u8ebKX4VPxAoXSx4W", "K/sgHSTVeE1LLZ4HP+m5KF6ND+k7W4ID3M3VTul8bAI=", r11, r12, 57);
        this.zzi = r14;
    }

    @Override // com.google.android.gms.internal.ads.zzazs
    protected final void zza() throws IllegalAccessException, InvocationTargetException {
        if (this.zzi == null) goto L12;
        Boolean r0 = (Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzds);
        Boolean r1 = (Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzkU);
        DisplayMetrics r2 = this.zzb.zzb().getResources().getDisplayMetrics();
        zzayi r3 = new zzayi((String) this.zzf.invoke(null, new Object[]{this.zzi, r2, r0, r1}));
        zzauq r4 = zzaur.zza();
        r4.zzb(r3.zza.longValue());
        r4.zzd(r3.zzb.longValue());
        r4.zze(r3.zzc.longValue());
        if (r1.booleanValue() == false) goto L8;
        r4.zzc(r3.zze.longValue());
    L8:
        if (r0.booleanValue() == false) goto L10;
        r4.zza(r3.zzd.longValue());
    L10:
        this.zze.zzaf((zzaur) r4.zzbn());
        return;
    }
}
