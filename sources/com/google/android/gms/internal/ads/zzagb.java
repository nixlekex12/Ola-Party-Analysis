package com.google.android.gms.internal.ads;

import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
final class zzagb extends zzagg {
    private static final int[] zzb = null;
    private boolean zzc;
    private boolean zzd;
    private int zze;

    static {
        zzb = new int[]{5512, 11025, 22050, 44100};
    }

    public zzagb(zzafa r1) {
        super(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzagg
    protected final boolean zza(zzfu r4) throws zzagf {
        if (this.zzc == true) goto L24;
        int r5 = r4.zzm();
        int r0 = r5 >> 4;
        this.zze = r0;
        if (r0 != 2) goto L9;
        int r6 = zzb[(r5 >> 2) & 3];
        zzal r1 = new zzal();
        r1.zzX("audio/mpeg");
        r1.zzy(1);
        r1.zzY(r6);
        zzan r7 = r1.zzad();
    L7:
        this.zza.zzl(r7);
        this.zzd = true;
    L23:
        this.zzc = true;
    L25:
        return true;
    L9:
        if (r0 != 7) goto L11;
    L18:
        zzal r2 = new zzal();
        if (r0 != 7) goto L21;
        String r8 = "audio/g711-alaw";
    L22:
        r2.zzX(r8);
        r2.zzy(1);
        r2.zzY(JosStatusCodes.RTN_CODE_COMMON_ERROR);
        r7 = r2.zzad();
        goto L7
    L21:
        r8 = "audio/g711-mlaw";
        goto L22
    L11:
        if (r0 == 8) goto L18;
        if (r0 == 10) goto L23;
        throw new zzagf("Audio format not supported: " + r0);
    L24:
        r4.zzL(1);
        goto L25
    }

    @Override // com.google.android.gms.internal.ads.zzagg
    protected final boolean zzb(zzfu r13, long r14) throws zzch {
        if (this.zze != 2) goto L6;
        int r7 = r13.zzb();
        this.zza.zzq(r13, r7);
        this.zza.zzs(r14, 1, r7, 0, null);
        return true;
    L6:
        int r0 = r13.zzm();
        if (r0 != 0) goto L14;
        if (this.zzd == true) goto L14;
        int r15 = r13.zzb();
        byte[] r16 = new byte[r15];
        r13.zzG(r16, 0, r15);
        zzacp r17 = zzacq.zza(r16);
        zzal r18 = new zzal();
        r18.zzX("audio/mp4a-latm");
        r18.zzz(r17.zzc);
        r18.zzy(r17.zzb);
        r18.zzY(r17.zza);
        r18.zzL(Collections.singletonList(r16));
        zzan r19 = r18.zzad();
        this.zza.zzl(r19);
        this.zzd = true;
        return false;
    L14:
        if (this.zze != 10) goto L18;
        if (r0 == 1) goto L18;
        return false;
    L18:
        int r9 = r13.zzb();
        this.zza.zzq(r13, r9);
        this.zza.zzs(r14, 1, r9, 0, null);
        return true;
    }
}
