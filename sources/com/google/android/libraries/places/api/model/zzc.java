package com.google.android.libraries.places.api.model;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzc extends AddressComponents {
    private final List zza;

    zzc(List r2) {
        if (r2 == null) goto L7;
        this.zza = r2;
        return;
    L7:
        throw new NullPointerException("Null asList");
    }

    @Override // com.google.android.libraries.places.api.model.AddressComponents
    public final List<AddressComponent> asList() {
        return this.zza;
    }

    public final boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof AddressComponents) == true) goto L8;
        return false;
    L8:
        return this.zza.equals(((AddressComponents) r2).asList());
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "AddressComponents{asList=" + this.zza.toString() + "}";
    }
}
