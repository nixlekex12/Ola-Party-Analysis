package com.google.android.libraries.places.internal;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzek {
    private Bitmap zza;

    public zzek() {
    }

    public final zzem zza() {
        if (this.zza == null) goto L5;
        boolean r0 = true;
    L6:
        zziy.zzk(r0, "Photo must be set to non-null value.");
        return new zzem(this.zza, null);
    L5:
        r0 = false;
        goto L6
    }

    public final zzek zzb(Bitmap r1) {
        this.zza = r1;
        return this;
    }
}
