package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
final class zzsi extends zzea {
    private static final int zzd = 0;

    static {
        zzd = Float.floatToIntBits(Float.NaN);
    }

    zzsi() {
    }

    private static void zzo(int r4, ByteBuffer r5) {
        int r6 = Float.floatToIntBits((float) (((double) r4) * 4.656612875245797E-10d));
        if (r6 != zzd) goto L5;
        r6 = Float.floatToIntBits(0.0f);
    L5:
        r5.putInt(r6);
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    public final void zze(ByteBuffer r8) {
        int r0 = r8.position();
        int r1 = r8.limit();
        int r2 = r1 - r0;
        int r3 = this.zzb.zzd;
        if (r3 != 21) goto L5;
        ByteBuffer r4 = zzj((r2 / 3) * 4);
    L22:
        if (r0 >= r1) goto L24;
        int r5 = (r8.get(r0) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        int r6 = (r8.get(r0 + 1) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16;
        int r7 = r5 | r6;
        zzo(r7 | ((r8.get(r0 + 2) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24), r4);
        r0 = r0 + 3;
    L24:
        r8.position(r8.limit());
        r4.flip();
        return;
    L5:
        if (r3 != 22) goto L7;
        r4 = zzj(r2);
    L19:
        if (r0 >= r1) goto L24;
        int r9 = r8.get(r0) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r10 = (r8.get(r0 + 1) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        int r11 = (r8.get(r0 + 2) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16;
        int r12 = (r9 | r10) | r11;
        zzo(r12 | ((r8.get(r0 + 3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24), r4);
        r0 = r0 + 4;
        goto L19
    L7:
        if (r3 != 1342177280) goto L9;
        r4 = zzj((r2 / 3) * 4);
    L16:
        if (r0 >= r1) goto L24;
        int r13 = (r8.get(r0 + 2) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        int r14 = (r8.get(r0 + 1) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16;
        int r15 = r13 | r14;
        zzo(r15 | ((r8.get(r0) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24), r4);
        r0 = r0 + 3;
        goto L16
    L9:
        if (r3 != 1610612736) goto L14;
        r4 = zzj(r2);
    L11:
        if (r0 >= r1) goto L24;
        int r16 = r8.get(r0 + 3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r17 = (r8.get(r0 + 2) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        int r18 = (r8.get(r0 + 1) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16;
        int r19 = (r16 | r17) | r18;
        zzo(r19 | ((r8.get(r0) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24), r4);
        r0 = r0 + 4;
        goto L11
    L14:
        throw new IllegalStateException();
    }

    @Override // com.google.android.gms.internal.ads.zzea
    public final zzdx zzi(zzdx r4) throws zzdy {
        int r0 = r4.zzd;
        int r1 = zzgd.zza;
        if (r0 == 21) goto L15;
        if (r0 == 1342177280) goto L15;
        if (r0 == 22) goto L15;
        if (r0 == 1610612736) goto L15;
        if (r0 != 4) goto L13;
        return zzdx.zza;
    L13:
        throw new zzdy("Unhandled input format:", r4);
    L15:
        return new zzdx(r4.zzb, r4.zzc, 4);
    }
}
