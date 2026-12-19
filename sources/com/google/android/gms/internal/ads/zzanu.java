package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzanu implements zzadu {
    public static final zzaea zza = null;
    private final zzanv zzb;
    private final zzfu zzc;
    private boolean zzd;

    static {
        zza = new zzant();
    }

    public zzanu() {
        this.zzb = new zzanv(null, 0);
        this.zzc = new zzfu(16384);
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final int zzb(zzadv r4, zzaeq r5) throws IOException {
        int r6 = r4.zza(this.zzc.zzM(), 0, 16384);
        if (r6 != (-1)) goto L5;
        return -1;
    L5:
        this.zzc.zzK(0);
        this.zzc.zzJ(r6);
        if (this.zzd == true) goto L8;
        this.zzb.zzd(0, 4);
        this.zzd = true;
    L8:
        this.zzb.zza(this.zzc);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final /* synthetic */ List zzc() {
        return zzgbc.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zzd(zzadx r6) {
        zzapo r0 = new zzapo(Integer.MIN_VALUE, 0, 1);
        this.zzb.zzb(r6, r0);
        r6.zzD();
        r6.zzO(new zzaes(-9223372036854775807L, 0));
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zze(long r1, long r3) {
        this.zzd = false;
        this.zzb.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final boolean zzf(zzadv r16) throws IOException {
        zzfu r0 = new zzfu(10);
        int r3 = 0;
    L3:
        zzadi r5 = (zzadi) r16;
        r5.zzm(r0.zzM(), 0, 10, false);
        r0.zzK(0);
        if (r0.zzo() != 4801587) goto L5;
        r0.zzL(3);
        int r4 = r0.zzl();
        r3 = r3 + (r4 + 10);
        r5.zzl(r4, false);
        goto L3
    L5:
        r16.zzj();
        zzadi r6 = (zzadi) r16;
        r6.zzl(r3, false);
        int r7 = r3;
    L6:
        int r1 = 0;
    L7:
        int r8 = 7;
        r6.zzm(r0.zzM(), 0, 7, false);
        r0.zzK(0);
        int r9 = r0.zzq();
        if (r9 == 44096) goto L14;
        if (r9 == 44097) goto L14;
        r16.zzj();
        r7 = r7 + 1;
        if ((r7 - r3) >= 8192) goto L13;
        r6.zzl(r7, false);
        goto L6
    L13:
        return false;
    L14:
        r1 = r1 + 1;
        if (r1 >= 4) goto L16;
        byte[] r10 = r0.zzM();
        int r12 = zzacw.zza;
        if (r10.length >= 7) goto L20;
        int r13 = -1;
    L27:
        if (r13 == (-1)) goto L28;
        r6.zzl(r13 - 7, false);
        goto L7
    L28:
        return false;
    L20:
        int r14 = ((r10[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (r10[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        if (r14 != 65535) goto L23;
        int r11 = r10[4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        r14 = ((r11 << 16) | ((r10[5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | (r10[6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    L24:
        if (r9 != 44097) goto L26;
        r8 = r8 + 2;
    L26:
        r13 = r14 + r8;
        goto L27
    L23:
        r8 = 4;
        goto L24
    L16:
        return true;
    }
}
