package androidx.transition;

import android.graphics.Matrix;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
class x0 extends w0 {
    x0() {
    }

    @Override // androidx.transition.o0, androidx.transition.y0
    public float c(@NonNull View r1) {
        return n0.a(r1);
    }

    @Override // androidx.transition.s0, androidx.transition.y0
    public void e(@NonNull View r1, @Nullable Matrix r2) {
        p0.a(r1, r2);
    }

    @Override // androidx.transition.u0, androidx.transition.y0
    public void f(@NonNull View r1, int r2, int r3, int r4, int r5) {
        t0.a(r1, r2, r3, r4, r5);
    }

    @Override // androidx.transition.o0, androidx.transition.y0
    public void g(@NonNull View r1, float r2) {
        m0.a(r1, r2);
    }

    @Override // androidx.transition.w0, androidx.transition.y0
    public void h(@NonNull View r1, int r2) {
        v0.a(r1, r2);
    }

    @Override // androidx.transition.s0, androidx.transition.y0
    public void i(@NonNull View r1, @NonNull Matrix r2) {
        r0.a(r1, r2);
    }

    @Override // androidx.transition.s0, androidx.transition.y0
    public void j(@NonNull View r1, @NonNull Matrix r2) {
        q0.a(r1, r2);
    }
}
