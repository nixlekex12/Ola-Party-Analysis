package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzhkh {
    public zzhkh() {
    }

    public static zzhkh zzb(Class r2) {
        if (System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik") == false) goto L7;
        return new zzhkc(r2.getSimpleName());
    L7:
        return new zzhke(r2.getSimpleName());
    }

    public abstract void zza(String r1);
}
