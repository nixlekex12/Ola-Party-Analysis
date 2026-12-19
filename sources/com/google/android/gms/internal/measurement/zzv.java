package com.google.android.gms.internal.measurement;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzv extends zzai {
    private final zzz zza;

    public zzv(zzz r2) {
        super("internal.registerCallback");
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.measurement.zzai
    public final zzap zza(zzg r5, List r6) {
        zzh.zzh(this.zzd, 3, r6);
        String r0 = r5.zzb((zzap) r6.get(0)).zzi();
        zzap r1 = r5.zzb((zzap) r6.get(1));
        if ((r1 instanceof zzao) == false) goto L19;
        zzap r7 = r5.zzb((zzap) r6.get(2));
        if ((r7 instanceof zzam) == false) goto L17;
        zzam r8 = (zzam) r7;
        if (r8.zzt("type") == false) goto L15;
        String r9 = r8.zzf("type").zzi();
        if (r8.zzt(RemoteMessageConst.Notification.PRIORITY) == false) goto L11;
        int r10 = zzh.zzb(r8.zzf(RemoteMessageConst.Notification.PRIORITY).zzh().doubleValue());
    L12:
        this.zza.zza(r0, r10, (zzao) r1, r9);
        return zzap.zzf;
    L11:
        r10 = 1000;
        goto L12
    L15:
        throw new IllegalArgumentException("Undefined rule type");
    L17:
        throw new IllegalArgumentException("Invalid callback params");
    L19:
        throw new IllegalArgumentException("Invalid callback type");
    }
}
