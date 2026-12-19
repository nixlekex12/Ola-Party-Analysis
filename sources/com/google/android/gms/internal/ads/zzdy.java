package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdy extends Exception {
    public final zzdx zza;

    public zzdy(String r2, zzdx r3) {
        super("Unhandled input format: ".concat(String.valueOf(r3)));
        this.zza = r3;
    }
}
