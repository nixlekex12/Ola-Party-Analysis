package com.google.android.libraries.places.api.net;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzt extends IsOpenResponse {
    private final Boolean zza;

    zzt(@Nullable Boolean r1) {
        this.zza = r1;
    }

    public final boolean equals(Object r4) {
        if (r4 != this) goto L6;
        return true;
    L6:
        if ((r4 instanceof IsOpenResponse) == false) goto L14;
        Boolean r1 = this.zza;
        Boolean r5 = ((IsOpenResponse) r4).isOpen();
        if (r1 != null) goto L13;
        if (r5 != null) goto L15;
        return true;
    L15:
        return false;
    L13:
        return r1.equals(r5);
    L14:
        return false;
    }

    public final int hashCode() {
        Boolean r0 = this.zza;
        if (r0 != null) goto L5;
        int r1 = 0;
    L7:
        return r1 ^ 1000003;
    L5:
        r1 = r0.hashCode();
        goto L7
    }

    @Override // com.google.android.libraries.places.api.net.IsOpenResponse
    @Nullable
    public final Boolean isOpen() {
        return this.zza;
    }

    public final String toString() {
        return "IsOpenResponse{isOpen=" + this.zza + "}";
    }
}
