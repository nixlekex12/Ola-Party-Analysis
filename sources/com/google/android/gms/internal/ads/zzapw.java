package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzapw implements zzadu {
    public static final zzaea zza = null;
    private zzadx zzb;
    private zzafa zzc;
    private int zzd;
    private long zze;
    private zzapu zzf;
    private int zzg;
    private long zzh;

    static {
        zza = new zzaps();
    }

    public zzapw() {
        this.zze = -1;
        this.zzg = -1;
        this.zzh = -1;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final int zzb(zzadv r19, zzaeq r20) throws IOException {
        zzeq.zzb(this.zzc);
        int r2 = zzgd.zza;
        int r3 = this.zzd;
        boolean r5 = true;
        if (r3 == 0) goto L62;
        long r8 = -1;
        if (r3 != 1) goto L7;
        zzfu r4 = new zzfu(8);
        zzapy r6 = zzapy.zza(r19, r4);
        if (r6.zza == 1685272116) goto L58;
        r19.zzj();
    L59:
        this.zze = r8;
        this.zzd = 2;
        return 0;
    L58:
        zzadi r1 = (zzadi) r19;
        r1.zzl(8, false);
        r4.zzK(0);
        r1.zzm(r4.zzM(), 0, 8, false);
        r8 = r4.zzr();
        r1.zzo(((int) r6.zzb) + 8, false);
        goto L59
    L7:
        if (r3 == 2) goto L29;
        if (r3 != 3) goto L10;
        Pair r7 = zzapz.zza(r19);
        this.zzg = ((Long) r7.first).intValue();
        long r9 = ((Long) r7.second).longValue();
        long r10 = this.zze;
        if (r10 != (-1)) goto L20;
    L22:
        long r11 = ((long) this.zzg) + r9;
        this.zzh = r11;
        long r12 = r19.zzd();
        if (r12 != (-1)) goto L25;
    L27:
        zzapu r13 = this.zzf;
        r13.getClass();
        r13.zza(this.zzg, r11);
        this.zzd = 4;
        return 0;
    L25:
        if (r11 <= r12) goto L27;
        zzfk.zzf("WavExtractor", "Data exceeds input length: " + r11 + ", " + r12);
        this.zzh = r12;
        r11 = r12;
        goto L27
    L20:
        if (r9 != 4294967295L) goto L22;
        r9 = r10;
        goto L22
    L10:
        if (this.zzh != (-1)) goto L13;
        r5 = false;
    L13:
        zzeq.zzf(r5);
        long r14 = this.zzh - r19.zzf();
        zzapu r15 = this.zzf;
        r15.getClass();
        if (r15.zzc(r19, r14) == false) goto L16;
        return -1;
    L16:
        return 0;
    L29:
        zzapx r16 = zzapz.zzb(r19);
        int r17 = r16.zza;
        if (r17 != 17) goto L34;
        zzapu r18 = new zzapt(this.zzb, this.zzc, r16);
    L32:
        this.zzf = r18;
        this.zzd = 3;
        return 0;
    L34:
        if (r17 != 6) goto L37;
        r18 = new zzapv(this.zzb, this.zzc, r16, "audio/g711-alaw", -1);
        goto L32
    L37:
        if (r17 != 7) goto L39;
        r18 = new zzapv(this.zzb, this.zzc, r16, "audio/g711-mlaw", -1);
        goto L32
    L39:
        int r21 = r16.zze;
        if (r17 == 1) goto L48;
        if (r17 == 3) goto L46;
        if (r17 == 65534) goto L48;
    L44:
        int r110 = 0;
    L49:
        if (r110 == 0) goto L54;
        r18 = new zzapv(this.zzb, this.zzc, r16, "audio/raw", r110);
        goto L32
    L54:
        throw zzch.zzc("Unsupported WAV format type: " + r17);
    L46:
        if (r21 != 32) goto L44;
        r110 = 4;
    L48:
        r110 = zzgd.zzl(r21);
        goto L49
    L62:
        if (r19.zzf() != 0) goto L64;
        boolean r22 = true;
    L65:
        zzeq.zzf(r22);
        int r23 = this.zzg;
        if (r23 == (-1)) goto L69;
        ((zzadi) r19).zzo(r23, false);
        this.zzd = 4;
    L71:
        return 0;
    L69:
        if (zzapz.zzc(r19) == false) goto L73;
        ((zzadi) r19).zzo((int) (r19.zze() - r19.zzf()), false);
        this.zzd = 1;
        goto L71
    L73:
        throw zzch.zza("Unsupported or unrecognized wav file type.", null);
    L64:
        r22 = false;
        goto L65
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final /* synthetic */ List zzc() {
        return zzgbc.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zzd(zzadx r3) {
        this.zzb = r3;
        this.zzc = r3.zzw(0, 1);
        r3.zzD();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zze(long r4, long r6) {
        if (r4 != 0) goto L5;
        int r5 = 0;
    L6:
        this.zzd = r5;
        zzapu r7 = this.zzf;
        if (r7 == null) goto L10;
        r7.zzb(r6);
        return;
    L10:
        return;
    L5:
        r5 = 4;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final boolean zzf(zzadv r1) throws IOException {
        return zzapz.zzc(r1);
    }
}
