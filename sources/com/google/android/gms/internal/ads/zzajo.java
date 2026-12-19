package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
class zzajo {
    public final int zzd;

    public zzajo(int r1) {
        this.zzd = r1;
    }

    public static int zze(int r0) {
        return (r0 >> 24) & 255;
    }

    public static String zzf(int r2) {
        StringBuilder r0 = new StringBuilder();
        r0.append((char) ((r2 >> 24) & 255));
        r0.append((char) ((r2 >> 16) & 255));
        r0.append((char) ((r2 >> 8) & 255));
        r0.append((char) (r2 & 255));
        return r0.toString();
    }

    public String toString() {
        return zzf(this.zzd);
    }
}
