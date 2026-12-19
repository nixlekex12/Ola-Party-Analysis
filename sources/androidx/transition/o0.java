package androidx.transition;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
class o0 extends y0 {
    private static boolean e = true;

    static {
    }

    o0() {
    }

    @Override // androidx.transition.y0
    public void a(@NonNull View r1) {
    }

    @Override // androidx.transition.y0
    @SuppressLint({"NewApi"})
    public float c(@NonNull View r2) {
        if (e == false) goto L8;
        return n0.a(r2);
    L6:
        e = false;
    L8:
        return r2.getAlpha();
    }

    @Override // androidx.transition.y0
    public void d(@NonNull View r1) {
    }

    @Override // androidx.transition.y0
    @SuppressLint({"NewApi"})
    public void g(@NonNull View r2, float r3) {
        if (e == true) goto L9;
    L7:
        r2.setAlpha(r3);
        return;
    L9:
        m0.a(r2, r3);     // Catch: NoSuchMethodError -> L6
        return;
    L6:
        e = false;
        goto L7
    }
}
