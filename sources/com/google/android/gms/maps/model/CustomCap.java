package com.google.android.gms.maps.model;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class CustomCap extends Cap {
    public final BitmapDescriptor bitmapDescriptor;
    public final float refWidth;

    public CustomCap(@NonNull BitmapDescriptor r2) {
        this(r2, 10.0f);
    }

    public CustomCap(@NonNull BitmapDescriptor r3, float r4) {
        BitmapDescriptor r0 = (BitmapDescriptor) Preconditions.checkNotNull(r3, "bitmapDescriptor must not be null");
        if (r4 <= 0.0f) goto L7;
        super(r0, r4);
        this.bitmapDescriptor = r3;
        this.refWidth = r4;
        return;
    L7:
        throw new IllegalArgumentException("refWidth must be positive");
    }

    @Override // com.google.android.gms.maps.model.Cap
    public final String toString() {
        String r0 = String.valueOf(this.bitmapDescriptor);
        float r1 = this.refWidth;
        StringBuilder r3 = new StringBuilder(r0.length() + 55);
        r3.append("[CustomCap: bitmapDescriptor=");
        r3.append(r0);
        r3.append(" refWidth=");
        r3.append(r1);
        r3.append("]");
        return r3.toString();
    }
}
