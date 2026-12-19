package com.google.android.libraries.places.api.model;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zza extends AddressComponent.Builder {
    private String zza;
    private String zzb;
    private List zzc;

    zza() {
    }

    @Override // com.google.android.libraries.places.api.model.AddressComponent.Builder
    @Nullable
    public final String getShortName() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.AddressComponent.Builder
    public final AddressComponent.Builder setShortName(@Nullable String r1) {
        this.zzb = r1;
        return this;
    }

    final AddressComponent.Builder zza(String r2) {
        if (r2 == null) goto L6;
        this.zza = r2;
        return this;
    L6:
        throw new NullPointerException("Null name");
    }

    @Override // com.google.android.libraries.places.api.model.AddressComponent.Builder
    final AddressComponent.Builder zzb(List r2) {
        if (r2 == null) goto L6;
        this.zzc = r2;
        return this;
    L6:
        throw new NullPointerException("Null types");
    }

    @Override // com.google.android.libraries.places.api.model.AddressComponent.Builder
    final AddressComponent zzc() {
        String r0 = this.zza;
        if (r0 == null) goto L9;
        List r1 = this.zzc;
        if (r1 == null) goto L9;
        return new zzae(r0, this.zzb, r1);
    L9:
        StringBuilder r2 = new StringBuilder();
        if (this.zza != null) goto L13;
        r2.append(" name");
    L13:
        if (this.zzc != null) goto L16;
        r2.append(" types");
    L16:
        throw new IllegalStateException("Missing required properties:".concat(r2.toString()));
    }
}
