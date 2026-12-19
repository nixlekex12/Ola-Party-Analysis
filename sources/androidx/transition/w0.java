package androidx.transition;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
class w0 extends u0 {
    private static boolean j = true;

    static {
    }

    w0() {
    }

    @Override // androidx.transition.y0
    @SuppressLint({"NewApi"})
    public void h(@NonNull View r3, int r4) {
        if (Build.VERSION.SDK_INT != 28) goto L6;
        super.h(r3, r4);
        return;
    L6:
        if (j == false) goto L14;
        v0.a(r3, r4);     // Catch: NoSuchMethodError -> L9
        return;
    L9:
        j = false;
        return;
    }
}
