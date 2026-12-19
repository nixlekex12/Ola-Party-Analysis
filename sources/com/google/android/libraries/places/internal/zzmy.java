package com.google.android.libraries.places.internal;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzmy extends zzna {
    final char[] zza;

    zzmy(String r4, String r5) {
        zzmx r6 = new zzmx("base16()", "0123456789ABCDEF".toCharArray());
        super(r6, null);
        this.zza = new char[512];
        int r0 = 0;
        if (zzmx.zzc(r6).length != 16) goto L5;
        boolean r7 = true;
    L6:
        zziy.zzd(r7);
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

    @Override // com.google.android.libraries.places.internal.zzna, com.google.android.libraries.places.internal.zznb
    final void zza(Appendable r3, byte[] r4, int r5, int r6) throws IOException {
        int r0 = 0;
        zziy.zzi(0, r6, r4.length);
    L3:
        if (r0 >= r6) goto L5;
        int r7 = r4[r0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        r3.append(this.zza[r7]);
        r3.append(this.zza[r7 | 256]);
        r0 = r0 + 1;
        goto L3
    }
}
