package com.google.android.libraries.places.internal;

import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzft {
    public static int zza(@Nullable String r8) {
        if (r8 != null) goto L6;
        return 13;
    L6:
        switch(r8.hashCode()) {
            case -1698126997: goto L24;
            case -1125000185: goto L21;
            case -813482689: goto L18;
            case 2524: goto L15;
            case 1023286998: goto L12;
            case 1831775833: goto L9;
            default: goto L26;
        };
    L26:
        byte r9 = -1;
    L27:
        if (r9 == 0) goto L42;
        if (r9 == 1) goto L42;
        if (r9 == 2) goto L40;
        if (r9 == 3) goto L38;
        if (r9 == 4) goto L36;
        if (r9 == 5) goto L34;
        return 13;
    L34:
        return 9013;
    L36:
        return 9012;
    L38:
        return 9011;
    L40:
        return 9010;
    L42:
        return 0;
    L9:
        if (r8.equals("OVER_QUERY_LIMIT") == false) goto L26;
        r9 = 2;
        goto L27
    L12:
        if (r8.equals("NOT_FOUND") == false) goto L26;
        r9 = 5;
        goto L27
    L15:
        if (r8.equals("OK") == false) goto L26;
        r9 = 0;
        goto L27
    L18:
        if (r8.equals("ZERO_RESULTS") == false) goto L26;
        r9 = 1;
        goto L27
    L21:
        if (r8.equals("INVALID_REQUEST") == false) goto L26;
        r9 = 4;
        goto L27
    L24:
        if (r8.equals("REQUEST_DENIED") == false) goto L26;
        r9 = 3;
        goto L27
    }

    @Nullable
    public static String zzb(@Nullable String r1, @Nullable String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return r1;
    L5:
        return r2;
    }
}
