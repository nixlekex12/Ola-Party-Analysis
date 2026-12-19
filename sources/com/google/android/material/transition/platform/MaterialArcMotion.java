package com.google.android.material.transition.platform;

import android.graphics.Path;
import android.graphics.PointF;
import android.transition.PathMotion;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
public final class MaterialArcMotion extends PathMotion {
    public MaterialArcMotion() {
    }

    private static PointF getControlPoint(float r1, float r2, float r3, float r4) {
        if (r2 <= r4) goto L7;
        return new PointF(r3, r2);
    L7:
        return new PointF(r1, r4);
    }

    @Override // android.transition.PathMotion
    @NonNull
    public Path getPath(float r2, float r3, float r4, float r5) {
        Path r0 = new Path();
        r0.moveTo(r2, r3);
        PointF r6 = getControlPoint(r2, r3, r4, r5);
        r0.quadTo(r6.x, r6.y, r4, r5);
        return r0;
    }
}
