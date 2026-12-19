package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.Arrays;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes3.dex */
final class zzale extends zzali {
    private static final byte[] zza = null;
    private static final byte[] zzb = null;
    private boolean zzc;

    static {
        zza = new byte[]{79, 112, 117, 115, 72, 101, 97, 100};
        zzb = new byte[]{79, 112, 117, 115, 84, 97, 103, 115};
    }

    zzale() {
    }

    public static boolean zzd(zzfu r1) {
        return zzk(r1, zza);
    }

    private static boolean zzk(zzfu r4, byte[] r5) {
        if (r4.zzb() >= 8) goto L5;
        return false;
    L5:
        int r0 = r4.zzd();
        byte[] r3 = new byte[8];
        r4.zzG(r3, 0, 8);
        r4.zzK(r0);
        return Arrays.equals(r3, r5);
    }

    @Override // com.google.android.gms.internal.ads.zzali
    protected final long zza(zzfu r3) {
        return zzg(zzaep.zzd(r3.zzM()));
    }

    @Override // com.google.android.gms.internal.ads.zzali
    protected final void zzb(boolean r1) {
        super.zzb(r1);
        if (r1 == false) goto L6;
        this.zzc = false;
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzali
    @EnsuresNonNullIf
    protected final boolean zzc(zzfu r3, long r4, zzalf r6) throws zzch {
        if (zzk(r3, zza) == false) goto L11;
        byte[] r5 = Arrays.copyOf(r3.zzM(), r3.zze());
        int r7 = r5[9] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        List r8 = zzaep.zze(r5);
        if (r6.zza != null) goto L17;
        zzal r0 = new zzal();
        r0.zzX("audio/opus");
        r0.zzy(r7);
        r0.zzY(48000);
        r0.zzL(r8);
        zzan r9 = r0.zzad();
    L8:
        r6.zza = r9;
        return true;
    L17:
        return true;
    L11:
        if (zzk(r3, zzb) == false) goto L18;
        zzeq.zzb(r6.zza);
        if (this.zzc == true) goto L17;
        this.zzc = true;
        r3.zzL(8);
        zzcd r10 = zzafg.zzb(zzgbc.zzl(zzafg.zzc(r3, false, false).zzb));
        if (r10 == null) goto L17;
        zzal r11 = r6.zza.zzb();
        r11.zzQ(r10.zzd(r6.zza.zzl));
        r9 = r11.zzad();
        goto L8
    L18:
        zzeq.zzb(r6.zza);
        return false;
    }
}
