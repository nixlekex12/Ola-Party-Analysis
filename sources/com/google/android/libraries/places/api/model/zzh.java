package com.google.android.libraries.places.api.model;

import android.os.ParcelUuid;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzh extends AutocompleteSessionToken {
    private final ParcelUuid zza;

    zzh(ParcelUuid r2) {
        if (r2 == null) goto L7;
        this.zza = r2;
        return;
    L7:
        throw new NullPointerException("Null UUID");
    }

    public final boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof AutocompleteSessionToken) == true) goto L8;
        return false;
    L8:
        return this.zza.equals(((AutocompleteSessionToken) r2).zza());
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ 1000003;
    }

    @Override // com.google.android.libraries.places.api.model.AutocompleteSessionToken
    final ParcelUuid zza() {
        return this.zza;
    }
}
