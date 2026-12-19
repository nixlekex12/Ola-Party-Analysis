package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhe {
    public static Object zza(@NonNull Bundle r2, String r3, Class r4, Object r5) {
        Object r6 = r2.get(r3);
        if (r6 != null) goto L6;
        return r5;
    L6:
        if (r4.isAssignableFrom(r6.getClass()) == false) goto L9;
        return r6;
    L9:
        throw new IllegalStateException(String.format("Invalid conditional user property field type. '%s' expected [%s] but was [%s]", new Object[]{r3, r4.getCanonicalName(), r6.getClass().getCanonicalName()}));
    }

    public static void zzb(@NonNull Bundle r4, @NonNull Object r5) {
        if ((r5 instanceof Double) == false) goto L7;
        r4.putDouble("value", ((Double) r5).doubleValue());
        return;
    L7:
        if ((r5 instanceof Long) == false) goto L10;
        r4.putLong("value", ((Long) r5).longValue());
        return;
    L10:
        r4.putString("value", r5.toString());
    }
}
