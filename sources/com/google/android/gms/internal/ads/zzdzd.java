package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public class zzdzd extends Exception {
    private final int zza;

    public zzdzd(int r1) {
        this.zza = r1;
    }

    public zzdzd(int r1, String r2) {
        super(r2);
        this.zza = r1;
    }

    public zzdzd(int r1, String r2, Throwable r3) {
        super(r2, r3);
        this.zza = 1;
    }

    public final int zza() {
        return this.zza;
    }
}
