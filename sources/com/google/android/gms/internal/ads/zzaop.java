package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Collections;
import okio.Segment;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaop implements zzaoc {

    @Nullable
    private final String zza;
    private final int zzb;
    private final zzfu zzc;
    private final zzft zzd;
    private zzafa zze;
    private String zzf;
    private zzan zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private long zzl;
    private boolean zzm;
    private int zzn;
    private int zzo;
    private int zzp;
    private boolean zzq;
    private long zzr;
    private int zzs;
    private long zzt;
    private int zzu;

    @Nullable
    private String zzv;

    public zzaop(@Nullable String r2, int r3) {
        this.zza = r2;
        this.zzb = r3;
        zzfu r4 = new zzfu(Segment.SHARE_MINIMUM);
        this.zzc = r4;
        byte[] r5 = r4.zzM();
        this.zzd = new zzft(r5, r5.length);
        this.zzl = -9223372036854775807L;
    }

    private final int zzf(zzft r4) throws zzch {
        int r0 = r4.zza();
        zzacp r1 = zzacq.zzb(r4, true);
        this.zzv = r1.zzc;
        this.zzs = r1.zza;
        this.zzu = r1.zzb;
        return r0 - r4.zza();
    }

    private static long zzg(zzft r2) {
        return r2.zzd((r2.zzd(2) + 1) * 8);
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zza(zzfu r15) throws zzch {
        zzeq.zzb(this.zze);
    L4:
        if (r15.zzb() <= 0) goto L108;
        int r0 = this.zzh;
        boolean r2 = true;
        if (r0 != 0) goto L8;
        if (r15.zzm() != 86) goto L4;
        this.zzh = 1;
        goto L4
    L8:
        if (r0 != 1) goto L10;
        int r1 = r15.zzm();
        if ((r1 & 224) != 224) goto L103;
        this.zzk = r1;
        this.zzh = 2;
        goto L4
    L103:
        if (r1 == 86) goto L4;
    L104:
        this.zzh = 0;
        goto L4
    L10:
        if (r0 != 2) goto L11;
        int r3 = ((this.zzk & (-225)) << 8) | r15.zzm();
        this.zzj = r3;
        zzfu r4 = this.zzc;
        if (r3 <= r4.zzM().length) goto L99;
        r4.zzH(r3);
        zzft r5 = this.zzd;
        byte[] r6 = this.zzc.zzM();
        r5.zzj(r6, r6.length);
    L99:
        this.zzi = 0;
        this.zzh = 3;
        goto L4
    L11:
        int r7 = Math.min(r15.zzb(), this.zzj - this.zzi);
        r15.zzG(this.zzd.zza, this.zzi, r7);
        int r8 = this.zzi + r7;
        this.zzi = r8;
        if (r8 != this.zzj) goto L4;
        this.zzd.zzk(0);
        zzft r9 = this.zzd;
        if (r9.zzo() == true) goto L67;
        this.zzm = true;
        int r10 = r9.zzd(1);
        if (r10 != 1) goto L18;
        int r11 = r9.zzd(1);
        int r12 = 1;
    L19:
        this.zzn = r11;
        if (r11 != 0) goto L65;
        if (r12 != 1) goto L24;
        zzg(r9);
        r12 = 1;
    L24:
        if (r9.zzo() == false) goto L63;
        this.zzo = r9.zzd(6);
        int r13 = r9.zzd(4);
        int r14 = r9.zzd(3);
        if (r13 != 0) goto L61;
        if (r14 != 0) goto L61;
        if (r12 != 0) goto L32;
        int r16 = r9.zzc();
        int r17 = zzf(r9);
        r9.zzk(r16);
        byte[] r18 = new byte[(r17 + 7) / 8];
        r9.zzg(r18, 0, r17);
        zzal r19 = new zzal();
        r19.zzK(this.zzf);
        r19.zzX("audio/mp4a-latm");
        r19.zzz(this.zzv);
        r19.zzy(this.zzu);
        r19.zzY(this.zzs);
        r19.zzL(Collections.singletonList(r18));
        r19.zzO(this.zza);
        r19.zzV(this.zzb);
        zzan r20 = r19.zzad();
        if (r20.equals(this.zzg) == true) goto L33;
        this.zzg = r20;
        this.zzt = 1024000000 / ((long) r20.zzB);
        this.zze.zzl(r20);
    L33:
        int r21 = r9.zzd(3);
        this.zzp = r21;
        if (r21 == 0) goto L49;
        if (r21 == 1) goto L48;
        if (r21 == 3) goto L47;
        if (r21 == 4) goto L47;
        if (r21 == 5) goto L47;
        if (r21 != 6) goto L42;
    L46:
        r9.zzm(1);
    L50:
        boolean r22 = r9.zzo();
        this.zzq = r22;
        this.zzr = 0;
        if (r22 == false) goto L58;
        if (r12 == 1) goto L56;
    L53:
        boolean r23 = r9.zzo();
        this.zzr = (this.zzr << 8) + ((long) r9.zzd(8));
        if (r23 == true) goto L53;
    L56:
        this.zzr = zzg(r9);
    L58:
        if (r9.zzo() == false) goto L70;
        r9.zzm(8);
    L70:
        if (this.zzn != 0) goto L95;
        if (this.zzo != 0) goto L93;
        if (this.zzp != 0) goto L91;
        int r24 = 0;
    L76:
        int r25 = r9.zzd(8);
        int r110 = r24 + r25;
        if (r25 != 255) goto L78;
        r24 = r110;
        goto L76
    L78:
        int r26 = r9.zzc();
        if ((r26 & 7) != 0) goto L81;
        this.zzc.zzK(r26 >> 3);
    L82:
        this.zze.zzq(this.zzc, r110);
        if (this.zzl != (-9223372036854775807L)) goto L86;
        r2 = false;
    L86:
        zzeq.zzf(r2);
        this.zze.zzs(this.zzl, 1, r110, 0, null);
        this.zzl += this.zzt;
        if (this.zzq == false) goto L104;
        r9.zzm((int) this.zzr);
        goto L104
    L81:
        r9.zzg(this.zzc.zzM(), 0, r110 * 8);
        this.zzc.zzK(0);
        goto L82
    L91:
        throw zzch.zza(null, null);
    L93:
        throw zzch.zza(null, null);
    L95:
        throw zzch.zza(null, null);
    L42:
        if (r21 == 7) goto L46;
        throw new IllegalStateException();
    L47:
        r9.zzm(6);
        goto L50
    L48:
        r9.zzm(9);
        goto L50
    L49:
        r9.zzm(8);
        goto L50
    L32:
        r9.zzm(((int) zzg(r9)) - zzf(r9));
    L61:
        throw zzch.zza(null, null);
    L63:
        throw zzch.zza(null, null);
    L65:
        throw zzch.zza(null, null);
    L18:
        r12 = r10;
        r11 = 0;
        goto L19
    L67:
        if (this.zzm == true) goto L70;
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzb(zzadx r3, zzapo r4) {
        r4.zzc();
        this.zze = r3.zzw(r4.zza(), 1);
        this.zzf = r4.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzd(long r1, int r3) {
        this.zzl = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zze() {
        this.zzh = 0;
        this.zzl = -9223372036854775807L;
        this.zzm = false;
    }
}
