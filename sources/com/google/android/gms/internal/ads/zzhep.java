package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhep extends RuntimeException {
    public zzhep(zzhde r1) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final zzhcd zza() {
        return new zzhcd(getMessage());
    }
}
