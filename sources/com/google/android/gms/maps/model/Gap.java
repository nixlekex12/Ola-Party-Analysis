package com.google.android.gms.maps.model;

/* JADX INFO: loaded from: classes3.dex */
public final class Gap extends PatternItem {
    public final float length;

    public Gap(float r4) {
        super(2, Float.valueOf(Math.max(r4, 0.0f)));
        this.length = Math.max(r4, 0.0f);
    }

    @Override // com.google.android.gms.maps.model.PatternItem
    public final String toString() {
        float r0 = this.length;
        StringBuilder r1 = new StringBuilder(29);
        r1.append("[Gap: length=");
        r1.append(r0);
        r1.append("]");
        return r1.toString();
    }
}
