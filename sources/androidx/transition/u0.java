package androidx.transition;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
class u0 extends s0 {
    private static boolean i = true;

    static {
    }

    u0() {
    }

    @Override // androidx.transition.y0
    @SuppressLint({"NewApi"})
    public void f(@NonNull View r2, int r3, int r4, int r5, int r6) {
        if (i == false) goto L10;
        t0.a(r2, r3, r4, r5, r6);     // Catch: NoSuchMethodError -> L6
        return;
    L6:
        i = false;
        return;
    }
}
