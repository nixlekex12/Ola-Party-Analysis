package com.google.android.gms.maps.model;

/* JADX INFO: loaded from: classes3.dex */
public final class Dash extends PatternItem {
    public final float length;

    public Dash(float r4) {
        super(0, Float.valueOf(Math.max(r4, 0.0f)));
        this.length = Math.max(r4, 0.0f);
    }

    @Override // com.google.android.gms.maps.model.PatternItem
    public final String toString() {
        float r0 = this.length;
        StringBuilder r1 = new StringBuilder(30);
        r1.append("[Dash: length=");
        r1.append(r0);
        r1.append("]");
        return r1.toString();
    }
}
