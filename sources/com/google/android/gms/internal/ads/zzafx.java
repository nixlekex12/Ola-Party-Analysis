package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzafx implements zzadd {
    private final zzaeg zza;
    private final int zzb;
    private final zzaeb zzc;

    /* synthetic */ zzafx(zzaeg r1, int r2, zzafw r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = new zzaeb();
    }

    private final long zzc(zzadv r18) throws IOException {
    L4:
        if (r18.zze() >= (r18.zzd() - 6)) goto L13;
        zzaeg r2 = this.zza;
        int r3 = this.zzb;
        zzaeb r4 = this.zzc;
        long r9 = r18.zze();
        byte[] r11 = new byte[2];
        zzadi r12 = (zzadi) r18;
        r12.zzm(r11, 0, 2, false);
        if ((((r11[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (r11[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) == r3) goto L8;
        r18.zzj();
        r12.zzl((int) (r9 - r18.zzf()), false);
    L11:
        r12.zzl(1, false);
        goto L4
    L8:
        zzfu r13 = new zzfu(16);
        System.arraycopy(r11, 0, r13.zzM(), 0, 2);
        r13.zzJ(zzady.zza(r18, r13.zzM(), 2, 14));
        r18.zzj();
        r12.zzl((int) (r9 - r18.zzf()), false);
        if (zzaec.zzc(r13, r2, r3, r4) == false) goto L11;
    L13:
        if (r18.zze() < (r18.zzd() - 6)) goto L17;
        ((zzadi) r18).zzl((int) (r18.zzd() - r18.zze()), false);
        return this.zza.zzj;
    L17:
        return this.zzc.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzadd
    public final zzadc zza(zzadv r12, long r13) throws IOException {
        int r0 = this.zza.zzc;
        long r1 = r12.zzf();
        long r3 = zzc(r12);
        long r5 = r12.zze();
        zzadi r7 = (zzadi) r12;
        r7.zzl(Math.max(6, r0), false);
        long r8 = zzc(r12);
        long r9 = r12.zze();
        if (r3 > r13) goto L10;
        if (r8 <= r13) goto L10;
        return zzadc.zze(r5);
    L10:
        if (r8 > r13) goto L14;
        return zzadc.zzf(r8, r9);
    L14:
        return zzadc.zzd(r3, r1);
    }

    @Override // com.google.android.gms.internal.ads.zzadd
    public final /* synthetic */ void zzb() {
    }
}
