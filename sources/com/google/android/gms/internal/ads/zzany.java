package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Arrays;
import java.util.Collections;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzany implements zzaoc {
    private static final byte[] zza = null;
    private final boolean zzb;
    private final zzft zzc;
    private final zzfu zzd;

    @Nullable
    private final String zze;
    private final int zzf;
    private String zzg;
    private zzafa zzh;
    private zzafa zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private boolean zzm;
    private boolean zzn;
    private int zzo;
    private int zzp;
    private int zzq;
    private boolean zzr;
    private long zzs;
    private int zzt;
    private long zzu;
    private zzafa zzv;
    private long zzw;

    static {
        zza = new byte[]{73, 68, 51};
    }

    public zzany(boolean r4, @Nullable String r5, int r6) {
        this.zzc = new zzft(new byte[7], 7);
        this.zzd = new zzfu(Arrays.copyOf(zza, 10));
        zzh();
        this.zzo = -1;
        this.zzp = -1;
        this.zzs = -9223372036854775807L;
        this.zzu = -9223372036854775807L;
        this.zzb = r4;
        this.zze = r5;
        this.zzf = r6;
    }

    public static boolean zzf(int r1) {
        if ((r1 & 65526) != 65520) goto L6;
        return true;
    L6:
        return false;
    }

    private final void zzg() {
        this.zzn = false;
        zzh();
    }

    private final void zzh() {
        this.zzj = 0;
        this.zzk = 0;
        this.zzl = 256;
    }

    private final void zzi() {
        this.zzj = 3;
        this.zzk = 0;
    }

    private final void zzj(zzafa r2, long r3, int r5, int r6) {
        this.zzj = 4;
        this.zzk = r5;
        this.zzv = r2;
        this.zzw = r3;
        this.zzt = r6;
    }

    private final boolean zzk(zzfu r3, byte[] r4, int r5) {
        int r0 = Math.min(r3.zzb(), r5 - this.zzk);
        r3.zzG(r4, this.zzk, r0);
        int r6 = this.zzk + r0;
        this.zzk = r6;
        if (r6 != r5) goto L6;
        return true;
    L6:
        return false;
    }

    private static final boolean zzl(byte r0, byte r1) {
        return zzf((r1 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | 65280);
    }

    private static final boolean zzm(zzfu r2, byte[] r3, int r4) {
        if (r2.zzb() >= r4) goto L5;
        return false;
    L5:
        r2.zzG(r3, 0, r4);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zza(zzfu r17) throws zzch {
        this.zzh.getClass();
        int r0 = zzgd.zza;
    L4:
        if (r17.zzb() <= 0) goto L124;
        int r1 = this.zzj;
        int r2 = 13;
        boolean r8 = false;
        int r9 = 2;
        if (r1 != 0) goto L7;
        byte[] r3 = r17.zzM();
        int r11 = r17.zzd();
        int r12 = r17.zze();
    L49:
        if (r11 >= r12) goto L123;
        int r13 = r11 + 1;
        int r14 = r3[r11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (this.zzl == 512) goto L53;
    L103:
        int r4 = this.zzl;
        int r10 = r4 | r14;
        if (r10 != 329) goto L106;
        int r15 = 768;
    L120:
        this.zzl = r15;
    L121:
        r11 = r13;
        r2 = 13;
    L122:
        r9 = 2;
        goto L49
    L106:
        if (r10 != 511) goto L108;
        r15 = 512;
        goto L120
    L108:
        if (r10 != 836) goto L110;
        r15 = Segment.SHARE_MINIMUM;
        goto L120
    L110:
        if (r10 == 1075) goto L115;
        if (r4 == 256) goto L121;
        this.zzl = 256;
        r11 = r13 - 1;
        r2 = 13;
        goto L122
    L115:
        this.zzj = 2;
        this.zzk = 3;
        this.zzt = 0;
        this.zzd.zzK(0);
    L116:
        r17.zzK(r13);
        goto L4
    L53:
        if (zzl((byte) -1, (byte) r14) == false) goto L103;
        if (this.zzn == true) goto L95;
        int r16 = r13 - 2;
        r17.zzK(r16 + 1);
        if (zzm(r17, this.zzc.zza, 1) == false) goto L103;
        this.zzc.zzk(4);
        int r18 = this.zzc.zzd(1);
        int r19 = this.zzo;
        if (r19 == (-1)) goto L63;
        if (r18 != r19) goto L103;
    L63:
        if (this.zzp == (-1)) goto L71;
        if (zzm(r17, this.zzc.zza, 1) == false) goto L95;
        this.zzc.zzk(r9);
        if (this.zzc.zzd(4) != this.zzp) goto L103;
        r17.zzK(r16 + 2);
    L71:
        if (zzm(r17, this.zzc.zza, 4) == false) goto L95;
        this.zzc.zzk(14);
        int r20 = this.zzc.zzd(r2);
        if (r20 < 7) goto L103;
        byte[] r21 = r17.zzM();
        int r5 = r17.zze();
        int r110 = r16 + r20;
        if (r110 >= r5) goto L95;
        byte r22 = r21[r110];
        if (r22 != (-1)) goto L86;
        int r111 = r110 + 1;
        if (r111 == r5) goto L95;
        byte r6 = r21[r111];
        if (zzl((byte) -1, r6) == false) goto L103;
        if (((r6 & 8) >> 3) != r18) goto L103;
    L86:
        if (r22 != 73) goto L103;
        int r23 = r110 + 1;
        if (r23 == r5) goto L95;
        if (r21[r23] != 68) goto L103;
        int r112 = r110 + 2;
        if (r112 == r5) goto L95;
        if (r21[r112] != 51) goto L103;
    L95:
        this.zzq = (r14 & 8) >> 3;
        if (1 == ((r14 & 1) ^ 1)) goto L98;
        boolean r7 = false;
    L99:
        this.zzm = r7;
        if (this.zzn == true) goto L102;
        this.zzj = 1;
        this.zzk = 0;
        goto L116
    L102:
        zzi();
        goto L116
    L98:
        r7 = true;
        goto L99
    L123:
        r17.zzK(r11);
        goto L4
    L7:
        if (r1 != 1) goto L9;
        if (r17.zzb() == 0) goto L4;
        zzft r24 = this.zzc;
        r24.zza[0] = r17.zzM()[r17.zzd()];
        r24.zzk(2);
        int r25 = this.zzc.zzd(4);
        int r26 = this.zzp;
        if (r26 == (-1)) goto L45;
        if (r25 == r26) goto L45;
        zzg();
    L45:
        if (this.zzn == true) goto L47;
        this.zzn = true;
        this.zzo = this.zzq;
        this.zzp = r25;
    L47:
        zzi();
        goto L4
    L9:
        if (r1 != 2) goto L10;
        if (zzk(r17, this.zzd.zzM(), 10) == false) goto L4;
        this.zzi.zzq(this.zzd, 10);
        this.zzd.zzK(6);
        zzafa r27 = this.zzi;
        long r28 = 0;
        int r29 = 10 + this.zzd.zzl();
        int r30 = 10;
    L37:
        zzj(r27, r28, r30, r29);
        goto L4
    L10:
        if (r1 != 3) goto L11;
        if (true == this.zzm) goto L20;
        int r31 = 5;
    L22:
        if (zzk(r17, this.zzc.zza, r31) == false) goto L4;
        this.zzc.zzk(0);
        if (this.zzr == true) goto L29;
        int r32 = this.zzc.zzd(2) + 1;
        if (r32 == 2) goto L28;
        zzfk.zzf("AdtsReader", "Detected audio object type: " + r32 + ", but assuming AAC LC.");
    L28:
        this.zzc.zzm(5);
        int r33 = this.zzc.zzd(3);
        int r34 = this.zzp;
        byte[] r35 = {(byte) (((r34 >> 1) & 7) | 16), (byte) (((r33 << 3) & 120) | ((r34 << 7) & TJ.FLAG_FORCESSE3))};
        zzacp r36 = zzacq.zza(r35);
        zzal r37 = new zzal();
        r37.zzK(this.zzg);
        r37.zzX("audio/mp4a-latm");
        r37.zzz(r36.zzc);
        r37.zzy(r36.zzb);
        r37.zzY(r36.zza);
        r37.zzL(Collections.singletonList(r35));
        r37.zzO(this.zze);
        r37.zzV(this.zzf);
        zzan r38 = r37.zzad();
        this.zzs = 1024000000 / ((long) r38.zzB);
        this.zzh.zzl(r38);
        this.zzr = true;
    L30:
        this.zzc.zzm(4);
        int r39 = this.zzc.zzd(13) - 7;
        if (this.zzm == false) goto L33;
        r39 = r39 - 2;
    L33:
        r29 = r39;
        r27 = this.zzh;
        r28 = this.zzs;
        r30 = 0;
        goto L37
    L29:
        this.zzc.zzm(10);
        goto L30
    L20:
        r31 = 7;
        goto L22
    L11:
        int r40 = Math.min(r17.zzb(), this.zzt - this.zzk);
        this.zzv.zzq(r17, r40);
        int r41 = this.zzk + r40;
        this.zzk = r41;
        if (r41 != this.zzt) goto L4;
        if (this.zzu == (-9223372036854775807L)) goto L16;
        r8 = true;
    L16:
        zzeq.zzf(r8);
        this.zzv.zzs(this.zzu, 1, this.zzt, 0, null);
        this.zzu += this.zzw;
        zzh();
        goto L4
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzb(zzadx r3, zzapo r4) {
        r4.zzc();
        this.zzg = r4.zzb();
        zzafa r0 = r3.zzw(r4.zza(), 1);
        this.zzh = r0;
        this.zzv = r0;
        if (this.zzb == false) goto L6;
        r4.zzc();
        zzafa r5 = r3.zzw(r4.zza(), 5);
        this.zzi = r5;
        zzal r1 = new zzal();
        r1.zzK(r4.zzb());
        r1.zzX("application/id3");
        r5.zzl(r1.zzad());
        return;
    L6:
        this.zzi = new zzadt();
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzd(long r1, int r3) {
        this.zzu = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zze() {
        this.zzu = -9223372036854775807L;
        zzg();
    }
}
