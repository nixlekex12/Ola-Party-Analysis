package com.google.android.gms.internal.ads;

import android.graphics.Color;
import com.applovin.mediation.MaxErrorCodes;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbhf extends zzbhn {
    static final int zza = 0;
    static final int zzb = 0;
    private static final int zzc = 0;
    private final String zzd;
    private final List zze;
    private final List zzf;
    private final int zzg;
    private final int zzh;
    private final int zzi;
    private final int zzj;
    private final int zzk;

    static {
        int r0 = Color.rgb(12, 174, 206);
        zzc = r0;
        zza = Color.rgb(MaxErrorCodes.NO_FILL, MaxErrorCodes.NO_FILL, MaxErrorCodes.NO_FILL);
        zzb = r0;
    }

    public zzbhf(String r2, List r3, Integer r4, Integer r5, Integer r6, int r7, int r8, boolean r9) {
        this.zze = new ArrayList();
        this.zzf = new ArrayList();
        this.zzd = r2;
        int r10 = 0;
    L4:
        if (r10 >= r3.size()) goto L6;
        zzbhi r11 = (zzbhi) r3.get(r10);
        this.zze.add(r11);
        this.zzf.add(r11);
        r10 = r10 + 1;
        goto L4
    L6:
        if (r4 == null) goto L8;
        int r12 = r4.intValue();
    L9:
        this.zzg = r12;
        if (r5 == null) goto L12;
        int r13 = r5.intValue();
    L13:
        this.zzh = r13;
        if (r6 == null) goto L16;
        int r14 = r6.intValue();
    L17:
        this.zzi = r14;
        this.zzj = r7;
        this.zzk = r8;
        return;
    L16:
        r14 = 12;
        goto L17
    L12:
        r13 = zzb;
        goto L13
    L8:
        r12 = zza;
        goto L9
    }

    public final int zzb() {
        return this.zzj;
    }

    public final int zzc() {
        return this.zzk;
    }

    public final int zzd() {
        return this.zzg;
    }

    public final int zze() {
        return this.zzh;
    }

    public final int zzf() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzbho
    public final String zzg() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzbho
    public final List zzh() {
        return this.zzf;
    }

    public final List zzi() {
        return this.zze;
    }
}
