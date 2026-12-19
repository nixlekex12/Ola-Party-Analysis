package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfic {
    public static Bundle zza(Bundle r0, String r1) {
        Bundle r2 = r0.getBundle(r1);
        if (r2 == null) goto L5;
        return r2;
    L5:
        return new Bundle();
    }

    public static void zzb(Bundle r0, @Nullable String r1, @Nullable Bundle r2) {
        if (r2 == null) goto L5;
        r0.putBundle(r1, r2);
        return;
    }

    public static void zzc(Bundle r0, @Nullable String r1, @Nullable String r2) {
        if (r2 == null) goto L5;
        r0.putString(r1, r2);
        return;
    }

    public static void zzd(Bundle r1, @Nullable String r2, @Nullable List r3) {
        if (r3 == null) goto L5;
        r1.putStringArrayList(r2, new ArrayList(r3));
        return;
    }

    public static void zze(Bundle r0, @Nullable String r1, int r2, boolean r3) {
        if (r3 == false) goto L5;
        r0.putInt(r1, r2);
        return;
    }

    public static void zzf(Bundle r0, @Nullable String r1, @Nullable String r2, boolean r3) {
        if (r3 == false) goto L6;
        if (r2 == null) goto L7;
        r0.putString(r1, r2);
        return;
    L7:
        return;
    }

    public static void zzg(Bundle r0, @Nullable String r1, boolean r2, boolean r3) {
        if (r3 == false) goto L5;
        r0.putBoolean(r1, r2);
        return;
    }
}
