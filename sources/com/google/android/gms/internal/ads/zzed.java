package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class zzed extends zzea {
    public zzed() {
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    public final void zze(ByteBuffer r12) {
        int r0 = r12.position();
        int r1 = r12.limit();
        int r2 = r1 - r0;
        int r3 = this.zzb.zzd;
        if (r3 == 3) goto L15;
        if (r3 == 4) goto L14;
        if (r3 == 21) goto L13;
        if (r3 == 22) goto L14;
        if (r3 == 268435456) goto L16;
        if (r3 == 1342177280) goto L13;
        if (r3 == 1610612736) goto L14;
        throw new IllegalStateException();
    L16:
        ByteBuffer r4 = zzj(r2);
        int r5 = this.zzb.zzd;
        if (r5 == 3) goto L38;
        if (r5 == 4) goto L36;
        if (r5 == 21) goto L34;
        if (r5 == 22) goto L32;
        if (r5 == 268435456) goto L30;
        if (r5 == 1342177280) goto L28;
        if (r5 != 1610612736) goto L27;
    L24:
        if (r0 >= r1) goto L40;
        r4.put(r12.get(r0 + 1));
        r4.put(r12.get(r0));
        r0 = r0 + 4;
    L40:
        r12.position(r12.limit());
        r4.flip();
        return;
    L27:
        throw new IllegalStateException();
    L28:
        if (r0 >= r1) goto L40;
        r4.put(r12.get(r0 + 1));
        r4.put(r12.get(r0));
        r0 = r0 + 3;
    L30:
        if (r0 >= r1) goto L40;
        r4.put(r12.get(r0 + 1));
        r4.put(r12.get(r0));
        r0 = r0 + 2;
    L32:
        if (r0 >= r1) goto L40;
        r4.put(r12.get(r0 + 2));
        r4.put(r12.get(r0 + 3));
        r0 = r0 + 4;
    L34:
        if (r0 >= r1) goto L40;
        r4.put(r12.get(r0 + 1));
        r4.put(r12.get(r0 + 2));
        r0 = r0 + 3;
    L36:
        if (r0 >= r1) goto L40;
        short r6 = (short) (Math.max(-1.0f, Math.min(r12.getFloat(r0), 1.0f)) * 32767.0f);
        r4.put((byte) (r6 & 255));
        r4.put((byte) ((r6 >> 8) & 255));
        r0 = r0 + 4;
    L38:
        if (r0 >= r1) goto L40;
        r4.put((byte) 0);
        r4.put((byte) ((r12.get(r0) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) - 128));
        r0 = r0 + 1;
    L13:
        r2 = r2 / 3;
    L14:
        r2 = r2 / 2;
    L15:
        r2 = r2 + r2;
        goto L16
    }

    @Override // com.google.android.gms.internal.ads.zzea
    public final zzdx zzi(zzdx r4) throws zzdy {
        int r0 = r4.zzd;
        if (r0 == 3) goto L22;
        if (r0 == 2) goto L23;
        if (r0 == 268435456) goto L22;
        if (r0 == 21) goto L22;
        if (r0 == 1342177280) goto L22;
        if (r0 == 22) goto L22;
        if (r0 == 1610612736) goto L22;
        if (r0 == 4) goto L22;
        throw new zzdy("Unhandled input format:", r4);
    L23:
        return zzdx.zza;
    L22:
        return new zzdx(r4.zzb, r4.zzc, 2);
    }
}
