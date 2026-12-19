package com.google.android.gms.internal.fido;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzbc extends zzbe {
    final char[] zza;

    zzbc(String r4, String r5) {
        zzbb r6 = new zzbb("base16()", "0123456789ABCDEF".toCharArray());
        super(r6, null);
        this.zza = new char[512];
        int r0 = 0;
        if (zzbb.zzc(r6).length != 16) goto L5;
        boolean r7 = true;
    L6:
        zzam.zzc(r7);
    L8:
        if (r0 >= 256) goto L10;
        this.zza[r0] = r6.zza(r0 >>> 4);
        this.zza[r0 | 256] = r6.zza(r0 & 15);
        r0 = r0 + 1;
        goto L8
    L10:
        return;
    L5:
        r7 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.fido.zzbe, com.google.android.gms.internal.fido.zzbf
    final void zza(Appendable r3, byte[] r4, int r5, int r6) throws IOException {
        int r0 = 0;
        zzam.zze(0, r6, r4.length);
    L3:
        if (r0 >= r6) goto L5;
        int r7 = r4[r0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        r3.append(this.zza[r7]);
        r3.append(this.zza[r7 | 256]);
        r0 = r0 + 1;
        goto L3
    }
}
