package com.google.android.gms.measurement.internal;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzfx implements com.google.android.gms.internal.measurement.zzr {
    final /* synthetic */ zzfz zza;

    zzfx(zzfz r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.measurement.zzr
    public final void zza(int r4, String r5, List r6, boolean r7, boolean r8) {
        int r9 = r4 - 1;
        if (r9 == 0) goto L22;
        if (r9 == 1) goto L16;
        if (r9 != 3) goto L7;
        zzew r10 = this.zza.zzs.zzaz().zzj();
    L23:
        int r11 = r6.size();
        if (r11 != 1) goto L26;
        r10.zzb(r5, r6.get(0));
        return;
    L26:
        if (r11 == 2) goto L32;
        if (r11 == 3) goto L30;
        r10.zza(r5);
        return;
    L30:
        r10.zzd(r5, r6.get(0), r6.get(1), r6.get(2));
        return;
    L32:
        r10.zzc(r5, r6.get(0), r6.get(1));
        return;
    L7:
        if (r9 == 4) goto L9;
        r10 = this.zza.zzs.zzaz().zzi();
        goto L23
    L9:
        zzey r12 = this.zza.zzs.zzaz();
        if (r7 == false) goto L12;
        r10 = r12.zzm();
        goto L23
    L12:
        if (r8 == true) goto L14;
        r10 = r12.zzl();
        goto L23
    L14:
        r10 = r12.zzk();
        goto L23
    L16:
        zzey r13 = this.zza.zzs.zzaz();
        if (r7 == false) goto L19;
        r10 = r13.zzh();
        goto L23
    L19:
        if (r8 == true) goto L21;
        r10 = r13.zze();
        goto L23
    L21:
        r10 = r13.zzd();
        goto L23
    L22:
        r10 = this.zza.zzs.zzaz().zzc();
        goto L23
    }
}
