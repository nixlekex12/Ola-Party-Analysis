package com.google.android.libraries.places.api.model;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzb extends AddressComponent {
    private final String zza;
    private final String zzb;
    private final List zzc;

    zzb(String r1, @Nullable String r2, List r3) {
        if (r1 == null) goto L11;
        this.zza = r1;
        this.zzb = r2;
        if (r3 == null) goto L9;
        this.zzc = r3;
        return;
    L9:
        throw new NullPointerException("Null types");
    L11:
        throw new NullPointerException("Null name");
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AddressComponent) == false) goto L20;
        AddressComponent r6 = (AddressComponent) r5;
        if (this.zza.equals(r6.getName()) == false) goto L20;
        String r1 = this.zzb;
        if (r1 != null) goto L15;
        if (r6.getShortName() != null) goto L20;
    L18:
        if (this.zzc.equals(r6.getTypes()) == false) goto L20;
        return true;
    L15:
        if (r1.equals(r6.getShortName()) == true) goto L18;
    L20:
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.AddressComponent
    public final String getName() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.AddressComponent
    @Nullable
    public final String getShortName() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.AddressComponent
    public final List<String> getTypes() {
        return this.zzc;
    }

    public final int hashCode() {
        int r0 = this.zza.hashCode() ^ 1000003;
        String r2 = this.zzb;
        if (r2 != null) goto L5;
        int r3 = 0;
    L7:
        return (((r0 * 1000003) ^ r3) * 1000003) ^ this.zzc.hashCode();
    L5:
        r3 = r2.hashCode();
        goto L7
    }

    public final String toString() {
        return "AddressComponent{name=" + this.zza + ", shortName=" + this.zzb + ", types=" + this.zzc.toString() + "}";
    }
}
