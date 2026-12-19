package com.google.android.libraries.places.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class zzgr {
    public zzgr() {
    }

    public static zzgq zzd(Context r2) {
        String r0 = r2.getPackageName();
        int r1 = 0;
        r1 = r2.getPackageManager().getPackageInfo(r0, 0).versionCode;     // Catch: PackageManager.NameNotFoundException -> L6
    L4:
        zzgn r3 = new zzgn();
        r3.zza(r0);
        r3.zzb(r1);
        r3.zzd(1);
        return r3;
    }

    public abstract int zza();

    public abstract String zzb();

    public abstract int zzc();
}
