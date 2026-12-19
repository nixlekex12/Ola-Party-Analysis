package com.google.android.gms.internal.ads;

import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzafi implements zzadu {
    public static final zzaea zza = null;
    private static final int[] zzb = null;
    private static final int[] zzc = null;
    private static final byte[] zzd = null;
    private static final byte[] zze = null;
    private static final int zzf = 0;
    private final byte[] zzg;
    private boolean zzh;
    private long zzi;
    private int zzj;
    private int zzk;
    private boolean zzl;
    private int zzm;
    private int zzn;
    private long zzo;
    private zzadx zzp;
    private zzafa zzq;
    private zzaet zzr;
    private boolean zzs;

    static {
        zza = new zzafh();
        zzb = new int[]{13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
        int[] r0 = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        zzc = r0;
        int r1 = zzgd.zza;
        Charset r2 = zzfxs.zzc;
        zzd = "#!AMR\n".getBytes(r2);
        zze = "#!AMR-WB\n".getBytes(r2);
        zzf = r0[8];
    }

    public zzafi() {
        throw null;
    }

    public zzafi(int r1) {
        this.zzg = new byte[1];
        this.zzm = -1;
    }

    @RequiresNonNull
    private final int zza(zzadv r12) throws IOException {
        int r0 = this.zzk;
        if (r0 == 0) goto L45;
    L29:
        int r13 = zzaey.zza(this.zzq, r12, r0, true);
        if (r13 != (-1)) goto L32;
        return -1;
    L32:
        int r1 = this.zzk - r13;
        this.zzk = r1;
        if (r1 <= 0) goto L35;
        return 0;
    L35:
        this.zzq.zzs(this.zzi, 1, this.zzj, 0, null);
        this.zzi += 20000;
        return 0;
    L45:
        r12.zzj();     // Catch: EOFException -> L44
        ((zzadi) r12).zzm(this.zzg, 0, 1, false);     // Catch: EOFException -> L44
        byte r2 = this.zzg[0];     // Catch: EOFException -> L44
        if ((r2 & 131) > 0) goto L43;
        boolean r4 = this.zzh;     // Catch: EOFException -> L44
        int r3 = (r2 >> 3) & 15;     // Catch: EOFException -> L44
        if (r4 == true) goto L10;
    L14:
        if (r4 == false) goto L16;
    L37:
        String r14 = "WB";
        if (true == r4) goto L41;
        r14 = "NB";
    L41:
        throw zzch.zza("Illegal AMR " + r14 + " frame type " + r3, null);     // Catch: EOFException -> L44
    L16:
        if (r3 >= 12) goto L18;
    L20:
        if (r4 == false) goto L22;
        r0 = zzc[r3];     // Catch: EOFException -> L44
    L23:
        this.zzj = r0;     // Catch: EOFException -> L44
        this.zzk = r0;
        int r5 = this.zzm;
        if (r5 != (-1)) goto L27;
        this.zzm = r0;
        r5 = r0;
    L27:
        if (r5 != r0) goto L29;
        this.zzn++;
        goto L29
    L22:
        r0 = zzb[r3];     // Catch: EOFException -> L44
        goto L23
    L18:
        if (r3 > 14) goto L20;
    L10:
        if (r3 < 10) goto L20;
        if (r3 <= 13) goto L14;
    L43:
        throw zzch.zza("Invalid padding bits for frame header " + r2, null);     // Catch: EOFException -> L44
    L44:
        return -1;
    }

    private static boolean zzg(zzadv r3, byte[] r4) throws IOException {
        r3.zzj();
        int r0 = r4.length;
        byte[] r1 = new byte[r0];
        ((zzadi) r3).zzm(r1, 0, r0, false);
        return Arrays.equals(r1, r4);
    }

    private final boolean zzh(zzadv r5) throws IOException {
        byte[] r0 = zzd;
        if (zzg(r5, r0) == false) goto L7;
        this.zzh = false;
        int r1 = r0.length;
    L5:
        ((zzadi) r5).zzo(r1, false);
        return true;
    L7:
        byte[] r2 = zze;
        if (zzg(r5, r2) == false) goto L10;
        this.zzh = true;
        r1 = r2.length;
        goto L5
    L10:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final int zzb(zzadv r7, zzaeq r8) throws IOException {
        zzeq.zzb(this.zzq);
        int r9 = zzgd.zza;
        if (r7.zzf() != 0) goto L10;
        if (zzh(r7) == true) goto L10;
        throw zzch.zza("Could not find AMR header.", null);
    L10:
        if (this.zzs == true) goto L19;
        this.zzs = true;
        boolean r10 = this.zzh;
        if (true == r10) goto L14;
        String r1 = "audio/3gpp";
    L15:
        if (true == r10) goto L17;
        int r11 = JosStatusCodes.RTN_CODE_COMMON_ERROR;
    L18:
        zzafa r4 = this.zzq;
        zzal r5 = new zzal();
        r5.zzX(r1);
        r5.zzP(zzf);
        r5.zzy(1);
        r5.zzY(r11);
        r4.zzl(r5.zzad());
        goto L19
    L17:
        r11 = 16000;
        goto L18
    L14:
        r1 = "audio/amr-wb";
    L19:
        int r12 = zza(r7);
        if (this.zzl == false) goto L22;
        return r12;
    L22:
        zzaes r13 = new zzaes(-9223372036854775807L, 0);
        this.zzr = r13;
        this.zzp.zzO(r13);
        this.zzl = true;
        return r12;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final /* synthetic */ List zzc() {
        return zzgbc.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zzd(zzadx r3) {
        this.zzp = r3;
        this.zzq = r3.zzw(0, 1);
        r3.zzD();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zze(long r1, long r3) {
        this.zzi = 0;
        this.zzj = 0;
        this.zzk = 0;
        this.zzo = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final boolean zzf(zzadv r1) throws IOException {
        return zzh(r1);
    }
}
