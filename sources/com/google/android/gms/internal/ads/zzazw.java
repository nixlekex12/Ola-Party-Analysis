package com.google.android.gms.internal.ads;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzazw extends Enum implements zzhbs {
    public static final zzazw zza = null;
    public static final zzazw zzb = null;
    public static final zzazw zzc = null;
    public static final zzazw zzd = null;
    public static final zzazw zze = null;
    public static final zzazw zzf = null;
    public static final zzazw zzg = null;
    private static final zzhbt zzh = null;
    private static final /* synthetic */ zzazw[] zzi = null;
    private final int zzj;

    static {
        zzazw r0 = new zzazw("UNSUPPORTED", 0, 0);
        zza = r0;
        zzazw r1 = new zzazw("ARM7", 1, 2);
        zzb = r1;
        zzazw r3 = new zzazw("X86", 2, 4);
        zzc = r3;
        zzazw r6 = new zzazw("ARM64", 3, 5);
        zzd = r6;
        zzazw r8 = new zzazw("X86_64", 4, 6);
        zze = r8;
        zzazw r11 = new zzazw("RISCV64", 5, 7);
        zzf = r11;
        zzazw r13 = new zzazw(GrsBaseInfo.CountryCodeSource.UNKNOWN, 6, 999);
        zzg = r13;
        zzi = new zzazw[]{r0, r1, r3, r6, r8, r11, r13};
        zzh = new zzazv();
    }

    private zzazw(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzj = r3;
    }

    public static zzazw[] values() {
        return (zzazw[]) zzi.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzj);
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        return this.zzj;
    }
}
