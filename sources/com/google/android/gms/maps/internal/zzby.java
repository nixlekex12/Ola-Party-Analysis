package com.google.android.gms.maps.internal;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzby {
    private zzby() {
    }

    private static <T extends Parcelable> T zza(@Nullable Bundle r3, String r4) {
        if (r3 != null) goto L5;
        return null;
    L5:
        r3.setClassLoader(zzby.class.getClassLoader());
        Bundle r5 = r3.getBundle("map_state");
        if (r5 != null) goto L8;
        return null;
    L8:
        r5.setClassLoader(zzby.class.getClassLoader());
        return (T) r5.getParcelable(r4);
    }

    public static void zza(@Nullable Bundle r2, @Nullable Bundle r3) {
        if (r2 == null) goto L21;
        if (r3 == null) goto L23;
        Parcelable r1 = zza(r2, "MapOptions");
        if (r1 == null) goto L8;
        zza(r3, "MapOptions", r1);
    L8:
        Parcelable r4 = zza(r2, "StreetViewPanoramaOptions");
        if (r4 == null) goto L11;
        zza(r3, "StreetViewPanoramaOptions", r4);
    L11:
        Parcelable r5 = zza(r2, "camera");
        if (r5 == null) goto L15;
        zza(r3, "camera", r5);
    L15:
        if (r2.containsKey("position") == false) goto L18;
        r3.putString("position", r2.getString("position"));
    L18:
        if (r2.containsKey("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT") == false) goto L22;
        r3.putBoolean("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT", r2.getBoolean("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT", false));
        return;
    L22:
        return;
    L23:
        return;
    }

    public static void zza(Bundle r3, String r4, Parcelable r5) {
        r3.setClassLoader(zzby.class.getClassLoader());
        Bundle r2 = r3.getBundle("map_state");
        if (r2 != null) goto L5;
        r2 = new Bundle();
    L5:
        r2.setClassLoader(zzby.class.getClassLoader());
        r2.putParcelable(r4, r5);
        r3.putBundle("map_state", r2);
    }
}
