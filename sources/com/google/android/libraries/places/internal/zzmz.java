package com.google.android.libraries.places.internal;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzmz extends zzna {
    zzmz(String r2, String r3, @CheckForNull Character r4) {
        zzmx r0 = new zzmx(r2, r3.toCharArray());
        super(r0, r4);
        if (zzmx.zzc(r0).length != 64) goto L5;
        boolean r5 = true;
    L6:
        zziy.zzd(r5);
        return;
    L5:
        r5 = false;
        goto L6
    }

    @Override // com.google.android.libraries.places.internal.zzna, com.google.android.libraries.places.internal.zznb
    final void zza(Appendable r6, byte[] r7, int r8, int r9) throws IOException {
        int r0 = 0;
        zziy.zzi(0, r9, r7.length);
        int r10 = r9;
    L4:
        if (r10 < 3) goto L6;
        int r1 = r0 + 1;
        int r2 = r7[r0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r3 = r7[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r4 = r1 + 1;
        int r5 = ((r2 << 16) | (r3 << 8)) | (r7[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        r6.append(this.zzb.zza(r5 >>> 18));
        r6.append(this.zzb.zza((r5 >>> 12) & 63));
        r6.append(this.zzb.zza((r5 >>> 6) & 63));
        r6.append(this.zzb.zza(r5 & 63));
        r0 = r4 + 1;
        r10 = r10 - 3;
        goto L4
    L6:
        if (r0 >= r9) goto L10;
        zzc(r6, r7, r0, r9 - r0);
        return;
    }
}
