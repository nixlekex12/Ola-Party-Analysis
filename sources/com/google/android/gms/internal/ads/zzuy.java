package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzuy implements zzxh {
    private final zzgbc zza;
    private long zzb;

    public zzuy(List r6, List r7) {
        zzgaz r0 = new zzgaz();
        int r3 = 0;
        if (r6.size() != r7.size()) goto L5;
        boolean r1 = true;
    L6:
        zzeq.zzd(r1);
    L8:
        if (r3 >= r6.size()) goto L10;
        r0.zzf(new zzux((zzxh) r6.get(r3), (List) r7.get(r3)));
        r3 = r3 + 1;
        goto L8
    L10:
        this.zza = r0.zzi();
        this.zzb = -9223372036854775807L;
        return;
    L5:
        r1 = false;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzxh
    public final long zzb() {
        int r2 = 0;
        long r3 = Long.MAX_VALUE;
        long r5 = Long.MAX_VALUE;
    L4:
        if (r2 >= this.zza.size()) goto L19;
        zzux r7 = (zzux) this.zza.get(r2);
        long r10 = r7.zzb();
        if (r7.zza().contains(1) == true) goto L12;
        if (r7.zza().contains(2) == true) goto L12;
        if (r7.zza().contains(4) == true) goto L12;
    L15:
        if (r10 == Long.MIN_VALUE) goto L17;
        r5 = Math.min(r5, r10);
    L17:
        r2 = r2 + 1;
    L12:
        if (r10 == Long.MIN_VALUE) goto L15;
        r3 = Math.min(r3, r10);
        goto L15
    L19:
        if (r3 == Long.MAX_VALUE) goto L23;
        this.zzb = r3;
        return r3;
    L23:
        if (r5 == Long.MAX_VALUE) goto L28;
        long r0 = this.zzb;
        if (r0 == (-9223372036854775807L)) goto L27;
        return r0;
    L27:
        return r5;
    L28:
        return Long.MIN_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzxh
    public final long zzc() {
        int r2 = 0;
        long r3 = Long.MAX_VALUE;
    L4:
        if (r2 >= this.zza.size()) goto L10;
        long r8 = ((zzux) this.zza.get(r2)).zzc();
        if (r8 == Long.MIN_VALUE) goto L8;
        r3 = Math.min(r3, r8);
    L8:
        r2 = r2 + 1;
        goto L4
    L10:
        if (r3 != Long.MAX_VALUE) goto L12;
        return Long.MIN_VALUE;
    L12:
        return r3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzxh
    public final void zzm(long r3) {
        int r0 = 0;
    L4:
        if (r0 >= this.zza.size()) goto L6;
        ((zzux) this.zza.get(r0)).zzm(r3);
        r0 = r0 + 1;
        goto L4
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzxh
    public final boolean zzo(zzlo r14) {
        boolean r1 = false;
    L3:
        long r2 = zzc();
        if (r2 == Long.MIN_VALUE) goto L21;
        int r6 = 0;
        boolean r7 = false;
    L7:
        if (r6 >= this.zza.size()) goto L19;
        long r8 = ((zzux) this.zza.get(r6)).zzc();
        if (r8 != Long.MIN_VALUE) goto L11;
    L13:
        boolean r10 = false;
    L15:
        if (r8 == r2) goto L17;
        if (r10 == true) goto L17;
    L18:
        r6 = r6 + 1;
    L17:
        r7 = r7 | ((zzux) this.zza.get(r6)).zzo(r14);
        goto L18
    L11:
        if (r8 > r14.zza) goto L13;
        r10 = true;
        goto L15
    L19:
        r1 = r1 | r7;
        if (r7 == true) goto L3;
    L21:
        return r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzxh
    public final boolean zzp() {
        int r1 = 0;
    L4:
        if (r1 >= this.zza.size()) goto L10;
        if (((zzux) this.zza.get(r1)).zzp() == true) goto L7;
        r1 = r1 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }
}
