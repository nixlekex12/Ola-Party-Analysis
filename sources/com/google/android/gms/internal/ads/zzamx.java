package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzamx {
    @Nullable
    public static zzamy zza(@Nullable zzamy r3, @Nullable String[] r4, Map r5) {
        int r0 = 0;
        if (r3 != null) goto L16;
        if (r4 != null) goto L7;
        return null;
    L7:
        int r2 = r4.length;
        if (r2 == 1) goto L10;
        if (r2 <= 1) goto L27;
        zzamy r6 = new zzamy();
    L13:
        if (r0 >= r2) goto L15;
        r6.zzl((zzamy) r5.get(r4[r0]));
        r0 = r0 + 1;
        goto L13
    L15:
        return r6;
    L27:
        return r3;
    L10:
        return (zzamy) r5.get(r4[0]);
    L16:
        if (r4 != null) goto L18;
    L22:
        if (r4 == null) goto L27;
        int r7 = r4.length;
        if (r7 <= 1) goto L27;
    L25:
        if (r0 >= r7) goto L27;
        r3.zzl((zzamy) r5.get(r4[r0]));
        r0 = r0 + 1;
        goto L25
    L18:
        if (r4.length != 1) goto L22;
        r3.zzl((zzamy) r5.get(r4[0]));
        return r3;
    }
}
