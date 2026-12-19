package com.google.android.gms.internal.measurement;

import android.net.Uri;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhg {
    private final Map zza;

    zzhg(Map r1) {
        this.zza = r1;
    }

    @Nullable
    public final String zza(@Nullable Uri r1, @Nullable String r2, @Nullable String r3, String r4) {
        if (r1 == null) goto L9;
        String r5 = r1.toString();
        Map r6 = (Map) this.zza.get(r5);
        if (r6 != null) goto L8;
        return null;
    L8:
        return (String) r6.get("".concat(String.valueOf(r4)));
    L9:
        return null;
    }
}
