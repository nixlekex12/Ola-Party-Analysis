package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public final class zzanb implements zzalv {
    private final zzfu zza;

    public zzanb() {
        this.zza = new zzfu();
    }

    @Override // com.google.android.gms.internal.ads.zzalv
    public final void zza(byte[] r10, int r11, int r12, zzalu r13, zzev r14) {
        this.zza.zzI(r10, r12 + r11);
        this.zza.zzK(r11);
        ArrayList r1 = new ArrayList();
    L3:
        zzfu r15 = this.zza;
        if (r15.zzb() <= 0) goto L30;
        if (r15.zzb() < 8) goto L8;
        boolean r16 = true;
    L9:
        zzeq.zze(r16, "Incomplete Mp4Webvtt Top Level box header found.");
        zzfu r17 = this.zza;
        int r0 = r17.zzg() - 8;
        if (r17.zzg() == 1987343459) goto L11;
        this.zza.zzL(r0);
        goto L3
    L11:
        zzfu r18 = this.zza;
        CharSequence r3 = null;
        zzeg r4 = null;
    L12:
        if (r0 <= 0) goto L23;
        if (r0 < 8) goto L15;
        boolean r5 = true;
    L16:
        zzeq.zze(r5, "Incomplete vtt cue box header found.");
        int r6 = r18.zzg();
        int r7 = r18.zzg();
        int r2 = r0 - 8;
        int r8 = r6 - 8;
        String r9 = zzgd.zzB(r18.zzM(), r18.zzd(), r8);
        r18.zzL(r8);
        if (r7 != 1937011815) goto L20;
        r4 = zzanl.zzb(r9);
    L22:
        r0 = r2 - r8;
        goto L12
    L20:
        if (r7 != 1885436268) goto L22;
        r3 = zzanl.zza(null, r9.trim(), Collections.emptyList());
        goto L22
    L15:
        r5 = false;
        goto L16
    L23:
        if (r3 != null) goto L25;
        r3 = "";
    L25:
        if (r4 == null) goto L27;
        r4.zzl(r3);
        zzei r19 = r4.zzp();
    L28:
        r1.add(r19);
        goto L3
    L27:
        zzank r110 = new zzank();
        r110.zzc = r3;
        r19 = r110.zza().zzp();
        goto L28
    L8:
        r16 = false;
        goto L9
    L30:
        r14.zza(new zzaln(r1, -9223372036854775807L, -9223372036854775807L));
    }
}
