package com.google.android.material.shape;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class CutCornerTreatment extends CornerTreatment {
    float size;

    public CutCornerTreatment() {
        this.size = -1.0f;
    }

    @Deprecated
    public CutCornerTreatment(float r1) {
        this.size = r1;
    }

    @Override // com.google.android.material.shape.CornerTreatment
    public void getCornerPath(@NonNull ShapePath r7, float r8, float r9, float r10) {
        r7.reset(0.0f, r10 * r9, 180.0f, 180.0f - r8);
        double r2 = r10;
        double r11 = r9;
        r7.lineTo((float) ((Math.sin(Math.toRadians(r8)) * r2) * r11), (float) ((Math.sin(Math.toRadians(90.0f - r8)) * r2) * r11));
    }
}
