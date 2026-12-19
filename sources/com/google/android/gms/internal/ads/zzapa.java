package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzapa implements zzadu {
    public static final zzaea zza = null;
    private final zzgb zzb;
    private final SparseArray zzc;
    private final zzfu zzd;
    private final zzaox zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private long zzi;

    @Nullable
    private zzaow zzj;
    private zzadx zzk;
    private boolean zzl;

    static {
        zza = new zzaoy();
    }

    public zzapa() {
        this.zzb = new zzgb(0);
        this.zzd = new zzfu(4096);
        this.zzc = new SparseArray();
        this.zze = new zzaox();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final int zzb(zzadv r17, zzaeq r18) throws IOException {
        zzeq.zzb(this.zzk);
        long r10 = r17.zzd();
        if (r10 == (-1)) goto L10;
        zzaox r4 = this.zze;
        if (r4.zze() == true) goto L10;
        return r4.zza(r17, r18);
    L10:
        if (this.zzl == true) goto L15;
        this.zzl = true;
        zzaox r5 = this.zze;
        if (r5.zzb() == (-9223372036854775807L)) goto L14;
        zzaow r15 = new zzaow(r5.zzd(), r5.zzb(), r10);
        this.zzj = r15;
        this.zzk.zzO(r15.zzb());
        goto L15
    L14:
        this.zzk.zzO(new zzaes(r5.zzb(), 0));
    L15:
        zzaow r6 = this.zzj;
        if (r6 != null) goto L18;
    L22:
        r17.zzj();
        if (r10 == (-1)) goto L25;
        long r11 = r10 - r17.zze();
    L27:
        if (r11 == (-1)) goto L33;
        if (r11 >= 4) goto L33;
        return -1;
    L33:
        if (r17.zzm(this.zzd.zzM(), 0, 4, true) == true) goto L35;
        return -1;
    L35:
        this.zzd.zzK(0);
        int r3 = this.zzd.zzg();
        if (r3 != 441) goto L39;
        return -1;
    L39:
        if (r3 != 442) goto L43;
        zzadi r1 = (zzadi) r17;
        r1.zzm(this.zzd.zzM(), 0, 10, false);
        this.zzd.zzK(9);
        r1.zzo((this.zzd.zzm() & 7) + 14, false);
        return 0;
    L43:
        if (r3 != 443) goto L47;
        zzadi r2 = (zzadi) r17;
        r2.zzm(this.zzd.zzM(), 0, 2, false);
        this.zzd.zzK(0);
        r2.zzo(this.zzd.zzq() + 6, false);
        return 0;
    L47:
        if ((r3 >> 8) == 1) goto L50;
        ((zzadi) r17).zzo(1, false);
        return 0;
    L50:
        int r7 = r3 & 255;
        zzaoz r8 = (zzaoz) this.zzc.get(r7);
        if (this.zzf == true) goto L74;
        if (r8 != null) goto L66;
        zzaoc r9 = null;
        if (r7 != 189) goto L58;
        zzaoc r12 = new zzans(null, 0);
        boolean r13 = true;
    L56:
        this.zzg = r13;
    L57:
        this.zzi = r17.zzf();
        r9 = r12;
    L64:
        if (r9 == null) goto L66;
        r9.zzb(this.zzk, new zzapo(Integer.MIN_VALUE, r7, 256));
        zzaoz r14 = new zzaoz(r9, this.zzb);
        this.zzc.put(r7, r14);
        r8 = r14;
        goto L66
    L58:
        r13 = true;
        if ((r7 & 224) != 192) goto L62;
        r12 = new zzaoq(null, 0);
        goto L56
    L62:
        if ((r7 & 240) != 224) goto L64;
        r12 = new zzaoe(null);
        this.zzh = true;
    L66:
        long r16 = 1048576;
        if (this.zzg == false) goto L72;
        if (this.zzh == false) goto L72;
        r16 = this.zzi + 8192;
    L72:
        if (r17.zzf() <= r16) goto L74;
        this.zzf = true;
        this.zzk.zzD();
    L74:
        zzadi r19 = (zzadi) r17;
        r19.zzm(this.zzd.zzM(), 0, 2, false);
        this.zzd.zzK(0);
        int r20 = this.zzd.zzq() + 6;
        if (r8 != null) goto L77;
        r19.zzo(r20, false);
    L78:
        return 0;
    L77:
        this.zzd.zzH(r20);
        r19.zzn(this.zzd.zzM(), 0, r20, false);
        this.zzd.zzK(6);
        r8.zza(this.zzd);
        zzfu r21 = this.zzd;
        r21.zzJ(r21.zzc());
        goto L78
    L25:
        r11 = -1;
        goto L27
    L18:
        if (r6.zze() == false) goto L22;
        return r6.zza(r17, r18);
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final /* synthetic */ List zzc() {
        return zzgbc.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zzd(zzadx r1) {
        this.zzk = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zze(long r5, long r7) {
        zzgb r6 = this.zzb;
        if (r6.zzf() == (-9223372036854775807L)) goto L10;
        long r0 = r6.zzd();
        if (r0 != (-9223372036854775807L)) goto L7;
    L11:
        zzaow r8 = this.zzj;
        int r9 = 0;
        if (r8 == null) goto L15;
        r8.zzd(r7);
    L15:
        if (r9 >= this.zzc.size()) goto L17;
        ((zzaoz) this.zzc.valueAt(r9)).zzb();
        r9 = r9 + 1;
        goto L15
    L17:
        return;
    L7:
        if (r0 == 0) goto L11;
        if (r0 == r7) goto L11;
    L10:
        r6.zzi(r7);
        goto L11
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final boolean zzf(zzadv r10) throws IOException {
        byte[] r1 = new byte[14];
        zzadi r11 = (zzadi) r10;
        r11.zzm(r1, 0, 14, false);
        int r0 = r1[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r4 = r1[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r6 = r1[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r2 = ((r0 << 24) | (r4 << 16)) | (r6 << 8);
        if ((r2 | (r1[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) == 442) goto L6;
        return false;
    L6:
        if ((r1[4] & 196) == 68) goto L9;
        return false;
    L9:
        if ((r1[6] & 4) == 4) goto L12;
        return false;
    L12:
        if ((r1[8] & 4) == 4) goto L15;
        return false;
    L15:
        if ((r1[9] & 1) == 1) goto L18;
        return false;
    L18:
        if ((r1[12] & 3) == 3) goto L20;
        return false;
    L20:
        r11.zzl(r1[13] & 7, false);
        r11.zzm(r1, 0, 3, false);
        int r12 = (r1[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16;
        int r3 = (r1[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        int r13 = r12 | r3;
        if ((r13 | (r1[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) != 1) goto L23;
        return true;
    L23:
        return false;
    }
}
