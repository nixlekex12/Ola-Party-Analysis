package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzbez extends zzbfa {
    zzbez() {
    }

    @Nullable
    private static final String zzb(@Nullable String r6) {
        if (TextUtils.isEmpty(r6) == false) goto L5;
        return r6;
    L5:
        int r0 = r6.length();
        int r1 = 0;
        int r2 = 0;
    L7:
        if (r2 >= r6.length()) goto L11;
        if (r6.charAt(r2) != ',') goto L11;
        r2 = r2 + 1;
    L11:
        if (r0 <= 0) goto L15;
        int r3 = r0 - 1;
        if (r6.charAt(r3) != ',') goto L15;
        r0 = r3;
    L15:
        if (r0 >= r2) goto L18;
        return null;
    L18:
        if (r2 == 0) goto L20;
        r1 = r2;
    L25:
        return r6.substring(r1, r0);
    L20:
        if (r0 != r6.length()) goto L25;
        return r6;
    }

    @Override // com.google.android.gms.internal.ads.zzbfa
    public final String zza(@Nullable String r2, String r3) {
        String r4 = zzb(r2);
        String r5 = zzb(r3);
        if (TextUtils.isEmpty(r4) == false) goto L6;
        return r5;
    L6:
        if (TextUtils.isEmpty(r5) == false) goto L9;
        return r4;
    L9:
        return r4 + "," + r5;
    }
}
