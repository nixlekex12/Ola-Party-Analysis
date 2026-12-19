package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes3.dex */
public final class zzamj implements zzalv {
    private final zzfu zza;
    private final zzfu zzb;
    private final zzami zzc;

    @Nullable
    private Inflater zzd;

    public zzamj() {
        this.zza = new zzfu();
        this.zzb = new zzfu();
        this.zzc = new zzami();
    }

    @Override // com.google.android.gms.internal.ads.zzalv
    public final void zza(byte[] r7, int r8, int r9, zzalu r10, zzev r11) {
        zzfu r12 = this.zza;
        r12.zzI(r7, r9 + r8);
        this.zza.zzK(r8);
        zzfu r13 = this.zza;
        if (r13.zzb() > 0) goto L5;
    L12:
        this.zzc.zze();
        ArrayList r1 = new ArrayList();
    L13:
        zzfu r14 = this.zza;
        if (r14.zzb() < 3) goto L29;
        zzami r15 = this.zzc;
        int r16 = r14.zze();
        int r17 = r14.zzm();
        int r0 = r14.zzq();
        int r2 = r14.zzd() + r0;
        zzei r3 = null;
        if (r2 <= r16) goto L19;
        r14.zzK(r16);
    L27:
        if (r3 == null) goto L13;
        r1.add(r3);
        goto L13
    L19:
        if (r17 == 128) goto L25;
        switch(r17) {
            case 20: goto L24;
            case 21: goto L23;
            case 22: goto L22;
            default: goto L26;
        };
    L22:
        zzami.zzc(r15, r14, r0);
        goto L26
    L23:
        zzami.zzb(r15, r14, r0);
        goto L26
    L24:
        zzami.zzd(r15, r14, r0);
    L26:
        r14.zzK(r2);
        goto L27
    L25:
        zzei r18 = r15.zza();
        r15.zze();
        r3 = r18;
        goto L26
    L29:
        r11.zza(new zzaln(r1, -9223372036854775807L, -9223372036854775807L));
        return;
    L5:
        if (r13.zzf() != 120) goto L12;
        if (this.zzd != null) goto L10;
        this.zzd = new Inflater();
    L10:
        if (zzgd.zzI(r13, this.zzb, this.zzd) == false) goto L12;
        zzfu r19 = this.zzb;
        r13.zzI(r19.zzM(), r19.zze());
        goto L12
    }
}
