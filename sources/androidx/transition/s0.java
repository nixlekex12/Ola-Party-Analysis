package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
class s0 extends o0 {
    private static boolean f = true;
    private static boolean g = true;
    private static boolean h = true;

    static {
    }

    s0() {
    }

    @Override // androidx.transition.y0
    @SuppressLint({"NewApi"})
    public void e(@NonNull View r2, @Nullable Matrix r3) {
        if (f == false) goto L10;
        p0.a(r2, r3);     // Catch: NoSuchMethodError -> L6
        return;
    L6:
        f = false;
        return;
    }

    @Override // androidx.transition.y0
    @SuppressLint({"NewApi"})
    public void i(@NonNull View r2, @NonNull Matrix r3) {
        if (g == false) goto L10;
        r0.a(r2, r3);     // Catch: NoSuchMethodError -> L6
        return;
    L6:
        g = false;
        return;
    }

    @Override // androidx.transition.y0
    @SuppressLint({"NewApi"})
    public void j(@NonNull View r2, @NonNull Matrix r3) {
        if (h == false) goto L10;
        q0.a(r2, r3);     // Catch: NoSuchMethodError -> L6
        return;
    L6:
        h = false;
        return;
    }
}
