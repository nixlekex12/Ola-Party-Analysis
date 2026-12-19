package com.google.android.material.bottomappbar;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.google.android.material.shape.EdgeTreatment;
import com.google.android.material.shape.ShapePath;

/* JADX INFO: loaded from: classes3.dex */
public class BottomAppBarTopEdgeTreatment extends EdgeTreatment implements Cloneable {
    private float cradleVerticalOffset;
    private float fabDiameter;
    private float fabMargin;
    private float horizontalOffset;
    private float roundedCornerRadius;

    public BottomAppBarTopEdgeTreatment(float r1, float r2, float r3) {
        this.fabMargin = r1;
        this.roundedCornerRadius = r2;
        setCradleVerticalOffset(r3);
        this.horizontalOffset = 0.0f;
    }

    float getCradleVerticalOffset() {
        return this.cradleVerticalOffset;
    }

    @Override // com.google.android.material.shape.EdgeTreatment
    public void getEdgePath(float r21, float r22, float r23, @NonNull ShapePath r24) {
        float r2 = this.fabDiameter;
        if (r2 != 0.0f) goto L6;
        r24.lineTo(r21, 0.0f);
        return;
    L6:
        float r12 = ((this.fabMargin * 2.0f) + r2) / 2.0f;
        float r13 = r23 * this.roundedCornerRadius;
        float r14 = r22 + this.horizontalOffset;
        float r15 = (this.cradleVerticalOffset * r23) + ((1.0f - r23) * r12);
        if ((r15 / r12) < 1.0f) goto L10;
        r24.lineTo(r21, 0.0f);
        return;
    L10:
        float r3 = r12 + r13;
        float r4 = r15 + r13;
        float r5 = (float) Math.sqrt((r3 * r3) - (r4 * r4));
        float r6 = r14 - r5;
        float r16 = r14 + r5;
        float r8 = (float) Math.toDegrees(Math.atan(r5 / r4));
        float r17 = 90.0f - r8;
        r24.lineTo(r6, 0.0f);
        float r18 = r13 * 2.0f;
        r24.addArc(r6 - r13, 0.0f, r6 + r13, r18, 270.0f, r8);
        r24.addArc(r14 - r12, (-r12) - r15, r14 + r12, r12 - r15, 180.0f - r17, (r17 * 2.0f) - 180.0f);
        r24.addArc(r16 - r13, 0.0f, r16 + r13, r18, 270.0f - r8, r8);
        r24.lineTo(r21, 0.0f);
    }

    float getFabCradleMargin() {
        return this.fabMargin;
    }

    float getFabCradleRoundedCornerRadius() {
        return this.roundedCornerRadius;
    }

    @RestrictTo
    public float getFabDiameter() {
        return this.fabDiameter;
    }

    @RestrictTo
    public float getHorizontalOffset() {
        return this.horizontalOffset;
    }

    void setCradleVerticalOffset(@FloatRange float r2) {
        if (r2 < 0.0f) goto L7;
        this.cradleVerticalOffset = r2;
        return;
    L7:
        throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
    }

    void setFabCradleMargin(float r1) {
        this.fabMargin = r1;
    }

    void setFabCradleRoundedCornerRadius(float r1) {
        this.roundedCornerRadius = r1;
    }

    @RestrictTo
    public void setFabDiameter(float r1) {
        this.fabDiameter = r1;
    }

    void setHorizontalOffset(float r1) {
        this.horizontalOffset = r1;
    }
}
